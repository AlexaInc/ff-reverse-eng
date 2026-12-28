package k6;

/* renamed from: k6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC2676b {
    public static int a(int i9) {
        if (i9 == 0) {
            return 0;
        }
        if (i9 == 90) {
            return 1;
        }
        if (i9 == 180) {
            return 2;
        }
        if (i9 == 270) {
            return 3;
        }
        throw new java.lang.IllegalArgumentException("Invalid rotation: " + i9);
    }

    public static void b(android.graphics.Point[] pointArr, android.graphics.Matrix matrix) {
        int length = pointArr.length;
        float[] fArr = new float[length + length];
        for (int i9 = 0; i9 < pointArr.length; i9++) {
            android.graphics.Point point = pointArr[i9];
            int i10 = i9 + i9;
            fArr[i10] = point.x;
            fArr[i10 + 1] = point.y;
        }
        matrix.mapPoints(fArr);
        for (int i11 = 0; i11 < pointArr.length; i11++) {
            int i12 = i11 + i11;
            pointArr[i11].set((int) fArr[i12], (int) fArr[i12 + 1]);
        }
    }

    public static void c(android.graphics.Rect rect, android.graphics.Matrix matrix) {
        android.graphics.RectF rectF = new android.graphics.RectF(rect);
        matrix.mapRect(rectF);
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
