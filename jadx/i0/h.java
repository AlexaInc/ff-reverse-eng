package i0;

import androidx.datastore.preferences.protobuf.AbstractC0477f;
import androidx.datastore.preferences.protobuf.AbstractC0490t;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.S;
import i0.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends AbstractC0490t implements K {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    public static final class a extends AbstractC0490t.a implements K {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a A(String str) {
            j();
            ((h) this.f6703b).k0(str);
            return this;
        }

        public a B(g.a aVar) {
            j();
            ((h) this.f6703b).l0((g) aVar.f());
            return this;
        }

        public a t(boolean z5) {
            j();
            ((h) this.f6703b).e0(z5);
            return this;
        }

        public a u(AbstractC0477f abstractC0477f) {
            j();
            ((h) this.f6703b).f0(abstractC0477f);
            return this;
        }

        public a v(double d5) {
            j();
            ((h) this.f6703b).g0(d5);
            return this;
        }

        public a w(float f5) {
            j();
            ((h) this.f6703b).h0(f5);
            return this;
        }

        public a x(int i5) {
            j();
            ((h) this.f6703b).i0(i5);
            return this;
        }

        public a y(long j5) {
            j();
            ((h) this.f6703b).j0(j5);
            return this;
        }

        private a() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* renamed from: a, reason: collision with root package name */
        private final int f19279a;

        b(int i5) {
            this.f19279a = i5;
        }

        public static b b(int i5) {
            switch (i5) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        AbstractC0490t.H(h.class, hVar);
    }

    private h() {
    }

    public static h V() {
        return DEFAULT_INSTANCE;
    }

    public static a d0() {
        return (a) DEFAULT_INSTANCE.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(boolean z5) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(AbstractC0477f abstractC0477f) {
        abstractC0477f.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC0477f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(double d5) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(float f5) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i5) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(long j5) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(g gVar) {
        gVar.getClass();
        this.value_ = gVar;
        this.valueCase_ = 6;
    }

    public boolean T() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public AbstractC0477f U() {
        return this.valueCase_ == 8 ? (AbstractC0477f) this.value_ : AbstractC0477f.f6500b;
    }

    public double W() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float X() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int Y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long Z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String a0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public g b0() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.O();
    }

    public b c0() {
        return b.b(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0490t
    protected final Object o(AbstractC0490t.d dVar, Object obj, Object obj2) {
        S s5;
        e eVar = null;
        switch (e.f19267a[dVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new a(eVar);
            case 3:
                return AbstractC0490t.D(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                S s6 = PARSER;
                if (s6 != null) {
                    return s6;
                }
                synchronized (h.class) {
                    try {
                        s5 = PARSER;
                        if (s5 == null) {
                            s5 = new AbstractC0490t.b(DEFAULT_INSTANCE);
                            PARSER = s5;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return s5;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
