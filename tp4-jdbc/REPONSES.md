# Reponses aux questions - TP 3 & TP 4

## TP 3

### Question 1 : forward vs sendRedirect lors de la connexion
- Echec de connexion (forward) : on reste sur la meme requete serveur (/login), l'URL ne change pas et on passe les attributs erreur et loginSaisi pour re-afficher login.jsp avec le login saisi.
- Connexion reussie (sendRedirect) : le serveur renvoie une redirection HTTP 302 vers /dashboard. Le navigateur fait une nouvelle requete GET, ce qui change l'URL et evite de renvoyer le formulaire POST si on actualise la page.

### Question 2 : Effet de F5 apres un ajout et pattern PRG
- (a) Avec un forward depuis doPost : F5 relance la derniere requete POST et ajoute le produit une deuxieme fois (doublon).
- (b) Avec un sendRedirect depuis doPost : F5 relance uniquement la requete GET /produits sans re-soumettre le formulaire.
- Ce pattern s'appelle PRG (Post / Redirect / Get).

### Question 3 : Protection XSS avec <script>alert('XSS')</script>
- Avec ${produit.nom} directement, le navigateur execute la balise <script> comme du code JavaScript (faille XSS).
- Avec <c:out value="${produit.nom}"/>, les caracteres speciaux sont echappes en entites HTML (&lt;script&gt;), donc le texte s'affiche normalement sans executer de script.

### Question 4 : Avantage de Filter et deux autres usages
- Avantage : centralise la verification de session dans AuthFilter au lieu de la repeter dans chaque servlet.
- Deux autres usages : forcer l'encodage UTF-8 et journaliser (logs) les requetes HTTP.

---

## TP 4

### Question 1 : Classes modifiees vs inchangees et interet du MVC / DAO
- Modifiees ou ajoutees : ProduitDao, ProduitDaoMemoire, ProduitDaoJdbc, FabriqueConnexion, DonneesException, ContrainteException, StockInsuffisantException, Vente, VenteDao, VenteDaoJdbc, AppInitListener, ProduitServlet, VenteServlet, list.jsp, web.xml, erreur-bd.jsp.
- Inchangees : AuthFilter, LoginServlet, LogoutServlet, DashboardServlet, login.jsp, dashboard.jsp, form.jsp.
- Interet : grace au MVC et a l'interface ProduitDao, on passe du stockage en memoire a MySQL sans reecrire les vues ni la logique HTTP des controleurs.

### Question 2 : Pourquoi ORDER BY ? est impossible, injection SQL et test ' OR '1'='1
- En JDBC, ? remplace une valeur litterale, pas un nom de colonne ni ASC/DESC.
- Pour eviter l'injection SQL sur le parametre tri, on utilise une liste blanche (switch) qui mappe vers des chaines SQL fixes.
- Avec ' OR '1'='1 dans le champ de recherche, LIKE ? traite toute la chaine comme un texte recherche dans nom, donc aucune injection SQL n'est executee.

### Question 3 : Transaction avec faute dans INSERT (ventes au lieu de vente)
- (a) Avec setAutoCommit(false) et rollback() : l'UPDATE du stock est annule, le stock ne change pas en base.
- (b) Sans setAutoCommit(false) : l'UPDATE du stock est valide immediatement et l'INSERT echoue ensuite, ce qui laisse le stock diminue sans vente enregistree.
- Conclusion : la transaction garantit que les deux operations reussissent ou echouent ensemble.

### Question 4 : Recopier prix_unitaire dans vente
- Le prix d'un produit peut changer plus tard. Stocker prix_unitaire dans vente garde le vrai prix paye au moment de la vente pour l'historique.
