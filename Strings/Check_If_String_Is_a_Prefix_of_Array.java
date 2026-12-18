import java.util.Scanner;

class Solution 
{
    public boolean isPrefixString(String s, String[] words) 
    {
        String sen = "";

        for(String w : words)
        {
            sen += w;

            if(sen.equals(s))
                return true;

            if(sen.length() > s.length())
                return false;
        }

        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String s = sc.nextLine();

        System.out.println("Enter number of words:");
        int n = sc.nextInt();

        String[] words = new String[n];

        System.out.println("Enter the words:");
        for(int i = 0; i < n; i++)
        {
            words[i] = sc.next();
        }

        Solution obj = new Solution();

        System.out.println(obj.isPrefixString(s, words));

        sc.close();
    }
}