class Solution {
    public String reverseVowels(String s) {
        char[] a=s.toCharArray();
        String vowel="aeiouAEIOU";
        int i=0,j=a.length-1;
        while(i<j)
        {
            if(vowel.indexOf(a[i])==-1)
            {
                i++;
            } else if(vowel.indexOf(a[j])==-1)
            {
                j--;
            } else{
                char tmp=a[i];
                a[i]=a[j];
                a[j]=tmp;
                i++;
                j--;
            }
        }
        return new String(a);
    }
}