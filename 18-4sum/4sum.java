class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ll = new ArrayList<>();
        for(int i = 0 ; i < nums.length-3;i++){
            for(int j = i+1 ; j < nums.length-2;j++){
                int lef = j+1;
                int rig = nums.length-1;
                while(lef < rig){
                    if( (long)nums[i] + nums[j] + nums[lef] + nums[rig] == target && lef != rig){
                        List<Integer> l = new ArrayList<>();
                            l.add(nums[i]);
                            l.add(nums[j]);
                            l.add(nums[lef]);
                            l.add(nums[rig]);
                            if(!ll.contains(l)){
                                 ll.add(l);
                            }
                            lef++;
                            rig--;
                    }else if((long)nums[i] + nums[j] + nums[lef] + nums[rig] <= target){
                        lef++;
                    }else{
                        rig--;
                    }
                }
            }
        }
        return ll;
    }
}