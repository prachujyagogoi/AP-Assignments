#include <stdio.h>
#include <stdlib.h>
#include <time.h>

// O(1) - Constant Time
void constantTime(int arr[], int n) {
    int x = arr[0];
}

// O(n) - Linear Time
void linearTime(int arr[], int n) {
    long long sum = 0;

    for (int i = 0; i < n; i++) {
        sum += arr[i];
    }
}

// O(n²) - Quadratic Time
void quadraticTime(int arr[], int n) {
    long long count = 0;

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            count++;
        }
    }
}

int main() {

    int sizes[] = {1000, 5000, 10000, 20000};
    int numSizes = 4;

    for (int k = 0; k < numSizes; k++) {

        int n = sizes[k];

        int *arr = (int *)malloc(n * sizeof(int));

        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }

        clock_t start, end;
        double cpu_time;

        printf("\nInput Size = %d\n", n);

        // O(1)
        start = clock();
        constantTime(arr, n);
        end = clock();

        cpu_time = ((double)(end - start)) / CLOCKS_PER_SEC;
        printf("Constant Time O(1): %f seconds\n", cpu_time);

        // O(n)
        start = clock();
        linearTime(arr, n);
        end = clock();

        cpu_time = ((double)(end - start)) / CLOCKS_PER_SEC;
        printf("Linear Time O(n): %f seconds\n", cpu_time);

        // O(n²)
        start = clock();
        quadraticTime(arr, n);
        end = clock();

        cpu_time = ((double)(end - start)) / CLOCKS_PER_SEC;
        printf("Quadratic Time O(n²): %f seconds\n", cpu_time);

        free(arr);
    }

    return 0;
}