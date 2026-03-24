package state;
import domain.*;
import state.*;
import java.util.*;

public class HasMoneyState extends VendingMachineState{

    public HasMoneyState() {
        System.out.println("Currently vending machine is in HasMoneyState");
    }

    @Override
    public void clickOnSelectProductButton(VendingMachine machine) {
        machine.setState(new SelectionState());
    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) {
        System.out.println("accepting the coin " + coin.value);
        machine.getCoinList().add(coin);
    }

}