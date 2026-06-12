#include <stdio.h>
#include <stdlib.h>

// O(1) Space Complexity
void constantSpace(int n) {
    int a = 10;
    int b = 20;
    int sum = a + b;

    printf("Constant Space Result: %d\n", sum);
    printf("Extra Space Used: O(1)\n");
}

// O(n) Space Complexity
void linearSpace(int n) {
    int *arr = (int *)malloc(n * sizeof(int));

    if (arr == NULL) {
        printf("Memory allocation failed\n");
        return;
    }

    for (int i = 0; i < n; i++) {
        arr[i] = i;
    }

    printf("Linear Space Array Created of size %d\n", n);
    printf("Extra Space Used: O(n)\n");

    free(arr);
}

// O(n²) Space Complexity
void quadraticSpace(int n) {
    int **matrix = (int **)malloc(n * sizeof(int *));

    if (matrix == NULL) {
        printf("Memory allocation failed\n");
        return;
    }

    for (int i = 0; i < n; i++) {
        matrix[i] = (int *)malloc(n * sizeof(int));

        if (matrix[i] == NULL) {
            printf("Memory allocation failed\n");
            return;
        }
    }

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            matrix[i][j] = i + j;
        }
    }

    printf("Quadratic Space Matrix Created of size %d x %d\n", n, n);
    printf("Extra Space Used: O(n²)\n");

    for (int i = 0; i < n; i++) {
        free(matrix[i]);
    }

    free(matrix);
}

int main() {
    int sizes[] = {10, 100, 500};
    int totalSizes = 3;

    for (int i = 0; i < totalSizes; i++) {
        int n = sizes[i];

        printf("\nInput Size: %d\n", n);
        printf("----------------------\n");

        constantSpace(n);
        linearSpace(n);
        quadraticSpace(n);
    }

    return 0;
}