VALUES ('Sistema Gestionale REST', 50000.00);

INSERT INTO progetti (titolo, budget)
VALUES ('Migrazione Cloud', 120000.00);
INSERT INTO reparti (nome, descrizione, data_creazione)
VALUES ('Sviluppo Software', 'Dipartimento dedicato alla creazione di soluzioni IT', NOW());

INSERT INTO reparti (nome, descrizione, data_creazione)
VALUES ('Risorse Umane', 'Gestione del personale e recruiting', NOW());

-- Inserimento Dipendenti
-- Nota: reparto_id 1 corrisponde a Sviluppo Software, reparto_id 2 a Risorse Umane
INSERT INTO dipendenti (nome, cognome, email, ruolo, stipendio, data_assunzione, reparto_id)
VALUES ('Mario', 'Rossi', 'mario.rossi@industriatech.it', 'Senior Developer', 35000.00, '2023-01-15', 1);

INSERT INTO dipendenti (nome, cognome, email, ruolo, stipendio, data_assunzione, reparto_id)
VALUES ('Laura', 'Bianchi', 'laura.bianchi@industriatech.it', 'HR Specialist', 28000.00, '2023-05-10', 2);

-- Inserimento Progetti
INSERT INTO progetti (titolo, budget)
VALUES ('Sistema Gestionale REST', 50000.00);

INSERT INTO progetti (titolo, budget)
VALUES ('Migrazione Cloud', 120000.00);