import java.util.Calendar;
import java.util.Scanner;

/*Write a program to take numbers from user and find the 
max and min from them (let users choose the No of 
numbers. */
public class Main {
    public static void main(String[] args) {
        System.out.println("enter the first number");
        int x=new Scanner(System.in).nextInt();
        System.out.println("enter the secound number");
        int y=new Scanner(System.in).nextInt();
        int i,j=0,max,min,z=0;
        max=x;
        min=y;
        if (max<y || min>x)
        {
            max=y;
            min=x;
        }
        else
        {
            max=x;
            min=y;
        }
        for (i=min+1;i<max;i++)
        {
            j+=i;
        }
        System.out.println(j);


    }
}

import java.util.Calendar;
import java.util.Scanner;
/*Write a program to take numbers from user and 
calculate the sum of them (let users choose the No of 
numbers. */
public class Main {
    public static void main(String[] args) {
        int n,sum=0;
		Scanner input =new Scanner(System.in);
        System.out.println("choose the No of numbers");
        int nof=input.nextInt();
        System.out.println("enter the numbers");
        for (int i=0 ;i<nof;i++)
        {
             n= input.nextInt();
             sum+=n;

        }

       System.out.println(sum);
    

    }
}



/*Write a program that take two numbers and multiply 
them without using * operation. */
import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1,n2,multi=0;
        while (true)
        {

            System.out.println("enter two numbers");
            n1=new Scanner(System.in).nextInt();
            n2=new Scanner(System.in).nextInt();
            if (n1<n2) {

                for (int i = 0; i < n1; i++) {
                    multi += n2;
                }
            }
            else {
                for (int i = 0; i < n2; i++) {
                    multi += n1;
                }
            }
            System.out.println(multi);
            multi=0;
        }



    }
}
/*Write a program that take two numbers and calculate 
the reminder without using % operation. */
import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2, multi = 0, res=0,i=1,temp=0;
        while (true) {

            System.out.println("enter two numbers");
            n1 = new Scanner(System.in).nextInt();
            n2 = new Scanner(System.in).nextInt();
            if(n1==n2)
            {
                res=0;
                System.out.println(res);
                continue;
            }
            do {
                multi = i * n2;
                if(multi>n1)
                {
                    break;
                }
                System.out.println(multi);

                res=n1-multi;
                i++;
            }while (multi<n1);

            System.out.println(res);
            res=0;

        }
    }
    }

import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2,i;
        while (true) {

            System.out.println("enter two numbers");
            n1 = new Scanner(System.in).nextInt();
            n2=n1;
          for(i=1;i<n1;i++)
          {
              n2*=n1;

          }
            System.out.println(n2);
          n2=0;
        }
    }
    }
/*Write a program that reads a positive integer and 
checks if it is a prime.*/
import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2 = 1, i;
        while (true) {

            System.out.println("enter two numbers");
            n1 = new Scanner(System.in).nextInt();
            for (i=2;i<n1;i++)
            {
                if(n1%i==0)
                {
                    System.out.println("not prime");
                    break;

                }
                else
                {
                    System.out.println("prime");
                    break;

                }
            }

        }
    }
}
/*Write a program that reads a positive integer and 
checks if it is a perfect square. */

import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2 = 1, flag = 0, i;
        while (true) {

            System.out.println("enter two numbers");
            n1 = new Scanner(System.in).nextInt();
            for (i = 1; i < n1; i++) {
                if (i * i == n1) {
                    System.out.println("perfect sq");
                    flag = 1;
                }


            }
            if (flag == 0)
            {
                System.out.println("not sq");

            }
             flag=0;
        }
    }
}
/* Write a program that reads a positive integer and check 
if this number is a base of 2 like 1,2,4,8,16,32, 64...*/
import java.util.Calendar;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int n1, n2 = 1, flag = 0, i;
        while (true) {

            System.out.println("enter two numbers");
            n1 = new Scanner(System.in).nextInt();
            for (i = 1; i < n1; i++) {
                if (n1%2 ==0) {
                    System.out.println("base2");
                    flag = 1;
                    break;
          
                }


            }
            if (flag == 0)
            {
                System.out.println("not base 2");

            }
             flag=0;
        }
    }
}

/*Write a program to sum the digits in a decimal number  
145 -> 1+4+5=10.*/
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int sum = 0;

        while (number != 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }

        System.out.println("Sum of digits = " + sum);
    }
}

/*write a program to take even numbers from user and 
print the sum of them after each entry if the user enters 
2 odd number the program print "bye" and stopped.*/
import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2,i=0,sum=0;
        Scanner input =new Scanner(System.in);
        System.out.println("enter even numbers");
        while (true) {

                n1 = input.nextInt();
                if(n1%2==0)
                {
                    sum+=n1;
                    System.out.println("sum  :"+ sum);
                }
                if(n1%2!=0)
                {
                    i++;
                    if(i==2)
                    {
                        System.out.println("bye");
                        break;
                    }
                }

        }
        sum=0;
    }
}
/*You are designing a poster which prints out numbers 
with a unique style applied to each of them. The styling 
is based on the number of closed paths or holes present 
in a giver number. The number of holes that each of the 
digits from 0 to 9 have are equal to the number of 
closed paths in the digit. Their values are:  
1, 2, 3, 5 and 7 = 0 holes.  
0, 4, 6, and 9 = 1 hole.  
8 = 2 holes.  
Example if number 3824->3 has 0 holes,8 has 2 
holes,4 has 1hole sum=0+2+1=3.*/

import java.util.Calendar;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n1, n2,i=0,sum=0,rem=0;
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number");
        while (true) {

            n1 = input.nextInt();

            while (n1!=0)
            {
                rem=n1%10;
                if (rem == 1 || rem == 2 || rem == 3 || rem == 5 || rem == 7) {
                    sum += 0;
                }
                if (rem == 0 || rem == 6 || rem == 4 || rem == 9) {
                    sum += 1;
                }
                if (rem == 8)
                {
                    sum += 2;
                }
                n1 /= 10;
            }
            System.out.println(sum);
            sum=0;
        }

    }
}