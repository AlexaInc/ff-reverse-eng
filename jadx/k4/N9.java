package k4;

import android.graphics.Point;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class N9 {
    public static N9 f(Iterable iterable, int i5, int i6, float f5) {
        Iterator it = iterable.iterator();
        int i7 = 0;
        int i8 = i5;
        int i9 = i6;
        int i10 = 0;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            i8 = Math.min(i8, point.x);
            i9 = Math.min(i9, point.y);
            i7 = Math.max(i7, point.x);
            i10 = Math.max(i10, point.y);
        }
        float f6 = i5;
        float f7 = i6;
        return new L9((i8 + 0.0f) / f6, (i9 + 0.0f) / f7, (i7 + 0.0f) / f6, (i10 + 0.0f) / f7, 0.0f);
    }

    abstract float a();

    abstract float b();

    abstract float c();

    abstract float d();

    abstract float e();
}
