import java.util.Scanner;

public class Cau2 {
    public static int loaiBoTrung(int[] a, int n) {
        int newSize = 0;

        for (int i = 0; i < n; i++) {
            boolean trung = false;

            for (int j = 0; j < newSize; j++) {
                if (a[i] == a[j]) {
                    trung = true;
                    break;
                }
            }
            if (!trung) {
                a[newSize] = a[i];
                newSize++;
            }
        }

        return newSize;
    }

    public static void doanTangDaiNhat(int[] a, int n) {
        int maxLen = 1;
        int currLen = 1;

        int start = 0;
        int maxStart = 0;

        for (int i = 1; i < n; i++) {
            if (a[i] > a[i - 1]) {
                currLen++;
            } else {
                if (currLen > maxLen) {
                    maxLen = currLen;
                    maxStart = start;
                }
                currLen = 1;
                start = i;
            }
        }

        if (currLen > maxLen) {
            maxLen = currLen;
            maxStart = start;
        }

        System.out.println("Do dai: " + maxLen);
        System.out.print("Doan tang dai nhat: ");
        for (int i = maxStart; i < maxStart + maxLen; i++) {
            System.out.print(a[i]);
            if (i < maxStart + maxLen - 1) System.out.print(",");
        }
        System.out.println();
        System.out.println("Tu vi tri: " + maxStart + " den " + (maxStart + maxLen - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int newSize = loaiBoTrung(a, n);
        System.out.print("Mang sau khi loai bo trung: ");
        for (int i = 0; i < newSize; i++) {
            System.out.print(a[i]);
            if (i < newSize - 1) System.out.print(",");
        }
        System.out.println();

        doanTangDaiNhat(a, n);

        sc.close();
    }
}
