package l4;

/* renamed from: l4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2795l implements G5.e {

    /* renamed from: f, reason: collision with root package name */
    private static final java.nio.charset.Charset f28262f = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f28263g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f28264h;

    /* renamed from: i, reason: collision with root package name */
    private static final G5.d f28265i;

    /* renamed from: a, reason: collision with root package name */
    private java.io.OutputStream f28266a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f28267b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f28268c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.d f28269d;

    /* renamed from: e, reason: collision with root package name */
    private final l4.C2823p f28270e = new l4.C2823p(this);

    static {
        G5.c.b a9 = G5.c.a("key");
        l4.C2753f c2753f = new l4.C2753f();
        c2753f.a(1);
        f28263g = a9.b(c2753f.b()).a();
        G5.c.b a10 = G5.c.a("value");
        l4.C2753f c2753f2 = new l4.C2753f();
        c2753f2.a(2);
        f28264h = a10.b(c2753f2.b()).a();
        f28265i = new G5.d() { // from class: l4.k
            @Override // G5.d
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                l4.C2795l.l((java.util.Map.Entry) obj, (G5.e) obj2);
            }
        };
    }

    C2795l(java.io.OutputStream outputStream, java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f28266a = outputStream;
        this.f28267b = map;
        this.f28268c = map2;
        this.f28269d = dVar;
    }

    static /* synthetic */ void l(java.util.Map.Entry entry, G5.e eVar) {
        eVar.a(f28263g, entry.getKey());
        eVar.a(f28264h, entry.getValue());
    }

    private static int m(G5.c cVar) {
        l4.InterfaceC2781j interfaceC2781j = (l4.InterfaceC2781j) cVar.c(l4.InterfaceC2781j.class);
        if (interfaceC2781j != null) {
            return interfaceC2781j.zza();
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final long n(G5.d dVar, java.lang.Object obj) {
        l4.C2760g c2760g = new l4.C2760g();
        try {
            java.io.OutputStream outputStream = this.f28266a;
            this.f28266a = c2760g;
            try {
                dVar.a(obj, this);
                this.f28266a = outputStream;
                long a9 = c2760g.a();
                c2760g.close();
                return a9;
            } catch (java.lang.Throwable th) {
                this.f28266a = outputStream;
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            try {
                c2760g.close();
            } catch (java.lang.Throwable th3) {
                try {
                    java.lang.Throwable.class.getDeclaredMethod("addSuppressed", java.lang.Throwable.class).invoke(th2, th3);
                } catch (java.lang.Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static l4.InterfaceC2781j o(G5.c cVar) {
        l4.InterfaceC2781j interfaceC2781j = (l4.InterfaceC2781j) cVar.c(l4.InterfaceC2781j.class);
        if (interfaceC2781j != null) {
            return interfaceC2781j;
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private final l4.C2795l p(G5.d dVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        long n9 = n(dVar, obj);
        if (z9 && n9 == 0) {
            return this;
        }
        s((m(cVar) << 3) | 2);
        t(n9);
        dVar.a(obj, this);
        return this;
    }

    private final l4.C2795l q(G5.f fVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        this.f28270e.a(cVar, z9);
        fVar.a(obj, this.f28270e);
        return this;
    }

    private static java.nio.ByteBuffer r(int i9) {
        return java.nio.ByteBuffer.allocate(i9).order(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i9) {
        while (true) {
            long j9 = i9 & (-128);
            java.io.OutputStream outputStream = this.f28266a;
            if (j9 == 0) {
                outputStream.write(i9 & 127);
                return;
            } else {
                outputStream.write((i9 & 127) | 128);
                i9 >>>= 7;
            }
        }
    }

    private final void t(long j9) {
        while (true) {
            long j10 = (-128) & j9;
            java.io.OutputStream outputStream = this.f28266a;
            if (j10 == 0) {
                outputStream.write(((int) j9) & 127);
                return;
            } else {
                outputStream.write((((int) j9) & 127) | 128);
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
        this.f28266a.write(r(8).putDouble(d9).array());
        return this;
    }

    final G5.e g(G5.c cVar, float f9, boolean z9) {
        if (z9 && f9 == 0.0f) {
            return this;
        }
        s((m(cVar) << 3) | 5);
        this.f28266a.write(r(4).putFloat(f9).array());
        return this;
    }

    final G5.e h(G5.c cVar, java.lang.Object obj, boolean z9) {
        if (obj != null) {
            if (obj instanceof java.lang.CharSequence) {
                java.lang.CharSequence charSequence = (java.lang.CharSequence) obj;
                if (!z9 || charSequence.length() != 0) {
                    s((m(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f28262f);
                    s(bytes.length);
                    this.f28266a.write(bytes);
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
                    p(f28265i, cVar, (java.util.Map.Entry) it2.next(), false);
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
                    G5.d dVar = (G5.d) this.f28267b.get(obj.getClass());
                    if (dVar != null) {
                        p(dVar, cVar, obj, z9);
                        return this;
                    }
                    G5.f fVar = (G5.f) this.f28268c.get(obj.getClass());
                    if (fVar != null) {
                        q(fVar, cVar, obj, z9);
                        return this;
                    }
                    if (obj instanceof l4.InterfaceC2767h) {
                        i(cVar, ((l4.InterfaceC2767h) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof java.lang.Enum) {
                        i(cVar, ((java.lang.Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f28269d, cVar, obj, z9);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z9 || bArr.length != 0) {
                    s((m(cVar) << 3) | 2);
                    s(bArr.length);
                    this.f28266a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final l4.C2795l i(G5.c cVar, int i9, boolean z9) {
        if (!z9 || i9 != 0) {
            l4.InterfaceC2781j o9 = o(cVar);
            l4.EnumC2774i enumC2774i = l4.EnumC2774i.DEFAULT;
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
                this.f28266a.write(r(4).putInt(i9).array());
                return this;
            }
        }
        return this;
    }

    final l4.C2795l j(G5.c cVar, long j9, boolean z9) {
        if (!z9 || j9 != 0) {
            l4.InterfaceC2781j o9 = o(cVar);
            l4.EnumC2774i enumC2774i = l4.EnumC2774i.DEFAULT;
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
                this.f28266a.write(r(8).putLong(j9).array());
                return this;
            }
        }
        return this;
    }

    final l4.C2795l k(java.lang.Object obj) {
        if (obj == null) {
            return this;
        }
        G5.d dVar = (G5.d) this.f28267b.get(obj.getClass());
        if (dVar == null) {
            throw new G5.b("No encoder for ".concat(java.lang.String.valueOf(obj.getClass())));
        }
        dVar.a(obj, this);
        return this;
    }
}
