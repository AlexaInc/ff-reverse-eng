package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f2321a = new java.lang.ThreadLocal();

    static class a {
        static boolean a(android.graphics.Paint paint, java.lang.String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(android.graphics.Paint paint, java.lang.String str) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return M.c.a.a(paint, str);
        }
        int length = str.length();
        if (length == 1 && java.lang.Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f9 = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i9 = 0;
            while (i9 < length) {
                int charCount = java.lang.Character.charCount(str.codePointAt(i9)) + i9;
                f9 += paint.measureText(str, i9, charCount);
                i9 = charCount;
            }
            if (measureText3 >= f9) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        V.c b9 = b();
        paint.getTextBounds("\udfffd", 0, 2, (android.graphics.Rect) b9.f4984a);
        paint.getTextBounds(str, 0, length, (android.graphics.Rect) b9.f4985b);
        return !((android.graphics.Rect) b9.f4984a).equals(b9.f4985b);
    }

    private static V.c b() {
        java.lang.ThreadLocal threadLocal = f2321a;
        V.c cVar = (V.c) threadLocal.get();
        if (cVar == null) {
            V.c cVar2 = new V.c(new android.graphics.Rect(), new android.graphics.Rect());
            threadLocal.set(cVar2);
            return cVar2;
        }
        ((android.graphics.Rect) cVar.f4984a).setEmpty();
        ((android.graphics.Rect) cVar.f4985b).setEmpty();
        return cVar;
    }
}
