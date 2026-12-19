class Solution {
    public boolean isPrefixString(String s, String[] words) {
         StringBuilder check = new StringBuilder();

         for(String word : words) {
            check.append(word);

            if(check.toString().equals(s)) {
                return true;
            }
         }

         return false;

    }
}