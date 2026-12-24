
import java.util.Scanner;

class Solution 
{
    public int longestBeautifulSubstring(String word) 
    {
        int c=1,m=0,s=0;

        for(int i=1;i<word.length();i++)
        {
            char a=word.charAt(i-1);
            char b=word.charAt(i);

            if(a>b)
            {
                c=1;
                s=i;
            }
            else if(a<b)
            {
                c++;
            }

            if(c==5)
            {
                if(m<i-s+1)
                    m=i-s+1;
            }
        }

        return m;
    }

    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);

        System.out.println("Enter the string");
        String word=in.next();

        Solution obj=new Solution();

        int ans=obj.longestBeautifulSubstring(word);

        System.out.println("Longest Beautiful Substring Length = "+ans);
    }
}
