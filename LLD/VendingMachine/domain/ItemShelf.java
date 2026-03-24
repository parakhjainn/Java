package domain;
import domain.*;
import java.util.*;

public class ItemShelf {
    Item item;
    int code;
    boolean isSoldOut;

//    public ItemShelf(Item item, int code, boolean isSoldOut) {
//        this.item = item;
//        this.code = code;
//        this.isSoldOut = false;
//    }

    public int getCode() {
        return code;
    }

    public Item getItem() {
        return item;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public boolean isSoldOut() {
        return isSoldOut;
    }

    public void setSoldOut(boolean soldOut) {
        isSoldOut = soldOut;
    }
}