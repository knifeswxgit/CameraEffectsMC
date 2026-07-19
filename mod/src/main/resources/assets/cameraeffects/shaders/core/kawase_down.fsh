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

    vec3 sum = texture(Sampler0, uv).rgb * 4.0;
    sum += texture(Sampler0, uv - halfpixel * Offset).rgb;
    sum += texture(Sampler0, uv + halfpixel * Offset).rgb;
    sum += texture(Sampler0, uv + vec2(halfpixel.x, -halfpixel.y) * Offset).rgb;
    sum += texture(Sampler0, uv - vec2(halfpixel.x, -halfpixel.y) * Offset).rgb;

    fragColor = vec4(sum / 8.0, 1.0) * vertexColor;
}
