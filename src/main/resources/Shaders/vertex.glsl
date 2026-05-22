#version 330 core

// Layout 0: The vertex positions of our generic 1x1 quad template
layout (location = 0) in vec2 vertexPos;

// Layout 1 & 2: Instanced data passed per-tile for the chunk
layout (location = 1) in vec2 tileWorldPos;
layout (location = 2) in vec4 tileColor;

uniform mat4 projectionMatrix; // Your camera view matrix
uniform float tileSize = 32.0; // Scale size of a single block in pixels

out vec4 FragColor;

void main() {
    // Multiply the generic square template size, add the tile's world position
    vec2 finalPosition = (vertexPos * tileSize) + tileWorldPos;

    gl_Position = projectionMatrix * vec4(finalPosition, 0.0, 1.0);
    FragColor = tileColor;
}