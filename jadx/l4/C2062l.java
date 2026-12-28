package l4;

import G5.c;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: l4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2062l implements G5.e {

    /* renamed from: f, reason: collision with root package name */
    private static final Charset f21447f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f21448g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f21449h;

    /* renamed from: i, reason: collision with root package name */
    private static final G5.d f21450i;

    /* renamed from: a, reason: collision with root package name */
    private OutputStream f21451a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f21452b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f21453c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.d f21454d;

    /* renamed from: e, reason: collision with root package name */
    private final C2090p f21455e = new C2090p(this);

    static {
        c.b a5 = G5.c.a("key");
        C2020f c2020f = new C2020f();
        c2020f.a(1);
        f21448g = a5.b(c2020f.b()).a();
        c.b a6 = G5.c.a("value");
        C2020f c2020f2 = new C2020f();
        c2020f2.a(2);
        f21449h = a6.b(c2020f2.b()).a();
        f21450i = new G5.d() { // from class: l4.k
            public final void a(Object obj, Object obj2) {
                C2062l.l((Map.Entry) obj, (G5.e) obj2);
            }
        };
    }

    C2062l(OutputStream outputStream, Map map, Map map2, G5.d dVar) {
        this.f21451a = outputStream;
        this.f21452b = map;
        this.f21453c = map2;
        this.f21454d = dVar;
    }

    static /* synthetic */ void l(Map.Entry entry, G5.e eVar) {
        eVar.a(f21448g, entry.getKey());
        eVar.a(f21449h, entry.getValue());
    }

    private static int m(G5.c cVar) {
        InterfaceC2048j interfaceC2048j = (InterfaceC2048j) cVar.c(InterfaceC2048j.class);
        if (interfaceC2048j != null) {
            return interfaceC2048j.zza();
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final long n(G5.d dVar, Object obj) {
        C2027g c2027g = new C2027g();
        try {
            OutputStream outputStream = this.f21451a;
            this.f21451a = c2027g;
            try {
                dVar.a(obj, this);
                this.f21451a = outputStream;
                long a5 = c2027g.a();
                c2027g.close();
                return a5;
            } catch (Throwable th) {
                this.f21451a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c2027g.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static InterfaceC2048j o(G5.c cVar) {
        InterfaceC2048j interfaceC2048j = (InterfaceC2048j) cVar.c(InterfaceC2048j.class);
        if (interfaceC2048j != null) {
            return interfaceC2048j;
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final C2062l p(G5.d dVar, G5.c cVar, Object obj, boolean z5) {
        long n5 = n(dVar, obj);
        if (z5 && n5 == 0) {
            return this;
        }
        s((m(cVar) << 3) | 2);
        t(n5);
        dVar.a(obj, this);
        return this;
    }

    private final C2062l q(G5.f fVar, G5.c cVar, Object obj, boolean z5) {
        this.f21455e.a(cVar, z5);
        fVar.a(obj, this.f21455e);
        return this;
    }

    private static ByteBuffer r(int i5) {
        return ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i5) {
        while (true) {
            long j5 = i5 & (-128);
            OutputStream outputStream = this.f21451a;
            if (j5 == 0) {
                outputStream.write(i5 & 127);
                return;
            } else {
                outputStream.write((i5 & 127) | 128);
                i5 >>>= 7;
            }
        }
    }

    private final void t(long j5) {
        while (true) {
            long j6 = (-128) & j5;
            OutputStream outputStream = this.f21451a;
            if (j6 == 0) {
                outputStream.write(((int) j5) & 127);
                return;
            } else {
                outputStream.write((((int) j5) & 127) | 128);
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
        this.f21451a.write(r(8).putDouble(d5).array());
        return this;
    }

    final G5.e g(G5.c cVar, float f5, boolean z5) {
        if (z5 && f5 == 0.0f) {
            return this;
        }
        s((m(cVar) << 3) | 5);
        this.f21451a.write(r(4).putFloat(f5).array());
        return this;
    }

    final G5.e h(G5.c cVar, Object obj, boolean z5) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z5 || charSequence.length() != 0) {
                    s((m(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f21447f);
                    s(bytes.length);
                    this.f21451a.write(bytes);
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
                    p(f21450i, cVar, (Map.Entry) it2.next(), false);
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
                    G5.d dVar = (G5.d) this.f21452b.get(obj.getClass());
                    if (dVar != null) {
                        p(dVar, cVar, obj, z5);
                        return this;
                    }
                    G5.f fVar = (G5.f) this.f21453c.get(obj.getClass());
                    if (fVar != null) {
                        q(fVar, cVar, obj, z5);
                        return this;
                    }
                    if (obj instanceof InterfaceC2034h) {
                        i(cVar, ((InterfaceC2034h) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        i(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f21454d, cVar, obj, z5);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z5 || bArr.length != 0) {
                    s((m(cVar) << 3) | 2);
                    s(bArr.length);
                    this.f21451a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final C2062l i(G5.c cVar, int i5, boolean z5) {
        if (!z5 || i5 != 0) {
            InterfaceC2048j o5 = o(cVar);
            EnumC2041i enumC2041i = EnumC2041i.DEFAULT;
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
                this.f21451a.write(r(4).putInt(i5).array());
                return this;
            }
        }
        return this;
    }

    final C2062l j(G5.c cVar, long j5, boolean z5) {
        if (!z5 || j5 != 0) {
            InterfaceC2048j o5 = o(cVar);
            EnumC2041i enumC2041i = EnumC2041i.DEFAULT;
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
                this.f21451a.write(r(8).putLong(j5).array());
                return this;
            }
        }
        return this;
    }

    final C2062l k(Object obj) {
        if (obj == null) {
            return this;
        }
        G5.d dVar = (G5.d) this.f21452b.get(obj.getClass());
        if (dVar == null) {
            throw new G5.b("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
