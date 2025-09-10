package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InterestingMW {

    // To Calculate the minAvg
    // we will take two lists -
    //      imvLstMax: to store the IMW with the maximum sum found so far
    //      imvLstTmp: to store the current IMW while iterating
    // we will also maintain two sums:
    //      mSum: maximum sum so far
    //      tSum: sum of the current window
    // When a null is encountered, we compare the current window sum with the max sum
    // and update if necessary. After finishing the list, we return the maxSum window

    public static List<Integer> maxSum(List<Integer> nums) {
        List<Integer> imvLstMax = new ArrayList<>();
        List<Integer> imvLstTmp = new ArrayList<>();//(1, 5, null, 1, 7, 2, null, 14)
        int mSum = 0;
        int tSum = 0;
        for(Integer num: nums) {
            if(num == null) {
                if (!imvLstTmp.isEmpty()) {
                    if (tSum > mSum || (tSum == mSum && imvLstTmp.size() > imvLstMax.size())) {
                        imvLstMax = new ArrayList<>(imvLstTmp);
                        mSum = tSum;
                    }
                }
                // Reset current window and tSum for the next window
                imvLstTmp.clear();
                tSum = 0;
            } else {
                tSum += num;
                imvLstTmp.add(num);
            }
            if (!imvLstTmp.isEmpty()) {
                if (tSum > mSum || (tSum == mSum && imvLstTmp.size() > imvLstMax.size())) {
                    imvLstMax = new ArrayList<>(imvLstTmp);
                }
            }
        }
        return imvLstMax;
    }



    // To calculate the minAvg
    // we will take two lists:
    //      imvLstMin: to store the IMW with the minimum average found so far
    //      imvLstTmp: to store the current IMW while iterating
    // we will also maintain a sum:
    //      tSum: sum of the current window
    // When a null is encountered, we calculate the average of the current window
    // and update the minimum average window if necessary. After finishing the list, return the minAvg window.


    public static List<Integer> minAvg(List<Integer> nums) {
        List<Integer> imvLstMin = new ArrayList<>();
        List<Integer> imvLstTmp = new ArrayList<>();
        double minAvg = Double.MAX_VALUE; // store the lowest average

        int tSum = 0; // sum of current window

        for (Integer num : nums) {
            if (num == null) {
                // process the current window
                if (!imvLstTmp.isEmpty()) {
                    double avg = (double) tSum / imvLstTmp.size();
                    if (avg < minAvg) {
                        minAvg = avg;
                        imvLstMin = new ArrayList<>(imvLstTmp);
                    }
                }
                // Reset current window and tSum for the next window
                imvLstTmp.clear();
                tSum = 0;
            } else {
                imvLstTmp.add(num);
                tSum += num;
            }
        }

        // check last window if list didn't end with null
        if (!imvLstTmp.isEmpty()) {
            double avg = (double) tSum / imvLstTmp.size();
            if (avg < minAvg) {
                imvLstMin = new ArrayList<>(imvLstTmp);
            }
        }

        return imvLstMin;
    }

    // This a function for testing the test cases
    public void testFunction(List<Integer> test) {
        System.out.print("Test Case: ");
        printNums(test);

        System.out.print("maxSum Interesting Monitoring Window: ");
        printNums(maxSum(test));

        System.out.print("minAvg Interesting Monitoring Window: ");
        printNums(minAvg(test));

        System.out.println("**********************************");
        System.out.println();
    }

    //Printing the List of integers
    public void printNums(List<Integer> nums) {
        System.out.print("[");
        boolean first = true;
        for(Integer num: nums) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(num);
            first = false;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        InterestingMW imv = new InterestingMW();
        List<Integer> nums1 = Arrays.asList(1, 5, null, 1, 2, 2, null, 3);
        imv.testFunction(nums1);

        List<Integer> nums2 = Arrays.asList(null, 9, 1, 1, null, 8, 2, 3, null, 4);
        imv.testFunction(nums2);

        List<Integer> nums3 = Arrays.asList(null, null, null, 2);
        imv.testFunction(nums3);

        List<Integer> nums4 = Arrays.asList(3, null);
        imv.testFunction(nums4);

        List<Integer> nums5 = Arrays.asList(1, 5, 4, 1, 2, 2);
        imv.testFunction(nums5);

        List<Integer> nums6 = Arrays.asList(null, null, null);
        imv.testFunction(nums6);

//        int i = maxSumInt(nums);
//        System.out.println(i);
//        printNums(maxSum(nums));
    }

}
