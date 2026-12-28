package i0;

import androidx.datastore.preferences.protobuf.AbstractC0490t;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.k0;
import j$.util.DesugarCollections;
import java.io.InputStream;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f extends AbstractC0490t implements K {
    private static final f DEFAULT_INSTANCE;
    private static volatile S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private D preferences_ = D.g();

    public static final class a extends AbstractC0490t.a implements K {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a t(String str, h hVar) {
            str.getClass();
            hVar.getClass();
            j();
            ((f) this.f6703b).M().put(str, hVar);
            return this;
        }

        private a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        static final C f19268a = C.d(k0.b.f6598k, "", k0.b.f6600v, h.V());
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        AbstractC0490t.H(f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map M() {
        return O();
    }

    private D O() {
        if (!this.preferences_.p()) {
            this.preferences_ = this.preferences_.t();
        }
        return this.preferences_;
    }

    private D P() {
        return this.preferences_;
    }

    public static a Q() {
        return (a) DEFAULT_INSTANCE.l();
    }

    public static f R(InputStream inputStream) {
        return (f) AbstractC0490t.F(DEFAULT_INSTANCE, inputStream);
    }

    public Map N() {
        return DesugarCollections.unmodifiableMap(P());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0490t
    protected final Object o(AbstractC0490t.d dVar, Object obj, Object obj2) {
        S s5;
        e eVar = null;
        switch (e.f19267a[dVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a(eVar);
            case 3:
                return AbstractC0490t.D(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f19268a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                S s6 = PARSER;
                if (s6 != null) {
                    return s6;
                }
                synchronized (f.class) {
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
