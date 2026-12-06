package ru.auriny.lab7.task3;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LCS {
    // решение через дп за O(n*m)
    public static void main(String[] args) {
        try (var in = new Scanner(new File("lcs-input.txt"));
                PrintWriter pw = new PrintWriter(System.out)) {
            String s1 = in.hasNextLine() ? in.nextLine() : "";
            String s2 = in.hasNextLine() ? in.nextLine() : "";

            int n = s1.length();
            int m = s2.length();

            // длина lcs по s1 и s2
            int[][] dp = new int[n + 1][m + 1];

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }

            pw.print(dp[n][m]);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}