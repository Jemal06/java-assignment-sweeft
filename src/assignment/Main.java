package assignment;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;





public class Main {
    public static String isUnique(String var0) {
        HashSet var1 = new HashSet();

        for(char var5 : var0.toCharArray()) {
            if (var1.contains(var5)) {
                return "NO";
            }

            var1.add(var5);
        }

        return "YES";
    }

    public static List<List<Integer>> generateSubsets(int[] var0, int var1) {
        ArrayList var2 = new ArrayList();
        backtrack(var0, var1, 0, new ArrayList(), var2);
        return var2;
    }

    private static void backtrack(int[] var0, int var1, int var2, List<Integer> var3, List<List<Integer>> var4) {
        if (var3.size() == var1) {
            var4.add(new ArrayList(var3));
        } else {
            for(int var5 = var2; var5 < var0.length; ++var5) {
                var3.add(var0[var5]);
                backtrack(var0, var1, var5 + 1, var3, var4);
                var3.remove(var3.size() - 1);
            }

        }
    }

    public static List<Integer> mergeSortedLists(List<Integer> var0, List<Integer> var1) {
        ArrayList var2 = new ArrayList();
        int var3 = 0;
        int var4 = 0;

        while(var3 < var0.size() && var4 < var1.size()) {
            if ((Integer)var0.get(var3) <= (Integer)var1.get(var4)) {
                var2.add((Integer)var0.get(var3++));
            } else {
                var2.add((Integer)var1.get(var4++));
            }
        }

        while(var3 < var0.size()) {
            var2.add((Integer)var0.get(var3++));
        }

        while(var4 < var1.size()) {
            var2.add((Integer)var1.get(var4++));
        }

        return var2;
    }

    public static int[] plusOne(int[] var0) {
        for(int var1 = var0.length - 1; var1 >= 0; --var1) {
            if (var0[var1] < 9) {
                int var10002 = var0[var1]++;
                return var0;
            }

            var0[var1] = 0;
        }

        int[] var2 = new int[var0.length + 1];
        var2[0] = 1;
        return var2;
    }

    public static int largestRectangleArea(int[] var0) {
        Stack var1 = new Stack();
        int var2 = 0;

        for(int var3 = 0; var3 <= var0.length; ++var3) {
            int var5;
            int var6;
            for(int var4 = var3 == var0.length ? 0 : var0[var3]; !var1.isEmpty() && var4 < var0[(Integer)var1.peek()]; var2 = Math.max(var2, var5 * var6)) {
                var5 = var0[(Integer)var1.pop()];
                var6 = var1.isEmpty() ? var3 : var3 - (Integer)var1.peek() - 1;
            }

            var1.push(var3);
        }

        return var2;
    }

    public static void main(String[] var0) {
        System.out.println("1. Unique: " + isUnique("sweeft"));
        int[] var10001 = new int[]{1, 2, 3};
        System.out.println("2. Subsets: " + String.valueOf(generateSubsets(var10001, 2)));
        PrintStream var10000 = System.out;
        List var1 = Arrays.asList(1, 2, 4);
        Integer[] var10002 = new Integer[]{1, 3, 4};
        var10000.println("3. Merge: " + String.valueOf(mergeSortedLists(var1, Arrays.asList(var10002))));
        int[] var2 = new int[]{1, 2, 3};
        System.out.println("4. PlusOne: " + Arrays.toString(plusOne(var2)));
        var2 = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("5. Largest Rectangle: " + largestRectangleArea(var2));
    }
}