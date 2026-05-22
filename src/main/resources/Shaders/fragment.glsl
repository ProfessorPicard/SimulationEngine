#version 330 core

in vec4 FragColor;
out vec4 outColor;

void main() {
    // Unbelievably simple: output the exact color assigned to this specific block
    outColor = FragColor;
}