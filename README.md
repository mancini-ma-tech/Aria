# 🧠 Progetto A.R.I.A. (Advanced Residential Intelligence & Assistant)

## 📌 Cos'è questo progetto?
A.R.I.A. non è un semplice assistente vocale. È un sistema operativo domestico proattivo e un supporto cognitivo integrato, ispirato al J.A.R.V.I.S. di Tony Stark. L'obiettivo è creare un'entità digitale (Aria) che gestisca l'ecosistema domestico e, soprattutto, che analizzi i miei pattern comportamentali per aiutarmi a mantenere il focus, spegnere l'impulsività e frammentare i blocchi esecutivi tipici dell'ADHD.

Il sistema è progettato per essere **ibrido e leggero (Local-First)**: la gestione della casa e della memoria avviene in locale per garantire privacy e velocità assolute, mentre la logica avanzata si collega al cervello dell'AI.

---

## 🎯 Funzionalità Principali (Core Features)

* **👁️ Il Guardiano del Focus Vocale:** Monitoraggio invisibile delle finestre di sistema tramite `xdotool`. Se il tempo speso su siti o applicativi di distrazione (YouTube, Twitch, Splatoon, ecc.) supera i 20 minuti, Aria interviene bucando lo schermo con un richiamo vocale autoritario e diretto diffuso dalle casse del PC.
* **🧠 Interfaccia di Supporto Cognitivo (Zsh Alias):** Una linea diretta testuale richiamabile all'istante dal terminale tramite l'alias `Aria`. Serve come bussola mentale nei momenti di sovraccarico per frammentare i compiti complessi (es. lo studio per il Capolavoro).
* **💾 Ippocampo Digitale (Memoria a Lungo Termine):** Un database locale che memorizza i task, gli obiettivi e gli stati d'animo tra una sessione e l'altra. All'avvio, Aria ricorda l'ultima cosa detta e verifica proattivamente lo stato di avanzamento.
* **🚨 Gestione Ambientale del Focus (Futuro):** Cambiamento cromatico delle luci della stanza in base allo stato di concentrazione o ai blocchi esecutivi rilevati dai sensori di presenza.

---

## 🛠️ Architettura Hardware: L'Elenco della Spesa

Infrastruttura ottimizzata per il budget ed elettronicamente efficiente, basata sul protocollo standard **Zigbee** (leggero, sicuro e non intasa il Wi-Fi).

### 1. Il Cervello Centrale (Server 24/7)
*Esempio quotidiano: Una macchina dedicata che sta sempre accesa in un angolo della stanza, così il Chromebook resta leggero e non deve fare tutto il lavoro pesante.*
* **Opzione Economica (Consigliata):** Mini PC / Thin Client Usato (HP ProDesk o Dell OptiPlex ricondizionati, Intel i3/i5, 8GB RAM). Un carro armato indistruttibile a basso costo (circa 50-70€).
* **Opzione Alternativa:** Raspberry Pi 4 o 5 (Kit completo con alimentatore e MicroSD, circa 80-100€).
* **Coordinatore Zigbee:** Chiavetta USB **Sonoff ZBDongle-E** (o Dongle-P). È l'antenna fondamentale che si collega al Mini PC per comandare tutti i dispositivi domotici della stanza (circa 15-20€).

### 2. Gli Occhi (Sensori di Presenza)
* **Sensori di Presenza mmWave (Radar a Onde Millimetriche):** Rilevano la presenza umana attraverso il respiro, anche se si è completamente immobili alla scrivania in iperfocus.
    * *Opzione Perito Elettronico (Fai-da-te):* Modulo radar **HLK-LD2410** + scheda **ESP32**. Da saldare e programmare in garage (costo totale < 10€).
    * *Opzione Pronta all'uso:* **Sonoff SNZB-06P** (Sensore mmWave Zigbee già scatolato, circa 15-20€).

### 3. I Muscoli e i Segnali (Attuatori e Output)
* **Luci Smart Zigbee (RGBW):** Lampadine per il lampadario o strisce LED sulla scrivania per il feedback visivo (es. Luce Blu = Focus/Pomodoro attivo; Luce Arancione = Pausa obbligatoria).
    * *Brand compatibili:* Ledvance, Lidl Smart, IKEA Trådfri (economiche e stabili) o Philips Hue.
* **Altoparlanti di Sistema:** Le casse del PC o casse dedicate collegate al server per la riproduzione della sintesi vocale di Aria.

---

## 💻 Software Stack (L'Architettura del Software)

L'intero ecosistema è configurato per essere ultra-reattivo, ottimizzato per macchine con risorse limitate (come i 4 GB di RAM del Chromebook).

### ⚙️ Ambiente di Sviluppo Corrente (PC/Chromebook)
* **OS:** Linux Mint (leggero e stabile).
* **Editor:** **Sublime Text** (Nativo in C++, consumo RAM ridottissimo: ~30MB rispetto ai 900MB di VS Code).
* **Estensioni & Stile:** `Python PEP8 Autoformat` (formattazione automatica al salvataggio) + Font `Fira Code` con legature attive.
* **Version Control:** Git + Sublime Merge per la gestione pulita dei commit.

### 🧠 Logica del Core (Script Python)
* **`aria_brain.py`:** Il nucleo logico connesso alle API di Gemini per generare le risposte della personalità di Aria (zia tosta, severa ma empatica).
* **`aria_focus.py`:** Il guardiano in background. Monitora i processi attivi tramite `xdotool` e lancia gli avvisi acustici.
* **`aria_chat.py`:** L'interfaccia a riga di comando per il supporto cognitivo.
* **`aria_memory.py`:** Il gestore del database **SQLite3** (`aria_mind.db`), integrato nativamente in Python e a consumo di RAM zero.
* **`avvia_aria.sh`:** Script shell eseguibile inserito nelle *Applicazioni d'avvio* di Linux Mint per l'automazione totale del sistema.
* **Sintesi Vocale:** Libreria `gTTS` (Google Text-to-Speech) per la generazione audio + `mpg123` per la riproduzione invisibile da terminale.

### 🏠 Infrastruttura Domotica (Futura)
* **Home Assistant (HAOS):** Il sistema operativo centrale installato sul server dedicato per unificare sensori mmWave e luci Zigbee.

---

## 🚀 Prossimi Passi (Tabella di Marcia)
1.  [x] Eliminare VS Code e migrare l'ambiente di sviluppo su Sublime Text per ottimizzare la RAM.
2.  [x] Sviluppare il Guardiano del Focus e l'automazione d'avvio su Linux Mint.
3.  [x] Creare il database locale SQLite per la memoria a lungo termine.
4.  [x] Configurare le regole di genere al maschile per l'interazione in lingua italiana.
5.  [ ] Acquistare il Mini PC usato e la chiavetta Son
