package L;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class f {
    private static L.f.a a(L.f.a aVar, int i9, int i10, boolean z9, int i11) {
        return aVar != null ? aVar : z9 ? new L.f.a(i9, i11, i10) : new L.f.a(i9, i10);
    }

    static android.graphics.Shader b(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        java.lang.String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new org.xmlpull.v1.XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, J.d.f1728B);
        float j9 = L.k.j(s9, xmlPullParser, "startX", J.d.f1737K, 0.0f);
        float j10 = L.k.j(s9, xmlPullParser, "startY", J.d.f1738L, 0.0f);
        float j11 = L.k.j(s9, xmlPullParser, "endX", J.d.f1739M, 0.0f);
        float j12 = L.k.j(s9, xmlPullParser, "endY", J.d.f1740N, 0.0f);
        float j13 = L.k.j(s9, xmlPullParser, "centerX", J.d.f1732F, 0.0f);
        float j14 = L.k.j(s9, xmlPullParser, "centerY", J.d.f1733G, 0.0f);
        int k9 = L.k.k(s9, xmlPullParser, "type", J.d.f1731E, 0);
        int f9 = L.k.f(s9, xmlPullParser, "startColor", J.d.f1729C, 0);
        boolean r9 = L.k.r(xmlPullParser, "centerColor");
        int f10 = L.k.f(s9, xmlPullParser, "centerColor", J.d.f1736J, 0);
        int f11 = L.k.f(s9, xmlPullParser, "endColor", J.d.f1730D, 0);
        int k10 = L.k.k(s9, xmlPullParser, "tileMode", J.d.f1735I, 0);
        float j15 = L.k.j(s9, xmlPullParser, "gradientRadius", J.d.f1734H, 0.0f);
        s9.recycle();
        L.f.a a9 = a(c(resources, xmlPullParser, attributeSet, theme), f9, f11, r9, f10);
        if (k9 != 1) {
            return k9 != 2 ? new android.graphics.LinearGradient(j9, j10, j11, j12, a9.f2039a, a9.f2040b, d(k10)) : new android.graphics.SweepGradient(j13, j14, a9.f2039a, a9.f2040b);
        }
        if (j15 > 0.0f) {
            return new android.graphics.RadialGradient(j13, j14, j15, a9.f2039a, a9.f2040b, d(k10));
        }
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static L.f.a c(android.content.res.Resources r8, org.xmlpull.v1.XmlPullParser r9, android.util.AttributeSet r10, android.content.res.Resources.Theme r11) {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r9.next()
            if (r3 == r1) goto L85
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L85
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = J.d.f1741O
            android.content.res.TypedArray r3 = L.k.s(r8, r11, r10, r3)
            int r5 = J.d.f1742P
            boolean r5 = r3.hasValue(r5)
            int r6 = J.d.f1743Q
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L6a
            if (r6 == 0) goto L6a
            int r5 = J.d.f1742P
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = J.d.f1743Q
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L6a:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r10.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L85:
            int r8 = r4.size()
            if (r8 <= 0) goto L91
            L.f$a r8 = new L.f$a
            r8.<init>(r4, r2)
            return r8
        L91:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: L.f.c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):L.f$a");
    }

    private static android.graphics.Shader.TileMode d(int i9) {
        return i9 != 1 ? i9 != 2 ? android.graphics.Shader.TileMode.CLAMP : android.graphics.Shader.TileMode.MIRROR : android.graphics.Shader.TileMode.REPEAT;
    }

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int[] f2039a;

        /* renamed from: b, reason: collision with root package name */
        final float[] f2040b;

        a(java.util.List list, java.util.List list2) {
            int size = list.size();
            this.f2039a = new int[size];
            this.f2040b = new float[size];
            for (int i9 = 0; i9 < size; i9++) {
                this.f2039a[i9] = ((java.lang.Integer) list.get(i9)).intValue();
                this.f2040b[i9] = ((java.lang.Float) list2.get(i9)).floatValue();
            }
        }

        a(int i9, int i10) {
            this.f2039a = new int[]{i9, i10};
            this.f2040b = new float[]{0.0f, 1.0f};
        }

        a(int i9, int i10, int i11) {
            this.f2039a = new int[]{i9, i10, i11};
            this.f2040b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
