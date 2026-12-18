class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {

        HashSet<Integer> set2 = new HashSet<>();
        for(int i=0;i<nums2.length;i++){
            set2.add(nums2[i]);
        }

        HashSet<Integer> set1 = new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            set1.add(nums1[i]);
        }

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        for(int i : set1){
            if(!set2.contains(i)){
                l1.add(i);
            }
        }

        for(int num : set2){
            if(!set1.contains(num)){
                l2.add(num);
            }
        }
        list.add(l1);
        list.add(l2);
        return list;
    }
}