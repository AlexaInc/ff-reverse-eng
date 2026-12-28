package k4;

import G5.c;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class P0 implements G5.e {

    /* renamed from: f, reason: collision with root package name */
    private static final Charset f20187f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f20188g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f20189h;

    /* renamed from: i, reason: collision with root package name */
    private static final G5.d f20190i;

    /* renamed from: a, reason: collision with root package name */
    private OutputStream f20191a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f20192b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f20193c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.d f20194d;

    /* renamed from: e, reason: collision with root package name */
    private final T0 f20195e = new T0(this);

    static {
        c.b a5 = G5.c.a("key");
        J0 j02 = new J0();
        j02.a(1);
        f20188g = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("value");
        J0 j03 = new J0();
        j03.a(2);
        f20189h = a6.b(j03.b()).a();
        f20190i = new G5.d() { // from class: k4.O0
            public final void a(Object obj, Object obj2) {
                P0.l((Map.Entry) obj, (G5.e) obj2);
            }
        };
    }

    P0(OutputStream outputStream, Map map, Map map2, G5.d dVar) {
        this.f20191a = outputStream;
        this.f20192b = map;
        this.f20193c = map2;
        this.f20194d = dVar;
    }

    static /* synthetic */ void l(Map.Entry entry, G5.e eVar) {
        eVar.a(f20188g, entry.getKey());
        eVar.a(f20189h, entry.getValue());
    }

    private static int m(G5.c cVar) {
        N0 n02 = (N0) cVar.c(N0.class);
        if (n02 != null) {
            return n02.zza();
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final long n(G5.d dVar, Object obj) {
        K0 k02 = new K0();
        try {
            OutputStream outputStream = this.f20191a;
            this.f20191a = k02;
            try {
                dVar.a(obj, this);
                this.f20191a = outputStream;
                long a5 = k02.a();
                k02.close();
                return a5;
            } catch (Throwable th) {
                this.f20191a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                k02.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static N0 o(G5.c cVar) {
        N0 n02 = (N0) cVar.c(N0.class);
        if (n02 != null) {
            return n02;
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final P0 p(G5.d dVar, G5.c cVar, Object obj, boolean z5) {
        long n5 = n(dVar, obj);
        if (z5 && n5 == 0) {
            return this;
        }
        s((m(cVar) << 3) | 2);
        t(n5);
        dVar.a(obj, this);
        return this;
    }

    private final P0 q(G5.f fVar, G5.c cVar, Object obj, boolean z5) {
        this.f20195e.a(cVar, z5);
        fVar.a(obj, this.f20195e);
        return this;
    }

    private static ByteBuffer r(int i5) {
        return ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i5) {
        while (true) {
            int i6 = i5 & 127;
            if ((i5 & (-128)) == 0) {
                this.f20191a.write(i6);
                return;
            } else {
                this.f20191a.write(i6 | 128);
                i5 >>>= 7;
            }
        }
    }

    private final void t(long j5) {
        while (true) {
            int i5 = ((int) j5) & 127;
            if (((-128) & j5) == 0) {
                this.f20191a.write(i5);
                return;
            } else {
                this.f20191a.write(i5 | 128);
                j5 >>>= 7;
            }
        }
    }

    public final G5.e a(G5.c cVar, Object obj) {
        h(cVar, obj, true);
        return this;
    }

    public final /* synthetic */ G5.e b(G5.c cVar, boolean z5) {
        i(cVar, z5 ? 1 : 0, true);
        return this;
    }

    public final /* synthetic */ G5.e c(G5.c cVar, long j5) {
        j(cVar, j5, true);
        return this;
    }

    public final /* synthetic */ G5.e d(G5.c cVar, int i5) {
        i(cVar, i5, true);
        return this;
    }

    public final G5.e e(G5.c cVar, double d5) {
        f(cVar, d5, true);
        return this;
    }

    final G5.e f(G5.c cVar, double d5, boolean z5) {
        if (z5 && d5 == 0.0d) {
            return this;
        }
        s((m(cVar) << 3) | 1);
        this.f20191a.write(r(8).putDouble(d5).array());
        return this;
    }

    final G5.e g(G5.c cVar, float f5, boolean z5) {
        if (z5 && f5 == 0.0f) {
            return this;
        }
        s((m(cVar) << 3) | 5);
        this.f20191a.write(r(4).putFloat(f5).array());
        return this;
    }

    final G5.e h(G5.c cVar, Object obj, boolean z5) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z5 || charSequence.length() != 0) {
                    s((m(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f20187f);
                    s(bytes.length);
                    this.f20191a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    p(f20190i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    f(cVar, ((Double) obj).doubleValue(), z5);
                    return this;
                }
                if (obj instanceof Float) {
                    g(cVar, ((Float) obj).floatValue(), z5);
                    return this;
                }
                if (obj instanceof Number) {
                    j(cVar, ((Number) obj).longValue(), z5);
                    return this;
                }
                if (obj instanceof Boolean) {
                    i(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z5);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    G5.d dVar = (G5.d) this.f20192b.get(obj.getClass());
                    if (dVar != null) {
                        p(dVar, cVar, obj, z5);
                        return this;
                    }
                    G5.f fVar = (G5.f) this.f20193c.get(obj.getClass());
                    if (fVar != null) {
                        q(fVar, cVar, obj, z5);
                        return this;
                    }
                    if (obj instanceof L0) {
                        i(cVar, ((L0) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        i(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f20194d, cVar, obj, z5);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z5 || bArr.length != 0) {
                    s((m(cVar) << 3) | 2);
                    s(bArr.length);
                    this.f20191a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final P0 i(G5.c cVar, int i5, boolean z5) {
        if (!z5 || i5 != 0) {
            N0 o5 = o(cVar);
            int ordinal = o5.zzb().ordinal();
            if (ordinal == 0) {
                s(o5.zza() << 3);
                s(i5);
                return this;
            }
            if (ordinal == 1) {
                s(o5.zza() << 3);
                s((i5 + i5) ^ (i5 >> 31));
                return this;
            }
            if (ordinal == 2) {
                s((o5.zza() << 3) | 5);
                this.f20191a.write(r(4).putInt(i5).array());
                return this;
            }
        }
        return this;
    }

    final P0 j(G5.c cVar, long j5, boolean z5) {
        if (!z5 || j5 != 0) {
            N0 o5 = o(cVar);
            int ordinal = o5.zzb().ordinal();
            if (ordinal == 0) {
                s(o5.zza() << 3);
                t(j5);
                return this;
            }
            if (ordinal == 1) {
                s(o5.zza() << 3);
                t((j5 >> 63) ^ (j5 + j5));
                return this;
            }
            if (ordinal == 2) {
                s((o5.zza() << 3) | 1);
                this.f20191a.write(r(8).putLong(j5).array());
                return this;
            }
        }
        return this;
    }

    final P0 k(Object obj) {
        if (obj == null) {
            return this;
        }
        G5.d dVar = (G5.d) this.f20192b.get(obj.getClass());
        if (dVar == null) {
            throw new G5.b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
