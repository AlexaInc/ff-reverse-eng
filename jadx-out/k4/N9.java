package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class N9 {
    public static k4.N9 f(java.lang.Iterable iterable, int i9, int i10, float f9) {
        java.util.Iterator it = iterable.iterator();
        int i11 = 0;
        int i12 = i9;
        int i13 = i10;
        int i14 = 0;
        while (it.hasNext()) {
            android.graphics.Point point = (android.graphics.Point) it.next();
            i12 = java.lang.Math.min(i12, point.x);
            i13 = java.lang.Math.min(i13, point.y);
            i11 = java.lang.Math.max(i11, point.x);
            i14 = java.lang.Math.max(i14, point.y);
        }
        float f10 = i9;
        float f11 = i10;
        return new k4.L9((i12 + 0.0f) / f10, (i13 + 0.0f) / f11, (i11 + 0.0f) / f10, (i14 + 0.0f) / f11, 0.0f);
    }

    abstract float a();

    abstract float b();

    abstract float c();

    abstract float d();

    abstract float e();
}
