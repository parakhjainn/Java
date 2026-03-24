package state;
import domain.*;
import state.*;
import java.util.*;

public class DispenseState extends VendingMachineState {

    public DispenseState(VendingMachine machine, int code) throws Exception {
        System.out.println("Currently Vending machine is in DispenseState");
        dispenseProduct(machine, code);
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int code) throws Exception {
        System.out.println("Product has been dispensed");
        Item item = machine.getInventory().getItem(code);
        machine.getInventory().updateSoldOutItem(code);
        return item;
    }
}