package state;
import domain.*;
import state.*;
import java.util.*;

public class SelectionState extends VendingMachineState {

    public SelectionState() {
        System.out.println("Currently vending machine is in SelectionState");
    }

    @Override
    public void chooseProduct(VendingMachine machine, int code) throws Exception {
        // 1. get item of this code
        Item item = machine.getInventory().getItem(code);

        // 2. calculate total money
        int paidByUser = 0;
        for(Coin coin : machine.getCoinList()) {
            paidByUser += coin.value;
        }

        if(paidByUser < item.getPrice()) {
            System.out.println("amount is insufficient for the product, so refunding the full amount");
            refundMoney(machine);
            throw new Exception("Insufficient amount");
        } else {

            if (paidByUser > item.getPrice()) {
                getChange(paidByUser - item.getPrice());
            }
            machine.setState(new DispenseState(machine, code));
        }
    }

    @Override
    public int getChange(int extraMoney) {
        System.out.println("Returning extra money paid by user " + extraMoney);
        return extraMoney;
    }

    public List<Coin> refundMoney(VendingMachine machine) {
        System.out.println("refunding the full money");
        machine.setState(new IdleState(machine));
        return machine.getCoinList();
    }
}