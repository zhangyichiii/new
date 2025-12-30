#define _CRT_SECURE_NO_WARNINGS
//#include<stdio.h>
//#include<string.h>
//struct people
//{
//    char x[8];
//    int a;
//    int b;
//    int sum;
//};
//int main()
//{
//    int n;
//    scanf("%d", &n);
//    struct people peo[1001];
//    int l, h, i = 0, j = 0;
//    scanf("%d %d", &l, &h);
//    for (i = 0; i < n; i++)
//    {
//        scanf("%s %d %d", peo[i].x, &peo[i].a, &peo[i].b);
//        peo[i].sum = peo[i].a + peo[i].b;
//    }
//    int s = 0;
//    for (i = 0; i < n; i++)
//    {
//        if (peo[i].a < l || peo.b < h)
//        {
//            for (j = i; i < n - 1; i++)
//            {
//                peo[i] = peo[i + 1];
//                s++;
//            }
//        }
//    }
//    for (i = 0; i < n - s - 1; i++)
//    {
//        for (j = 0; j < n - i - s - 1; j++)
//        {
//            if (peo[j].sum > peo[j + 1].sum)//Ë³Ðò´íÎó
//            {
//                int temp = peo[j].sum;
//                peo[j].sum = peo[j + 1].sum;
//                peo[j + 1].sum = temp;
//            }
//            else if (peo[j].sum == peo[j + 1].sum)
//            {
//                if (peo[j]. a< peo[j + 1].a)
//                {
//                    int temp = peo[j].sum;
//                    peo[j].sum = peo[j + 1].sum;
//                    peo[j + 1].sum = temp;
//                }
//                else if (peo[j].a == peo[j + 1].a)
//                {
//                    if (strcmp(peo[j].x, peo[j + 1].x) < 0)//Ë³Ðò´íÎó
//                    {
//                        int temp = peo[j].sum;
//                        peo[j].sum = peo[j + 1].sum;
//                        peo[j + 1].sum = temp;
//                    }
//                }
//            }
//        }
//    }
//    for (i = 0; i < n - s; i++)
//    {
//        printf("%s %d %d\n", peo[i].x, peo[i].a, peo[i].b);
//    }
//    return 0;
//}#include<stdio.h>
//#include<string.h>
//struct people
//{
//    char x[9];
//    int a;
//    int b;
//    int sum;
//};
//void tem(struct people* peo, int r, int s) {
//    struct people temp;
//    int i, j;
//    for (i = 0; i < s - r - 1; i++)
//    {
//        for (j = r; j < s - 1 - i; j++)
//        {
//            if (peo[j].sum < peo[j + 1].sum)
//            {
//                temp = peo[j];
//                peo[j] = peo[j + 1];
//                peo[j + 1] = temp;
//            }
//            else if (peo[j].sum == peo[j + 1].sum)
//            {
//                if (peo[j].a < peo[j + 1].a)
//                {
//                    temp = peo[j];
//                    peo[j] = peo[j + 1];
//                    peo[j + 1] = temp;
//                }
//                else if (peo[j].a == peo[j + 1].a)
//                {
//                    if (strcmp(peo[j].x, peo[j + 1].x) > 0)
//                    {
//                        temp = peo[j];
//                        peo[j] = peo[j + 1];
//                        peo[j + 1] = temp;
//                    }
//                }
//            }
//        }
//    }
//}
//
//int main()
//{
//    int n;
//    scanf("%d", &n);
//    struct people peo[1001], temp;
//    int l, h, i = 0, j = 0;
//    scanf("%d %d", &l, &h);
//    for (i = 0; i < n; i++)
//    {
//        scanf("%s %d %d", peo[i].x, &peo[i].a, &peo[i].b);
//        peo[i].sum = peo[i].a + peo[i].b;
//    }
//    int s = 0;
//    for (i = 0; i < n; i++)
//    {
//        if (peo[i].a >= l && peo[i].b >= l)
//        {
//            peo[s++] = peo[i];
//        }
//    }
//    int fir = 0, sec = 0, thi = 0, fo = 0;
//    for (i = 0; i < s; i++)
//    {
//        if (peo[i].a >= h && peo[i].b >= h)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir];
//            peo[fir] = temp;
//            fir++;
//        }
//    }
//    tem(peo, 0, fir);
//    for (i = fir; i < s; i++)
//    {
//        if (peo[i].a >= h && peo[i].b < h)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec];
//            peo[fir + sec] = temp;
//            sec++;
//        }
//    }
//    tem(peo, fir + 1, fir + sec + 1);
//    for (i = fir + sec; i < s; i++)
//    {
//        if (peo[i].a < h, peo[i].b < h && peo[i].a >= peo[i].b)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec + thi];
//            peo[fir + sec + thi] = temp;
//            thi++;
//        }
//    }
//    tem(peo, fir + sec, fir + sec + thi);
//    for (i = fir + sec + thi; i < s; i++)
//    {
//        if (peo[i].a < peo[i].b)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec + thi + fo];
//            peo[fir + sec + thi + fo] = temp;
//            fo++;
//        }
//    }
//    tem(peo, fir + sec + thi, s);
//    printf("%d\n", s);
//    for (i = 0; i < s; i++)
//    {
//        printf("%s %d %d\n", peo[i].x, peo[i].a, peo[i].b);
//    }
//    return 0;
//}
//#include<stdio.h>
//#include<string.h>
//struct people
//{
//    char x[9];
//    int a;
//    int b;
//    int sum;
//};
//void tem(struct people* peo, int r, int s) {
//    struct people temp;
//    int i, j;
//    for (i = 0; i < s - r - 1; i++)
//    {
//        for (j = r; j < s - 1 - i; j++)
//        {
//            if (peo[j].sum < peo[j + 1].sum)
//            {
//                temp = peo[j];
//                peo[j] = peo[j + 1];
//                peo[j + 1] = temp;
//            }
//            else if (peo[j].sum == peo[j + 1].sum)
//            {
//                if (peo[j].a < peo[j + 1].a)
//                {
//                    temp = peo[j];
//                    peo[j] = peo[j + 1];
//                    peo[j + 1] = temp;
//                }
//                else if (peo[j].a == peo[j + 1].a)
//                {
//                    if (strcmp(peo[j].x, peo[j + 1].x) > 0)
//                    {
//                        temp = peo[j];
//                        peo[j] = peo[j + 1];
//                        peo[j + 1] = temp;
//                    }
//                }
//            }
//        }
//    }
//}
//
//int main()
//{
//    int n;
//    scanf("%d", &n);
//    struct people peo[1001], temp;
//    int l, h, i = 0, j = 0;
//    scanf("%d %d", &l, &h);
//    for (i = 0; i < n; i++)
//    {
//        scanf("%s %d %d", peo[i].x, &peo[i].a, &peo[i].b);
//        peo[i].sum = peo[i].a + peo[i].b;
//    }
//    int s = 0;
//    for (i = 0; i < n; i++)
//    {
//        if (peo[i].a >= l && peo[i].b >= l)
//        {
//            peo[s++] = peo[i];
//        }
//    }
//    int fir = 0, sec = 0, thi = 0, fo = 0;
//    for (i = 0; i < s; i++)
//    {
//        if (peo[i].a >= h && peo[i].b >= h)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir];
//            peo[fir] = temp;
//            fir++;
//        }
//    }
//    tem(peo, 0, fir);
//    for (i = fir; i < s; i++)
//    {
//        if (peo[i].a >= h && peo[i].b < h)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec];
//            peo[fir + sec] = temp;
//            sec++;
//        }
//    }
//    tem(peo, fir, fir + sec);
//    for (i = fir + sec; i < s; i++)
//    {
//        if (peo[i].a < h, peo[i].b < h && peo[i].a >= peo[i].b)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec + thi];
//            peo[fir + sec + thi] = temp;
//            thi++;
//        }
//    }
//    tem(peo, fir + sec, fir + sec + thi);
//    for (i = fir + sec + thi; i < s; i++)
//    {
//        if (peo[i].a < peo[i].b)
//        {
//            temp = peo[i];
//            peo[i] = peo[fir + sec + thi + fo];
//            peo[fir + sec + thi + fo] = temp;
//            fo++;
//        }
//    }
//    tem(peo, fir + sec + thi, s);
//    printf("%d\n", s);
//    for (i = 0; i < s; i++)
//    {
//        printf("%s %d %d\n", peo[i].x, peo[i].a, peo[i].b);
//    }
//    return 0;
//}

#include<stdio.h>//¿ªÊ¼¼ò»¯´úÂë
#include<string.h>
#include<stdlib.h>
struct people
{
    char x[9];
    int a;
    int b;
    int sum;
    int rank;
};
int compare(const void* a, const void* b)
{
    struct people* p1 = (struct people*)a;
    struct people* p2 = (struct people*)b;
    if (p1->rank != p2->rank)
    {
        return p1->rank - p2->rank;
    }
    else
    {
        if (p1->sum != p2->sum)
        {
            return p2->sum - p1->sum;
        }
        if (p1->a != p2->a)
        {
            return p2->a - p1->a;
        }
        return strcmp(p1->x, p2->x);
    }
}
int main()
{
    int n;
    scanf("%d", &n);
    struct people peo[n];
    int l, h, i = 0, j = 0;
    scanf("%d %d", &l, &h);
    int s = 0;
    for (i = 0; i < n; i++)
    {
        scanf("%s %d %d", peo[i].x, &peo[i].a, &peo[i].b);
        peo[i].sum = peo[i].a + peo[i].b;
        if (peo[i].a >= l && peo[i].b >= l)
        {
            peo[s] = peo[i];
            if (peo[s].a >= h && peo[s].b >= h)
            {
                peo[s].rank = 1;
            }
            else if (peo[s].a >= h && peo[s].b < h)
            {
                peo[s].rank = 2;
            }
            else if (peo[s].a < h && peo[s].b < h && peo[s].a >= peo[s].b)
            {
                peo[s].rank = 3;
            }
            else
            {
                peo[s].rank = 4;
            }
            s++;
        }
    }
    printf("%d\n", s);
    qsort(peo, s, sizeof(struct people), compare);
    for (i = 0; i < s; i++)
    {
        printf("%s %d %d\n", peo[i].x, peo[i].a, peo[i].b);
    }
    return 0;
}