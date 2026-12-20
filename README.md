# Activité pratique : Héritage, redéfinition, classes abstraites, interfaces et polymorphisme

Module **Java avancé et UML** (Master II-BDCC, ENSET 2026-2027) — Pr. Abdelmajid BOUSSELHAM.

Chaque exercice de l'énoncé (`TP_héritage.pdf`) est dans son propre package. L'énoncé ne contient pas d'exercice 2.

| Package | Notion | Classes | Programme principal |
|---|---|---|---|
| `exercice1` | Héritage, redéfinition de `toString()` | `Personne`, `Adherent`, `Auteur`, `Livre` | `Application` |
| `exercice3` | Héritage, redéfinition de méthodes | `Vehicule`, `Voiture`, `Moto`, `Avion` | `Application` |
| `exercice4` | Classe abstraite | `Employe`, `Ingenieur` (+15 %), `Manager` (+20 %) | `Application` |
| `exercice5` | Classe abstraite | `Figure`, `Cercle`, `Rectangle`, `Triangle` | `Application` |
| `exercice6` | Interface | `Empruntable`, `Livre`, `DVD`, `Utilisateur` | `GestionBibliothequeApp` |
| `exercice7` | Polymorphisme | `Paiement`, `CarteCredit`, `PayPal`, `Commande` | `GestionPaiementApp` |

Remarques :
- Exercice 4 : la méthode s'appelle `calculerSalaire()` (l'énoncé écrit `calculerSalire()`, une coquille).
- Exercice 5 : la classe `Triangle`, citée en exemple dans l'énoncé, est ajoutée (aire calculée avec la formule de Héron).
- Exercice 7 : un numéro de transaction (`TX-0001`…) est généré automatiquement pour chaque paiement.

## Compiler et exécuter

Ouvrir le dossier dans IntelliJ IDEA (dossier source : `src`) et lancer chaque classe principale, ou en ligne de commande :

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out exercice1.Application
java -cp out exercice3.Application
java -cp out exercice4.Application
java -cp out exercice5.Application
java -cp out exercice6.GestionBibliothequeApp
java -cp out exercice7.GestionPaiementApp
```

## Exemples de résultats

```
=== Exercice 4 : Salaires ===
Ingénieur [Nom : Bennani, Prénom : Youssef, ..., Salaire de base : 15000.0 DH, Salaire calculé : 17250.0 DH, Spécialité : Big Data]
Manager [Nom : El Idrissi, Prénom : Khadija, ..., Salaire de base : 20000.0 DH, Salaire calculé : 24000.0 DH, Service : Développement]

=== Exercice 5 : Figures géométriques ===
Cercle : aire = 28.27, périmètre = 18.85
Rectangle : aire = 10.00, périmètre = 14.00
Triangle : aire = 6.00, périmètre = 12.00

=== Exercice 7 : Polymorphisme ===
Commande CMD-001 -> [TX-0001] Paiement de 1250.0 DH par carte de crédit (**** **** **** 1111, Hamza Tazi) : accepté.
Commande CMD-002 -> [TX-0002] Paiement de 349.9 DH via PayPal (compte hamza.tazi@gmail.com) : accepté.
```
