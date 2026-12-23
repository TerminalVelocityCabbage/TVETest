#version 330

in vec3 outPosition;
in vec3 outNormal;

out vec4 fragColor;

void main() {
    // checkers a unit wide, sampled just inside the surface so a side on a whole number doesn't flicker
    ivec3 cell = ivec3(floor(outPosition - outNormal * 0.01));
    float checker = (cell.x + cell.y + cell.z) % 2 == 0 ? 1.0 : 0.85;
    float shade = 0.7 + 0.2 * outNormal.y + 0.1 * outNormal.x;
    fragColor = vec4(vec3(0.32, 0.36, 0.42) * checker * shade, 1.0);
}
