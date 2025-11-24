package cf.sqlskid.game.gfx;

import java.awt.image.BufferedImage;

public class Assets
{
    public static SpriteSheet spriteSheet = new SpriteSheet("sheet.png");

    public static BufferedImage grass = spriteSheet.crop(0,0, 32, 32);
    public static BufferedImage dirt = spriteSheet.crop(32, 0, 32, 32);
    public static BufferedImage stone = spriteSheet.crop(64, 0, 32, 32);
    public static BufferedImage diamondFront1 = spriteSheet.crop(0, 32, 32, 32);
    public static BufferedImage diamondFront2 = spriteSheet.crop(32, 32, 32, 32);
    public static BufferedImage diamondBack2 = spriteSheet.crop(64, 32, 32, 32);
    public static BufferedImage diamondBack1 = spriteSheet.crop(96, 32, 32, 32);
    public static BufferedImage diamondLeft1 = spriteSheet.crop(128, 32, 32, 32);
    public static BufferedImage diamondLeft2 = spriteSheet.crop(160, 32, 32, 32);
    public static BufferedImage diamondRight1 = spriteSheet.crop(192, 32, 32, 32);
    public static BufferedImage diamondRight2 = spriteSheet.crop(224, 32, 32, 32);
    public static BufferedImage ironOre = spriteSheet.crop(0, 64, 32, 32);
    public static BufferedImage fishingSpot = spriteSheet.crop(32, 128, 32, 32);
    public static BufferedImage ironPickaxe = spriteSheet.crop(0, 96, 32, 32);
    public static BufferedImage ironOreItem = spriteSheet.crop(0, 128, 32, 32);
    public static BufferedImage inventoryIcon = spriteSheet.crop(0,160,32,32);
    public static BufferedImage logoutIcon = spriteSheet.crop(32,160,32,32);
    public static BufferedImage statsIcon = spriteSheet.crop(64,160,32,32);
    public static BufferedImage settingsIcon = spriteSheet.crop(96,160,32,32);
    public static BufferedImage goldBlock = spriteSheet.crop(96, 0, 32, 32);
    public static BufferedImage ironBlock = spriteSheet.crop(128, 0, 32, 32);
    public static BufferedImage plank = spriteSheet.crop(160, 0, 32, 32);
    public static BufferedImage coins = spriteSheet.crop(0,192,32,32);
    public static BufferedImage duke = spriteSheet.crop(0, 224,32,32);
    public static BufferedImage sheriffHat = spriteSheet.crop(32,192,32,32);
    public static BufferedImage sheriffHatC = spriteSheet.crop(0,256,32,32);
    public static BufferedImage sheriffHatBackwardsC = spriteSheet.crop(32,256,32,32);
    public static BufferedImage topHat = spriteSheet.crop(64,192,32,32);
    public static BufferedImage topHatC = spriteSheet.crop(64,256,32,32);;
    public static BufferedImage water = spriteSheet.crop(192,0,32,32);
    public static BufferedImage fishingRod = spriteSheet.crop(32, 96, 32, 32);
    public static BufferedImage rawFish = spriteSheet.crop(64, 96, 32, 32);
    public static BufferedImage gravel = spriteSheet.crop(224,0,32,32);
    public static BufferedImage portal = spriteSheet.crop(32, 64, 32, 32);
    public static BufferedImage flowers = spriteSheet.crop(64, 64, 32, 32);
    public static BufferedImage daniel = spriteSheet.crop(32, 224,32,32);
    public static BufferedImage rat = spriteSheet.crop(64, 224,32,32);
    public static BufferedImage constructionHat = spriteSheet.crop(96, 96, 32, 32);
    public static BufferedImage constructionHatW = spriteSheet.crop(96, 256, 32, 32);
    
}
