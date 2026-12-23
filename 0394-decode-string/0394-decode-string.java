class Solution {
    int index=0;
    public String decodeString(String s)
    {
        StringBuilder result=new StringBuilder();
        while(index < s.length() && s.charAt(index) !=']')
        {
            if (Character.isDigit(s.charAt(index)))
            {
                int num=0;
                while(index<s.length() && Character.isDigit(s.charAt(index)))
                {
                    num=num*10+(s.charAt(index)-'0');
                    index++;
                }
                index++;
                String temp=decodeString(s);
                index++;
                for(int i=0;i<num;i++)
                {
                    result.append(temp);
                }
            }
            else
            {
                result.append(s.charAt(index));
                index++;
            }
        }
        return result.toString();
    }
}