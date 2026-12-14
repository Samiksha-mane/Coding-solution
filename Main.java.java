
import java.util.*;

public class Main
{

    public static void main(String[] args) 
   {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) 
	{
            String pattern = sc.next();
            String text = sc.next();

            int m = pattern.length();

            boolean found = false;

             if (m > text.length()) 
	    {
                System.out.println("NO");
                continue;
            }

            char[] p = pattern.toCharArray();
            Arrays.sort(p);

            String sortedPattern = new String(p);

            for (int i = 0; i <= text.length() - m; i++) 
	   {

                String sub = text.substring(i, i + m);
                char[] arr = sub.toCharArray();
                Arrays.sort(arr);

                String sortedSub = new String(arr);

                if (sortedPattern.equals(sortedSub)) 
		{
                    found = true;
                    break;
                }
            }

            if (found) 
	   {
                System.out.println("YES");
            } 
	    else 
	    {
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
