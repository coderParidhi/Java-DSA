import java.util.*;

class Main
{
    public static int lengthOfLongestSubstring(String s) 
    {
        int c = 0, m = 0, left = 0;
        HashSet<Character> set = new HashSet<>();

        for(int i = 0; i < s.length(); i++)
        {
            while(set.contains(s.charAt(i)))
            {
                set.remove(s.charAt(left));
                left++;
                c--;
            }

            c++;
            set.add(s.charAt(i));

            if(m < c)
                m = c;
        }

        return m;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        System.out.println("Length of longest substring: " + lengthOfLongestSubstring(s));

        sc.close();
    }
}