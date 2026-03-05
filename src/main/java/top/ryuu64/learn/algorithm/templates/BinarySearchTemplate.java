package top.ryuu64.learn.algorithm.templates;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BinarySearchTemplate {
    /**
     * 二分查找（左闭右开区间模板）
     * <p>
     * 区间定义：[left, right)
     * <p>
     * 核心规则：
     * 1. 排除 mid：使用 mid + 1
     * 2. 保留 mid：使用 mid
     * <p>
     * 循环条件：
     * left < right
     * <p>
     * 返回值：
     * left == right 时循环结束，left 即答案位置
     * 从语义上看，循环的本质是不断把 left 向右逼近答案
     * 从工程上看，如果使用其他区间的模板有可能 right 不是答案
     * 因此统一返回 left
     *
     * @param nums 升序排列
     * @return 最小的满足 nums[i] >= target 的 i 的值，如果不存在，返回数组长度
     */
    public static int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            int midNum = nums[mid];
            if (midNum < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
