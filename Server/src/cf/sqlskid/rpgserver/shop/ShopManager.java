package cf.sqlskid.rpgserver.shop;

public class ShopManager {

    public Shop[] shops = new Shop[255];

    public ShopManager(){
        shops[0] = new TempShop();


    }

}
