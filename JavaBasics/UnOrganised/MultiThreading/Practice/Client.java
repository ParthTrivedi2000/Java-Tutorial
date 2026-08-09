package org.allTopics.Practice;

public class Client {
    public static void main(String[] args) {
        // find largest from an array
//        int[] arr = {0,0,1,1,1,1,2,3,3};
//        int ans = removeDuplicates(arr);
//        for(int elem:arr) System.out.println(elem);

        for(int i=0;i<10;i++) {
            int finalI = i;
            Thread t1 = new Thread(() -> {
                System.out.println("From Thread " + Thread.currentThread().getName() + " - " + finalI);
            });
            t1.start();
        }

    }
//    public static int removeDuplicates(int[] nums) {
//        int i=0;
//        int cnt=0;
//        for(int j=1;j<nums.length;j++){
//            if(nums[j]!=nums[i]){
//                int temp = nums[i+1];
//                nums[i+1] = nums[j];
//                nums[j] = temp;
//                i++;
//                cnt=0;
//            }
//            else if(nums[i]==nums[j]){
//                cnt++;
//                if(cnt<2){
//                    int temp = nums[i+1];
//                    nums[i+1] = nums[j];
//                    nums[j] = temp;
//                    i++;
//                }
//            }
//
//            if(cnt>=2){
//                i=j-1;
//                cnt=0;
//            }
//        }
//        return i+1;
//    }
}
