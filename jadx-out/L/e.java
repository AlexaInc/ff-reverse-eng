package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {

    static class a {
        static int a(android.content.res.TypedArray typedArray, int i9) {
            return typedArray.getType(i9);
        }
    }

    public interface b {
    }

    public static final class c implements L.e.b {

        /* renamed from: a, reason: collision with root package name */
        private final L.e.d[] f2027a;

        public c(L.e.d[] dVarArr) {
            this.f2027a = dVarArr;
        }

        public L.e.d[] a() {
            return this.f2027a;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f2028a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2029b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f2030c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f2031d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2032e;

        /* renamed from: f, reason: collision with root package name */
        private final int f2033f;

        public d(java.lang.String str, int i9, boolean z9, java.lang.String str2, int i10, int i11) {
            this.f2028a = str;
            this.f2029b = i9;
            this.f2030c = z9;
            this.f2031d = str2;
            this.f2032e = i10;
            this.f2033f = i11;
        }

        public java.lang.String a() {
            return this.f2028a;
        }

        public int b() {
            return this.f2033f;
        }

        public int c() {
            return this.f2032e;
        }

        public java.lang.String d() {
            return this.f2031d;
        }

        public int e() {
            return this.f2029b;
        }

        public boolean f() {
            return this.f2030c;
        }
    }

    /* renamed from: L.e$e, reason: collision with other inner class name */
    public static final class C0043e implements L.e.b {

        /* renamed from: a, reason: collision with root package name */
        private final S.j f2034a;

        /* renamed from: b, reason: collision with root package name */
        private final S.j f2035b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2036c;

        /* renamed from: d, reason: collision with root package name */
        private final int f2037d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f2038e;

        public C0043e(S.j jVar, S.j jVar2, int i9, int i10, java.lang.String str) {
            this.f2034a = jVar;
            this.f2035b = jVar2;
            this.f2037d = i9;
            this.f2036c = i10;
            this.f2038e = str;
        }

        public S.j a() {
            return this.f2035b;
        }

        public int b() {
            return this.f2037d;
        }

        public S.j c() {
            return this.f2034a;
        }

        public java.lang.String d() {
            return this.f2038e;
        }

        public int e() {
            return this.f2036c;
        }
    }

    private static int a(android.content.res.TypedArray typedArray, int i9) {
        return L.e.a.a(typedArray, i9);
    }

    public static L.e.b b(org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new org.xmlpull.v1.XmlPullParserException("No start tag found");
    }

    public static java.util.List c(android.content.res.Resources resources, int i9) {
        if (i9 == 0) {
            return java.util.Collections.EMPTY_LIST;
        }
        android.content.res.TypedArray obtainTypedArray = resources.obtainTypedArray(i9);
        try {
            if (obtainTypedArray.length() == 0) {
                return java.util.Collections.EMPTY_LIST;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i10 = 0; i10 < obtainTypedArray.length(); i10++) {
                    int resourceId = obtainTypedArray.getResourceId(i10, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i9)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static L.e.b d(org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static L.e.b e(org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources resources) {
        android.content.res.TypedArray obtainAttributes = resources.obtainAttributes(android.util.Xml.asAttributeSet(xmlPullParser), J.d.f1751h);
        java.lang.String string = obtainAttributes.getString(J.d.f1752i);
        java.lang.String string2 = obtainAttributes.getString(J.d.f1757n);
        java.lang.String string3 = obtainAttributes.getString(J.d.f1758o);
        java.lang.String string4 = obtainAttributes.getString(J.d.f1754k);
        int resourceId = obtainAttributes.getResourceId(J.d.f1753j, 0);
        int integer = obtainAttributes.getInteger(J.d.f1755l, 1);
        int integer2 = obtainAttributes.getInteger(J.d.f1756m, 500);
        java.lang.String string5 = obtainAttributes.getString(J.d.f1759p);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            java.util.List c9 = c(resources, resourceId);
            return new L.e.C0043e(new S.j(string, string2, string3, c9), string4 != null ? new S.j(string, string2, string4, c9) : null, integer, integer2, string5);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new L.e.c((L.e.d[]) arrayList.toArray(new L.e.d[0]));
    }

    private static L.e.d f(org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources resources) {
        android.content.res.TypedArray obtainAttributes = resources.obtainAttributes(android.util.Xml.asAttributeSet(xmlPullParser), J.d.f1760q);
        int i9 = obtainAttributes.getInt(obtainAttributes.hasValue(J.d.f1769z) ? J.d.f1769z : J.d.f1762s, com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME);
        boolean z9 = 1 == obtainAttributes.getInt(obtainAttributes.hasValue(J.d.f1767x) ? J.d.f1767x : J.d.f1763t, 0);
        int i10 = obtainAttributes.hasValue(J.d.f1727A) ? J.d.f1727A : J.d.f1764u;
        java.lang.String string = obtainAttributes.getString(obtainAttributes.hasValue(J.d.f1768y) ? J.d.f1768y : J.d.f1765v);
        int i11 = obtainAttributes.getInt(i10, 0);
        int i12 = obtainAttributes.hasValue(J.d.f1766w) ? J.d.f1766w : J.d.f1761r;
        int resourceId = obtainAttributes.getResourceId(i12, 0);
        java.lang.String string2 = obtainAttributes.getString(i12);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new L.e.d(string2, i9, z9, string, i11, resourceId);
    }

    private static void g(org.xmlpull.v1.XmlPullParser xmlPullParser) {
        int i9 = 1;
        while (i9 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i9++;
            } else if (next == 3) {
                i9--;
            }
        }
    }

    private static java.util.List h(java.lang.String[] strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : strArr) {
            arrayList.add(android.util.Base64.decode(str, 0));
        }
        return arrayList;
    }
}
