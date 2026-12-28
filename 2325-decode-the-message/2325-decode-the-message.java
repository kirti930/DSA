class Solution {
    public String decodeMessage(String key, String message) {
        Map<Character,Character> mp = new HashMap<>();
        mp.put(' ',' ');
        char c='a';
        for(int i=0;i<key.length();i++){
            if(!mp.containsKey(key.charAt(i))){
                mp.put(key.charAt(i),c);
                c++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch:message.toCharArray()){
            sb.append(mp.get(ch));
        }
        return sb.toString();
    }
}