#include<stdio.h>

int main(){

    int year;
    scanf("%d",&year);

    if((year%4==0 || year%400==0) && year%100!=0){
        printf("%d leap Year",year);
    }else{
        printf("%d non Leap Year");
    }
   

return 0;
} 