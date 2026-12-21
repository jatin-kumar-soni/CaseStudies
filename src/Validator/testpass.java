package Validator;
import java.util.*;
public class testpass {

	public static void main(String[] args) {

//		System.out.println(validPassword("Jati@1234"));
//		// System.out.println(validCustomerEmail("jatin@gmail.com"));
//		System.out.println(validCustomerMobileNumber("8877143049"));
//		System.out.println(validCustomerAddress("ranchi,jahrkand"));
		String word = "a";
		String chars = "a";
		int[] limits = new int[]{100};

//		String word = "aabbc";
//		String chars = "abc";
//		int[] limits = new int[]{2, 1, 3};
//		String word = "aba";
//		String chars = "abc";
//		int[] limits = new int[]{1, 2, 5};
//		String word = "leetcode";
//		String chars = "etc";
//		int[] limits = new int[]{2, 1, 2};
		System.out.println(Solution.calculateScore(word, chars, limits));

	}

	public static boolean validCustomerAddress(String address) {
		return !address.isEmpty() && address.length() <= 50 && address.length() >= 0;

	}

	public static boolean validCustomerMobileNumber(String mobile) {
		if (mobile.isEmpty() && mobile.length() > 10 && mobile.length() < 10) {
			return false;
		}
		for (int i = 0; i < mobile.length(); i++) {
			char c = mobile.charAt(i);
			if (Character.isDigit(c)) {
				continue;
			} else {
				return false;
			}
		}
		return true;

	}

	public static boolean validPassword(String pass) {
		if (pass == null || pass.length() < 3 || pass.length() > 30) {
			return false;
		}

		for (int i = 0; i < pass.length(); i++) {
			char c = pass.charAt(i);

			if (Character.isLetterOrDigit(c)) {
				continue;
			} else if (c == '@' || c == '#' || c == '!' || c == '$' || c == '%' || c == '^' || c == '&' || c == '*'
					|| c == ' ' || c == '.') {
				continue;
			} else {
				return false;
			}
		}

		return true;
	}
}
class Solution {
    public static int calculateScore(String word, String chars, int[] limits) {
    	TreeMap<Character,Integer>map=new TreeMap<>();
        for(Character c : word.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }

        int ans=0;
        ArrayList<Integer>value=new ArrayList<>();
        for(Character key :chars.toCharArray())
            {
        		int val=0;
        		if(map.get(key)!=null)
        		{
        			val=map.get(key);
        		}
                value.add(val);
            }
        System.out.println(value);
    for(int i=0;i<Math.min(value.size(),limits.length);i++)
    {
    	int a=limits[i];
    	int b=value.get(i);
    	  if(limits[i]==value.get(i))
        {
            ans+=value.get(i);
        }
    	  else if(limits[i] > value.get(i))
    	  {
    		  ans+=value.get(i);
    	  }
    	  else if(limits[i] < value.get(i))
    	  {
    		  ans+=limits[i];
    	  }
    }
    return ans;

        
        
        
    }
}
