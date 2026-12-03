import java.util.*;
import java.io.*;
public class infosys1 {
    public static void main(String[] args){

        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            String A[] = bufferedReader.readLine().strip().split("\\s+");
            int a[] = new int[A.length];
            for(int i=0;i<A.length;i++){
                a[i] = Integer.parseInt(A[i]);

            }
            String B[] = bufferedReader.readLine().strip().split("\\s+");
            int b[] = new int[B.length];
            for(int i=0;i<B.length;i++){
                b[i] = Integer.parseInt(B[i]);
            }
            infosys1 i = new infosys1();
            System.out.println(i.platform_count(a,b));
        } catch (Exception e){
            e.printStackTrace();
        }


    }
    public int minOperations(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int op = 0;
        for(Map.Entry<Integer,Integer> et : map.entrySet()) {
            if (et.getValue() == 1) {
                return -1;
            }
            op = op + et.getValue()/3;
            if(et.getValue()%3 != 0){
                op++;
            }
        }
        return op;
    }
    public int numRescueBoats(int[] people, int limit) {
        int count = 0;
        Arrays.sort(people);
        int left = 0;
        int right = people.length-1;
        while(left <= right){
            if(people[left]+people[right] <= limit){
                left++;
            }
            right--;
            count++;
        }
        return count;
    }
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int longest = 0;
        for(int n : set){
            if(!set.contains(n-1)){
                int strek = 1;
                while(set.contains(n+1)){
                    n++;
                    strek++;
                }
                longest = Math.max(longest,strek);
            }
        }
        return longest;
    }
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }
    public void reverse(int arr[],int left,int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            for(int j=i+1;j<n-2;j++){
                if(j>1+i && nums[j] == nums[j-1]){
                    continue;
                }
                int left = j+1;
                int right = n-1;
                while(left<right){
                    long sum = (long)nums[i]+nums[j]+nums[left]+nums[right];
                    if(sum == target){
                        list.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                        left++;
                        right--;
                        while(left<right && nums[left] == nums[left-1]){
                            left++;
                        }
                        while(left<right && nums[right] == nums[right+1]){
                            right--;
                        }
                    }
                    else if(sum < target){
                        left++;
                    } else {
                        right--;
                    }
                }

            }

        }
        return list;
    }
    public int minSetSize(int[] arr) {
        if(arr.length == 2){
            return 1;
        }
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int nums[] = new int[map.size()];
        int ind = 0;
        for(Map.Entry<Integer,Integer> et : map.entrySet()){
            nums[ind++] = et.getValue();
        }
        int n = arr.length/2;
        Arrays.sort(nums);
        int sum = 0;
        int count = 0;
        for(int i=nums.length-1;i>=0;i--){
            sum = sum+nums[i];
            count++;
            if(sum >= n){
                return count;
            }
        }
        return count;
    }
    public int longestAlternating(int[] nums) {

        if(nums.length == 0) return 0;

        int count = 1;
        int max = 1;

        for(int i = 1; i < nums.length; i++) {

            // Check whether signs are opposite
            if((nums[i-1]>0 && nums[i]<1)||(nums[i-1]<0 && nums[i]>0)){
                count++;
            }else {
                count = 1;
            }
            max = Math.max(max, count);
        }

        return max;
    }
    public int nonoverlaping(int start[],int end[]){

        int count = 1;
        int n = start.length;
        int leftEnd = end[0];
        for(int i=1;i<n;i++){
            if(start[i]>=leftEnd){
                count++;
                leftEnd = end[i];

            }
        }
        return count;
    }
    public int platform_count(int arrival[],int departed[]){
        Arrays.sort(arrival);
        Arrays.sort(departed);
        int max = Integer.MIN_VALUE;
        int count = 0;
        int i = 0;
        int j = 0;
        int n = arrival.length;
        while(i<n && j<n){

            if(arrival[i]<departed[j]){
                count++;
                i++;
            }
            else{
                count--;
                j++;
            }
            max = Math.max(max,count);
        }
        return max;
    }

}
