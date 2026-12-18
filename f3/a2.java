package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends z1 {
    public a2(Point point, String str, int i10, Rectangle rectangle, int[] iArr) {
        super(point, str, i10, rectangle, iArr);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            String str = this.f11005b;
            if (i10 >= str.length()) {
                stringBuffer.append(']');
                stringBuffer.setCharAt(0, '[');
                return "  TextA\n    pos: " + this.f11004a + "\n    options: " + this.f11006c + "\n    bounds: " + this.d + "\n    string: " + str + "\n    widths: " + ((Object) stringBuffer);
            }
            stringBuffer.append(",");
            stringBuffer.append(this.f11007e[i10]);
            i10++;
        }
    }
}
