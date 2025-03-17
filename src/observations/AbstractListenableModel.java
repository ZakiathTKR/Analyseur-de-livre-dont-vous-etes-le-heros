package observations;

import java.util.*;

public abstract class AbstractListenableModel implements ListenableModel{
    private List<ListenerModel> listOfListeners = new ArrayList<>(); 

    @Override
    public void addListener(ListenerModel e){
        listOfListeners.add(e); 
    }

    @Override
    public void removeListener(ListenerModel e){
        listOfListeners.remove(e);
    }

    @Override
    public void fireChangement(){
        for(ListenerModel listener : listOfListeners){
            listener.updateModel();
        }
    }
    
}
