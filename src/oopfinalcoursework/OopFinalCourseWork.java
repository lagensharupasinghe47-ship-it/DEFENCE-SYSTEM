/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopfinalcoursework;

import java.util.ArrayList;

/**
 *
 * @author lagen
 */
interface Defence {   

    public void updateButtons();

    public void getMsgMain(String msg);

    public void areaClear(boolean clear);

    public void setPosition(int position);

}

class DefenceObserverinterface implements Defence {

    private int position;

    private final ArrayList<DefenceObserver> observerList = new ArrayList<>();

    public void addDefenceObserver(DefenceObserver ob) {
        observerList.add(ob);
    }

    @Override
    public void updateButtons() {
        for (DefenceObserver defenceObserver : observerList) {
            
        }
    }

    @Override
    public void getMsgMain(String msg) {
        for (DefenceObserver defenceObserver : observerList) {
            defenceObserver.getMsgMain(msg);
        }
    }

    @Override
    public void areaClear(boolean clear) {
        for (DefenceObserver defenceObserver : observerList) {
            defenceObserver.areaClearLabel(clear);
        }
    }

    @Override
    public void setPosition(int position) {
        if (this.position != position) {
            this.position = position;
            notifyDefence();
        }
    }

    public void notifyDefence() {
        for (DefenceObserver ob : observerList) {
            ob.update(position);
            updateButtons();
        }
    }
    
}
public class OopFinalCourseWork {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DefenceObserverinterface defenceObserverinterface = new DefenceObserverinterface();
        
        defenceObserverinterface.addDefenceObserver(new Tank());
        
        defenceObserverinterface.addDefenceObserver(new Submarine());

        defenceObserverinterface.addDefenceObserver(new Helicopter());

        new MainController(defenceObserverinterface).setVisible(true);
    }
}
