class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer> keys = new ArrayList<>(map.keySet());
        int[] result = new int[k];
        keys.sort((a,b) -> map.get(b) - map.get(a));
        for(int i = 0; i < k; i++)
        {
            result[i] = keys.get(i);
        }
        return result;
    }
}
