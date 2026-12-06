package ru.auriny.lab7.task2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;

public class LIS {
    // решение через дп за O(n^2)
    public static void main(String[] args) {
        try (var in = new Scanner(new File("lis-input.txt"));
             BufferedWriter out = Files.newBufferedWriter(Path.of("lis-output.txt"))) {

            int n = in.nextInt();
            int[] a = new int[n]; // чет про ограничения ничего не сказано, пусть инты будут
            for (int i = 0; i < n; i++) {
                a[i] = in.nextInt();
            }

            int[] dp = new int[n];
            int[] prev = new int[n]; // индекс предыдущего эл-а в лисе
            Arrays.fill(dp, 1);
            Arrays.fill(prev, -1);

            int k = 0; // длина лиса для ответа
            int lastIdx = -1;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < i; j++) {
                    if (a[j] < a[i] && dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        prev[i] = j;
                    }
                }
                if (dp[i] > k) {
                    k = dp[i];
                    lastIdx = i;
                }
            }

            int[] ans = new int[k];
            int cur = lastIdx;
            for (int i = k - 1; i >= 0; i--) {
                ans[i] = a[cur];
                cur = prev[cur];
            }

            StringBuilder sb = new StringBuilder();
            sb.append(k).append('\n');
            if (k > 0) {
                sb.append(ans[0]);
                for (int i = 1; i < k; i++) {
                    sb.append(' ').append(ans[i]);
                }
            }
            sb.append('\n');
            out.write(sb.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
