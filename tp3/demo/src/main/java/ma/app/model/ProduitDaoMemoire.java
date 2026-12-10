package ma.app.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class ProduitDaoMemoire implements ProduitDao{
    private final Map<Long,Produit> produits=new ConcurrentHashMap<>();
    private final AtomicLong sequence=new AtomicLong(0);
    public ProduitDaoMemoire(){
        save(new Produit(null,"laptop","dell xps 13",new BigDecimal("9500.00"),5));
        save(new Produit(null,"Souris","logitech mx Master",new BigDecimal("650.00"),20));
        
    }
    public void save(Produit p){
        if(p.getId()==null){
            p.setId(sequence.incrementAndGet());
        }
        produits.put(p.getId(),p);
    }
    public void delete(Long id){
        produits.remove(id);
    }
    public List<Produit> findAll(){
        List<Produit> list=new ArrayList<>(produits.values());
        list.sort(Comparator.comparing(Produit::getId));
        return list;
    }
    @Override
    public List<Produit> trouverTous() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'trouverTous'");
    }
    @Override
    public List<Produit> rechercher(String motCle, String tri) {
       List<Produit> resultat=produits.values().stream().filter(
        p->motCle==null || motCle.isEmpty()||
         p.getNom().toLowerCase().contains(motCle.toLowerCase()) ||
         (p.getDescription()!=null && p.getDescription().toLowerCase().contains(motCle.toLowerCase()))
       ).collect(Collectors.toList());
       String criTri=(tri==null||tri.isEmpty())?"nom":tri;
       Comparator<Produit> comparator;
       switch(criTri){
        case "prix":
            comparator=Comparator.comparing(Produit::getPrix);
            break;
        case "stock":
            comparator=Comparator.comparingInt(Produit::getStock);
            break;
        case "nom":
        default:
            comparator=Comparator.comparing(Produit::getNom);
            break;
    }
        return null;
    
    
}
