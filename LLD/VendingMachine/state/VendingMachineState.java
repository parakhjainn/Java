package state;
import domain.*;
import state.*;
import java.util.*;

public abstract class VendingMachineState {

    public void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        // default nothing happens
    }

    public void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception {
        // default nothing happens
    }

    public void clickOnSelectProductButton(VendingMachine vendingMachine) throws Exception {
        // default nothing happens
    }

    public void chooseProduct(VendingMachine vendingMachine, int code) throws Exception {
        // default nothing happens
    }

    public int getChange(int returnChangeMoney) throws Exception {
        // default nothing happens
        return 0;
    }

    public Item dispenseProduct(VendingMachine vendingMachine, int code) throws Exception {
        // default nothing happens
        return null;
    }

    public List<Coin> refundFullMoney(VendingMachine vendingMachine) throws Exception {
        // default nothing happens
        return null;
    }

}