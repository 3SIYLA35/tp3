package ma.app.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ProduitDAO{
    private final Map<Long,Produit> produits=new ConcurrentHashMap<>();
    private final AtomicLong sequence=new AtomicLong(0);
    public ProduitDAO(){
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
    public Produit findById(Long id){
        return produits.get(id);
    }
    public List<Produit> findAll(){
        List<Produit> list=new ArrayList<>(produits.values());
        list.sort(Comparator.comparing(Produit::getId));
        return list;
    }
}
