#version 150

uniform sampler2D Sampler0;
uniform vec2 ScreenSize;
uniform vec4 ColorModulator;

in vec3 vViewNormal;
in vec4 vSphereParams;

out vec4 fragColor;

void main() {
    vec2 screenUV = gl_FragCoord.xy / ScreenSize;
    vec3 n = normalize(vViewNormal);

    // Soft outer fade so each sphere has no hard glass outline
    float volumeMask = smoothstep(0.0, 0.4, abs(n.z));

    // Per-sphere parameters encoded in vertex Color:
    // r = bend strength (0.0 -> 0.10)
    // g, b = directional shift bias (-1.0 -> +1.0)
    // a = lens polarity (< 0.5 inward/concave, >= 0.5 outward/convex)
    float strength = vSphereParams.r * 0.10;
    vec2 dirBias = (vSphereParams.gb * 2.0 - 1.0) * 0.035;
    float polarity = vSphereParams.a >= 0.5 ? 1.0 : -1.0;

    vec2 shift = (n.xy * polarity * strength + dirBias) * volumeMask;

    vec3 color = texture(Sampler0, clamp(screenUV + shift, 0.001, 0.999)).rgb;

    fragColor = vec4(color, 1.0) * ColorModulator;
}