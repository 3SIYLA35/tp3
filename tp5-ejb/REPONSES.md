# Reponses aux questions - TP 5

## Question 1 : new CatalogueService() au lieu de @EJB
- Si on fait new CatalogueService(), l'objet est cree hors du conteneur EJB : les champs annotes @Inject (produitDao, venteDao) restent null, les transactions JTA ne sont pas gerees par le conteneur et le cycle de vie EJB n'est pas actif (NullPointerException).

## Question 2 : Comparaison VenteDaoJdbc.vendre (TP 4) vs VenteService.vendre (TP 5)
- Dans VenteDaoJdbc (TP 4), setAutoCommit(false), commit() et rollback() etaient ecrits manuellement dans le DAO. Dans VenteService (TP 5), les transactions sont declaratives et gerees automatiquement par le conteneur EJB/JTA.
- Meme si chaque DAO ouvre sa propre connexion depuis la DataSource JTA (jdbc/boutique), le gestionnaire de transactions JTA du serveur rattache ces connexions a la meme transaction globale en cours.

## Question 3 : Retirer @ApplicationException ou utiliser une exception verifiee non annotee
- Si @ApplicationException est retire d'une RuntimeException (comme RegleMetierException), le conteneur EJB la traite comme une exception systeme et la servlet recoit EJBException (en marquant la transaction pour rollback).
- Si StockInsuffisantException etait une exception verifiee (extends Exception) sans @ApplicationException, le conteneur EJB ne ferait pas de rollback automatique : les produits deja traites dans la boucle de commande resteraient modifies en base (incoherence de stock).

## Question 4 : Pourquoi ne pas injecter PanierService avec @EJB dans un champ de PanierServlet ?
- Une instance de Servlet est partagee entre plusieurs requetes et utilisateurs : injecter un @Stateful directement dans un champ de servlet melangerait l'etat des paniers entre utilisateurs.
- Il faut un bean @Stateful par utilisateur, recupere via JNDI (java:module/PanierService) et stocke dans la session HTTP (avec deux navigateurs differents, chaque session possede son propre panier independant).
