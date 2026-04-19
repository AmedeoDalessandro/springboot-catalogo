# 📚 Catalogo Paperelle - Documentazione Frontend

## Panoramica
È stata creata un'applicazione web in Spring Boot con un frontend Thymeleaf completo secondo le specifiche richieste.

## Funzionalità Implementate

### 1. Pagina Principale (GET /)
- **URL**: `/`
- **Template**: `ListaPaperelle.html`
- **Funzionalità**:
  - Visualizzazione tabulare di tutti gli elementi del catalogo
  - Colonne: Codice (come link), Nome, Produttore, Categoria, Anno
  - Messaggio "Il catalogo è vuoto" se non ci sono elementi
  - **Pulsante "Aggiungi nuovo elemento"** → Reindirizza a `/new`
  - **Pulsante "Svuota catalogo"** → Elimina tutti gli elementi con conferma
  - **Form di ricerca** con textarea per filtrare per nome (query string: `?search=<stringa>`)
  - **Colonna Azioni**: Pulsanti "Modifica" ed "Elimina" per ogni elemento
  - Alert di successo visualizzati automaticamente per 4 secondi

### 2. Form per Aggiungere Elemento (GET/POST /new)
- **URL GET**: `/new`
- **Template**: `newPaperellaForm.html`
- **Campi**:
  - **Nome/Titolo**: Text input con max 50 caratteri
  - **Produttore/Autore**: Text input con max 50 caratteri
  - **Categoria**: Dropdown con opzioni (Classiche, Esotiche, Natalizie, Brandizzate)
  - **Anno**: Number input con validazione (1888-2100)
- **Validazione**:
  - Client-side: maxlength, type, required
  - Server-side: @NotEmpty, @Size(max=50), @NotNull, @Min(1888), @Max(2100)
- **Comportamento**:
  - POST a `/new`
  - Se errori → Rimane nel form con messaggi di errore
  - Se successo → Reindirizza a `/paperella/{id}` con flash message
  - Flash message: "Paperella aggiunta con successo!"

### 3. Pagina di Dettaglio Elemento (GET /paperella/{id})
- **URL**: `/paperella/{id}`
- **Template**: `paperella-detail.html`
- **Funzionalità**:
  - Visualizzazione recap completo dei dati:
    - Codice (non modificabile)
    - Nome
    - Produttore
    - Categoria
    - Anno
  - **Pulsante "Torna al Catalogo"** → Reindirizza a `/`
  - **Pulsante "Modifica"** → Reindirizza a `/paperella/edit/{id}`
  - **Pulsante "Elimina"** → Elimina l'elemento con conferma
  - Alert di successo visualizzato automaticamente per 4 secondi
  - Gestione 404 se l'elemento non esiste

### 4. Tabella Principale con Modifiche (GET /)
- **Codice come link**: Cliccabile, reindirizza a `/paperella/{id}`
- **Ultima colonna (Azioni)**:
  - **Pulsante Modifica**: Link a `/paperella/edit/{id}`
  - **Pulsante Elimina**: Elimina con endpoint GET a `/paperella/delete/{id}`, con conferma JavaScript
- **Alert di feedback**:
  - Eliminazione: "Paperella eliminato con successo!"
  - Visualizzato per 4 secondi

### 5a. Modifica Elemento (GET/POST /paperella/edit/{id})
- **URL GET**: `/paperella/edit/{id}`
- **Template**: `paperella-edit.html`
- **Funzionalità**:
  - Form identico al form di aggiunta
  - **Codice NON modificabile**: Visualizzato come testo non editabile
  - **Campi modificabili**: Nome, Produttore, Categoria, Anno
  - Validazione identica al form di aggiunta
  - POST a `/paperella/edit/{id}`
  - Se successo → Reindirizza a `/paperella/{id}` con flash message
  - Flash message: "Paperella aggiornato con successo!"
  - **Pulsante Annulla**: Reindirizza a `/paperella/{id}`

### 5b. Ricerca per Sottostinga (Implementato)
- **Query string**: `?search=<stringa>`
- **Funzionamento**:
  - Filtri elementi che contengono la stringa nel nome (case-insensitive)
  - Form con textarea nella pagina principale
  - **Pulsante "Resetta"**: Torna a `/` (mostra tutto il catalogo)
  - Stringa di ricerca vuota mostra l'intero catalogo
- **Backend**: Metodo `searchByNome()` nel servizio

## Struttura Backend

### Controller: `PaperellaController`
```
GET  /                         → Lista (con filtro search opzionale)
GET  /new                      → Form nuovo elemento
POST /new                      → Crea nuovo elemento
GET  /paperella/{id}          → Dettagli elemento
GET  /paperella/edit/{id}     → Form modifica
POST /paperella/edit/{id}     → Aggiorna elemento
GET  /paperella/delete/{id}   → Elimina elemento
GET  /paperella/deleteAll     → Elimina tutti
```

### Servizio: `PaperellaService`
- `getAllPaperelle()` - Ritorna tutti gli elementi
- `searchByNome(String)` - Ricerca per sottostinga nel nome
- `getPaperellaById(UUID)` - Ritorna un elemento per ID
- `createPaperella(PaperellaForm)` - Crea nuovo elemento
- `updatePaperella(UUID, PaperellaForm)` - Aggiorna elemento
- `deletePaperella(UUID)` - Elimina elemento
- `deletePaperellaAll()` - Elimina tutti gli elementi

### Modello Dati
**Paperella**:
- `id` (UUID, generato automaticamente)
- `nome` (String, max 50)
- `produttore` (String, max 50)
- `categoria` (String - salvato da Enum)
- `anno` (int, 1888-2100)

**Categoria** (Enum):
- Classiche
- Esotiche
- Natalizie
- Brandizzate

**PaperellaForm** (DTO con validazione):
- `nome` (@NotEmpty, @Size(max=50))
- `produttore` (@NotEmpty, @Size(max=50))
- `categoria` (@NotNull)
- `anno` (@Min(1888), @Max(2100))

## Template HTML

### ListaPaperelle.html
- Design responsive
- Gradient background (violet/purple)
- Tabella con hover effect
- Form di ricerca integrato
- Alert di successo con auto-dismiss
- Pulsanti azione inline
- JavaScript per conferme delete

### newPaperellaForm.html
- Form centrato
- Validazione client-side
- Messaggi di aiuto per ogni campo
- Gestione errori di validazione
- Categorie con emoji
- Pulsanti salva/annulla

### paperella-detail.html
- Layout card
- Visualizzazione elegante dei dettagli
- Codice in formato monospace
- Alert di successo auto-dismiss
- Pulsanti azione sufficienti

### paperella-edit.html
- Identico a newPaperellaForm ma per modifica
- Codice visualizzato ma non editabile
- Validazione identica
- Pulsante annulla reindirizza ai dettagli

## Validazione

### Client-side (HTML)
- `required` su campi obbligatori
- `maxlength` su nome/produttore
- `type="number"` con `min`/`max` per anno
- Messaggi di aiuto sotto i campi

### Server-side (Java)
- `@NotEmpty` per nome/produttore
- `@Size(max=50)` per lunghezza
- `@NotNull` per categoria
- `@Min(1888)` e `@Max(2100)` per anno
- BindingResult per gestire errori

## Interazione Utente

1. **Utente accede a `/`**
   - Visualizza lista/tabella se ci sono elementi
   - Visualizza messaggio se vuoto
   - Può cercare per nome
   - Può aggiungere nuovo elemento
   - Può svuotare catalogo

2. **Clic su "Aggiungi nuovo"**
   - Reindirizza a `/new`
   - Utente compila form
   - POST a `/new`
   - Se errori → rimane in form
   - Se successo → flash message "Aggiunta con successo!" e reindirizza a `/paperella/{id}`

3. **Clic su codice in tabella**
   - Reindirizza a `/paperella/{id}`
   - Visualizza dettagli
   - Flash message "Aggiunta con successo!" se nuovo
   - Può modifica/elimina/torna

4. **Clic su Modifica**
   - Reindirizza a `/paperella/edit/{id}`
   - Form pre-compilato
   - Modifica e salva
   - Flash message "Aggiornato con successo!"

5. **Clic su Elimina**
   - Conferma JavaScript
   - GET a `/paperella/delete/{id}`
   - Flash message "Eliminato con successo!"
   - Reindirizza a `/`

6. **Ricerca**
   - Digita testo nel form
   - Query string `?search=testo`
   - Filtra automaticamente
   - Pulsante "Resetta" per tornare a lista completa

## Note Tecniche

- **Thymeleaf**: Per rendering template
- **Spring Validation**: Per validazione server-side
- **ModelAttribute**: Per flash messages e dati aggiuntivi
- **JavaScript**: Per conferme e auto-dismiss alert
- **CSS**: Design moderno avec gradients e hover effects
- **UUID**: Per ID univoci elementi
- **JPA/Hibernate**: Per persistenza dati

## Emoji Utilizzate
- 📚 Catalogo
- ➕ Aggiungi
- 🗑️ Elimina
- ✏️ Modifica
- ⬅️ Torna
- ✅ Salva/Confirma
- ❌ Annulla
- 🦆 Classiche
- 🦜 Esotiche
- 🎄 Natalizie
- ⭐ Brandizzate
- 📝 Modifica Paperella
