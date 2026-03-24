package domain;
import domain.*;
import java.util.*;

public class Inventory {
    ItemShelf[] inventory = null;

    public Inventory(int itemCount) {
        inventory = new ItemShelf[itemCount];
        initialEmptyInventory();
    }

    public void initialEmptyInventory() {
        int startCode = 101;
        for(int i = 0; i < inventory.length; i++) {
            ItemShelf space = new ItemShelf();
            space.setCode(startCode);
            space.setSoldOut(false);
            inventory[i] = space;
            startCode++;
        }
    }

    public ItemShelf[] getInventory() {
        return inventory;
    }

    public void setInventory(ItemShelf[] inventory) {
        this.inventory = inventory;
    }

    public void addItem(Item item, int code) throws Exception {
        for (ItemShelf shelf : inventory) {
            if(shelf.getCode() == code) {
                if(shelf.isSoldOut()) {
                    shelf.setItem(item);
                    shelf.setSoldOut(false);
                }
            } else {
                throw new Exception("item already present");
            }
        }
    }

    public Item getItem(int code) throws Exception {
        for (ItemShelf shelf : inventory) {
            if(shelf.getCode() == code) {
                if(shelf.isSoldOut()) {
                    throw new Exception("item already sold out");
                }
            } else {
                return shelf.getItem();
            }
        }
        throw new Exception("Invalid code");
    }

    public void updateSoldOutItem(int code) {
        for (ItemShelf shelf : inventory) {
            if(shelf.getCode() == code) {
                shelf.setSoldOut(true);
            }
        }
    }

}