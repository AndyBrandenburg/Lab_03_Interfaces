import java.util.ArrayList;
import java.awt.Rectangle;

public class BigRectLister {

    public static void main(String[] args){

        ArrayList<Rectangle> rectangles = new ArrayList<>();

        rectangles.add(new Rectangle(1,1));
        rectangles.add(new Rectangle(3,1));
        rectangles.add(new Rectangle(1,4));
        rectangles.add(new Rectangle(2,3));
        rectangles.add(new Rectangle(10,7));
        rectangles.add(new Rectangle(5,6));
        rectangles.add(new Rectangle(2,1));
        rectangles.add(new Rectangle(3,2));
        rectangles.add(new Rectangle(7,2));
        rectangles.add(new Rectangle(4,1));

        BigRectangleFilter bigRectangleFilter = new BigRectangleFilter();

        System.out.println("Rectangles with a perimeter greater than 10:");

        for (Rectangle r : rectangles){
            int perimeter = 2 * (r.width + r.height);
            if (bigRectangleFilter.accept(r)){
                System.out.println(r + ", Perimeter = " + perimeter);
            }
        }
    }
}
