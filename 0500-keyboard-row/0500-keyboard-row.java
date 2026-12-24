import java.util.ArrayList;
class Solution {
    public String[] findWords(String[] words)
    {
        ArrayList<String> answer=new ArrayList<>();
        for(String word:words)
        {
            String smallWord=word.toLowerCase();
            int firstLetterRow=findRow(smallWord.charAt(0));
            boolean allLettersSameRow=true;
            for(int i=1;i<smallWord.length();i++)
            {
                char letter=smallWord.charAt(i);
                int letterRow=findRow(letter);
                if (letterRow !=firstLetterRow)
                {
                    allLettersSameRow=false;
                    break;
                }
            }
            if(allLettersSameRow)
            {
                answer.add(word);
            }
        }
        return answer.toArray(new String[0]);
    }
    public int findRow(char letter)
    {
        String firstRow="qwertyuiop";
        String secondRow="asdfghjkl";
        String thirdRow="zxcvbnm";
        if(firstRow.indexOf(letter)>=0)
        {
            return 1;
        }
        if(secondRow.indexOf(letter)>=0)
        {
            return 2;
        }
        return 3;
    }
}