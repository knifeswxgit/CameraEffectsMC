#version 150

in vec2 texCoord;
in vec4 vertexColor;

uniform sampler2D Sampler0;
uniform vec2 Resolution;
uniform float Offset;

out vec4 fragColor;

void main() {
    vec2 uv = texCoord;
    vec2 halfpixel = Resolution * 0.5;

    vec3 sum = texture(Sampler0, uv + vec2(-halfpixel.x * 2.0, 0.0) * Offset).rgb;
    sum += texture(Sampler0, uv + vec2(-halfpixel.x, halfpixel.y) * Offset).rgb * 2.0;
    sum += texture(Sampler0, uv + vec2(0.0, halfpixel.y * 2.0) * Offset).rgb;
    sum += texture(Sampler0, uv + vec2(halfpixel.x, halfpixel.y) * Offset).rgb * 2.0;
    sum += texture(Sampler0, uv + vec2(halfpixel.x * 2.0, 0.0) * Offset).rgb;
    sum += texture(Sampler0, uv + vec2(halfpixel.x, -halfpixel.y) * Offset).rgb * 2.0;
    sum += texture(Sampler0, uv + vec2(0.0, -halfpixel.y * 2.0) * Offset).rgb;
    sum += texture(Sampler0, uv + vec2(-halfpixel.x, -halfpixel.y) * Offset).rgb * 2.0;

    fragColor = vec4(sum / 12.0, 1.0) * vertexColor;
}
