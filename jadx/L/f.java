package L;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class f {
    private static a a(a aVar, int i5, int i6, boolean z5, int i7) {
        return aVar != null ? aVar : z5 ? new a(i5, i7, i6) : new a(i5, i6);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray s5 = k.s(resources, theme, attributeSet, J.d.f1021B);
        float j5 = k.j(s5, xmlPullParser, "startX", J.d.f1030K, 0.0f);
        float j6 = k.j(s5, xmlPullParser, "startY", J.d.f1031L, 0.0f);
        float j7 = k.j(s5, xmlPullParser, "endX", J.d.f1032M, 0.0f);
        float j8 = k.j(s5, xmlPullParser, "endY", J.d.f1033N, 0.0f);
        float j9 = k.j(s5, xmlPullParser, "centerX", J.d.f1025F, 0.0f);
        float j10 = k.j(s5, xmlPullParser, "centerY", J.d.f1026G, 0.0f);
        int k5 = k.k(s5, xmlPullParser, "type", J.d.f1024E, 0);
        int f5 = k.f(s5, xmlPullParser, "startColor", J.d.f1022C, 0);
        boolean r5 = k.r(xmlPullParser, "centerColor");
        int f6 = k.f(s5, xmlPullParser, "centerColor", J.d.f1029J, 0);
        int f7 = k.f(s5, xmlPullParser, "endColor", J.d.f1023D, 0);
        int k6 = k.k(s5, xmlPullParser, "tileMode", J.d.f1028I, 0);
        float j11 = k.j(s5, xmlPullParser, "gradientRadius", J.d.f1027H, 0.0f);
        s5.recycle();
        a a5 = a(c(resources, xmlPullParser, attributeSet, theme), f5, f7, r5, f6);
        if (k5 != 1) {
            return k5 != 2 ? new LinearGradient(j5, j6, j7, j8, a5.f1214a, a5.f1215b, d(k6)) : new SweepGradient(j9, j10, a5.f1214a, a5.f1215b);
        }
        if (j11 > 0.0f) {
            return new RadialGradient(j9, j10, j11, a5.f1214a, a5.f1215b, d(k6));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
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
            int[] r3 = J.d.f1034O
            android.content.res.TypedArray r3 = L.k.s(r8, r11, r10, r3)
            int r5 = J.d.f1035P
            boolean r5 = r3.hasValue(r5)
            int r6 = J.d.f1036Q
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L6a
            if (r6 == 0) goto L6a
            int r5 = J.d.f1035P
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = J.d.f1036Q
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

    private static Shader.TileMode d(int i5) {
        return i5 != 1 ? i5 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int[] f1214a;

        /* renamed from: b, reason: collision with root package name */
        final float[] f1215b;

        a(List list, List list2) {
            int size = list.size();
            this.f1214a = new int[size];
            this.f1215b = new float[size];
            for (int i5 = 0; i5 < size; i5++) {
                this.f1214a[i5] = ((Integer) list.get(i5)).intValue();
                this.f1215b[i5] = ((Float) list2.get(i5)).floatValue();
            }
        }

        a(int i5, int i6) {
            this.f1214a = new int[]{i5, i6};
            this.f1215b = new float[]{0.0f, 1.0f};
        }

        a(int i5, int i6, int i7) {
            this.f1214a = new int[]{i5, i6, i7};
            this.f1215b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
