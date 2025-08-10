import java.io.*;
import java.util.*;
import java.lang.*;
class Indhumathi
{
    String name="Indhumathi : ",input,A[]={"yes","approo play pannalam anna"};
    Scanner sc=new Scanner(System.in);
    Random r=new Random();
        
    Indhumathi()
    {
          System.out.println("Now You Can Talk With Indhumathi ");
        while(true)
        {
            String a=A[r.nextInt(A.length)];
            input=sc.nextLine().toUpperCase();
            if(input.equals("HI"))
            {
                System.out.println(name+"Hi Anna");
            }
            else if(input.equals("HELLO"))
            {
                System.out.println(name+"Mm sollunga anna");
            }
            else if(input.equals("CALL PANNU MA"))
            {
                System.out.println("Dad is near anna");
            }
            else if(input.equals("RPS PLAY PANNALAMA"))
            {
                System.out.println(name+a);
                if(a.equals("yes"))
                {
                    RPS rps=new RPS();
                    rps.game();
            }
            else
            {
                System.out.println("Neela la oru thangachiya anna kuda game kuda play panna vara mattikura...");
            }
            }
            else if(input.equals("NOTES SEND PANNU MA"))
            {
                System.out.println("Mm ok anna send pannura just wait anna");
            }
            else if(input.equals("BYE"))
            {
                System.out.println(name+"Bye");
                break;
            }
            else
            {
                System.out.println(name+"Puriyala anna");
            }
        }
    }
}



class Samritha 
{
    String name="Samritha : ",input,A[]={"yes","approo play pannalam"};
    Scanner sc=new Scanner(System.in);
    Random r=new Random();
        
    Samritha()
    {
          System.out.println("Now You Can Talk With Samritha ");
        while(true)
        {
            String a=A[r.nextInt(A.length)];
            input=sc.nextLine().toUpperCase();
            if(input.equals("HI"))
            {
                System.out.println(name+"Hi");
            }
            else if(input.equals("HELLO"))
            {
                System.out.println(name+"Mm Ena nu sollu");
            }
            else if(input.equals("SICU"))
            {
                System.out.println("Hlo hlo...");
            }
            else if(input.equals("RPS PLAY PANNALAMA"))
            {
                System.out.println(name+a);
                if(a.equals("yes"))
                {
                     RPS rps=new RPS();
                    rps.game();
            }
            else
            {
                System.out.println("Po di bonda koli...");
            }
            }
            else if(input.equals("CALL PANNU"))
            {
                System.out.println("Mm");
            }
            else if(input.equals("BYE"))
            {
                System.out.println(name+"Bye");
                break;
            }
            else
            {
                System.out.println(name+"Puriyala da");
            }
        }
    }
}



class Chrisly 
{
    String name="Chrisly : ",input,A[]={"yes","approo play pannalam"};
    Scanner sc=new Scanner(System.in);
    Random r=new Random();
        
    Chrisly()
    {
          System.out.println("Now You Can Talk With Chrisly ");
        while(true)
        {
            String a=A[r.nextInt(A.length)];
            input=sc.nextLine().toUpperCase();
            if(input.equals("HI"))
            {
                System.out.println(name+"Hi");
            }
            else if(input.equals("HELLO"))
            {
                System.out.println(name+"Mm sollu da");
            }
            else if(input.equals("CALL PANNU"))
            {
                System.out.println("Appa irukaru");
            }
            else if(input.equals("RPS PLAY PANNALAMA"))
            {
                System.out.println(name+a);
                if(a.equals("yes"))
                {
                    RPS rps=new RPS();
                    rps.game();
            }
            else
            {
                System.out.println("Po di lusu...");
            }
            }
            else if(input.equals("BYE"))
            {
                System.out.println(name+"Bye");
                break;
            }
            else
            {
                System.out.println(name+"Puriyala da");
            }
        }
    }
    
}



class RPS 
{
    String com[]={"R","P","S"};
    Random r=new Random();
        Scanner sc=new Scanner(System.in);
    int user=0;
    int comp=0;
    int total=5;
    String input,Com,username,optname;
    
    
    public void game()
    {
        System.out.println("Enter the user name ");
    username=sc.nextLine();
    System.out.println("Enter the oppenent name ");
    optname=sc.nextLine();
        
        while(user<total && comp<total)
        {
        System.out.println("\n Enter Your Choice(R,P,S)");
        input=sc.nextLine().toUpperCase();
        Com=com[r.nextInt(com.length)];
        if(Com.equals(input))
        {
            System.out.println(" tie...");
            
        }
            else
            {
        switch(input)
        {
            case "R":
            if(Com.equals("S"))
            {
                System.out.println(username+" Wins....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            else
            {
                System.out.println(optname+" Wins....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            break;
            
            case "P":
            if(Com.equals("R"))
            {
                System.out.println(" User Win....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            else
            {
            System.out.println(" Computer Win....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
            }
            break;
            
            case "S":
            if(Com.equals("P"))
            {
                System.out.println(" User Win....");
                user++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
                }
            else
            {
                System.out.println(" Computer Lose....");
                comp++;
                System.out.println("\n Total point of "+username+": "+user+"\n Total point of "+optname+": "+comp);
                }
            break;
            default:
            {
                System.out.println(" Enter the correct letters like (R,P,S)");
            }
        }
            }
            if(comp==total)
            {
                System.out.println("\n"+optname+" Wins...");
            }
            else if(user==total)
            {
                System.out.println("\n"+username+" Wins...");
            }
            else
            {
                
            }
                
        }
        
    }
}



public class Chat 
{
    String name="Balaji";
    String password="balaji040305";
    String name1="Vicky";
    String password1="vignesh271100";
    Scanner sc=new Scanner(System.in);
    String inputname;
    String inputpassword;
    Chat()
    {
        System.out.println(" Enter the User Name : ");
        inputname=sc.nextLine();
        System.out.println(" Enter th Password : ");
        inputpassword=sc.nextLine();
        if((inputname.equals(name) && inputpassword.equals(password)) || (inputname.equals(name1) && inputpassword.equals(password1)))
        {
        System.out.println("\n WELCOME BACK....."+"("+inputname+")"+"\n");
            Scanner sc=new Scanner(System.in);
            while(true)
            {
        System.out.println("Choose your Chat bot(s = Samritha && c = Chrisly && i = IndhuMathi) : ");
        String userinput=sc.nextLine();
        if(userinput.equals("s"))
        {
            Samritha s=new Samritha();
        }
        else if(userinput.equals("c"))
        {
            Chrisly c=new Chrisly();
        }
            else if(userinput.equals("i"))
            {
                Indhumathi i=new Indhumathi();
            }
        else
        {
            System.err.println("Choose correct chat bot!!!");
        }
            }
        }
        else
        {
            System.out.println(" Wrong password or username!!!");
        }
    }

    public static void main(String[] args) 
    {
        Chat ch=new Chat();
    }
}