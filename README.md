# 🧠 Progetto A.R.I.A. (Advanced Residential Intelligence & Assistant)

## 📌 Cos'è questo progetto?
A.R.I.A. non è un semplice assistente vocale. È un sistema operativo domestico proattivo e un supporto psicologico integrato, ispirato al J.A.R.V.I.S. di Tony Stark. L'obiettivo è creare un'entità digitale (Aria) che gestisca l'ecosistema domestico e, soprattutto, che analizzi i miei pattern comportamentali per aiutarmi a mantenere il focus, gestire l'impulsività e ottimizzare le mie routine quotidiane.

Tutto il sistema è progettato per funzionare in **locale (Local-First)** per garantire il 100% della privacy sui dati sensibili.

---

## 🎯 Funzionalità Principali (Core Features)

* **Analisi Comportamentale & Supporto:** Il sistema monitora il tempo speso nelle stanze. Se resto bloccato troppo a lungo in un'attività improduttiva (iperfocus), Aria interviene con un richiamo audio ("Ehi, torna lucido, cambia stanza").
* **Sensibilità Ambientale:** Gestione automatica di luci (temperatura colore) e rumore bianco per abbassare il sovraccarico sensoriale.
* **Controllo della "Spesa Impulsiva":** Integrazione (tramite API) che mi chiede conferma a voce alta prima di autorizzare l'acquisto di nuovi gadget online, costringendomi a razionalizzare l'impulso.
* **Sistema Audio Diffuso:** Aria può "seguirmi" da una stanza all'altra senza che io debba urlare, rispondendo sempre dall'altoparlante più vicino a me.

---

## 🛠️ Architettura Hardware: L'Elenco della Spesa

Questa è la dotazione necessaria per costruire l'infrastruttura di base. 

### 1. Il Cervello (Server Locale)
*Esempio quotidiano: Pensa al server come a una cassaforte. Tutti i miei pensieri ed elaborazioni rimangono chiusi qui dentro, niente va su internet.*
* **Mini PC (es. Intel NUC o Beelink):** Un Raspberry Pi non basterebbe per far girare modelli linguistici AI in locale. Serve un Mini PC con almeno 16GB/32GB di RAM e un processore decente (o una piccola GPU) per processare voce e logica.
* **Dongle Zigbee/Z-Wave (es. Sonoff Zigbee 3.0 USB Dongle Plus):** L'antenna che permette al server di parlare con tutti i sensori della casa senza usare il Wi-Fi (che si intasa facilmente).

### 2. Occhi e Orecchie (Sensori e Input)
* **Microfoni Array (es. ReSpeaker 4-Mic Array o hardware similare per ESP32):** Microfoni da mettere nelle stanze principali capaci di capire la direzione della voce ed eliminare il rumore di fondo.
* **Sensori di Presenza mmWave (es. Aqara FP2 o autocostruiti con moduli HLK-LD2410):** 
  * *Nota tecnica:* I classici sensori PIR si accorgono di te solo se ti muovi (come quando fai skate). I sensori a onde millimetriche (mmWave) rilevano persino il tuo respiro. Così Aria sa se sei seduto immobile alla scrivania a studiare (o a distrarti) e non ti spegne la luce in faccia.
* **Telecamere IP Locali (es. Reolink o Tapo, ma bloccate dal router per non andare online):** Da posizionare solo in zone strategiche (ingresso/soggiorno) per permettere all'AI di usare la *Computer Vision* (es. riconoscere se sono sdraiato sul divano o se sto uscendo di casa).
* **Sensori Ambientali (Sensori CO2 e Qualità dell'aria):** L'aria viziata distrugge la concentrazione. Se la CO2 si alza, Aria mi avvisa di aprire la finestra.

### 3. Voce e Muscoli (Output e Attuatori)
* **Altoparlanti Smart (Modificati/Locali):** Dispositivi come i vecchi Google Nest o Echo dot possono essere usati, ma idealmente meglio usare speaker collegati a board ESP32 (Squeezelite) per avere un sistema Multi-Room totalmente privato e farmi sentire la voce di Aria ovunque.
* **Lampadine e Strisce LED Zigbee:** Per il feedback visivo. (Es: luce rossa lampeggiante se ignoro un promemoria importante, luce calda al tramonto per la routine del sonno).
* **Prese Smart con monitoraggio dei consumi:** Per capire se sto usando il PC, la TV o altre apparecchiature.

---

## 💻 Software Stack (Come farla prendere vita)

* **Home Assistant (OS):** La piattaforma centrale per gestire tutti i dispositivi hardware.
* **Ollama + LLM Locale:** Il vero "cervello" psicologico di Aria. Un modello linguistico configurato con il mio prompt personalizzato per darmi risposte taglienti, empatiche e strutturate.
* **Whisper (OpenAI) locale:** Per la trascrizione della mia voce in testo (Speech-to-Text).
* **Piper / OpenVoice:** Per generare la voce fluida e femminile di Aria (Text-to-Speech).
* **Frigate (NVR):** Per l'elaborazione video e il riconoscimento degli oggetti tramite le telecamere, usando un acceleratore AI come Google Coral TPU.

---

## 🚀 Prossimi Passi
1. Comprare il Dongle Zigbee e un paio di sensori mmWave per fare i primi test sulla scrivania.
2. Installare Home Assistant su un vecchio PC fisso per la fase di prototipazione.
3. Creare il primo script Python per l'interazione vocale bidirezionale.
