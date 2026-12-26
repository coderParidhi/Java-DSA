import java.util.*;

class Main
{
    public static boolean checkInclusion(String s1, String s2) 
    {
        if(s1.length()>s2.length())
        return false;

        HashMap<Character,Integer> m1=new HashMap<>();
        HashMap<Character,Integer> m2=new HashMap<>();

        for(int i=0;i<s1.length();i++)
        {
            m1.put(s1.charAt(i),m1.getOrDefault(s1.charAt(i),0)+1);
            m2.put(s2.charAt(i),m2.getOrDefault(s2.charAt(i),0)+1);
        }

        if(m1.equals(m2))
        return true;

        for(int i=s1.length();i<s2.length();i++)
        {
            char add=s2.charAt(i);
            char rem=s2.charAt(i-s1.length());

            m2.put(add,m2.getOrDefault(add,0)+1);

            m2.put(rem,m2.get(rem)-1);

            if(m2.get(rem)==0)
            m2.remove(rem);

            if(m1.equals(m2))
            return true;
        }

        return false;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter s1: ");
        String s1=sc.next();

        System.out.print("Enter s2: ");
        String s2=sc.next();

        System.out.println(checkInclusion(s1,s2));

        sc.close();
    }
}