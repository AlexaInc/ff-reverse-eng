package I5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class e implements G5.e, G5.g {

    /* renamed from: a, reason: collision with root package name */
    private I5.e f1629a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1630b = true;

    /* renamed from: c, reason: collision with root package name */
    private final android.util.JsonWriter f1631c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f1632d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Map f1633e;

    /* renamed from: f, reason: collision with root package name */
    private final G5.d f1634f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f1635g;

    e(java.io.Writer writer, java.util.Map map, java.util.Map map2, G5.d dVar, boolean z9) {
        this.f1631c = new android.util.JsonWriter(writer);
        this.f1632d = map;
        this.f1633e = map2;
        this.f1634f = dVar;
        this.f1635g = z9;
    }

    private boolean t(java.lang.Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof java.util.Collection) || (obj instanceof java.util.Date) || (obj instanceof java.lang.Enum) || (obj instanceof java.lang.Number);
    }

    private I5.e w(java.lang.String str, java.lang.Object obj) {
        y();
        this.f1631c.name(str);
        if (obj != null) {
            return k(obj, false);
        }
        this.f1631c.nullValue();
        return this;
    }

    private I5.e x(java.lang.String str, java.lang.Object obj) {
        if (obj == null) {
            return this;
        }
        y();
        this.f1631c.name(str);
        return k(obj, false);
    }

    private void y() {
        if (!this.f1630b) {
            throw new java.lang.IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        I5.e eVar = this.f1629a;
        if (eVar != null) {
            eVar.y();
            this.f1629a.f1630b = false;
            this.f1629a = null;
            this.f1631c.endObject();
        }
    }

    @Override // G5.e
    public G5.e a(G5.c cVar, java.lang.Object obj) {
        return p(cVar.b(), obj);
    }

    @Override // G5.e
    public G5.e b(G5.c cVar, boolean z9) {
        return q(cVar.b(), z9);
    }

    @Override // G5.e
    public G5.e c(G5.c cVar, long j9) {
        return o(cVar.b(), j9);
    }

    @Override // G5.e
    public G5.e d(G5.c cVar, int i9) {
        return n(cVar.b(), i9);
    }

    @Override // G5.e
    public G5.e e(G5.c cVar, double d9) {
        return m(cVar.b(), d9);
    }

    public I5.e h(double d9) {
        y();
        this.f1631c.value(d9);
        return this;
    }

    public I5.e i(int i9) {
        y();
        this.f1631c.value(i9);
        return this;
    }

    public I5.e j(long j9) {
        y();
        this.f1631c.value(j9);
        return this;
    }

    I5.e k(java.lang.Object obj, boolean z9) {
        int i9 = 0;
        if (z9 && t(obj)) {
            throw new G5.b(java.lang.String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f1631c.nullValue();
            return this;
        }
        if (obj instanceof java.lang.Number) {
            this.f1631c.value((java.lang.Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof java.util.Collection) {
                this.f1631c.beginArray();
                java.util.Iterator it = ((java.util.Collection) obj).iterator();
                while (it.hasNext()) {
                    k(it.next(), false);
                }
                this.f1631c.endArray();
                return this;
            }
            if (obj instanceof java.util.Map) {
                this.f1631c.beginObject();
                for (java.util.Map.Entry entry : ((java.util.Map) obj).entrySet()) {
                    java.lang.Object key = entry.getKey();
                    try {
                        p((java.lang.String) key, entry.getValue());
                    } catch (java.lang.ClassCastException e9) {
                        throw new G5.b(java.lang.String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e9);
                    }
                }
                this.f1631c.endObject();
                return this;
            }
            G5.d dVar = (G5.d) this.f1632d.get(obj.getClass());
            if (dVar != null) {
                return v(dVar, obj, z9);
            }
            G5.f fVar = (G5.f) this.f1633e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof java.lang.Enum)) {
                return v(this.f1634f, obj, z9);
            }
            if (obj instanceof I5.f) {
                i(((I5.f) obj).getNumber());
                return this;
            }
            f(((java.lang.Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return s((byte[]) obj);
        }
        this.f1631c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i9 < length) {
                this.f1631c.value(r7[i9]);
                i9++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i9 < length2) {
                j(jArr[i9]);
                i9++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i9 < length3) {
                this.f1631c.value(dArr[i9]);
                i9++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i9 < length4) {
                this.f1631c.value(zArr[i9]);
                i9++;
            }
        } else if (obj instanceof java.lang.Number[]) {
            for (java.lang.Number number : (java.lang.Number[]) obj) {
                k(number, false);
            }
        } else {
            for (java.lang.Object obj2 : (java.lang.Object[]) obj) {
                k(obj2, false);
            }
        }
        this.f1631c.endArray();
        return this;
    }

    @Override // G5.g
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public I5.e f(java.lang.String str) {
        y();
        this.f1631c.value(str);
        return this;
    }

    public I5.e m(java.lang.String str, double d9) {
        y();
        this.f1631c.name(str);
        return h(d9);
    }

    public I5.e n(java.lang.String str, int i9) {
        y();
        this.f1631c.name(str);
        return i(i9);
    }

    public I5.e o(java.lang.String str, long j9) {
        y();
        this.f1631c.name(str);
        return j(j9);
    }

    public I5.e p(java.lang.String str, java.lang.Object obj) {
        return this.f1635g ? x(str, obj) : w(str, obj);
    }

    public I5.e q(java.lang.String str, boolean z9) {
        y();
        this.f1631c.name(str);
        return g(z9);
    }

    @Override // G5.g
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public I5.e g(boolean z9) {
        y();
        this.f1631c.value(z9);
        return this;
    }

    public I5.e s(byte[] bArr) {
        y();
        if (bArr == null) {
            this.f1631c.nullValue();
            return this;
        }
        this.f1631c.value(android.util.Base64.encodeToString(bArr, 2));
        return this;
    }

    void u() {
        y();
        this.f1631c.flush();
    }

    I5.e v(G5.d dVar, java.lang.Object obj, boolean z9) {
        if (!z9) {
            this.f1631c.beginObject();
        }
        dVar.a(obj, this);
        if (!z9) {
            this.f1631c.endObject();
        }
        return this;
    }
}
