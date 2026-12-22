#version 150

in vec3 Position;
in vec4 Color;
in vec2 UV0;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;

out vec3 vViewNormal;
out vec4 vSphereParams;

void main() {
    vec4 viewPos = ModelViewMat * vec4(Position, 1.0);
    gl_Position = ProjMat * viewPos;

    vec3 localNormal = normalize(Position);
    vViewNormal = normalize(mat3(ModelViewMat) * localNormal);
    vSphereParams = Color;
}