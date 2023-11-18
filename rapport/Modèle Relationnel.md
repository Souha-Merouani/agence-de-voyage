## Modèle de Base de Données pour une Agence de Voyages

Ces scripts SQL définissent la structure de plusieurs tables liées entre elles pour une application de gestion de voyages.
Voici une description de chaque table :

### Table "client" :
* Cette table stocke des informations sur les clients de l'agence de voyages.
* Champs :
    * ***id :*** Identifiant unique du client (clé primaire).
    * ***adresse :*** Adresse du client.
    * ***email :*** Adresse e-mail du client.
    * ***nom :*** Nom du client.
    * ***numero_telephone :*** Numéro de téléphone du client.
    * ***prenom :*** Prénom du client.

```sql
CREATE TABLE client (
    id int8 NOT NULL AUTO_INCREMENT,
    adresse varchar(255) NOT NULL,
    email varchar(255) NOT NULL,
    nom varchar(255) NOT NULL,
    numero_telephone varchar(255) NOT NULL,
    prenom varchar(255) NOT NULL,
    CONSTRAINT client_pkey PRIMARY KEY (id)
);
```

### Table "employer" :
* Cette table stocke les informations sur les employés de l'agence de voyages.
* Champs :
    * ***id :*** Identifiant unique de l'employé (clé primaire).
    * ***etat :*** État de l'employé.
    * ***password :*** Mot de passe de l'employé.
    * ***role :*** Rôle de l'employé.
    * ***username :*** Nom d'utilisateur de l'employé.

```sql
CREATE TABLE employer (
    id int8 NOT NULL AUTO_INCREMENT,
    etat varchar(255) NOT NULL,
    password varchar(255) NOT NULL,
    role varchar(255) NOT NULL,
    username varchar(255) NOT NULL,
    CONSTRAINT employer_pkey PRIMARY KEY (id)
);
```

<div style="page-break-after: always;"></div>

### Table "destination" :
* Cette table contient des détails sur les destinations proposées pour les voyages.
* Champs :
    * ***id :*** Identifiant unique de la destination (clé primaire).
    * ***capacite :*** Capacité d'accueil de la destination.
    * ***date_debut :*** Date de début du voyage.
    * ***date_fin :*** Date de fin du voyage.
    * ***description :*** Description de la destination.
    * ***nom :*** Nom de la destination.
    * ***pays :*** Pays de la destination.
    * ***places_disponibles :*** Nombre de places disponibles.
    * ***prix_par_personne :*** Prix par personne pour le voyage.
    * ***region :*** Région de la destination.
    * ***type_voyage :*** Type de voyage.

```sql
CREATE TABLE destination (
    id int8 NOT NULL AUTO_INCREMENT,
    capacite int4 NOT NULL,
    date_debut date NOT NULL,
    date_fin date NOT NULL,
    description varchar(255) NOT NULL,
    nom varchar(255) NOT NULL,
    pays varchar(255) NOT NULL,
    places_disponibles int4 NOT NULL,
    prix_par_personne float8 NOT NULL,
    region varchar(255) NOT NULL,
    type_voyage varchar(255) NOT NULL,
    CONSTRAINT destination_pkey PRIMARY KEY (id)
);
```

### Table "destination_images" :
* Cette table associe des images aux destinations.
* Champs :
    * ***destination_id :*** Identifiant de la destination auquel l'image est associée (clé étrangère faisant référence à la table "destination").
    * ***image :*** Chemin de l'image associée.

```sql
CREATE TABLE destination_images (
    destination_id int8 NOT NULL,
    image varchar(255) NOT NULL,
    CONSTRAINT fk_destination FOREIGN KEY (destination_id) REFERENCES destination(id)
);
```

<div style="page-break-after: always;"></div>

### Table "voyage" :
* Cette table enregistre les détails des voyages réservés par les clients.
* Champs :
    * ***id :*** Identifiant unique du voyage (clé primaire).
    * ***date_depart :*** Date de départ du voyage.
    * ***date_retour :*** Date de retour du voyage.
    * ***nombre_personnes :*** Nombre de personnes participant au voyage.
    * ***totalapayer :*** Montant total à payer pour le voyage.
    * ***client_id :*** Identifiant du client associé au voyage (clé étrangère faisant référence à la table "client").
    * ***destination_id :*** Identifiant de la destination associée au voyage (clé étrangère faisant référence à la table "destination").

```sql
CREATE TABLE voyage (
                        id int8 NOT NULL AUTO_INCREMENT,
                        date_depart date NOT NULL,
                        date_retour date NOT NULL,
                        nombre_personnes int4 NOT NULL,
                        totalapayer float8 NOT NULL,
                        client_id int8 NULL,
                        destination_id int8 NULL,
                        CONSTRAINT voyage_pkey PRIMARY KEY (id),
                        CONSTRAINT fk_client FOREIGN KEY (client_id) REFERENCES client(id),
                        CONSTRAINT fk_destination FOREIGN KEY (destination_id) REFERENCES destination(id)
);
```
 
Ces tables offrent une base solide pour la gestion des clients, des employés, des destinations et des voyages au sein de l'agence de voyages. Les clés étrangères établissent des liens entre les différentes entités, permettant une organisation structurée des données.