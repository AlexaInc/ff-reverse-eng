package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class f implements G5.e {

    /* renamed from: f, reason: collision with root package name */
    private static final java.nio.charset.Charset f1849f = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f1850g = G5.c.a("key").b(J5.a.b().c(1).a()).a();

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f1851h = G5.c.a("value").b(J5.a.b().c(2).a()).a();

    /* renamed from: i, reason: collision with root package name */
    private static final G5.d f1852i = new G5.d() { // from class: J5.e
        @Override // G5.d
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            J5.f.f((java.util.Map.Entry) obj, (G5.e) obj2);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private java.io.OutputStream f1853a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f1854b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f1855c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.d f1856d;

    /* renamed from: e, reason: collision with root package name */
    private final J5.i f1857e = new J5.i(this);

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1858a;

        static {
            int[] iArr = new int[J5.d.a.values().length];
            f1858a = iArr;
            try {
                iArr[J5.d.a.DEFAULT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f1858a[J5.d.a.SIGNED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f1858a[J5.d.a.FIXED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    f(java.io.OutputStream outputStream, java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f1853a = outputStream;
        this.f1854b = map;
        this.f1855c = map2;
        this.f1856d = dVar;
    }

    public static /* synthetic */ void f(java.util.Map.Entry entry, G5.e eVar) {
        eVar.a(f1850g, entry.getKey());
        eVar.a(f1851h, entry.getValue());
    }

    private static java.nio.ByteBuffer p(int i9) {
        return java.nio.ByteBuffer.allocate(i9).order(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    private long q(G5.d dVar, java.lang.Object obj) {
        J5.b bVar = new J5.b();
        try {
            java.io.OutputStream outputStream = this.f1853a;
            this.f1853a = bVar;
            try {
                dVar.a(obj, this);
                this.f1853a = outputStream;
                long a9 = bVar.a();
                bVar.close();
                return a9;
            } catch (java.lang.Throwable th) {
                this.f1853a = outputStream;
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            try {
                bVar.close();
            } catch (java.lang.Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private J5.f r(G5.d dVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        long q9 = q(dVar, obj);
        if (z9 && q9 == 0) {
            return this;
        }
        w((v(cVar) << 3) | 2);
        x(q9);
        dVar.a(obj, this);
        return this;
    }

    private J5.f s(G5.f fVar, G5.c cVar, java.lang.Object obj, boolean z9) {
        this.f1857e.b(cVar, z9);
        fVar.a(obj, this.f1857e);
        return this;
    }

    private static J5.d u(G5.c cVar) {
        J5.d dVar = (J5.d) cVar.c(J5.d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private static int v(G5.c cVar) {
        J5.d dVar = (J5.d) cVar.c(J5.d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new G5.b("Field has no @Protobuf config");
    }

    private void w(int i9) {
        while ((i9 & (-128)) != 0) {
            this.f1853a.write((i9 & 127) | 128);
            i9 >>>= 7;
        }
        this.f1853a.write(i9 & 127);
    }

    private void x(long j9) {
        while (((-128) & j9) != 0) {
            this.f1853a.write((((int) j9) & 127) | 128);
            j9 >>>= 7;
        }
        this.f1853a.write(((int) j9) & 127);
    }

    @Override // G5.e
    public G5.e a(G5.c cVar, java.lang.Object obj) {
        return i(cVar, obj, true);
    }

    @Override // G5.e
    public G5.e e(G5.c cVar, double d9) {
        return g(cVar, d9, true);
    }

    G5.e g(G5.c cVar, double d9, boolean z9) {
        if (z9 && d9 == 0.0d) {
            return this;
        }
        w((v(cVar) << 3) | 1);
        this.f1853a.write(p(8).putDouble(d9).array());
        return this;
    }

    G5.e h(G5.c cVar, float f9, boolean z9) {
        if (z9 && f9 == 0.0f) {
            return this;
        }
        w((v(cVar) << 3) | 5);
        this.f1853a.write(p(4).putFloat(f9).array());
        return this;
    }

    G5.e i(G5.c cVar, java.lang.Object obj, boolean z9) {
        if (obj != null) {
            if (obj instanceof java.lang.CharSequence) {
                java.lang.CharSequence charSequence = (java.lang.CharSequence) obj;
                if (!z9 || charSequence.length() != 0) {
                    w((v(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f1849f);
                    w(bytes.length);
                    this.f1853a.write(bytes);
                    return this;
                }
            } else if (obj instanceof java.util.Collection) {
                java.util.Iterator it = ((java.util.Collection) obj).iterator();
                while (it.hasNext()) {
                    i(cVar, it.next(), false);
                }
            } else if (obj instanceof java.util.Map) {
                java.util.Iterator it2 = ((java.util.Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    r(f1852i, cVar, (java.util.Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof java.lang.Double) {
                    return g(cVar, ((java.lang.Double) obj).doubleValue(), z9);
                }
                if (obj instanceof java.lang.Float) {
                    return h(cVar, ((java.lang.Float) obj).floatValue(), z9);
                }
                if (obj instanceof java.lang.Number) {
                    return m(cVar, ((java.lang.Number) obj).longValue(), z9);
                }
                if (obj instanceof java.lang.Boolean) {
                    return o(cVar, ((java.lang.Boolean) obj).booleanValue(), z9);
                }
                if (!(obj instanceof byte[])) {
                    G5.d dVar = (G5.d) this.f1854b.get(obj.getClass());
                    if (dVar != null) {
                        return r(dVar, cVar, obj, z9);
                    }
                    G5.f fVar = (G5.f) this.f1855c.get(obj.getClass());
                    return fVar != null ? s(fVar, cVar, obj, z9) : obj instanceof J5.c ? d(cVar, ((J5.c) obj).getNumber()) : obj instanceof java.lang.Enum ? d(cVar, ((java.lang.Enum) obj).ordinal()) : r(this.f1856d, cVar, obj, z9);
                }
                byte[] bArr = (byte[]) obj;
                if (!z9 || bArr.length != 0) {
                    w((v(cVar) << 3) | 2);
                    w(bArr.length);
                    this.f1853a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // G5.e
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public J5.f d(G5.c cVar, int i9) {
        return k(cVar, i9, true);
    }

    J5.f k(G5.c cVar, int i9, boolean z9) {
        if (!z9 || i9 != 0) {
            J5.d u9 = u(cVar);
            int i10 = J5.f.a.f1858a[u9.intEncoding().ordinal()];
            if (i10 == 1) {
                w(u9.tag() << 3);
                w(i9);
                return this;
            }
            if (i10 == 2) {
                w(u9.tag() << 3);
                w((i9 << 1) ^ (i9 >> 31));
                return this;
            }
            if (i10 == 3) {
                w((u9.tag() << 3) | 5);
                this.f1853a.write(p(4).putInt(i9).array());
                return this;
            }
        }
        return this;
    }

    @Override // G5.e
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public J5.f c(G5.c cVar, long j9) {
        return m(cVar, j9, true);
    }

    J5.f m(G5.c cVar, long j9, boolean z9) {
        if (!z9 || j9 != 0) {
            J5.d u9 = u(cVar);
            int i9 = J5.f.a.f1858a[u9.intEncoding().ordinal()];
            if (i9 == 1) {
                w(u9.tag() << 3);
                x(j9);
                return this;
            }
            if (i9 == 2) {
                w(u9.tag() << 3);
                x((j9 >> 63) ^ (j9 << 1));
                return this;
            }
            if (i9 == 3) {
                w((u9.tag() << 3) | 1);
                this.f1853a.write(p(8).putLong(j9).array());
                return this;
            }
        }
        return this;
    }

    @Override // G5.e
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public J5.f b(G5.c cVar, boolean z9) {
        return o(cVar, z9, true);
    }

    J5.f o(G5.c cVar, boolean z9, boolean z10) {
        return k(cVar, z9 ? 1 : 0, z10);
    }

    J5.f t(java.lang.Object obj) {
        if (obj == null) {
            return this;
        }
        G5.d dVar = (G5.d) this.f1854b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new G5.b("No encoder for " + obj.getClass());
    }
}
