#include <stdio.h>
#include <stdlib.h>
#include <string.h>

void displacement(int displace){
    for(int i = 0; i < displace; i++){
        printf(" ");
    }
}

void dataReading(int *width, int *height, int *displace){
    printf("Enter the heigth of the rectangle: ");
    scanf("%d", height);
    printf("Enter the width of the rectangle: ");
    scanf("%d", width);
    printf("Enter the displacement: ");
    scanf("%d", displace);
}

void topBottom(int displace, int width){
    displacement(displace);
    for (int i = 0; i < width; i++){
        printf("X");
    }
    printf("\n");
}

void middle (int displace, int width){
    displacement(displace);
    printf("X");
    for(int i = 0; i < (width - 2); i++){
        printf(" ");
    }
    printf("X\n");
}

int main (){
    int displace = 0, width = 0, height = 0;
    dataReading(&width, &height, &displace);
    topBottom(displace, width);
    for (int i = 0; i < height - 2; i ++){
        middle(displace, width);
    }
    topBottom(displace, width);
    return 0;
}