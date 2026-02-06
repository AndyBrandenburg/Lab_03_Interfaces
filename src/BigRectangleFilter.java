import java.awt.*;

public class BigRectangleFilter implements Filter{

    @Override
    public boolean accept(Object x){

        if (!(x instanceof Rectangle)) {
            return false;
        }
        Rectangle r = (Rectangle) x;
        int perimeter = 2 * (r.width + r.height);
        return perimeter > 10;


    }
}
