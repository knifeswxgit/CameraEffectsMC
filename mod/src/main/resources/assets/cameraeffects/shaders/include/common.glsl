vec2 rvertexcoord(int vertexID) {
    int id = vertexID % 4;
    return vec2(
        float(id == 1 || id == 2),
        float(id == 2 || id == 3)
    );
}
