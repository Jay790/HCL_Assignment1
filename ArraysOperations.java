package Hcl_Assignment1;
import java.util.*;
public class ArraysOperations {

        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            System.out.print("Enter size of array: ");
            int n = sc.nextInt();

            int[] arr = new int[n + 1];
            System.out.println("Enter elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int choice;
            do {
                System.out.println("MENU:-");
                System.out.println("1 Insert Element");
                System.out.println("2 Delete Element");
                System.out.println("3 Linear Search");
                System.out.println("4 Binary Search");
                System.out.println("5 Find Maximum");
                System.out.println("6 Count Even and Odd");
                System.out.println("7 Insertion Sort");
                System.out.println("8 Display Array");
                System.out.println("9 Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ele to insert: ");
                        int ele = sc.nextInt();
                        System.out.print("Enter position: ");
                        int pos = sc.nextInt();
                        if (pos < 1 || pos > n + 1) {
                            System.out.println("Invalid");
                            break;
                        }
                        for (int i = n; i >= pos; i--) {
                            arr[i] = arr[i - 1];
                        }
                        arr[pos - 1] = ele;
                        n++;
                        System.out.println("Ele inserted.");
                        break;

                    case 2:
                        System.out.print("Enter position to delete: ");
                        pos = sc.nextInt();
                        if (pos < 1 || pos > n) {
                            System.out.println("Invalid");
                            break;
                        }
                        for (int i = pos - 1; i < n - 1; i++) {
                            arr[i] = arr[i + 1];
                        }
                        n--;
                        System.out.println("Element deleted.");
                        break;

                    case 3:
                        System.out.print("Enter element to search: ");
                        ele = sc.nextInt();
                        boolean found = false;
                        for (int i = 0; i < n; i++) {
                            if (arr[i] == ele) {
                                System.out.println("Element found at " + (i + 1));
                                found = true;
                                break;
                            }
                        }
                        if (!found)
                            System.out.println("Element not found.");
                        break;

                    case 4:
                        System.out.print("Enter element to search: ");
                        ele = sc.nextInt();
                        int low = 0, high = n - 1;
                        found = false;
                        while (low <= high) {
                            int mid = (low + high) / 2;
                            if (arr[mid] == ele) {
                                System.out.println("Element found at" + (mid + 1));
                                found = true;
                                break;
                            } else if (arr[mid] < ele)
                                low = mid + 1;
                            else
                                high = mid - 1;
                        }
                        if (!found)
                            System.out.println("Element not found.");
                        break;

                    case 5:
                        int max = arr[0];
                        for (int i = 1; i < n; i++) {
                            if (arr[i] > max)
                                max = arr[i];
                        }
                        System.out.println("Maximum value: " + max);
                        break;

                    case 6:
                        int even = 0, odd = 0;
                        for (int i = 0; i < n; i++) {
                            if (arr[i] % 2 == 0)
                                even++;
                            else
                                odd++;
                        }
                        System.out.println("Even count: " + even);
                        System.out.println("Odd count: " + odd);
                        break;

                    case 7:
                        for (int i = 1; i < n; i++) {
                            int key = arr[i];
                            int j = i - 1;
                            while (j >= 0 && arr[j] > key) {
                                arr[j + 1] = arr[j];
                                j--;
                            }
                            arr[j + 1] = key;
                        }
                        System.out.println("Array sorted using Insertion Sort.");
                        break;

                    case 8:
                        System.out.print("Array elements: ");
                        for (int i = 0; i < n; i++)
                            System.out.print(arr[i] + " ");
                        System.out.println();
                        break;
                }

            }
            while (choice !=9);
        }
    }


