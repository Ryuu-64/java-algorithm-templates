package top.ryuu64.learn.algorithm.tester;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * 对拍测试器
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DifferentialTester {
    public static <T, R> void run(
            Supplier<T> generator,
            Function<T, R> brute,
            Function<T, R> solution,
            int testCount
    ) {
        for (int i = 0; i < testCount; i++) {
            T input = generator.get();

            R ans1 = brute.apply(input);
            R ans2 = solution.apply(input);

            if (!Objects.deepEquals(ans1, ans2)) {
                System.out.println("发现错误！");
                System.out.println("输入: " + input);
                System.out.println("暴力解: " + ans1);
                System.out.println("优化解: " + ans2);
                return;
            }
        }

        System.out.println("所有测试通过: " + testCount);
    }
}