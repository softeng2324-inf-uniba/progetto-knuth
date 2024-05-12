package it.uniba.app;

import java.io.InputStreamReader;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Comandi 
{
    private boolean partitaInCorso;
    protected Tavoliere tavoliere_partita = new Tavoliere();

    private boolean scelta;
    private Set<String> yesAlias;
    private Set<String> noAlias;
    private String s;

    public void setPartitaInCorso(boolean partitaInCorso) {
        this.partitaInCorso = partitaInCorso;
    }
   
    //funzioni per il comando gioca
    public void gioca()
    {
        boolean isRosso = true;
        if(partitaInCorso)
            System.out.println("Una partita e' gia' in corso, impossibile avviarne una nuova");
        else
        {
            partitaInCorso = true;
            tavoliere_partita = new Tavoliere();
            
            tavoliere_partita.tavoliere[0][6].pedina = new Pedina(isRosso);
            tavoliere_partita.tavoliere[0][6].setPedina_presente(true);
            tavoliere_partita.tavoliere[6][0].pedina = new Pedina(!isRosso);
            tavoliere_partita.tavoliere[0][6].setPedina_presente(true);
            tavoliere_partita.tavoliere[0][0].pedina = new Pedina(isRosso);
            tavoliere_partita.tavoliere[0][6].setPedina_presente(true);
            tavoliere_partita.tavoliere[6][6].pedina = new Pedina(!isRosso);
            tavoliere_partita.tavoliere[0][6].setPedina_presente(true);
            
        }
    }
    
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
        partitaInCorso = false;
    }

}

