# Report

# INTRODUZIONE

Il progetto Knuth si basa sulla realizzazione di un gioco chiamato Ataxx. Si tratta di un gioco per computer, mai distribuito in versione tavoliere, sviluppato da  Dave Crummack e Craig Galley, che avevano precedentemente sviluppato Assimilation ( o Infection), creandone proprio un'evoluzione risultante nel gioco Ataxx stesso.

Il contenuto di questa relazione tecnica si suddividerà in:

- [Modello di dominio](#modello-di-dominio), nel quale verranno opportunamente inserite le entità di questo progetto, con relative associazioni
- Requisiti specifici del progetto, suddivisi in
  - [Funzionali](#requisiti-funzionali);
  - [Non funzionali](#requisiti-non-funzionali);
- [Manuale utente](#manuale-utente), che conterrà le indicazioni per l’utente finale affinché conosca il corretto funzionamento del gioco Ataxx
- [Analisi retrospettiva](#analisi-retrospettiva-sprint-0) del precedente sprint, riassuntiva dell’esito dello sprint 0, tramite suddivisione in “Arrabbiato, Triste, Felice”

# MODELLO DI DOMINIO

![](./img/ModelloDominio.png)

# REQUISITI FUNZIONALI 

### Sprint 1 backlog: Ataxx 

**Obiettivo**: piccoli comandi 

## #19
### Come giocatore voglio mostrare l'help con elenco comandi  

Al comando **/help** o invocando l'app con flag --help o -h 

il risultato è una descrizione concisa seguita dalla lista di comandi disponibili, uno per riga, come da esempio successivo: 

- gioca; 
- vuoto;
- tavoliere;
- qualimosse;
- abbandona;
- esci. 

## #20 
### Come giocatore voglio iniziare una nuova partita 

Al comando **/gioca**  

se nessuna partita è in corso l'app mostra il tavoliere con le pedine in posizione iniziale come in figura e si predispone a ricevere la prima mossa di gioco del nero o altri comandi. 

![](./img/TavoliereIniziale.png)

## #21
### Come giocatore voglio mostrare il tavoliere vuoto con la numerazione 

Al comando **/vuoto**  

l'app mostra il tavoliere vuoto di 49 caselle quadrate (7 per lato) con le righe numerate da 1 a 7 e le colonne numerate da ‘a’ a ‘g’ 

## #22
### Come giocatore voglio mostrare il tavoliere con le pedine e la numerazione 

Al comando **/tavoliere**  

- se il gioco non è iniziato l'app suggerisce il comando gioca 
- se il gioco è iniziato l'app mostra la posizione di tutte le pedine sul tavoliere; le pedine sono mostrate in formato Unicode[ https://en.wikipedia.org/wiki/English_draughts#Unicode ](https://en.wikipedia.org/wiki/English_draughts#Unicode)

## #23
### Come giocatore voglio visualizzare le mosse possibili di una pedina 

Al comando **/qualimosse**  

- se il gioco non è iniziato l'app suggerisce il comando gioca 
- se il gioco è iniziato l'app mostra quali mosse sono disponibili  per il giocatore di turno, evidenziando 
1) in giallo le caselle raggiungibili con mosse che generano una nuova pedina 
1) in arancione raggiungibili con mosse che consentono un salto  
1) in rosa le caselle raggiungibili con mosse di tipo a) o b) 

![](./img/MosseDisponibili1.png) ![](./img/MosseDisponibili2.png) ![](./img/MosseDisponibili3.png)

## #24
### Come giocatore voglio abbandonare la partita 

Al comando **/abbandona** l'applicazione chiede conferma  

- se la conferma è positiva, l'app comunica che il Bianco (o Nero) ha vinto per abbandono e dichiara come vincitore l’avversario per x a 0 dove x è il numero di pedine rimaste dell’avversario. 
- se la conferma è negativa, l'app si predispone a ricevere nuovi tentativi o comandi 

## #25
### Come giocatore voglio chiudere il gioco 

Al comando **/esci** l'applicazione chiede conferma  

- se la conferma è positiva, l'app si chiude restituendo il controllo al sistema operativo 
- se la conferma è negativa, l'app si predispone a ricevere nuovi tentativi o comandi 


# REQUISITI NON FUNZIONALI

## #1
Il container docker dell’app deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16. **Elenco di terminali supportati** Linux:

- terminal

Windows

- Powershell1
- Git Bash (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it ....)

**Comando per l’esecuzione del container** Dopo aver eseguito il comando docker pull copiandolo da GitHub Packages, Il comando Docker da usare per eseguire il container contenente l’applicazione è:

docker run --rm -it ghcr.io/softeng2324-inf-uniba/ataxx-knuth:latest

# MANUALE UTENTE

**ATTENZIONE: ai fini della spiegazione sono stati utilizzati i colori classici delle pedine, ovvero bianco e nero. Tuttavia, nel nostro progetto sono stati sostituiti rispettivamente da blu e rosso.**

Il gioco è composto da un tavoliere di 49 caselle quadrate (7 per lato) e da 49 pedine bicolori (nere da un verso, bianche dall'altro). Le pedine si posizionano nelle caselle e non negli incroci.

Si gioca in due.

La posizione iniziale è quella riprodotta in figura:

![](./img/TavoliereIniziale.png)

Inizia il nero. I giocatori giocano a turno. La mossa può essere di due tipi:

1) il giocatore di turno gioca sul tavoliere una nuova pedina (girata dalla parte del proprio colore) in una casella adiacente (in senso ortogonale e diagonale) ad un'altra in cui vi sia già una propria pedina;
2) il giocatore di turno non gioca una nuova pedina ma ne sposta una propria "saltando" una casella adiacente (anche se occupata da una qualsiasi pedina), sempreché la casella di arrivo sia libera. In pratica la pedina viene prelevata dalla propria posizione originaria e muove di due caselle. La casella di arrivo deve essere libera e non deve essere adiacente alla casella originaria. La casella saltata può anche essere occupata da una propria pedina o da una pedina avversaria.

   Nella seguente figura sono evidenziate le possibili scelte del Nero con una pedina in d4. Le caselle gialle sono quelle raggiungibili con una mossa di tipo a), le arancioni quelle raggiungibili con una mossa di tipo b).

![](./img/SceltePossibili1.png)

Nella seguente figura sono evidenziate le possibili scelte del Nero per la mossa iniziale.

![](./img/SceltePossibili2.png)

Se al termine della mossa vi sono pedine avversarie adiacenti alla casella di arrivo, sia per la mossa di tipo a) che di tipo b), queste vengono catturate. Le pedine catturate non vengono rimosse dal tavoliere, ma devono essere semplicemente girate, ribaltate, passando quindi allo schieramento avversario, come nell'Othello.

Diversamente dall'Othello, la mossa non prevede necessariamente una cattura.

Non è comunque ammesso, una volta effettuata la mossa, rinunciare a "girare" le pedine catturate.

Poniamo che alla prima mossa il Nero decida di giocare una nuova pedina sul tavoliere, compiendo cioè una mossa di tipo a): 1. a2.

La nuova posizione è quella riprodotta nella figura sottostante. Le possibili risposte del Bianco sono indicate dalle caselle gialle ed arancioni.

![](./img/SceltePossibili3.png)

Poniamo che il Bianco decida di compiere una mossa di tipo b): 1. ..., a7-a5. In pratica, preleva la pedina in a7 e la fa saltare in a5.

La nuova posizione è riprodotta nella figura sottostante, in cui sono indicate le caselle ora raggiungibili dal Nero: le caselle bicolori sono raggiungibili sia da mosse di tipo a) che di tipo b).

![](./img/SceltePossibili4.png)

La mossa del Bianco è stata molto debole, infatti il Nero, con una mossa di tipo b), può catturare la pedina in a5: 2. a2-a4. La nuova posizione è riprodotta nella seguente figura

![](./img/SceltePossibili5).

La partita prosegue in questo modo finché non vengono riempite tutte le caselle del tavoliere o finché uno dei giocatori non sia impossibilitato a muovere. Il giocatore che non può muovere deve passare il turno.

Vince il giocatore che al termine della gara ha più pedine del proprio colore. La partita non può terminare in parità.

Normalmente il punteggio, in caso di vittoria, è dato dalla differenza delle pedine: il giocatore che vince per 26 a 23, segna cioè tre punti. Se un giocatore elimina tutte le pedine avversarie in qualunque momento della partita è dichiarato vincitore per 49 a 0.

Per trascrivere una partita si utilizzano le seguenti regole:

Le caselle sono indicate con una lettera (che indica la colonna) e un numero (che indica la riga);

Le mosse vengono trascritte indicando la casella di arrivo o le caselle di partenza e di arrivo della pedina (nel caso dei salti).

Esempio: a2 indica che il giocatore ha giocato una nuova pedina nella casella a2; a1-a3 indica che il giocatore ha mosso la pedina che era in a1 in a3.

## VARIANTI 

### Variante A Perdere

Ferme restando le regole base, in questa variante vince il giocatore che al termine della partita ha meno pedine del proprio colore.

### Variante Thomas

In questa variante, detta anche Nutsy Ataxx, ideata dall'americano Louis K. Thomas, il posizionamento di una nuova pedina, il salto e la cattura avvengono soltanto in senso ortogonale. Le altre regole sono quelle classiche.

Esempi:

In figura sono indicate le possibili mosse del Nero all'inizio della partita.

![](./img/VarianteThomas1.png)

Se il Nero decidesse di saltare in f4, catturerebbe soltanto la pedina in f5, perché quella in g3 non è adiacente (in senso ortogonale) alla casella f4.

![](./img/VarianteThomas2.png)

### Variante Assimilation (o Infection)

Ferme restando le regole base, in questa variante ideata dagli stessi autori, la mossa di tipo b) prevede soltanto salti ortogonali o diagonali e sono pertanto esclusi i salti a "L".

In figura sono evidenziate le possibili scelte del Nero per per la mossa iniziale.

![](./img/VarianteAssimilation.png)

# ANALISI RETROSPETTIVA SPRINT 0

![](./img/AnalisiRetrospettiva.png)
