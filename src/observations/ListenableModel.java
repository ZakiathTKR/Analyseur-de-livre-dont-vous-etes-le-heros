package observations;


/**
 * ListenableModel est une interface qui contient des méthodes permettant de gerer les etats des ecouteurs. 
 * 
 * void fireChangement() permet de notifier les écouteurs à chaque changements. 
 */
public interface ListenableModel {
    public void addListener(ListenerModel e); 
    public void removeListener(ListenerModel e);
    public void fireChangement(); 
}
