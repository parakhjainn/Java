import java.util.*;
import domain.*;
import state.*;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();

        try {
            System.out.println("|");
            System.out.println("Filling up the inventory");
            System.out.println("|");

            fillUpInventory(machine);
            displayInventory(machine);

            System.out.println("|");
            System.out.println("Clicking on insert coin button");
            System.out.println("|");

            VendingMachineState vendingMachineState = machine.getState();
            vendingMachineState.clickOnInsertCoinButton(machine);

            vendingMachineState = machine.getState();
            vendingMachineState.insertCoin(machine, Coin.NICKEL);
            vendingMachineState.insertCoin(machine, Coin.QUARTER);

            System.out.println("|");
            System.out.println("Clicking on select product button");
            System.out.println("|");

            vendingMachineState.clickOnSelectProductButton(machine);

            vendingMachineState = machine.getState();
            vendingMachineState.chooseProduct(machine, 102);

            displayInventory(machine);

        } catch (Exception e) {
            //
        }
    }

    public static void fillUpInventory(VendingMachine machine) {
        ItemShelf[] slots = machine.getInventory().getInventory();
        for(int i = 0; i < slots.length; i++) {
            Item item = new Item();
            if(i >= 0 && i < 3) {
                item.setPrice(12);
                item.setType(ItemType.COKE);
            } else if (i >= 3 && i < 5) {
                item.setPrice(9);
                item.setType(ItemType.PEPSI);
            } else if (i >= 5 && i < 7) {
                item.setPrice(13);
                item.setType(ItemType.JUICE);
            } else {
                item.setPrice(7);
                item.setType(ItemType.SODA);
            }
            slots[i].setItem(item);
            slots[i].setSoldOut(false);
        }
    }

    public static void displayInventory(VendingMachine machine) {
        ItemShelf[] slots = machine.getInventory().getInventory();
        System.out.println("---------------------------------");
        for(int i = 0; i < slots.length; i++) {
            System.out.println("CodeNumber " + slots[i].getCode() + " " +
                    "Item " + slots[i].getItem().getType().name() + " " +
                    "Price " + slots[i].getItem().getPrice() + " " +
                    "isAvailable " + !slots[i].isSoldOut());
        }
        System.out.println("---------------------------------");
    }
}