package domain;
import java.util.*;
import domain.*;
import state.*;

public class VendingMachine {
    public VendingMachineState state;
    public List<Coin> coinList;
    public Inventory inventory;

    public VendingMachine() {
        this.state = new IdleState();
        coinList = new ArrayList<>();
        inventory = new Inventory(10);
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setState(VendingMachineState state) {
        this.state = state;
    }

    public VendingMachineState getState() {
        return state;
    }

    public List<Coin> getCoinList() {
        return coinList;
    }

    public void setCoinList(List<Coin> coinList) {
        this.coinList = coinList;
    }
}