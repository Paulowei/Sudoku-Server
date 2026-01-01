package  vertx.algorithms ;  

import java.util.Set  ; 
import java.util.TreeSet  ; 
import java.util.HashSet  ; 

public class Collection{


    public String CollectionId ; 
    public Set<String> PuzzleId ; 
    
    public Collection(String prior){
        CollectionId = new String(prior) ; 
        PuzzleId = new TreeSet<String>() ; 
    }

    public Set<String> RetrieveElements(){
        Set<String> clone = new TreeSet<String>(PuzzleId) ; 
        return clone ; 
    }
}