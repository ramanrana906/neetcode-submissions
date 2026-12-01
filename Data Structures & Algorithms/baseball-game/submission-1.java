class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> ans = new Stack<>();

        for( int i = 0 ; i < operations.length ; i++ )
        {
            String c = operations[i];
            char ch = c.charAt(0);

          
            
             if (ch == '+') {
            int top = ans.pop();      
            int second = ans.peek();  
             ans.push(top);   
             ans.push(top+second);
                
            } else if (ch == 'D') {
               int top = ans.peek();
               ans.push(2*top);
                
            } else if( ch == 'C') {
              ans.pop();      
            }
            else 
            {
                int num = Integer.parseInt(c);
                ans.push(num);
            }

        }

        int sum = 0;

for (int num : ans) {
    sum += num;
}

return sum;
        
    }
}