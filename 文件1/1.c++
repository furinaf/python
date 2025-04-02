#include <iostream>
class car
{
public:
    int age ;
    car()
    {
        std::cout<<"34534"<<std::endl;
    }
    std::string name ;
};
class c1:car
{
public:
    

};
int main() {
    c1 q ;
    // int total = 0; // 记录满足条件的数字数量
    // int sum = 0;   // 记录满足条件的数字总和

    // for (int i = 1; i <= 1000; i++) {
    //     if (i % 7 == 0) {
    //         // 能被 7 整除
    //         total++;
    //         sum += i;
    //     } else {
    //         int temp = i;
    //         int containsSeven = 0;
    //         while (temp != 0) {
    //             if (temp % 10 == 7) {
    //                 containsSeven = 1;
    //                 break;
    //             }
    //             temp /= 10;
    //         }
    //         if (containsSeven) {
    //             // 数字中包含 7
    //             total++;
    //             sum += i;
    //         }
    //     }
    // }

    // printf("总共有 %d 个数\n", total);
    // printf("和为: %d\n", sum);

    return 0;
}