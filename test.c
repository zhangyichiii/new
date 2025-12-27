#define _CRT_SECURE_NO_WARNINGS
//#include<stdio.h>

//void fun(char* p)
//{
//    int i = 0, max1 = 0;
//    char max = *p;
//    for (; p[i] != '\0'; i++)
//    {
//        if (*(p + i) > max)
//        {
//            max = *(p + i);
//            max1 = i;
//        }
//    }
//    for (i = max1; i > 0; i--)
//    {
//        *(p + i) = *(p + i - 1);
//    }
//    *p = max;
//}
//void fun(char* p);
//int main()
//{
//    char str[80];
//    gets(str);
//    fun(str);
//    printf("The string after moving:"); puts(str);
//    return 0;
//}
//int main()
//{
//	int a = -7;
//	int b = a >> 1;
//	printf("%d", a);
//	printf("%d", b);
//	return 0;
//}
//int main()
//{
//	int a = 3;
//	int b = -5;
//	int c = a | b;//-5
//	//int c = a & b;//3
//	//int c = a ^ b;//-8
//	printf("%d", c);
//	int i = 0;
//	for (i = 0; i < 10; i++)
//		printf("%d", c++);
//	return 0;
//}
//#include<assert.h>
//char* my_strcpy(char* dest, const char* src)
//{
//  char* ret = dest;//返回目标对象的首地址
//	assert(src != NULL);
//	assert(dest != NULL);
//	while (*dest++ = *src++)
//	{
//		;
//	}
//  return ret;//随着目标变化
//}
//int main()
//{
//	char arr1[20] = "XXXXXXXXXXXXXXX";
//	char arr2[] = "hello world";
//	my_strcpy(arr1, arr2);
//	printf("%s\n", arr1);
//	return 0;
//}
//int main()
//{
	//const int num = 10;
	////num = 20;
	////int* p = &num;
	////*p = 20;//绕开const规则
	////const int* p = &num;//1.const在左边， 意思是p指向的对象不能用p来修改，但是p本身的值可以改变
	////*p = 20;//err
	//const int* p = &num;//const修饰指针
	////*p = 20;//err
	//int n = 100;
	//p = &n;//ok,但是编译器不同输出不同，存储的值也不同
//	int* const p = &num;	//2.const在右边， 意思是p指向的对象是可以通过p来改变的，但是不能修改p原本变量的值
//	//*p = 0;//ok
//	int n = 100;
//	p = &n;//err
// const int* const p= &num;//3.两边都有const，都无法指认
//	printf("%d\n", num);
//	return 0;
//}
//#include<assert.h>
//int my_strlen(const char* str)
//{
//	int count = 0;
//	assert(str);
//	while (*str != '\0')
//	{
//		count++;
//		str++;
//	}
//	return count;
//}
//int main()
//{
//	char arr[] = "hello world";
//	int len = my_strlen(arr);
//	printf("%d\n", len);
//	return 0;
//}
//int main()
//{
//	int a = 0;
//	int b = 10;
//	int c = Add(a, b);//找不到Add 链接型错误   ctrl+f搜索
//	printf("%d\n", c);
//	return c;
//}
//git版本管理工具  TortoiseGit
//short* 一次对应两个字节
//#include<stdio.h>
//struct number
//{
//    int n;
//    struct number* next;
//};
//int main()
//{
//    int N, i, j;
//    struct number* p, * p1, * p2, * p3;
//    scanf("%d", &N);
//    for (i = 0; i < N; i++)
//    {
//        scanf("%d", &p->n);
//        if (i == 0)
//        {
//            p1 = p;
//            p3 = p;
//        }
//        if (i == 1)
//        {
//            p2 = p;
//        }
//        p = p->next;
//    }
//    for (i = 0; i < N - 1; i++)
//    {
//        for (j = 0; j < N - 1; j++)
//        {
//            if (p1->n > p2->n)
//            {
//                p1->n = p1->n + p2->n;
//                p2->n = p1->n - p2->n;
//                p1->n = p1->n - p2->n;
//                p1 = p2;
//                p2 = p1->next;
//            }
//            else
//            {
//                p1 = p2;
//                p2 = p1->next;
//            }
//        }
//    }
//    for (i = 0; i < N; i++)
//    {
//        printf("%d", p3->n);
//        p = p3->next;
//    }
//    return 0;
//}
//#include<stdio.h>
//#include<stdlib.h>
//struct people
//{
//    int N;
//    struct people* next;
//};
//void delet(struct people* pold, struct people* pnew)
//{
//    printf("%d", pnew->N);
//    pold->next = pnew->next;
//    free(pnew);
//    pnew = pold->next;
//}
//struct people* creat(int N)
//{
//    void delet(struct people* pold, struct people* pnew);
//    struct people* head, * ptail, * pnew;
//    int i = 1;
//    pnew = (struct people*)malloc(sizeof(struct people));
//    pnew->N=1;
//    head = pnew;
//    ptail = head;
//    for (i = 2; i <= N; i++)
//    {
//        pnew = (struct people*)malloc(sizeof(struct people));
//        pnew->N=i;
//        ptail->next = pnew;
//        ptail = pnew;
//    }
//    ptail->next = head;
//    return head;
//}
//
//void print(int n, int m, int k, struct people* head)
//{
//    struct people* pnew, * pold;
//    int flag = 0, i = 0, j = 0;
//    pold = head;
//    pnew = head->next;
//    for (i = 0; i < n; i++, flag++)
//    {
//        if (flag % 2 == 0)
//        {
//            for (j = 1; j < (n-m-i+2)/(n-i); j++)
//            {
//                pold = pold->next;
//                pnew = pold->next;
//            }
//            delet(pold, pnew);
//        }
//        else
//        {
//            for (j = 1; j < k; j++)
//            {
//                pold = pold->next;
//                pnew = pold->next;
//            }
//            delet(pold, pnew);
//        }
//    }
//}
//
//int main()
//{
//    struct people* creat(int N);
//    int N, M, K;
//    scanf("%d %d %d", &N, &M, &K);
//    struct people* sum = creat(N);
//    print(N, M, K, sum);
//    return 0;
//}
//struct link* AppendNode(struct link* head, int data)
//{
//    struct link* ptail, * pnew;
//    pnew = (struct link*)malloc(sizeof(struct link));
//    pnew->data = data;
//    pnew->next = NULL;
//    head = pnew;
//    ptail = head;
//    int put;
//    while (scanf("%d", &put) == 1 && input != -1)
//    {
//        pnew = (struct link*)malloc(sizeof(struct link));
//        pnew->data = input;
//        pnew->next = NULL;
//        ptail->next = pnew;
//        ptail = pnew;
//    }
//    
//    return head;
//}
//void DisplyNode(struct link* head)
//{
//    struct link* p = head;
//    while (p != NULL)
//    {
//        printf("%d", p->data);
//        p = p->next;
//    }
//    printf("\n");
//}
//void DeleteMemory(struct link* head)
//{
//    struct link* p = head;
//    while (p != NULL)
//    {
//        struct link* temp;
//        temp = p->next;
//        free(p);
//        p = temp;
//    }
//}
////////
//#include <stdio.h>
//#include <stdlib.h>
//
//struct link
//{
//    int data;
//    struct link* next;
//};
//struct link* AppendNode(struct link* head, int data)
//{
//    struct link* pnew, * ptail;
//    pnew = (struct link*)malloc(sizeof(struct link));
//    pnew->data = data;
//    pnew->next = NULL;
//    if (head == NULL)
//    {
//        head = pnew;
//        return head;
//    }
//    ptail = head;
//    while (ptail->next != NULL)
//    {
//        ptail = ptail->next;
//    }
//    ptail->next = pnew;
//    return head;
//}
//void DisplyNode(struct link* head)
//{
//    struct link* p = head;
//    if (p == NULL)
//    {
//        return;
//    }
//    int flag = 0;
//    while (p != NULL)
//    {
//        if (flag == 0)
//        {
//            flag = 1;
//            printf("%d", p->data);
//            p = p->next;
//        }
//        else
//        {
//            printf("->%d", p->data);
//            p = p->next;
//        }
//    }
//    printf("\n");
//}
//void DeleteMemory(struct link* head)
//{
//    struct link* p = head;
//    while (p != NULL)
//    {
//        struct link* temp;
//        temp = p->next;
//        free(p);
//        p = temp;
//    }
//}
//int main()
//{
//    char    c;
//    int data = 0;
//    struct link* head = NULL;      /* 链表头指针 */
//    while (1)
//    {
//        scanf("%d", &data);
//        if (data == -1)
//            break;
//
//        head = AppendNode(head, data);/* 向head为头指针的链表末尾添加节点 */
//    }
//    DisplyNode(head);        /* 显示当前链表中的各节点信息 */
//    DeleteMemory(head);           /* 释放所有动态分配的内存 */
//    return 0;
//}
//#include <stdio.h>
//#include <stdlib.h>
//struct link
//{
//    int data;
//    struct link* next;
//};
//struct link* InsertNode(struct link* head, int data) {
//    struct link* pnew, * p, * pold;
//    p = (struct link*)malloc(sizeof(struct link));
//    if (p == NULL)
//    {
//        return head;
//    }
//    p->data = data;
//    p->next = NULL;
//
//    if (head == NULL)
//    {
//        return p;
//    }
//
//    pold = head;
//    pnew = head->next;
//
//    // 升序插入：新节点比头节点小，插入头部
//    if (head->data > data)
//    {
//        p->next = head;
//        return p;
//    }
//
//    // 遍历找插入位置（第一个大于data的节点之前）
//    while (pnew != NULL)
//    {
//        if (pnew->data > data)
//        {
//            p->next = pnew;
//            pold->next = p;
//            return head;
//        }
//        pold = pnew;
//        pnew = pnew->next;
//    }
//    // 插入到尾部
//    pold->next = p;
//    return head;
//}
//struct link* AppendNode(struct link* head, int data)
//{
//    struct link* pnew, * ptail;
//    pnew = (struct link*)malloc(sizeof(struct link));
//    pnew->data = data;
//    pnew->next = NULL;
//    if (head == NULL)
//    {
//        head = pnew;
//        return head;
//    }
//    ptail = head;
//    while (ptail->next != NULL)
//    {
//        ptail = ptail->next;
//    }
//    ptail->next = pnew;
//    return head;
//}
//void DisplyNode(struct link* head, int fla)
//{
//    struct link* p = head;
//    if (p == NULL)
//    {
//        return;
//    }
//    int flag = 0;
//    while (p != NULL)
//    {
//        if (flag == 0)
//        {
//            flag = 1;
//            printf("%d", p->data);
//            p = p->next;
//        }
//        else
//        {
//            printf("->%d", p->data);
//            p = p->next;
//        }
//    }
//    if (fla == 1)
//        printf("\n");
//}
//void DeleteMemory(struct link* head)
//{
//    struct link* p = head;
//    while (p != NULL)
//    {
//        struct link* temp;
//        temp = p->next;
//        free(p);
//        p = temp;
//    }
//}
//struct link* DeleteNode(struct link* head, int data)
//{
//    int i;
//    struct link* pnew = head, * pold = head;
//    while (1)
//    {
//        if (head->data == data)
//        {
//            pnew = head->next;
//            free(head);
//            head = pnew;
//            pold = head;
//        }
//        else
//        {
//            break;
//        }
//    }
//    pnew = pnew->next;
//    while (pnew != NULL)
//    {
//        if (pnew->data == data)
//        {
//            pold->next = pnew->next;
//            free(pnew);
//            pnew = pold->next;
//        }
//        else
//        {
//            pold = pold->next;
//            pnew = pold->next;
//        }
//    }
//    return head;
//}
//int main()
//{
//    char    c;
//    int data = 0;
//    struct link* head = NULL;      /* 链表头指针 */
//    while (1)
//    {
//        scanf("%d", &data);
//        if (data == -1)
//            break;
//
//        head = AppendNode(head, data);/* 向head为头指针的链表末尾添加节点 */
//    }
//    int flag = 1;
//    DisplyNode(head, flag);        /* 显示当前链表中的各节点信息 */
//    scanf("%d", &data);
//    head = InsertNode(head, data);
//    flag = 0;
//    DisplyNode(head, flag);        /* 显示当前链表中的各节点信息 */
//    DeleteMemory(head);           /* 释放所有动态分配的内存 */
//    return 0;
//}
///////////指针可以比较大小(地址)，可以加减
//////////任何一个变量都有两个属性  值属性 5.5  类型属性 double  强制转化类型改变类属性
//#include<stdio.h>
//int main()
//{
//	char arr[10001];
//	fgets(arr, 10001, stdin);
//	arr[strcpy(arr, "\n")] = '\0';
//	int n = sizeof(arr)/sizeof(arr[0])-1;
//	for (int i = 0; i < n; i++)
//	{
//		printf("%c", arr[n - 1 - i]);
//	}
//	return 0;
//}
//#include<stdio.h>
//#include<math.h>
//{
//	int i = 0;
//	for (i = 0; i < 100000; i++)
//	{
//		int n = 0;
//		int temp = i;
//		while (temp != 0)
//		{
//			temp=temp / 10;
//			n++;
//		}
//		int t=i;
//		while (t)
//		{
//			int sum = 0;
//			sum += pow(t % 10, n);
//			t = t / 10;
//		}
//		if (i == sum)
//			printf("%d", i);
//	}
//	return 0;
//}
/////////int *arr[10]是指针数组  int (*arr)[10]是数组指针--指向数组
//#include<stdio.h>
//int Bottle(int n)
//{
//	int count=0;
//	if (n/2 == 0)
//		return count;
//	else
//		count+=n /2 + Bottle(n/2+n%2);
//}
//int main()
//{
//	int n;
//	scanf("%d", &n);
//	int count = n + Bottle(n);
//	printf("%d", count);
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	int i = 0;
//	int arr[10] = { 1,2,3,4,5,6,7,8,9,10 };
//	printf("%p\n", arr+12);
//	printf("%p\n", &i);
//	//for (i = 0; i <= 13; i++)
//	//{
//	//	arr[i] = 0;
//	//	printf("hehe\n");
//	//}
//	return 0;
//}
/////////在release 中不会死循环，在debug x86版本中会死循环/////release 的部分优化
//#include<stdio.h>
//int main()
//{
//	printf("%d", sizeof(long));////32位--4   64位--8
//	return 0;
//}
//整形：char short int long
//char ---三种类型---1.char 2.signed char 3. unsigned int  取决于编译器
//构造类型 struct enum union 数组
//viod 空类型 viod test(viod)////void *q???
//#include<stdio.h>
//int main()
//{
//	int a = 20;
//	int b = -10;
//	return 0;
//}
//补码是反码+1  反码+1取反得到原码
//大小端, 大端【字节序】存储： 高位字节序的内容放低地址（左底右高）---11 22 33 44--近似与日常读写
//#include<stdio.h>
//int key()
//{
//	int a = 1;
//	return *(char*)&a;
//}
//int main()
//{
//	if (key)
//	{
//		printf("小端");
//	}
//	else
//		printf("大端");
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	char a = -1;
//	signed char b = -1;
//	unsigned char c = -1;--->  *截断+整形提升  255
//	printf("%d %d %d", a, b, c);
//	return 0;
//}
/////signed char 1000 0000----> -128
////无符号类型（unsigned char/short）：按零扩展（高位直接补 0）。有符号类型（signed char/short）：按符号位扩展（高位补符号位，正数全补 0，负数全补 1）。
// 在当下编译器中大部分char都是signed char
//#include<stdio.h>
//int main()
//{
//	char a = -128;
//	printf("%u\n", a);
//	//%u打印无符号整形
//	printf("%d\n", a);
//	return 0;
//}
//#include<stdio.h>
//#include<stdlib.h>
//int main()
//{
//	unsigned int i;
//	for (i = 9; i >= 0; i--)
//	{
//		printf("%u\n", i);
//		Sleep(1000);
//	}
//	return 0;
//}//死循环
//#include<stdio.h>
//int main()
//{
//	char a[1000];//发生截断
//	int i;
//	for (i = 0; i < 1000; i++)
//	{
//		a[i] = -1-i;
//	}
//	printf("%d", strlen(a));
//	//strlen 是求字符串的长度，关注的是字符串的‘\0’之前出现了多少字符
//	//0>1>2>...127>(-128)>(-127)>...(-1）>0>...
//	return 0;
//}
//#include<stdio.h>
//#include<string.h>
//int main()
//{
//	if (strlen("abc") - strlen("abcdef") > 0)//strlen()输出undesigned int;
//		printf(">");
//	else
//		printf("<");
//	return 0;
//}
////////////////////无符号优先级更高，有符号转化为无符号
#include<stdio.h>
int main()
{
	int n = 9;
	float* pfloat = (float*)&n;
	printf("%d\n", n);
	printf("%f\n", *pfloat);//0 00000000 00000000000000000001001 S=0, E=-126, M=1.001
	*pfloat = 9.0;
	printf("%d\n", n);
	printf("%f\n", *pfloat);
	return 0;
}
