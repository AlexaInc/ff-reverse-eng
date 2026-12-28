package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f2023a = new java.lang.ThreadLocal();

    public static android.content.res.ColorStateList a(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme) {
        int next;
        android.util.AttributeSet asAttributeSet = android.util.Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, asAttributeSet, theme);
        }
        throw new org.xmlpull.v1.XmlPullParserException("No start tag found");
    }

    public static android.content.res.ColorStateList b(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        java.lang.String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new org.xmlpull.v1.XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static android.util.TypedValue c() {
        java.lang.ThreadLocal threadLocal = f2023a;
        android.util.TypedValue typedValue = (android.util.TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        android.util.TypedValue typedValue2 = new android.util.TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static android.content.res.ColorStateList d(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        try {
            return a(resources, resources.getXml(i9), theme);
        } catch (java.lang.Exception e9) {
            android.util.Log.e("CSLCompat", "Failed to inflate ColorStateList.", e9);
            return null;
        }
    }

    private static android.content.res.ColorStateList e(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        int depth;
        int color;
        android.content.res.Resources resources2 = resources;
        int i9 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArr2 = new int[20];
        int i10 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i9 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                android.content.res.TypedArray h9 = h(resources2, theme, attributeSet, J.d.f1745b);
                int resourceId = h9.getResourceId(J.d.f1746c, -1);
                if (resourceId == -1 || f(resources2, resourceId)) {
                    color = h9.getColor(J.d.f1746c, -65281);
                } else {
                    try {
                        color = a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (java.lang.Exception unused) {
                        color = h9.getColor(J.d.f1746c, -65281);
                    }
                }
                float f9 = 1.0f;
                if (h9.hasValue(J.d.f1747d)) {
                    f9 = h9.getFloat(J.d.f1747d, 1.0f);
                } else if (h9.hasValue(J.d.f1749f)) {
                    f9 = h9.getFloat(J.d.f1749f, 1.0f);
                }
                float f10 = (android.os.Build.VERSION.SDK_INT < 31 || !h9.hasValue(J.d.f1748e)) ? h9.getFloat(J.d.f1750g, -1.0f) : h9.getFloat(J.d.f1748e, -1.0f);
                h9.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != J.a.f1676a && attributeNameResource != J.a.f1677b) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                int[] trimStateSet = android.util.StateSet.trimStateSet(iArr3, i11);
                iArr2 = L.g.a(iArr2, i10, g(color, f9, f10));
                iArr = (int[][]) L.g.b(iArr, i10, trimStateSet);
                i10++;
            }
            i9 = 1;
            resources2 = resources;
        }
        int[] iArr4 = new int[i10];
        int[][] iArr5 = new int[i10][];
        java.lang.System.arraycopy(iArr2, 0, iArr4, 0, i10);
        java.lang.System.arraycopy(iArr, 0, iArr5, 0, i10);
        return new android.content.res.ColorStateList(iArr5, iArr4);
    }

    private static boolean f(android.content.res.Resources resources, int i9) {
        android.util.TypedValue c9 = c();
        resources.getValue(i9, c9, true);
        int i10 = c9.type;
        return i10 >= 28 && i10 <= 31;
    }

    private static int g(int i9, float f9, float f10) {
        boolean z9 = f10 >= 0.0f && f10 <= 100.0f;
        if (f9 == 1.0f && !z9) {
            return i9;
        }
        int b9 = P.a.b((int) ((android.graphics.Color.alpha(i9) * f9) + 0.5f), 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        if (z9) {
            L.a c9 = L.a.c(i9);
            i9 = L.a.m(c9.j(), c9.i(), f10);
        }
        return (i9 & 16777215) | (b9 << 24);
    }

    private static android.content.res.TypedArray h(android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
