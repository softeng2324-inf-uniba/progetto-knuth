
package it.uniba.app;


public class Tavoliere {
    
    private final int lato = 7;
    
    protected Caselle[][] tavoliere = new Caselle[lato][lato];

    public void setTavoliere(Caselle[][] tavoliere) {
        this.tavoliere = tavoliere;
    }
   
    public int getLato() {
        return lato;
    }

    public Caselle[][] getTavoliere() {
        return tavoliere;
    }

    public void tavoliereVuoto()
     {
         char letter = 'a';
        
        for(int j=0; j<lato; j++)
        {
            System.out.print("  " + (letter) + " ");
            letter++;
        }
        System.out.print("\n");
        
        for(int j=0; j<lato; j++)
        {
            System.out.print("|---");
        }
        System.out.print("|\n");
        
         for(int i=0; i<lato; i++)
        {
            for(int j=0; j<lato; j++)
                    {
                         System.out.print("| " + "  ");
                    }
            System.out.print("| " + (i+1) +" \n");
            if(i != (lato-1))
              {
                  for(int j=0; j<lato; j++)
                  {
                      System.out.print("|---");
                  }
                  System.out.print("|\n");
               } 
        }
     }

    public Tavoliere() {
        
       char letter = 'a';
       for(int i=0; i<lato; i++)
       {
           for(int j=0; j<lato; j++)
           {
               tavoliere[i][j] = new Caselle((i+1), letter);
               letter++;
           }
       }
    }
}