package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    static final int f6581a = c(1, 3);

    /* renamed from: b, reason: collision with root package name */
    static final int f6582b = c(1, 4);

    /* renamed from: c, reason: collision with root package name */
    static final int f6583c = c(2, 0);

    /* renamed from: d, reason: collision with root package name */
    static final int f6584d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class b {

        /* renamed from: W0, reason: collision with root package name */
        public static final b f6585W0;

        /* renamed from: X, reason: collision with root package name */
        public static final b f6586X;

        /* renamed from: X0, reason: collision with root package name */
        private static final /* synthetic */ b[] f6587X0;

        /* renamed from: Y, reason: collision with root package name */
        public static final b f6588Y;

        /* renamed from: Z, reason: collision with root package name */
        public static final b f6589Z;

        /* renamed from: c, reason: collision with root package name */
        public static final b f6590c;

        /* renamed from: d, reason: collision with root package name */
        public static final b f6591d;

        /* renamed from: e, reason: collision with root package name */
        public static final b f6592e;

        /* renamed from: f, reason: collision with root package name */
        public static final b f6593f;

        /* renamed from: g, reason: collision with root package name */
        public static final b f6594g;

        /* renamed from: h, reason: collision with root package name */
        public static final b f6595h;

        /* renamed from: i, reason: collision with root package name */
        public static final b f6596i;

        /* renamed from: j, reason: collision with root package name */
        public static final b f6597j;

        /* renamed from: k, reason: collision with root package name */
        public static final b f6598k;

        /* renamed from: l, reason: collision with root package name */
        public static final b f6599l;

        /* renamed from: v, reason: collision with root package name */
        public static final b f6600v;

        /* renamed from: w, reason: collision with root package name */
        public static final b f6601w;

        /* renamed from: x, reason: collision with root package name */
        public static final b f6602x;

        /* renamed from: y, reason: collision with root package name */
        public static final b f6603y;

        /* renamed from: a, reason: collision with root package name */
        private final c f6604a;

        /* renamed from: b, reason: collision with root package name */
        private final int f6605b;

        enum a extends b {
            a(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        /* renamed from: androidx.datastore.preferences.protobuf.k0$b$b, reason: collision with other inner class name */
        enum C0100b extends b {
            C0100b(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        enum c extends b {
            c(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        enum d extends b {
            d(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f6590c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f6591d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f6592e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f6593f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f6594g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f6595h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f6596i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f6597j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f6598k = aVar;
            c cVar3 = c.MESSAGE;
            C0100b c0100b = new C0100b("GROUP", 9, cVar3, 3);
            f6599l = c0100b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f6600v = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f6601w = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f6602x = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f6603y = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f6586X = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f6588Y = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f6589Z = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f6585W0 = bVar14;
            f6587X0 = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0100b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f6587X0.clone();
        }

        public c a() {
            return this.f6604a;
        }

        public int b() {
            return this.f6605b;
        }

        private b(String str, int i5, c cVar, int i6) {
            this.f6604a = cVar;
            this.f6605b = i6;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC0477f.f6500b),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: a, reason: collision with root package name */
        private final Object f6616a;

        c(Object obj) {
            this.f6616a = obj;
        }
    }

    public static int a(int i5) {
        return i5 >>> 3;
    }

    public static int b(int i5) {
        return i5 & 7;
    }

    static int c(int i5, int i6) {
        return (i5 << 3) | i6;
    }
}
