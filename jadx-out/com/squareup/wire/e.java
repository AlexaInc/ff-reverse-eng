package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {

    /* renamed from: c, reason: collision with root package name */
    public static final com.squareup.wire.e f22721c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.squareup.wire.e f22722d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.squareup.wire.e f22723e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.squareup.wire.e f22724f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.squareup.wire.e f22725g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.squareup.wire.e f22726h;

    /* renamed from: i, reason: collision with root package name */
    public static final com.squareup.wire.e f22727i;

    /* renamed from: j, reason: collision with root package name */
    public static final com.squareup.wire.e f22728j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.squareup.wire.e f22729k;

    /* renamed from: l, reason: collision with root package name */
    public static final com.squareup.wire.e f22730l;

    /* renamed from: m, reason: collision with root package name */
    public static final com.squareup.wire.e f22731m;

    /* renamed from: n, reason: collision with root package name */
    public static final com.squareup.wire.e f22732n;

    /* renamed from: o, reason: collision with root package name */
    public static final com.squareup.wire.e f22733o;

    /* renamed from: p, reason: collision with root package name */
    public static final com.squareup.wire.e f22734p;

    /* renamed from: q, reason: collision with root package name */
    public static final com.squareup.wire.e f22735q;

    /* renamed from: a, reason: collision with root package name */
    private final com.squareup.wire.a f22736a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.Class f22737b;

    static class a extends com.squareup.wire.e {
        a(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Float a(com.squareup.wire.f fVar) {
            return java.lang.Float.valueOf(java.lang.Float.intBitsToFloat(fVar.e()));
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Float f9) {
            gVar.f(java.lang.Float.floatToIntBits(f9.floatValue()));
        }
    }

    static class b extends com.squareup.wire.e {
        b(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Double a(com.squareup.wire.f fVar) {
            return java.lang.Double.valueOf(java.lang.Double.longBitsToDouble(fVar.f()));
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Double d9) {
            gVar.g(java.lang.Double.doubleToLongBits(d9.doubleValue()));
        }
    }

    static class c extends com.squareup.wire.e {
        c(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.String a(com.squareup.wire.f fVar) {
            return fVar.g();
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.String str) {
            gVar.i(str);
        }
    }

    static class d extends com.squareup.wire.e {
        d(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public o8.C3068h a(com.squareup.wire.f fVar) {
            return fVar.d();
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, o8.C3068h c3068h) {
            gVar.e(c3068h);
        }
    }

    /* renamed from: com.squareup.wire.e$e, reason: collision with other inner class name */
    static class C0281e extends com.squareup.wire.e {
        C0281e(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Boolean a(com.squareup.wire.f fVar) {
            int h9 = fVar.h();
            if (h9 == 0) {
                return java.lang.Boolean.FALSE;
            }
            if (h9 == 1) {
                return java.lang.Boolean.TRUE;
            }
            throw new java.io.IOException(java.lang.String.format("Invalid boolean value 0x%02x", java.lang.Integer.valueOf(h9)));
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Boolean bool) {
            gVar.j(bool.booleanValue() ? 1 : 0);
        }
    }

    static class f extends com.squareup.wire.e {
        f(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Integer a(com.squareup.wire.f fVar) {
            return java.lang.Integer.valueOf(fVar.h());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Integer num) {
            gVar.h(num.intValue());
        }
    }

    static class g extends com.squareup.wire.e {
        g(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Integer a(com.squareup.wire.f fVar) {
            return java.lang.Integer.valueOf(fVar.h());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Integer num) {
            gVar.j(num.intValue());
        }
    }

    static class h extends com.squareup.wire.e {
        h(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Integer a(com.squareup.wire.f fVar) {
            return java.lang.Integer.valueOf(com.squareup.wire.g.a(fVar.h()));
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Integer num) {
            gVar.j(com.squareup.wire.g.c(num.intValue()));
        }
    }

    static class i extends com.squareup.wire.e {
        i(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Integer a(com.squareup.wire.f fVar) {
            return java.lang.Integer.valueOf(fVar.e());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Integer num) {
            gVar.f(num.intValue());
        }
    }

    static class j extends com.squareup.wire.e {
        j(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Long a(com.squareup.wire.f fVar) {
            return java.lang.Long.valueOf(fVar.i());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Long l9) {
            gVar.k(l9.longValue());
        }
    }

    static class k extends com.squareup.wire.e {
        k(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Long a(com.squareup.wire.f fVar) {
            return java.lang.Long.valueOf(fVar.i());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Long l9) {
            gVar.k(l9.longValue());
        }
    }

    static class l extends com.squareup.wire.e {
        l(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Long a(com.squareup.wire.f fVar) {
            return java.lang.Long.valueOf(com.squareup.wire.g.b(fVar.i()));
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Long l9) {
            gVar.k(com.squareup.wire.g.d(l9.longValue()));
        }
    }

    static class m extends com.squareup.wire.e {
        m(com.squareup.wire.a aVar, java.lang.Class cls) {
            super(aVar, cls);
        }

        @Override // com.squareup.wire.e
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public java.lang.Long a(com.squareup.wire.f fVar) {
            return java.lang.Long.valueOf(fVar.f());
        }

        @Override // com.squareup.wire.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(com.squareup.wire.g gVar, java.lang.Long l9) {
            gVar.g(l9.longValue());
        }
    }

    static {
        com.squareup.wire.a aVar = com.squareup.wire.a.VARINT;
        f22721c = new com.squareup.wire.e.C0281e(aVar, java.lang.Boolean.class);
        f22722d = new com.squareup.wire.e.f(aVar, java.lang.Integer.class);
        f22723e = new com.squareup.wire.e.g(aVar, java.lang.Integer.class);
        f22724f = new com.squareup.wire.e.h(aVar, java.lang.Integer.class);
        com.squareup.wire.a aVar2 = com.squareup.wire.a.FIXED32;
        com.squareup.wire.e.i iVar = new com.squareup.wire.e.i(aVar2, java.lang.Integer.class);
        f22725g = iVar;
        f22726h = iVar;
        f22727i = new com.squareup.wire.e.j(aVar, java.lang.Long.class);
        f22728j = new com.squareup.wire.e.k(aVar, java.lang.Long.class);
        f22729k = new com.squareup.wire.e.l(aVar, java.lang.Long.class);
        com.squareup.wire.a aVar3 = com.squareup.wire.a.FIXED64;
        com.squareup.wire.e.m mVar = new com.squareup.wire.e.m(aVar3, java.lang.Long.class);
        f22730l = mVar;
        f22731m = mVar;
        f22732n = new com.squareup.wire.e.a(aVar2, java.lang.Float.class);
        f22733o = new com.squareup.wire.e.b(aVar3, java.lang.Double.class);
        com.squareup.wire.a aVar4 = com.squareup.wire.a.LENGTH_DELIMITED;
        f22734p = new com.squareup.wire.e.c(aVar4, java.lang.String.class);
        f22735q = new com.squareup.wire.e.d(aVar4, o8.C3068h.class);
    }

    public e(com.squareup.wire.a aVar, java.lang.Class cls) {
        this.f22736a = aVar;
        this.f22737b = cls;
    }

    public static com.squareup.wire.e g(java.lang.Class cls) {
        try {
            return (com.squareup.wire.e) cls.getField("ADAPTER").get(null);
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchFieldException e9) {
            throw new java.lang.IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e9);
        }
    }

    public abstract java.lang.Object a(com.squareup.wire.f fVar);

    public final java.lang.Object b(o8.InterfaceC3067g interfaceC3067g) {
        com.squareup.wire.d.a(interfaceC3067g, "source == null");
        return a(new com.squareup.wire.f(interfaceC3067g));
    }

    public final java.lang.Object c(byte[] bArr) {
        com.squareup.wire.d.a(bArr, "bytes == null");
        return b(new o8.C3065e().R1(bArr));
    }

    public abstract void d(com.squareup.wire.g gVar, java.lang.Object obj);

    public final void e(o8.InterfaceC3066f interfaceC3066f, java.lang.Object obj) {
        com.squareup.wire.d.a(obj, "value == null");
        com.squareup.wire.d.a(interfaceC3066f, "sink == null");
        d(new com.squareup.wire.g(interfaceC3066f), obj);
    }

    public final byte[] f(java.lang.Object obj) {
        com.squareup.wire.d.a(obj, "value == null");
        o8.C3065e c3065e = new o8.C3065e();
        try {
            e(c3065e, obj);
            return c3065e.h0();
        } catch (java.io.IOException e9) {
            throw new java.lang.AssertionError(e9);
        }
    }

    public java.lang.String h(java.lang.Object obj) {
        return obj.toString();
    }
}
