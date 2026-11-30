import java.util.*;

class Solution {

    static HashMap<Integer,Integer> map = new HashMap<>();

    static int compare(int a, int b) {
        if(map.get(a).equals(map.get(b))) {
            return b-a;
        }
        return map.get(a)-map.get(b);
    }

    public int[] frequencySort(int[] nums) {

        map.clear();

        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        Integer arr[] = new Integer[nums.length];

        for(int i=0; i<nums.length; i++) {
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a,b) -> compare(a,b));

        for(int i=0; i<nums.length; i++) {
            nums[i] = arr[i];
        }

        return nums;
    }
}