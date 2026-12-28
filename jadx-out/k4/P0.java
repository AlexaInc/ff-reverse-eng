package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class P0 implements G5.e {

    /* renamed from: f, reason: collision with root package name */
    private static final java.nio.charset.Charset f26825f = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f26826g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f26827h;

    /* renamed from: i, reason: collision with root package name */
    private static final G5.d f26828i;

    /* renamed from: a, reason: collision with root package name */
    private java.io.OutputStream f26829a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f26830b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f26831c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.d f26832d;

    /* renamed from: e, reason: collision with root package name */
    private final k4.T0 f26833e = new k4.T0(this);

    static {
        G5.c.b a9 = G5.c.a("key");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f26826g = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("value");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f26827h = a10.b(j03.b()).a();
        f26828i = new G5.d() { // from class: k4.O0
            @Override // G5.d
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                k4.P0.l((java.util.Map.Entry) obj, (G5.e) obj2);
            }
        };
    }

    P0(java.io.OutputStream outputStream, java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f26829a = outputStream;
        this.f26830b = map;
        this.f26831c = map2;
        this.f26832d = dVar;
    }

    static /* synthetic */ void l(java.util.Map.Entry entry, G5.e eVar) {
        eVar.a(f26826g, entry.getKey());
        eVar.a(f26827h, entry.getValue());
    }

    private static int m(G5.c cVar) {
        k4.N0 n02 = (k4.N0) cVar.c(k4.N0.class);
        if (n02 != null) {
            return n02.zza();
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final long n(G5.d dVar, java.lang.Object obj) {
        k4.K0 k02 = new k4.K0();
        try {
            java.io.OutputStream outputStream = this.f26829a;
            this.f26829a = k02;
            try {
                dVar.a(obj, this);
                this.f26829a = outputStream;
                long a9 = k02.a();
                k02.close();
                return a9;
            } catch (java.lang.Throwable th) {
                this.f26829a = outputStream;
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            try {
                k02.close();
            } catch (java.lang.Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static k4.N0 o(G5.c cVar) {
        k4.N0 n02 = (k4.N0) cVar.c(k4.N0.class);
        if (n02 != null) {
            return n02;
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final k4.P0 p(G5.d dVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        long n9 = n(dVar, obj);
        if (z9 && n9 == 0) {
            return this;
        }
        s((m(cVar) << 3) | 2);
        t(n9);
        dVar.a(obj, this);
        return this;
    }

    private final k4.P0 q(G5.f fVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        this.f26833e.a(cVar, z9);
        fVar.a(obj, this.f26833e);
        return this;
    }

    private static java.nio.ByteBuffer r(int i9) {
        return java.nio.ByteBuffer.allocate(i9).order(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i9) {
        while (true) {
            int i10 = i9 & 127;
            if ((i9 & (-128)) == 0) {
                this.f26829a.write(i10);
                return;
            } else {
                this.f26829a.write(i10 | 128);
                i9 >>>= 7;
            }
        }
    }

    private final void t(long j9) {
        while (true) {
            int i9 = ((int) j9) & 127;
            if (((-128) & j9) == 0) {
                this.f26829a.write(i9);
                return;
            } else {
                this.f26829a.write(i9 | 128);
                j9 >>>= 7;
            }
        }
    }

    @Override // G5.e
    public final G5.e a(G5.c cVar, java.lang.Object obj) {
        h(cVar, obj, true);
        return this;
    }

    @Override // G5.e
    public final /* synthetic */ G5.e b(G5.c cVar, boolean z9) {
        i(cVar, z9 ? 1 : 0, true);
        return this;
    }

    @Override // G5.e
    public final /* synthetic */ G5.e c(G5.c cVar, long j9) {
        j(cVar, j9, true);
        return this;
    }

    @Override // G5.e
    public final /* synthetic */ G5.e d(G5.c cVar, int i9) {
        i(cVar, i9, true);
        return this;
    }

    @Override // G5.e
    public final G5.e e(G5.c cVar, double d9) {
        f(cVar, d9, true);
        return this;
    }

    final G5.e f(G5.c cVar, double d9, boolean z9) {
        if (z9 && d9 == 0.0d) {
            return this;
        }
        s((m(cVar) << 3) | 1);
        this.f26829a.write(r(8).putDouble(d9).array());
        return this;
    }

    final G5.e g(G5.c cVar, float f9, boolean z9) {
        if (z9 && f9 == 0.0f) {
            return this;
        }
        s((m(cVar) << 3) | 5);
        this.f26829a.write(r(4).putFloat(f9).array());
        return this;
    }

    final G5.e h(G5.c cVar, java.lang.Object obj, boolean z9) {
        if (obj != null) {
            if (obj instanceof java.lang.CharSequence) {
                java.lang.CharSequence charSequence = (java.lang.CharSequence) obj;
                if (!z9 || charSequence.length() != 0) {
                    s((m(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f26825f);
                    s(bytes.length);
                    this.f26829a.write(bytes);
                    return this;
                }
            } else if (obj instanceof java.util.Collection) {
                java.util.Iterator it = ((java.util.Collection) obj).iterator();
                while (it.hasNext()) {
                    h(cVar, it.next(), false);
                }
            } else if (obj instanceof java.util.Map) {
                java.util.Iterator it2 = ((java.util.Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    p(f26828i, cVar, (java.util.Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof java.lang.Double) {
                    f(cVar, ((java.lang.Double) obj).doubleValue(), z9);
                    return this;
                }
                if (obj instanceof java.lang.Float) {
                    g(cVar, ((java.lang.Float) obj).floatValue(), z9);
                    return this;
                }
                if (obj instanceof java.lang.Number) {
                    j(cVar, ((java.lang.Number) obj).longValue(), z9);
                    return this;
                }
                if (obj instanceof java.lang.Boolean) {
                    i(cVar, ((java.lang.Boolean) obj).booleanValue() ? 1 : 0, z9);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    G5.d dVar = (G5.d) this.f26830b.get(obj.getClass());
                    if (dVar != null) {
                        p(dVar, cVar, obj, z9);
                        return this;
                    }
                    G5.f fVar = (G5.f) this.f26831c.get(obj.getClass());
                    if (fVar != null) {
                        q(fVar, cVar, obj, z9);
                        return this;
                    }
                    if (obj instanceof k4.L0) {
                        i(cVar, ((k4.L0) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof java.lang.Enum) {
                        i(cVar, ((java.lang.Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f26832d, cVar, obj, z9);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z9 || bArr.length != 0) {
                    s((m(cVar) << 3) | 2);
                    s(bArr.length);
                    this.f26829a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final k4.P0 i(G5.c cVar, int i9, boolean z9) {
        if (!z9 || i9 != 0) {
            k4.N0 o9 = o(cVar);
            int ordinal = o9.zzb().ordinal();
            if (ordinal == 0) {
                s(o9.zza() << 3);
                s(i9);
                return this;
            }
            if (ordinal == 1) {
                s(o9.zza() << 3);
                s((i9 + i9) ^ (i9 >> 31));
                return this;
            }
            if (ordinal == 2) {
                s((o9.zza() << 3) | 5);
                this.f26829a.write(r(4).putInt(i9).array());
                return this;
            }
        }
        return this;
    }

    final k4.P0 j(G5.c cVar, long j9, boolean z9) {
        if (!z9 || j9 != 0) {
            k4.N0 o9 = o(cVar);
            int ordinal = o9.zzb().ordinal();
            if (ordinal == 0) {
                s(o9.zza() << 3);
                t(j9);
                return this;
            }
            if (ordinal == 1) {
                s(o9.zza() << 3);
                t((j9 >> 63) ^ (j9 + j9));
                return this;
            }
            if (ordinal == 2) {
                s((o9.zza() << 3) | 1);
                this.f26829a.write(r(8).putLong(j9).array());
                return this;
            }
        }
        return this;
    }

    final k4.P0 k(java.lang.Object obj) {
        if (obj == null) {
            return this;
        }
        G5.d dVar = (G5.d) this.f26830b.get(obj.getClass());
        if (dVar == null) {
            throw new G5.b("No encoder for ".concat(java.lang.String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
