#define _CRT_SECURE_NO_WARNINGS
//#include<stdio.h>
//#include<string.h>
//#include<stdlib.h>
//struct Stu
//{
//	char name[20];
//	int age;
//};
//int compare(const void* e1, const void* e2)
//{
//	return strcmp(((struct Stu*)e1)->name, ((struct Stu*)e2)->name);
//}
//void test()
//{
//	struct Stu s[] = {{"zhangsan", 15},{"lisi", 30}, {"wangwu", 25}};
//	int sz = sizeof(s) / sizeof(s[0]);
//	qsort(s, sz, sizeof(s[0]), compare);
//}
//
//int main()
//{
//	test();
//	return 0;
//}
//strcmp(char, char)
//abcdef
//abcd
// 逐一比较
//#include<stdio.h>
//#include<string.h>
//#include<stdlib.h>
//int compare(const void* e1, const void* e2)
//{
//	return (int)e1 - (int)e2;
//}
//void Swap(char* buf1, char* buf2, int width)
//{
//	int i = 0;
//	for (i = 0; i < width; i++)
//	{
//		char temp = *buf1;
//		*buf1 = *buf2;
//		*buf2 = temp;
//		buf1++;
//		buf2++;
//	}
//}
//void bubble_sort(void* base, int sz, int width, int(*cmp)(const void* e1, const void* e2))
//{
//	int i = 0, j = 0;
//	for (i = 0; i < sz - 1; i++)\
//	{
//		int flag = 1;
//		for (j = 0; j < sz - i - 1; j++)
//		{
//			if (cmp((char*)base + j*width, (char*)base+( j + 1)*width))
//			{
//				Swap((char*)base + j * width, (char*)base + (j + 1) * width, width);
//				flag = 0;
//			}
//		}
//		if (flag == 1)
//		{
//			break;
//		}
//	}
//}
//void test1()
//{
//	int arr[] = { 0,1,2,3,4,5,6,7,8,9 };
//	int sz = sizeof(arr) / sizeof(arr[0]);
//	bubble_sort(arr, sz, sizeof(arr[0]), compare);
//	int i = 0;
//	for (i = 0; i < sz; i++)
//	{
//		printf("%d ", arr[i]);
//	}
//}
//int main()
//{
//	test1();
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	int a = 10l;
//	int* pa = &a;
//	*pa = 20;
//	char ch = 'w';
//	char* pb = &ch;
//	double* pc;
//	int* arr[3] = { pa ,pb, pc};
//	return 0;
//}
//#include<stdio.h>
//int Add(int x, int y)
//{
//	return x + y;
//}
//int main()
//{
//	int (*pf)(int x, int y) = &Add;
//	int sum = pf(2, 3);
//	printf("%d\n", sum);
//}
//#include<stdio.h>
//int main()
//{
//	int a[] = { 1,2,3,4 };
//	printf("%d\n", sizeof(a));//16
//	printf("%d\n", sizeof(a + 0));//4/8
//	printf("%d\n", sizeof(*a));//4
//	printf("%d\n", sizeof(a + 1));//4/8
//	printf("%d\n", sizeof(a[1]));//4
//	printf("%d\n", sizeof(&a));//4/8
//	printf("%d\n", sizeof(*&a));//16
//	//&a--->int(*)[4],数组指针
//	//*(&a)--->a,数组
//	printf("%d\n", sizeof(&a + 1));//4/8
//	printf("%d\n", sizeof(&a[0]));//4/8
//	printf("%d\n", sizeof(&a[0] + 1));//4/8
//
//	return 0;
//}
//#include<stdio.h>
//#include<string.h>
//int main()
// {
//	char arr[] = { 'a', 'b', 'c', 'd', 'e', 'f' };
//	//printf("%d\n", sizeof(arr));//6
//	//printf("%d\n", sizeof(arr + 0));//4/8
//	//printf("%d\n", sizeof(*arr));//1
//	//printf("%d\n", sizeof(&arr));//4/8
//	//printf("%d\n", sizeof(&arr + 1));//4/8
//	//printf("%d\n", sizeof(&arr[0] + 1));//4/8
//	printf("%d\n", strlen(arr));//随机值
//	printf("%d\n", strlen(arr + 0));//随机值
//	//printf("%d\n", strlen(*arr));//strlen('a')-->strlen(97)野指针
//	//printf("%d\n", strlen(arr[1]));//野指针
//	printf("%d\n", strlen(&arr));//随机值
//	printf("%d\n", strlen(&arr + 1));//随机值-6
//	printf("%d\n", strlen(&arr[0] + 1));//随机值-1
//	//小地址不被用户使用 
//	//strlen(char*)
//
//	return 0;
//}
//#include<stdio.h>
//int main()
//{
//	char arr[] = "abcdef";
//	printf("%d\n", sizeof(arr));//7
//	printf("%d\n", sizeof(arr + 0));//4/8
//	printf("%d\n", sizeof(*arr));//1
//	printf("%d\n", sizeof(arr[1]));//1
//	printf("%d\n", sizeof( & arr));//4/8
//	printf("%d\n", sizeof( & arr + 1));//4/8
//	printf("%d\n", sizeof( & arr[0] + 1));//4/8
//
//	return 0;
//}
//#include <stdio.h>
//void FGetStr(char* str, int size, FILE* file) {
//    int i = 0;
//    int ch;
//    // 最多读取 size-1 个字符（留一个位置存'\0'）
//    while (i < size - 1) {
//        // 从文件读取单个字符
//        ch = fgetc(file);
//        // 遇到换行符或文件结束，终止读取
//        if (ch == '\n' || ch == EOF) {
//            break;
//        }
//        // 将字符存入数组
//        str[i++] = ch;
//    }
//    // 添加字符串结束标志
//    str[i] = '\0';
//    // 若读取到换行符，无需处理（已跳出循环）；若未读完（因size限制），剩余字符留在缓冲区
//}
//#include<stdio.h>
//#include<string.h>
//char Strcmp(char* s1, char* s2)
//{
//    int i;
//    for (i = 0; i < 10; i++)
//    {
//        if (s1[i] == '\0')
//            break;
//        if (s1[i] >= 'A' && s1[i] <= 'Z')
//        {
//            s1[i] = s1[i] + 'a' - 'A';
//        }
//        if (s2[i] >= 'A' && s2[i] <= 'Z')
//        {
//            s2[i] = s2[i] + 'a' - 'A';
//        }
//    }
//    if (!strcmp(s1, s2))
//    {
//        return 1;
//    }
//    return 0;
//}
//struct student
//{
//    char name[10];
//    int n;
//};
//struct null
//{
//    char name[10];
//};
//int main()
//{
//    int N, i;
//    scanf("%d", &N);
//    struct student* stu = (struct student*)malloc(N*sizeof(struct student));
//    struct null* nu = (struct null*)malloc(N * sizeof(struct null));
//    int temp = 0;
//    for (i = 0; i < N; i++)
//    {
//        scanf("%s", stu[i].name);
//        stu[i].n = 0;
//    }
//    int n;
//    scanf("%d", &n);
//    int j = 0;
//    char ch[10];
//    for (i = 0; i < n; i++)
//    {
//        scanf("%s", ch);
//        int flag = 0;
//        for (j = 0; j < N; j++)
//        {
//            if (!Strcmp(stu[j].name, ch))
//            {
//                stu[j].n += 1;
//                flag = 1;
//            }
//        }
//        if (flag == 0)
//        {
//            strcpy(nu[temp].name, ch);
//            temp++;
//        }
//    }
//    for (i = 0; i < N; i++)
//    {
//        printf("%s:%d\n", stu[i].name, stu[i].n);
//    }
//    printf("\n");
//    for (i = 0; i < temp; i++)
//    {
//        printf("%s\n", nu[i].name);
//    }
//    return 0;
//}
//#include<stdio.h>
//#include<string.h>
//int Find(char a)
//{
//    return (a <= 'Z' && a >= 'A') || (a >= 'a' && a <= 'z');
//}
//int main()
//{
//    char arr[10001];
//    int i = 0;
//    fgets(arr, 10001, stdin);
//    arr[strcspn(arr, "\n")] = '\0';
//    char max[101] = "";
//    char min[101] = "";
//    char m[101] = "";
//    while (!Find(arr[i]))
//    {
//        i++;
//    }
//    while (arr[i] != '\0')
//    {
//        if (Find(arr[i]))
//        {
//            strncat(m, &arr[i], 1);
//            i++;
//        }
//        else
//        {
//            if (strlen(m) > 0)
//            {
//                if (strlen(max) == 0)
//                {
//                    strcpy(max, m);
//                    strcpy(min, m);
//                }
//                if (strlen(max) <= strlen(m))
//                {
//                    strcpy(max, m);
//                }
//                if (strlen(min) >= strlen(m))
//                {
//                    strcpy(min, m);
//                }
//                m[0] = '\0';
//            }
//            while (!Find(arr[i]) && arr[i] != '\0')
//            {
//                i++;
//            }
//        }
//    }
//    if (strlen(m) > 0)
//    {
//        if (strlen(max) == 0)
//        {
//            strcpy(max, m);
//            strcpy(min, m);
//        }
//        else
//        {
//            if (strlen(m) >= strlen(max))
//                strcpy(max, m);
//            if (strlen(m) <= strlen(min))
//                strcpy(min, m);
//        }
//    }
//    printf("%s\n", max);
//    printf("%s", min);
//    return 0;
//}
//#include<stdio.h>
//#include<string.h>
//int Find(char a)
//{
//    return (a <= 'Z' && a >= 'A') || (a >= 'a' && a <= 'z');
//}
//int main()
//{
//    char arr[10001];
//    char word[100][101];
//    int i = 0;
//    fgets(arr, 10001, stdin);
//    arr[strcspn(arr, "\n")] = '\0';
//    char max[101] = "";
//    char min[101] = "";
//    int t = 0;
//    while (arr[i] != '\0')
//    {
//        while (!Find(arr[i]) && arr[i] != '\0')
//        {
//            i++;
//        }
//        if (arr[i] != '\0')
//        {
//            int j = 0;
//            while (arr[i] != '\0' && Find(arr[i]))
//            {
//                word[t][j++] = arr[i++];
//            }
//            word[t][j] = '\0';
//            t = t + 1;
//        }
//    }
//    int maxlen = -1, minlen = 101;
//    for (i = t - 1; i >= 0; i--)
//    {
//        int len = strlen(word[i]);
//        if (len > maxlen)
//        {
//            maxlen = len;
//            strcpy(max, word[i]);
//        }
//        if (len < minlen)
//        {
//            minlen = len;
//            strcpy(min, word[i]);
//        }
//    }
//    printf("%s\n", max);
//    printf("%s", min);
//    return 0;
//}
//#include<stdio.h>
//int main()
//{
//    int n, m;
//    scanf("%d %d", &m, &n);
//    int a[n][n];
//    int i = 0, j = 0, k = 0;
//    for (i = 0; i < n; i++)
//    {
//        for (j = 0; j < n; j++)
//        {
//            scanf("%d", &a[i][j]);
//        }
//    }
//    for (i = 0; i < n; i++)
//    {
//        for (j = 0; j < n; j++)
//        {
//            printf("%d ", a[i][(j - m + n) % n]);
//        }
//        printf("\n");
//    }
//    return 0;
//}
