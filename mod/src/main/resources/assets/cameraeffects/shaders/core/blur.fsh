#version 150

in vec2 texCoord;
in vec4 vertexColor;

uniform sampler2D Sampler0;
uniform vec2 Resolution;
uniform float Offset;
uniform float BlurRadius;

out vec4 fragColor;

const float PI = 3.14159265359;
const float TAU = 6.28318530718;

void main() {
    vec2 uv = texCoord;
    vec2 texelSize = Resolution;
    vec4 color = vec4(0.0);
    float total = 0.0;
    float radius = BlurRadius;
    int samples = 16;
    float step = TAU / float(samples);

    color += texture(Sampler0, uv);
    total += 1.0;

    for (int ring = 1; ring <= 3; ring++) {
        float ringRadius = radius * float(ring) * 0.33;
        for (int i = 0; i < samples; i++) {
            float angle = float(i) * step;
            vec2 offset = vec2(cos(angle), sin(angle)) * texelSize * ringRadius;
            color += texture(Sampler0, uv + offset);
            total += 1.0;
        }
    }

    color /= total;
    fragColor = color * vertexColor;
}
