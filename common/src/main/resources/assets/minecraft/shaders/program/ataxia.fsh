#version 150

uniform sampler2D DiffuseSampler;
uniform sampler2D SkySampler;

in vec2 texCoord;

uniform float GameTime;
uniform float Progress;
uniform vec3 SkyColor;

out vec4 fragColor;

// Sharp triangle wave for crisp, pointy spikes
float triWave(float x) {
    return abs(fract(x) - 0.5) * 2.0;
}

// Deterministic pseudo-random per jagged strip
float hash11(float p) {
    p = fract(p * 0.1031);
    p *= p + 33.33;
    p *= p + p;
    return fract(p);
}

void main() {
    float p = clamp(Progress, 0.0, 1.0);
    if (p <= 0.001) {
        fragColor = texture(DiffuseSampler, texCoord);
        return;
    }

    float t = GameTime * 0.08;
    float activeMotion = sin(p * 3.14159265);

    // Steady-state jagged spikes along the center border (ebb and flow horizontally)
    float amp1 = 0.022 + 0.014 * sin(t * 1.3);
    float amp2 = 0.015 + 0.010 * sin(t * 1.9 + 2.1);
    float amp3 = 0.009 + 0.006 * sin(t * 2.7 + 4.3);

    float spikes = (triWave(texCoord.y * 19.0 + 0.13) - 0.5) * amp1
    + (triWave(texCoord.y * 47.0 + 0.41) - 0.5) * amp2
    + (triWave(texCoord.y * 97.0 + 0.73) - 0.5) * amp3;

    float finalSeamX = 0.50 + spikes;

    // Staggered jagged tear timing across Y so strips rip open unevenly rather than sliding
    float stripId = floor(texCoord.y * 26.0 + (triWave(texCoord.y * 13.0) - 0.5) * 1.5);
    float stripJitter = hash11(stripId);

    // Top-to-bottom slash + random jagged strip stagger
    float slashOrder = (1.0 - texCoord.y) * 0.45 + stripJitter * 0.55;
    float stripTear = smoothstep(slashOrder * 0.55, slashOrder * 0.55 + 0.45, p);

    // Jagged fissure profile across the left half (x < finalSeamX)
    float xRatio = clamp(texCoord.x / max(finalSeamX, 0.001), 0.0, 1.0);
    float fissureWave = (triWave(texCoord.y * 23.0 + 0.37) - 0.5) * 0.22
    + (triWave(texCoord.y * 61.0 + 0.19) - 0.5) * 0.12
    + (triWave(xRatio * 5.0 + texCoord.y * 17.0) - 0.5) * 0.16;

    // Tear threshold: expands outward from jagged fault lines until the whole left side is ripped away
    float tearField = xRatio * 0.72 + fissureWave;
    float ripThreshold = mix(-0.28, 1.05, stripTear);

    // At p >= 0.999, lock cleanly to the center jagged seam
    float isTorn = (p >= 0.999)
    ? step(texCoord.x, finalSeamX)
    : step(texCoord.x, finalSeamX) * step(tearField, ripThreshold);

    if (isTorn > 0.5) {
        vec4 skySample = texture(SkySampler, texCoord);
        vec3 skyFill = mix(SkyColor, skySample.rgb, skySample.a);

        // Crisp white/ice-blue flash along both the active rip edge and the center border
        float centerEdgeDist = abs(texCoord.x - finalSeamX);
        float centerRim = (1.0 - smoothstep(0.0, 0.0035, centerEdgeDist)) * 0.55;

        float ripEdgeDist = abs(tearField - ripThreshold);
        float ripRim = (1.0 - smoothstep(0.0, 0.045, ripEdgeDist)) * activeMotion * 0.95;

        float rim = clamp(max(centerRim, ripRim), 0.0, 1.0);
        skyFill = mix(skyFill, vec3(0.94, 0.98, 1.0), rim);

        fragColor = vec4(skyFill, 1.0);
        return;
    }

    // Slight physical "pulling apart" UV tug right next to an active tear edge before it snaps
    vec2 sampleUV = texCoord;
    if (activeMotion > 0.01 && texCoord.x < finalSeamX + 0.04) {
        float tension = (1.0 - smoothstep(0.0, 0.14, abs(tearField - ripThreshold))) * activeMotion;
        sampleUV.x = clamp(sampleUV.x - tension * 0.018, 0.001, 0.999);
        sampleUV.y = clamp(sampleUV.y + (stripJitter - 0.5) * tension * 0.012, 0.001, 0.999);
    }

    fragColor = texture(DiffuseSampler, sampleUV);
}