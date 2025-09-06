package poo.antonio;

public class Errato extends Exception
{
    public Errato() 
    {System.out.println("Cifra errata");}
    @Override
    protected void finalize() throws Throwable {
        // TODO Auto-generated method stub
        super.finalize();
    }
    
}
