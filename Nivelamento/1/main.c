#include <stdio.h>
#include <stdlib.h>
#include <string.h>
int size;

float divide (float num1, float num2){
    float result = num1 / num2;
    return result;
}

int readlarge (int num1, int num2, int num3){
    int large = num1;
    if (large < num2){
        large = num2;
    }
    if (large < num3){
        large = num3;
    }
    return large;
}

void sizeReader (int **v){
    printf ("Insert how many numbers you want to store: ");
    scanf ("%d", &size);
    *v = malloc(size * sizeof(int));
}

void numbers (int *v){
    for (int i = 0; i < size; i++){
        printf("Insert a number: ");
        scanf ("%d", &v[i]);
    }
}

int sum (int *v){
    int result = 0;
    for (int i = 0; i < size; i++){
        result += v[i];
    }
    return result;
}

void evenodd (int *v, int *odd, int *even){
    for (int i = 0; i < size; i++){
        if (v[i] % 2 == 0){
            (*even) ++;
        }else {
            (*odd) ++;
        }
    }
}

void printDivide (){
    float num1, num2;
    printf ("Insert two numbers:\n");
    scanf("%f", &num1);
    scanf("%f", &num2);
    printf ("The result of the division %.2f/%.2f = %.2f\n", num1, num2, divide(num1, num2));
}

void printReadlarge (){
    int n1, n2, n3;
    printf("Insert three numbers: ");
    scanf ("%d", &n1);
    scanf ("%d", &n2);
    scanf ("%d", &n3);
    printf("The largest number is: %d\n", readlarge (n1, n2, n3));
}

void printSum(int *v){
    printf("The sum of the numbers is: %d\n", sum(v));
}

void printEvenodd (int *v, int *even, int *odd){
    evenodd(v, odd, even);
    printf("Theres %d odd numbers and %d even numbers\n", *odd, *even);
}

void printOptions(){
    printf("1 - Divide two numbers.\n");
    printf("2 - Read 3 numbers and show witch one is the largest one.\n");
    printf("3 - Read and store X numbers.\n");
    printf("4 - Show the sum of the stored numbers.\n");
    printf("5 - Count how many of stored numbers are even and how many are odd.\n");
    printf("0 - Exit\n");
    printf("Option: ");
}

void runOptions(int option, int **v, int *odd, int *even){
    switch (option){
    case 1:
        printDivide();
        break;
    case 2:
        printReadlarge();
        break;
    case 3:
        sizeReader (v);
        numbers(*v);
        break;
    case 4:
        printSum(*v);
        break;
    case 5:
        printEvenodd(*v, odd, even);
        break;
    }
}

int main (){
    int *v = NULL;
    int option, odd = 0, even = 0;
    do{ 
        printOptions();
        scanf("%d", &option);
        runOptions(option, &v, &odd, &even);
    }while (option != 0);
    free(v);
    return 0;
}