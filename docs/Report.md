# Report

# INTRODUZIONE

Il progetto Knuth si basa sulla realizzazione di un gioco chiamato Ataxx. Si tratta di un gioco per computer, mai distribuito in versione tavoliere, sviluppato da  Dave Crummack e Craig Galley, che avevano precedentemente sviluppato Assimilation ( o Infection), creandone proprio un'evoluzione risultante nel gioco Ataxx stesso.

Il contenuto di questa relazione tecnica si suddividerà in:

- [Modello di dominio](#modello-di-dominio), nel quale verranno opportunamente inserite le entità di questo progetto, con relative associazioni;
- Requisiti specifici del progetto, suddivisi in
  - [Funzionali](#requisiti-funzionali);
  - [Non funzionali](#requisiti-non-funzionali);
- [System Design](#system-design);
- [OO Design](#oo-design):
- [Riepilogo dei test](#riepilogo-dei-test);
- [Manuale utente](#manuale-utente), che conterrà le indicazioni per l’utente finale affinché conosca il corretto funzionamento del gioco Ataxx;
- [Processo di sviluppo e organizzazione del lavoro](#processo-di-sviluppo-e-organizzazione-del-lavoro);
- [Analisi retrospettiva](#analisi-retrospettiva) del precedente sprint, riassuntiva dell’esito dello sprint 0, tramite suddivisione in “Arrabbiato, Triste, Felice”
  - [Sprint 0](#sprint-0);
  - [Sprint 1](#sprint-1);

# MODELLO DI DOMINIO

![](./img/ModelloDominio.png)

# REQUISITI FUNZIONALI 

### Sprint 1 backlog: Ataxx 

**Obiettivo**: piccoli comandi 

## Help - issue #19
### Come giocatore voglio mostrare l'help con elenco comandi  

Al comando **/help** o invocando l'app con flag --help o -h 

il risultato è una descrizione concisa seguita dalla lista di comandi disponibili, uno per riga, come da esempio successivo: 

- gioca; 
- vuoto;
- tavoliere;
- qualimosse;
- abbandona;
- esci. 
- tempo.
- blocca.
- mosse.

## Gioca -issue #20 
### Come giocatore voglio iniziare una nuova partita 

Al comando **/gioca**  

se nessuna partita è in corso l'app mostra il tavoliere con le pedine in posizione iniziale come in figura e si predispone a ricevere la prima mossa di gioco del nero o altri comandi. 

![](./img/TavoliereIniziale.png)

## Vuoto - issue #21
### Come giocatore voglio mostrare il tavoliere vuoto con la numerazione 

Al comando **/vuoto**  

l'app mostra il tavoliere vuoto di 49 caselle quadrate (7 per lato) con le righe numerate da 1 a 7 e le colonne numerate da ‘a’ a ‘g’ 

## Tavoliere - issue #22
### Come giocatore voglio mostrare il tavoliere con le pedine e la numerazione 

Al comando **/tavoliere**  

- se il gioco non è iniziato l'app suggerisce il comando gioca 
- se il gioco è iniziato l'app mostra la posizione di tutte le pedine sul tavoliere; le pedine sono mostrate in formato Unicode[ https://en.wikipedia.org/wiki/English_draughts#Unicode ](https://en.wikipedia.org/wiki/English_draughts#Unicode)

## Qualimosse - issue #23
### Come giocatore voglio visualizzare le mosse possibili di una pedina 

Al comando **/qualimosse**  

- se il gioco non è iniziato l'app suggerisce il comando gioca 
- se il gioco è iniziato l'app mostra quali mosse sono disponibili  per il giocatore di turno, evidenziando 
1) in giallo le caselle raggiungibili con mosse che generano una nuova pedina 
1) in arancione raggiungibili con mosse che consentono un salto  
1) in rosa le caselle raggiungibili con mosse di tipo a) o b) 

![](./img/MosseDisponibili1.png) ![](./img/MosseDisponibili2.png) ![](./img/MosseDisponibili3.png)

## Abbandona - issue #24
### Come giocatore voglio abbandonare la partita 

Al comando **/abbandona** l'applicazione chiede conferma  

- se la conferma è positiva, l'app comunica che il Bianco (o Nero) ha vinto per abbandono e dichiara come vincitore l’avversario per x a 0 dove x è il numero di pedine rimaste dell’avversario. 
- se la conferma è negativa, l'app si predispone a ricevere nuovi tentativi o comandi 

## Esci - issue #25
### Come giocatore voglio chiudere il gioco 

Al comando **/esci** l'applicazione chiede conferma  

- se la conferma è positiva, l'app si chiude restituendo il controllo al sistema operativo 
- se la conferma è negativa, l'app si predispone a ricevere nuovi tentativi o comandi 

## Creazione - issue #56
### Come giocatore voglio giocare una nuova pedina in una casella adiacente a una propria pedina 

A partita in corso di gioco, l'applicazione deve accettare che il giocatore di turno giochi sul tavoliere una nuova pedina ((bianca o nera) in una casella adiacente (in senso ortogonale e diagonale) ad un'altra in cui vi sia già una propria pedina, utilizzando una notazione algebrica del tipo: ***a1-a2***, dove a1 è la casella di partenza e a2 è la casella adiacente. 

## Spostamento - issue #57
### Come giocatore voglio spostare una propria pedina saltando una casella adiacente 

A partita in corso di gioco, l'app deve accettare che il giocatore di turno sposti sul tavoliere una propria pedina ((bianca o nera) con il salto di una casella adiacente, utilizzando una notazione algebrica del tipo: ***a1- a3***, dove a1 è la casella di partenza e a3 è la casella di arrivo..  

La casella di arrivo deve essere libera e non deve essere adiacente alla casella originaria.  

La casella saltata può anche essere occupata da una propria pedina o da una pedina avversaria. 

## Cattura - issue #58
### Come giocatore voglio catturare una pedina avversaria come effetto di una mossa 

Se al termine di una mossa vi sono pedine avversarie adiacenti alla casella di arrivo, sia per la mossa di espansione che di spostamento, queste vengono catturate cambiando di colore.  

## Mosse - issue #59
### Come giocatore voglio mostrare le mosse giocate  

Al comando **/mosse**, l'app mostra la storia delle mosse con notazione algebrica, per esempio: 1. a1-a2 (N); 2. g7-g6 (B);  

## Impossibilità di movimento - issue #60
### Come giocatore voglio passare il turno per impossibilità di movimento 

Se il giocatore non può muovere nessuna pedina del proprio colore, l’app avvisa che il turno passa all’altro colore.  

## Fine partita - issue #61
### Come giocatore voglio visualizzare il fine partita con il vincitore e i punti segnati 

Se nessuna pedina può essere mossa perché le caselle del tavoliere sono state tutte riempite, allora l’app dichiara il vincitore (Bianco o Nero) e riporta i punti del Bianco e Nero contando le rispettive pedine. 

L'app si predispone a ricevere nuovi comandi.

## Tempo - issue #62
### Come giocatore voglio mostrare il tempo di gioco 

Al comando **/tempo**, l'app mostra il tempo trascorso dall’inizio partita nel formato *ore:minuti:secondi*.

## Blocca - issue #63
### Come giocatore voglio impostare caselle non accessibili 

A partita non in corso, al comando **/blocca *xn***, dove xn sono le coordinate di una casella, la casella xn non è accessibile per le pedine ed è mostrata sul tavoliere con uno sfondo grigio.  

Non è possibile bloccare:  

- le caselle di partenza del gioco  
- tutte le caselle adiacenti a una casella di partenza del gioco, rendendo impossibile la mossa di espansione di una pedina a inizio gioco 
- tutte le caselle a distanza 2 da una casella di partenza del gioco, rendendo impossibile la mossa di salto di una pedina a inizio gioco 

Non è possibile bloccare più di 9 caselle.  


# REQUISITI NON FUNZIONALI

## #1
Il container docker dell’app deve essere eseguito da terminali che supportano Unicode con encoding UTF-8 o UTF-16. **Elenco di terminali supportati** Linux:

- terminal

Windows

- Powershell
- Git Bash (in questo caso il comando Docker ha come prefisso winpty; es: winpty docker -it ....)

**Comando per l’esecuzione del container** Dopo aver eseguito il comando docker pull copiandolo da GitHub Packages, Il comando Docker da usare per eseguire il container contenente l’applicazione è:

docker run --rm -it ghcr.io/softeng2324-inf-uniba/ataxx-knuth:latest

# SYSTEM DESIGN

In quanto alle scelte riguardanti il System Design, nessun'organizzazione predefinita rispecchiava il nostro progetto, dunque si è scelto di adottare una suddivisione in package "libera", ovvero basata sull'accomunare le varie classi in base alla loro logica, cioè al tipo di funzioni che contengono. 

Viene dunque riportato il diagramma dei package relativo al nostro progetto:

![](./img/package.png)

- Il package UI contiene un'unica classe InterfacciaUtente, contenente tutte le funzioni necessarie a fare da tramite tra le funzioni di vera e propria logica e l'utente, gestendo dunque l'interazione con esso, essendo l'unica classe boundary presente nel nostro codice.
- Il package Dynamics contiene le classi Mossa e ListaComandi. Il nome suggerisce il suo scopo di raggruppare le classi contenenti funzioni che rappresentano le dinamiche del gioco Ataxx, come i ListaComandi lanciabili dall'utente prima o durante la partita, e le mosse stesse.
- Il package Components contiene le classi Tavoliere, Pedina e Casella. Si tratta infatti di un package che raggruppa quelle che sono le vere e proprie componenti del gioco e di conseguenza le funzioni che permettono di accedervi. 
- Il package src/main/java/it/uniba/app contiene le classi App e Costanti. La classe App contiene il main effettivo dell'applicazione e invece la classe Costanti non è altro che una raccolta di costanti da riutilizzare in tutto il codice, il cui inizio risiede proprio nel main, ecco il motivo del loro posizionamento qui. 

Inoltre, non è stato ritenuto adeguato realizzare un diagramma dei componenti, poiché si basa sull'interazione tra le classi che fungono da interfaccia e quelle di comandi veri e propri. Tuttavia, nel nostro codice è presente un'unica classe InterfacciaUtente che fa da tramite tra l'utente e i comandi, quindi tutte le classi risulterebbero collegate ad essa. 

# OO DESIGN

## Principi di OO Design

Sono stati seguiti diversi principi di OO Design, soprattutto:
- Information Hiding. Seguendo la proprietà dell'incapsulamento dei dati, le variabili d'istanza sono private. 
- Alta Coesione. Secondo il principio dell'alta coesione, ogni classe ha una responsabilità ben definita. Per esempio, la classe Tavoliere contiene metodi e attributi riguardanti solo l'oggetto stesso, non dovendo dipendere da altre classi. 
- Basso Accoppiamento. Collegato al principio di alta coesione, le modifiche apportate ad un determinato oggetto non si propagano ad altre classi. 
- Presentazione Separata. Il nostro codice presenta una sola classe che si interfaccia con l'utente, il quale non può accedere direttamente ai vari oggetti. 

## Design Pattern

Nel nostro progetto si è scelto di adottare il "Singleton", un design pattern del OO design. 

È stato applicato alla classe InterfacciaUtente, in quanto si tratta di una classe che si interfaccia con l'intero codice per crearne un'adeguata interazione con l'utente, dunque è bene che ne venga creata un'unica istanza. Al fine di implementare questo design pattern, si è creata una variabile di classe costante di tipo InterfacciaUtente, con la quale si interfaccia il Main tramite getInstance(), che restituisce la costante INSTANCE.

## User Story

Le User Story scelte per realizzare i relativi diagrammi delle classi e di sequenza sono:
## - Iniziare una nuova partita #20
Si tratta della realizzazione della funziona gioca(), fondamentale per iniziare una nuova partita e dunque per garantire l'intera giocabilità di Ataxx tramite il nostro codice. Si è scelto di rappresentarla per la sua importanza all'interno del codice, come appena descritto.
### Diagramma delle Classi

![](./img/gioca_C.png)

### Diagramma di Sequenza

![](./img/gioca_S.png)

## - Mostrare il tempo di gioco #62
Si tratta della realizzazione della funzione tempoTrascorso(), che permette di vedere da quanto tempo è in corso la partita corrente. Si è scelto di rappresentarla per mostrare l'utilizzo di una classe esterna, ovvero LocalTime, che permette di accedere al tempo attuale, visto in ore, minuti e secondi.

### Diagramma delle Classi

![](./img/tempoTrascorso_C.png)

### Diagramma di Sequenza

![](./img/tempoTrascorso_S.png)

## - Chiudere il gioco #25
Si tratta della realizzazione della funzione esci(), che permette di terminare l'esecuzione dell'applicazione. Si è scelto di rappresentarla perché è l'unica via per terminare del tutto l'applicazione.

### Diagramma delle Classi

![](./img/esci_C.png)

### Diagramma di Sequenza

![](./img/esci_S.png)

## - Spostare una propria pedina saltando una casella adiacente #57
Si tratta della realizzazione della funzione spostamento(), nonché una delle due mosse a disposizione del giocatore durante una partita. Si è scelto di rappresentarla per mostrare la gestione di una vera e propria mossa del gioco, dunque fondamentale per lo svolgimento di una partita.

### Diagramma delle Classi

![](./img/spostamento_C.png)

### Diagramma di Sequenza

![](./img/spostamento_S.png)

## - Abbandonare la partita #24
Si tratta della realizzazione della funzione abbandona(), che permette di terminare una partita precedentemente in corso. Si è scelto di rappresentarla per motivazioni simili a quele adottate per gioca(), ovvero per la sua rilevanza nella giocabilità stessa di una partita.

### Diagramma delle Classi

![](./img/abbandona_C.png)

### Diagramma di Sequenza

![](./img/abbandona_S.png)

# RIEPILOGO DEI TEST

Si è scelto di realizzare i test cercando di coprire tutti i casi possibili nel nostro codice. 
Sono stati escluse tutte le funzioni del tipo: getter, setter, costruttori e toString, in quanto sono funzioni standard del linguaggio Java, inoltre perché sono propedeutici all'esecuzione di funzioni appositamente testate. 
Di seguito viene riportato il numero di test suddiviso per classe:
- Alla classe Comandi corrisponde la classe ComandiTest con 104 test.
- Alla classe Mossa corrisponde la classe MossaTest con 16 test.
- Alla classe Tavoliere corrisponde la classe TavoliereTest con 2 test. 
- Alla classe App corrisponde la classe AppTest con 1 test.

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

# PROCESSO DI SVILUPPO E ORGANIZZAZIONE DEL LAVORO

Per gestire il lavoro, abbiamo usato il processo di sviluppo agile. In particolare, dato che il nostro progetto è di piccole/medie dimensioni, si è utilizzato il metodo scrum. 
Dopo che il product owner ci ha fornito lo sprint backlog, abbiamo definito una scrum board, utilizzando i projects di GitHub per tenere traccia dell'andamento del progetto. 
In seguito, abbiamo suddiviso i task fra i componenti del team, cercando di mantenere un equilibrio riguardo al carico del lavoro individuale. 
Oltre al meeting iniziale, durante il corso dello Sprint sono stati effettuati diversi meeting per completare alcuni aspetti della relazione tecnica, quali l'analisi retrospettiva, il modello di dominio, il diagramma dei package.
Inoltre, in parallelo ai meeting, ci siamo costantemente tenuti aggiornati tramite l'uso di altri servizi di comunicazione, tra cui WhatsApp. 
Ciascun membro del team, per svolgere i propri task, ha seguito le linee guida del GitFlow.

# ANALISI RETROSPETTIVA 

## Sprint 0

![](./img/AnalisiRetrospettiva.png)

## Sprint 1

![](./img/analisiRetrospettiva-Sprint-1.jpeg)
