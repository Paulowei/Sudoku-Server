package vertx.algorithms.Utilties ; 

import io.vertx.core.Future ;  
import io.vertx.core.Handler  ; 
import io.vertx.core.AsyncResult  ; 
import io.vertx.core.Promise ; 

import java.util.Set ; 
import java.util.Map ; 
import java.util.TreeSet  ; 

public class TaskScheduler{

    public static  <C> Future<Vector<C>> invert(Vector<Future<C>> initial){
        Iterator<Future<C>> sequence = initial.iterator() ; 
        Vector<C> voltage = new Vector<C>() ;     
        Map<Integer,C> capacitor = new TreeMap<Integer,C> () ;  
        Future<Vector<C>> inductor =   
        Future.future( 
            new Handler<Promise <Vector<C>>>(){   
            @Override 
            public void handle(Promise<Vector<C>> promise4){  
                Integer index = 0  ; 
            while(sequence.hasNext()){
                Future<C> temps = sequence.next() ;     
                index++  ; 
                final Integer delta  = index ; 
                Thread  phase = new Thread(){
                    @Override 
                    public void run(){
                        while (temps.isComplete()==false){
                            Map<Thread,StackTraceElement> mappy = Thread.getAllStackTraces() ; 
                        }  
                        capacitor.put(delta , temps.result) ; 
                        if (initial.size()==capacitor.size()){
                            Set<Map.Entry<Integer,C>> EntrySet = capacitor.entrySet() ; 
                            Iterator<Map.Entry<Integer,C>> sequenceC = EntrySet.iterator() ; 
                            while(sequenceC.hasNext()){
                                Map.Entry<Integer,C> entry = sequenceC.next ( ) ;  
                                voltage.addElement( entry.getValue() ) ;
                            }  
                            promise4.complete(voltage) ;
                        }
                    }
                } ; 
                phase.start () ;  
            }
        }} )  ;
    return inductor  ; 
    }   
    }