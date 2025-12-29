#include<stdio.h>
int main(){

    int n;
    scanf("%d",&n);//5
    int temp=n;
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
            if(j==temp){
                printf("0  ");
            }else
           printf("%d  ",j);
        }
        printf("\n");
        temp--;
    }
}