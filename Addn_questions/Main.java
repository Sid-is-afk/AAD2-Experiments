package Addn_questions;

import java.util.Scanner;

class TwoEndedStack {
    int arr[];
    int leftTop;
    int rightTop;
    int size;

    TwoEndedStack(int n) {
        size = n;
        arr = new int[size];
        leftTop = -1;
        rightTop = size;
    }

    
    void pushLeft(int x) {
        if (leftTop + 1 == rightTop) {
            System.out.println("Stack Overflow");
        } else {
            leftTop++;
            arr[leftTop] = x;
            System.out.println(x + " inserted in Left Stack");
        }
    }
    void pushRight(int x) {
        if (rightTop - 1 == leftTop) {
            System.out.println("Stack Overflow");
        } else {
            rightTop--;
            arr[rightTop] = x;
            System.out.println(x + " inserted in Right Stack");
        }
    }

    
    void popLeft() {
        if (leftTop == -1) {
            System.out.println("Left Stack Underflow");
        } else {
            System.out.println(arr[leftTop] + " deleted from Left Stack");
            leftTop--;
        }
    }

    
    void popRight() {
        if (rightTop == size) {
            System.out.println("Right Stack Underflow");
        } else {
            System.out.println(arr[rightTop] + " deleted from Right Stack");
            rightTop++;
        }
    }

    
    void display() {
        System.out.print("Stack Elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TwoEndedStack stack = new TwoEndedStack(10);

        int choice, value;

        do {
            System.out.println("\n1.Push Left");
            System.out.println("2.Push Right");
            System.out.println("3.Pop Left");
            System.out.println("4.Pop Right");
            System.out.println("5.Display");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    stack.pushLeft(value);
                    break;

                case 2:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    stack.pushRight(value);
                    break;

                case 3:
                    stack.popLeft();
                    break;

                case 4:
                    stack.popRight();
                    break;

                case 5:
                    stack.display();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}