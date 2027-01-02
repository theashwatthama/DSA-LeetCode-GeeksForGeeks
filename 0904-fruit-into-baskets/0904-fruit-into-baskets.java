class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();
        int n=fruits.length;
        int left=0;
        int maxLength=0;
        int k=2;
        for (int right = 0; right < n; right++) {
            map.put(fruits[right],map.getOrDefault(fruits[right], 0)+1);
            if(map.size()>k){
                map.put(fruits[left],map.get(fruits[left])-1);
                if(map.get(fruits[left])==0){
                    map.remove(fruits[left]);
                }
                left++;
            }
            int length=right-left+1;
            maxLength=Math.max(maxLength,length);
        }
    return maxLength;
    }
}