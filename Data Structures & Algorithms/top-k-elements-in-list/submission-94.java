class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();

        for(int num : nums)
        {
            count.put(num,count.getOrDefault(num,0)+1);
        }
        

            int[] result = new int[k];
            List<Integer> keys = new ArrayList<>(count.keySet());
            keys.sort((a,b)-> count.get(b) - count.get(a));

            for(int i = 0; i < k; i++)
            {
                result[i] = keys.get(i);
            }
        
        return result;

        
    }
}
