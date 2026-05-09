package Exp7;
import java.util.*;

class Interval {
    int start, finish;

    Interval(int start, int finish) {
        this.start = start;
        this.finish = finish;
    }
}

public class IntervalScheduling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of tasks: ");
        int n = sc.nextInt();

        
        if (n <= 0) {
            System.out.println("No tasks to schedule.");
            sc.close();
            return; 
        }

        Interval[] tasks = new Interval[n];

        
        for (int i = 0; i < n; i++) {
            System.out.println("Enter start and finish time of task " + (i + 1) + ":");
            int s = sc.nextInt();
            int f = sc.nextInt();
            tasks[i] = new Interval(s, f);
        }

        
        Arrays.sort(tasks, (a, b) -> a.finish - b.finish);

        System.out.println("\nMaximum set of non-overlapping tasks:");

        int lastFinish = tasks[0].finish;
        System.out.println("(" + tasks[0].start + ", " + tasks[0].finish + ")");

        for (int i = 1; i < n; i++) {
            if (tasks[i].start >= lastFinish) {
                System.out.println("(" + tasks[i].start + ", " + tasks[i].finish + ")");
                lastFinish = tasks[i].finish;
            }
        }

        sc.close();
    }
}