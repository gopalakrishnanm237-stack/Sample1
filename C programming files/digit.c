#include<stdio.h>
int main(){
    int num;
    scanf("%d",&num);

    int oddCount=0;
    int evenCount=0;

    while(num!=0){

        int digit=num%10;

        if(digit%2==0){
            evenCount++;
        }else{
            oddCount++;
        }
        num/=10;
    }

    printf("Even count :%d",evenCount);
    printf("Odd count :%d",oddCount);
    return 0;
}