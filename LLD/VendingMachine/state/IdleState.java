package state;
import domain.*;
import state.*;
import java.util.*;

public class IdleState extends VendingMachineState {

    public IdleState() {
        System.out.println("Currently vending machine is in IdleState");
    }

    public IdleState(VendingMachine machine) {
        System.out.println("Currently Vending machine is in IdleState");
        machine.setCoinList(new ArrayList<>());
    }

    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) {
        machine.setState(new HasMoneyState());
    }

}