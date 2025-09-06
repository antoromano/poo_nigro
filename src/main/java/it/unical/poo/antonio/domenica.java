package poo.antonio;
public class domenica 
{
    public domenica()
    {}
    public void cinque(String s) throws Errato
    {
        
        if(s.length()!=5) throw new Errato();
        if(s.length()==5)
        {System.out.println(s);}
        
    }

    
    public static void main(String[]args) throws Errato
    {
        domenica d = new domenica();
        d.cinque("anto");
    }
}
