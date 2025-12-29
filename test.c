#define _CRT_SECURE_NO_WARNINGS
//#include<stdio.h>
//
//int main()
//{
//	int n = 0;
//	int m = 0;
//	scanf("%d %d", &n, &m);
//	int arr1[1001];
//	int arr2[1001];
//	//fgets(arr1, n, stdin);
//	//fgets(arr2, m, stdin);//err:fgets读取的是字符
//	int i=0, j=0;
//	for (i = 0; i < n; i++)
//	{
//		scanf("%d", &arr1[i]);
//	}
//	for (j = 0; j < m; j++)
//	{
//		scanf("%d", &arr2[j]);
//	}
//	i = 0;
//	j = 0;
//	while (i < n && j < m)
//	{
//		if (arr1[i] < arr2[j])
//		{
//			printf("%d ", arr1[i]);
//			i++;
//		}
//		else
//		{
//			printf("%d ", arr2[j]);
//			j++;
//		}
//	}
//	if (i < n)
//	{
//		for (; i < n; i++)
//		{
//			printf("%d ", arr1[i]);
//		}
//	}
//	else
//	{
//		for (; j < m; j++)
//		{
//			printf("%d ", arr2[j]);
//		}
//	}
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	char ch = "w";
//	char* pc = &ch;
//	*pc = 'b';
//	printf("%c\n", ch);
//	char* p = "abcdef";//把字符串首字符a的地址，赋值给了p
//	printf("%s\n", p);//p提供地址,p不是字符串
//	return 0;
//}
//#include<stdio.h>
//
//int main()
//{
//	const char* p1 = "abcdef";
//	const char* p2 = "abcdef";//常量字符串是只读数据
//
//	char arr1[] = "abcdef";
//	char arr2[] = "abcdef";
//
//	if (p1 == p2)
//		printf("p1==p2\n");//相等，p1,p2指向相同
//	else
//		printf("p1!=p2\n");
//
//	if (arr1 == arr2)
//		printf("arr1==arr2\n");
//	else
//		printf("arr1!=arr2\n");//不相等，arr要创建空间来存储，因此不同
//
//	return 0;
//}

//int arr[10];//整形数组
//char sh[5];//字符数组
//int *arr1[6];//存放整形指针的数组
//char* arr2[5];//存放字符指针的数组
//#include<stdio.h>
//
//int main()
//{
//	int arr1[] = { 1,2,3,4,5 };
//	int arr2[] = { 2,3,4,5,6 };
//	int arr3[] = { 3,4,5,6,7 };
//	int* parr[3] = { arr1, arr2, arr3 };
//	int i = 0;
//	for (i = 0; i < 3; i++)
//	{
//		int j = 0;
//		for (j = 0; j < 5; j++)
//		{
//			printf("%d ", *parr[i]+j);
//		}
//		printf("\n");
//	}
//	return 0;
//}
//数组名
//#include<stdio.h>
//
//int main()
//{
//	int arr[10] = { 0 };
//	printf("%p\n", arr);//&arr取的是整个数组的地址
//	printf("%p\n", arr+1);
//	printf("%p\n", &arr[0]);
//	printf("%p\n", &arr[0]+1);
//	printf("%p\n", &arr);
//	printf("%p\n", &arr+1);
//	int sz = sizeof(arr);//sizeof(arr),计算整个数组的大小
//	printf("%d\n", sz);
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	int arr[] = { 1,2,3,4,5,6,7,8,9,10 };
//	////int（*p)[] = &arr;//err, 不能留空
//	//int  (*p)[10] = &arr;
//	//int i = 0;
//	//int sz = sizeof(arr) / sizeof(arr[0]);
//	//for (i = 0; i < sz; i++)
//	//{
//	//	printf("%d ", *(*p+i));//p是指向数组的，*p其实就相当于数组名，数组名又是数组首元素的地址
//	//}
//	//return 0;//不合理
//}
#include<stdio.h>
//void print(int arr[3][5], int r, int c)
//{
//	int i = 0;
//	for (i = 0; i < r; i++)
//	{
//		for (int j = 0; j < c; j++)
//		{
//			printf("%d ", arr[i][j]);
//		}
//		
//	}
//}
//void print1(int (*p)[5], int r, int c)
//{
//	int i = 0;
//	for (i = 0; i < r; i++)
//	{
//		for (int j = 0; j < c; j++)
//		{
//			printf("%d ", *(*p + i) + j);
//		}
//		printf("\n");
//	}
//}
//int main()
//{
//	int arr[3][5] = { 1,2,3,4,5,2,3,4,5,6,3,4,5,6,7 };
//	print1(arr, 3, 5); //arr表示第一行的地址
//	return 0;
//}
//#include<stdio.h>
//void test (int arr[])//ok
//void test (int arr[10])//ok
//void test (int *arr)//ok
// void test2(int *arr[10])//ok
// void test2(int **arr)//ok
//int main()
//{
//	int arr[10] = { 0 };
//	int* arr2[20] = { 0 };
//	test(arr);
//	test1(arr2);
//	return 0;
//}
//#include<stdio.h>
//void test(int** ptr)
//{
//	printf("num = %d\n", **ptr);
//}
//int main()
//{
//	int n = 0;
//	int* p = &n;
//	int** pp = &p;
//	test(pp);
//	test(&p);//二级指针的传参
//	return 0;
//}
//int ADD(int x, int y)
//{
//	return x + y;
//}
//int main()
//{
//	int arr[5] = { 0 };
//	int (*p)[5] = { 0 };
//	int (*pf)(int, int) = &ADD;
//	int ret = (******pf)(2, 3);
//	int ret = pf(2, 3);//两种形式都可以
//	printf("%d\n", ret);
//	return 0;
//}

//int main()
//{
//	(*(void(*)())0)();
//	将0强制转化为，无参，函数指针类型，再调用这个函数
// void (* signal(int , void(*)(int)))(int)
//	return 0;
//}
//////////函数指针的用途
//
//#include<stdio.h>
//int Add(int x, int y)
//{
//	return x + y;
//}
//int Sub(int x, int y)
//{
//	return x - y;
//}
//int Mul(int x, int y)
//{
//	return x * y;
//}
//int Div(int x, int y)
//{
//	return x / y;
//}
//
//
//
//
//void calc(int (*pf)(int, int))
//{
//	int x = 0;
//	int y = 0;
//	int ret = 0;
//	scanf("%d %d", &x, &y);
//	ret = pf(x, y);
//	printf("%d\n", ret);
//}
//int main()
//{
//	int input = 0;
//	int x = 0;
//	int y = 0;
//	int ret = 0;
//	do
//	{
//		scanf("%d", &input);
//		switch (input)
//		{
//		case 1:
//		{
//			calc(Add);
//			break;
//		}
//		case 2:
//		{
//			calc(Sub);
//			break;
//		}
//		case 3:
//		{
//			calc(Mul);
//			break;
//		}
//		case 4:
//		{
//			calc(Div);
//			break;
//		}
//		case 0:
//		{
//			break;
//		}
//		default:
//		{
//			break;
//		}
//		}
//	} while (input);
//
//	return 0;
//}
//int main()
//{
//	int (*pf)(int, int);//pf是函数指针
//	int (*arr[4])(int, int)={Add, Sub, Mul, Div};//arr是函数指针的数组
//	int i = 0;
//	for (i = 0; i < 4; i++)
//	{
//		int ret = arr[i](8, 4);
//		printf("%d\n", ret);
//	}
//	return 0;
//}
//int main()
//{
//	int x = 0;
//	int y = 0;
//	int ret = 0;
//	int (*pfArr[5])(int, int) = { 0, Add, Sub, Mul, Div };
//	int input=0;
//	scanf("%d", &input);
//	if (input == 0)
//	{
//		printf("退出");
//	}
//	else
//	{
//		scanf("%d %d", &x, &y);
//		ret = pfArr[input](x, y);
//		printf("%d", ret);
//	}
//		
//	return 0;
//}
//int main()
//{
//	int (*pfArr[])(int, int) = { 0, Add, Sub, Mul, DIv };
//	int (*(*ppfArr)[5])(int, int) = &pfArr;
//	return 0;
//}//指向函数指针数组的指针
//回调函数是一个通过函数指针调用的函数
//void bubble(int arr[], int sz)
//{
//	int i = 0;
//	for (i = 0; i < sz - 1; i++)
//	{
//		int flag = 1;
//		for (int j = 0; j < sz -i- 1; j++)
//		{
//			if (arr[j] > arr[j+1])
//			{
//				int temp;
//				temp = arr[i];
//				arr[i] = arr[j+1];
//				arr[j+1] = temp;
//				flag = 0;
//			}
//		}
//		if (flag == 1)
//		{
//			break;
//		}
//	}
//}
//int main()
//{
//	int arr[] = { 9,8,7,6,5,4,3,2,1,0 };
//	int sz = sizeof(arr) / sizeof(arr[0]);
//	bubble(arr, sz);
//	int i = 0;
//	for (i = 0; i < sz; i++)
//	{
//		printf("%d ", arr[i]);
//	}
//	return 0;
// }

//void qsort(void* base,//要排序的数据的起始位置
//	       size_t num,//待排序的数据有几个
//	       size_t width,//待排序的数据元素的大小
//	       int(*cmp)(const void* e1, const void* e2);//函数指针，比较函数
//比较2个整形元素，e1,e2各指向一个整数
//int main()
//{
//	int a = 0;
//	//char* pa=&a;//int *,不兼容
//	void* pv = &a;//void是无具体类型的指针，所以不能用解引，也不能+-整形
//}
//int cmp_int(const void* e1, const void* e2)//cmp_int 就是回调函数
//{
//	return (*(int*)e1 - *(int*)e2);
//}
//
//int main()
//{
//	int arr[] = { 9,8,7,6,5,4,3,2,1,0 };
//	int sz = sizeof(arr) / sizeof(arr[0]);
//	qsort(arr, sz, sizeof(arr[0]), cmp_int);
//	int i = 0;
//	for (i = 0; i < sz; i++)
//	{
//		printf("%d ", arr[i]);
//	}
//	return 0;
//}