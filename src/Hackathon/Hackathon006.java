package Hackathon;

import java.util.Scanner;

public class Hackathon006 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
//         oneOne();
//         oneTwo();
//         twoOne();
//         twoTwo();
        three();
    }

    // CÂU 1.1
    public static void oneOne() {
        System.out.print("Nhập chuỗi chữ thường: ");
        String input = scanner.nextLine();

        int[] arr = new int[50];

        for (char ch : input.toCharArray()) {
            arr[ch - 'a']++;
        }

        for (char ch : input.toCharArray()) {
            if (arr[ch - 'a'] == 1) {
                System.out.println("Ký tự đầu tiên không lặp lại: " + ch);
                return;
            }
        }
        System.out.println("_");
    }

    // CÂU 1.2
    public static void oneTwo() {
        System.out.print("Nhập họ tên: ");
        String name = scanner.nextLine().trim();

        name = name.replaceAll("\\s+", " ");

        String[] words = name.split(" ");
        StringBuilder normalizedName = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                normalizedName.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase()).append(" ");
            }
        }

        System.out.println("Tên sau chuẩn hóa: " + normalizedName.toString().trim());
    }

    // CÂU 2.1
    public static void twoOne() {
        System.out.print("Nhập số phần tử : ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập phần tử %d : ", i + 1);
            array[i] = scanner.nextInt();
        }

        int check = array[0];
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (array[i] == check) {
                count++;
            } else {
                count--;
            }

            if (count == 0) {
                check = array[i];
                count = 1;
            }
        }

        System.out.println("Phần tử đa số : " + check);
    }

    // CÂU 2.2
    public static void twoTwo() {

        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();

        int[] arrOne = new int[n];
        int[] arrTwo = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập phần tử %d : ", i + 1);
            arrOne[i] = scanner.nextInt();
        }

        int left = 1;
        for (int i = 0; i < n; i++) {
            arrTwo[i] = left;
            left *= arrOne[i];
            System.out.println(left);
        }

        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            arrTwo[i] *= right;
            right *= arrOne[i];
            System.out.println(right);
        }

        System.out.println("Mảng kết quả:");
        for (int value : arrTwo) {
            System.out.print(value + " ");
        }
    }

    // CÂU 3.1
    public static void three() {

        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] colors = new int[n];

        System.out.println("Nhập mảng (0,1,2):");
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập phần tử %d : ", i + 1);
            colors[i] = scanner.nextInt();
        }

        int left = 0;
        int current = 0;
        int right = n - 1;

        while (current <= right) {
            if (colors[current] == 0) {
                swap(colors, left, current);
                left++;
                current++;
            } else if (colors[current] == 1) {
                current++;
            } else {
                swap(colors, current, right);
                right--;
            }
        }

        System.out.println("Mảng sau khi sắp xếp:");
        for (int value : colors) {
            System.out.print(value + " ");
        }
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
