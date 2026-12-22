class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> freq = new HashMap<>();
        for(char c:s.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        if(freq.size()<=k) return 0;
        int c=0;
        while(freq.size()>k){
            int min = Collections.min(freq.values());
            c+=min;
            freq.values().remove(min);
        }
        return c;

        // int count[] = new int[26];
        // int d=0;
        // for(char c:s.toCharArray()){
        //      if(count[c-'a']==0) d++;
        //     count[c-'a']++;
        // }
        // Arrays.sort(count);
        // if(d-k<=0) return 0;
        // int del=0;
        // int j=0;
        // for(int i=0;i<count.length && j<(d-k);i++){
        //     if(count[i]!=0) {
        //         del+=count[i];
        //         j++;}
        // }
        // return del;
    }
}