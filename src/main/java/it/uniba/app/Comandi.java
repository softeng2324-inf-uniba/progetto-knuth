package it.uniba.app;

import java.io.InputStreamReader;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Comandi 
{
    private boolean partitaInCorso;
    private Tavoliere tavoliere = new Tavoliere();

    private boolean scelta;
    private Set<String> yesAlias;
    private Set<String> noAlias;
    private String s;
    
    //Funzioni per comando /esci
    public String getS()
    {
        Scanner scan = new Scanner(new InputStreamReader(System.in));
        s = scan.nextLine();
        return s;
    }

    public Set<String> setYesAlias() 
    {
        Set<String> yeAlias = new LinkedHashSet<>();
        yeAlias.add("yes");
        yeAlias.add("Yes");
        yeAlias.add("YES");
        yeAlias.add("si");
        yeAlias.add("Si");
        yeAlias.add("SI");
        yeAlias.add("y");
        yeAlias.add("Y");
        yeAlias.add("s");
        yeAlias.add("S");
        return yeAlias;
    }
    
    public Set<String> setNoAlias() 
    {
        Set<String> nAlias = new LinkedHashSet<>();
        nAlias.add("no");
        nAlias.add("No");
        nAlias.add("NO");
        nAlias.add("n");
        nAlias.add("N");
        return nAlias;
    }
  
    public boolean areYouSure()
    {
        yesAlias = setYesAlias();
        noAlias = setNoAlias();

        System.out.println("Sei sicuro di chiudere il gioco? "); 
        this.s = getS();

        scelta = yesAlias.contains(s);
        if(scelta!=true)
            scelta = !(noAlias.contains(s));
        
        return scelta;
    }
    
    public void totalExit()
    {
        Runtime.getRuntime().halt(0);
    }
    
    public void esci()
    {
        if(partitaInCorso)
        {
            scelta = areYouSure();
            if(!scelta)  
                System.out.println("Ritorno alla partita in corso...");
            else
            {
                System.out.println("Chiusura della partita in corso...");
                totalExit();
            }
        }
        else
        {
            System.out.println("Non puoi uscire da una partita mai iniziata. ");
        }
    }
}
