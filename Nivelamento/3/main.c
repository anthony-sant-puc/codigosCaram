#include <stdio.h>
#include <stdlib.h>
#include <string.h>

void scoreRead(float *exerc, float *test, float *work){
    float sum = 0;
    printf("Enter the exercise scores: \n");
    for(int i = 0; i < 4; i++){
        printf("E%d> ", (i+1));
        scanf("%f", &sum);
        (*exerc) = (*exerc) + sum;
    }
    sum = 0;
    printf("Enter the test scores: \n");
    for(int i = 0; i < 2; i++){
        printf("T%d> ", (i+1));
        scanf("%f", &sum);
        (*test) = (*test) + (sum/10);
    }
    printf("Enter the work score: ");
    scanf("%f", work);
}

float exercAverage(float exerc){
    float total = 0;
    total = (exerc/4) * 0.2;
    return total;
}

float testAverage(float test){
    float total = 0;
    total = (test/2) * 0.6;
    return total;
}

float workAverage(float work){
    float total = 0;
    total = (work/2) * 0.2;
    return total;
}

int main(){
    float exerc = 0, test = 0, work = 0, total;
    scoreRead(&exerc, &test, &work);
    total = exercAverage(exerc) + testAverage(test) + workAverage(work);
    printf("The final score is: %.2f", total);
    return 0;
}