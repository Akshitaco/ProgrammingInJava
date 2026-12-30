import java.util.*;
public class findMissingElement {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i< nums.length; i++){
            for(int j = nums[i-1] + 1; j<nums[i]; j++){
                ans.add(j);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9};
        findMissingElement obj = new findMissingElement();
        List<Integer> missingElements = obj.findMissingElements(nums);
        System.out.println("Missing elements: " + missingElements);
    }
}
