class Solution {
    public int lengthOfLongestSubstring(String s) 
    {
      Map<Character, Integer> seen = new HashMap<>();
      int left = 0;
      int maxLength = 0;

      for(int right = 0; right < s.length(); right++)
      {
        if(seen.containsKey(s.charAt(right)))
        {
           int index = seen.get(s.charAt(right));
           left = Math.max(left, index+1);
        }
          int currSize =  right - left + 1;
          maxLength= Math.max(maxLength, currSize);     
          seen.put(s.charAt(right), right);
      }
       return maxLength;  
    }
}
