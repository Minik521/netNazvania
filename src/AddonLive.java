import java.util.Random;

public class AddonLive {

    private String image = "\u2764\uFE0F";
    private final int x, y;
    private int newLives;
    Random r = new Random();

    AddonLive(int sizeBoard){
        this.y = r.nextInt(sizeBoard - 1);
        this.x = r.nextInt(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public boolean conflictPerson(int perX, int perY){
        return perY - 1 == this.y && perX - 1 == this.x;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getNewLive(int currentLives) {
        newLives = currentLives + 1;
        System.out.println("ВЫ получили дополнительную жизнь!");
        return newLives;
    }
}
