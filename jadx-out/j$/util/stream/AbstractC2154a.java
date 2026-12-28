package j$.util.stream;

/* renamed from: j$.util.stream.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2154a implements j$.util.stream.InterfaceC2184g, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25697a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25698b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25699c;

    /* renamed from: d, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25700d;

    /* renamed from: e, reason: collision with root package name */
    public int f25701e;

    /* renamed from: f, reason: collision with root package name */
    public int f25702f;

    /* renamed from: g, reason: collision with root package name */
    public j$.util.Spliterator f25703g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f25704h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f25705i;

    /* renamed from: j, reason: collision with root package name */
    public java.lang.Runnable f25706j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f25707k;

    public abstract j$.util.stream.D0 F(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, boolean z9, java.util.function.IntFunction intFunction);

    public abstract boolean H(j$.util.Spliterator spliterator, j$.util.stream.InterfaceC2192h2 interfaceC2192h2);

    public abstract j$.util.stream.V2 I();

    public abstract j$.util.stream.InterfaceC2259v0 J(long j9, java.util.function.IntFunction intFunction);

    public abstract boolean M();

    public abstract j$.util.stream.InterfaceC2192h2 N(int i9, j$.util.stream.InterfaceC2192h2 interfaceC2192h2);

    public abstract j$.util.Spliterator Q(j$.util.stream.AbstractC2154a abstractC2154a, java.util.function.Supplier supplier, boolean z9);

    public AbstractC2154a(j$.util.Spliterator spliterator, int i9, boolean z9) {
        this.f25698b = null;
        this.f25703g = spliterator;
        this.f25697a = this;
        int i10 = j$.util.stream.U2.f25638g & i9;
        this.f25699c = i10;
        this.f25702f = (~(i10 << 1)) & j$.util.stream.U2.f25643l;
        this.f25701e = 0;
        this.f25707k = z9;
    }

    public AbstractC2154a(j$.util.stream.AbstractC2154a abstractC2154a, int i9) {
        if (abstractC2154a.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC2154a.f25704h = true;
        abstractC2154a.f25700d = this;
        this.f25698b = abstractC2154a;
        this.f25699c = j$.util.stream.U2.f25639h & i9;
        this.f25702f = j$.util.stream.U2.m(i9, abstractC2154a.f25702f);
        j$.util.stream.AbstractC2154a abstractC2154a2 = abstractC2154a.f25697a;
        this.f25697a = abstractC2154a2;
        if (M()) {
            abstractC2154a2.f25705i = true;
        }
        this.f25701e = abstractC2154a.f25701e + 1;
    }

    public final java.lang.Object D(j$.util.stream.A3 a32) {
        if (this.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        this.f25704h = true;
        if (this.f25697a.f25707k) {
            return a32.c(this, O(a32.d()));
        }
        return a32.b(this, O(a32.d()));
    }

    public final j$.util.stream.D0 E(java.util.function.IntFunction intFunction) {
        j$.util.stream.AbstractC2154a abstractC2154a;
        if (this.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        this.f25704h = true;
        if (this.f25697a.f25707k && (abstractC2154a = this.f25698b) != null && M()) {
            this.f25701e = 0;
            return K(abstractC2154a, abstractC2154a.O(0), intFunction);
        }
        return C(O(0), true, intFunction);
    }

    public final j$.util.Spliterator P() {
        j$.util.stream.AbstractC2154a abstractC2154a = this.f25697a;
        if (this != abstractC2154a) {
            throw new java.lang.IllegalStateException();
        }
        if (this.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        this.f25704h = true;
        j$.util.Spliterator spliterator = abstractC2154a.f25703g;
        if (spliterator != null) {
            abstractC2154a.f25703g = null;
            return spliterator;
        }
        throw new java.lang.IllegalStateException("source already consumed or closed");
    }

    @Override // j$.util.stream.InterfaceC2184g
    public final j$.util.stream.InterfaceC2184g sequential() {
        this.f25697a.f25707k = false;
        return this;
    }

    @Override // j$.util.stream.InterfaceC2184g
    public final j$.util.stream.InterfaceC2184g parallel() {
        this.f25697a.f25707k = true;
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f25704h = true;
        this.f25703g = null;
        j$.util.stream.AbstractC2154a abstractC2154a = this.f25697a;
        java.lang.Runnable runnable = abstractC2154a.f25706j;
        if (runnable != null) {
            abstractC2154a.f25706j = null;
            runnable.run();
        }
    }

    @Override // j$.util.stream.InterfaceC2184g
    public final j$.util.stream.InterfaceC2184g onClose(java.lang.Runnable runnable) {
        if (this.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        j$.util.Objects.requireNonNull(runnable);
        j$.util.stream.AbstractC2154a abstractC2154a = this.f25697a;
        java.lang.Runnable runnable2 = abstractC2154a.f25706j;
        if (runnable2 != null) {
            runnable = new j$.util.stream.z3(runnable2, runnable);
        }
        abstractC2154a.f25706j = runnable;
        return this;
    }

    @Override // j$.util.stream.InterfaceC2184g
    public j$.util.Spliterator spliterator() {
        if (this.f25704h) {
            throw new java.lang.IllegalStateException("stream has already been operated upon or closed");
        }
        this.f25704h = true;
        j$.util.stream.AbstractC2154a abstractC2154a = this.f25697a;
        if (this == abstractC2154a) {
            j$.util.Spliterator spliterator = abstractC2154a.f25703g;
            if (spliterator != null) {
                abstractC2154a.f25703g = null;
                return spliterator;
            }
            throw new java.lang.IllegalStateException("source already consumed or closed");
        }
        return Q(this, new j$.util.C2150o(2, this), abstractC2154a.f25707k);
    }

    public final j$.util.stream.D0 C(j$.util.Spliterator spliterator, boolean z9, java.util.function.IntFunction intFunction) {
        if (this.f25697a.f25707k) {
            return F(this, spliterator, z9, intFunction);
        }
        j$.util.stream.InterfaceC2259v0 J9 = J(G(spliterator), intFunction);
        R(spliterator, J9);
        return J9.a();
    }

    @Override // j$.util.stream.InterfaceC2184g
    public final boolean isParallel() {
        return this.f25697a.f25707k;
    }

    public final j$.util.Spliterator O(int i9) {
        int i10;
        int i11;
        j$.util.stream.AbstractC2154a abstractC2154a = this.f25697a;
        j$.util.Spliterator spliterator = abstractC2154a.f25703g;
        if (spliterator != null) {
            abstractC2154a.f25703g = null;
            if (abstractC2154a.f25707k && abstractC2154a.f25705i) {
                j$.util.stream.AbstractC2154a abstractC2154a2 = abstractC2154a.f25700d;
                int i12 = 1;
                while (abstractC2154a != this) {
                    int i13 = abstractC2154a2.f25699c;
                    if (abstractC2154a2.M()) {
                        if (j$.util.stream.U2.SHORT_CIRCUIT.r(i13)) {
                            i13 &= ~j$.util.stream.U2.f25652u;
                        }
                        spliterator = abstractC2154a2.L(abstractC2154a, spliterator);
                        if (spliterator.hasCharacteristics(64)) {
                            i10 = (~j$.util.stream.U2.f25651t) & i13;
                            i11 = j$.util.stream.U2.f25650s;
                        } else {
                            i10 = (~j$.util.stream.U2.f25650s) & i13;
                            i11 = j$.util.stream.U2.f25651t;
                        }
                        i13 = i10 | i11;
                        i12 = 0;
                    }
                    int i14 = i12 + 1;
                    abstractC2154a2.f25701e = i12;
                    abstractC2154a2.f25702f = j$.util.stream.U2.m(i13, abstractC2154a.f25702f);
                    j$.util.stream.AbstractC2154a abstractC2154a3 = abstractC2154a2;
                    abstractC2154a2 = abstractC2154a2.f25700d;
                    abstractC2154a = abstractC2154a3;
                    i12 = i14;
                }
            }
            if (i9 != 0) {
                this.f25702f = j$.util.stream.U2.m(i9, this.f25702f);
            }
            return spliterator;
        }
        throw new java.lang.IllegalStateException("source already consumed or closed");
    }

    public final long G(j$.util.Spliterator spliterator) {
        if (j$.util.stream.U2.SIZED.r(this.f25702f)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    public final j$.util.stream.InterfaceC2192h2 R(j$.util.Spliterator spliterator, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        A(spliterator, S((j$.util.stream.InterfaceC2192h2) j$.util.Objects.requireNonNull(interfaceC2192h2)));
        return interfaceC2192h2;
    }

    public final void A(j$.util.Spliterator spliterator, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        j$.util.Objects.requireNonNull(interfaceC2192h2);
        if (!j$.util.stream.U2.SHORT_CIRCUIT.r(this.f25702f)) {
            interfaceC2192h2.l(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(interfaceC2192h2);
            interfaceC2192h2.k();
            return;
        }
        B(spliterator, interfaceC2192h2);
    }

    public final boolean B(j$.util.Spliterator spliterator, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        j$.util.stream.AbstractC2154a abstractC2154a = this;
        while (abstractC2154a.f25701e > 0) {
            abstractC2154a = abstractC2154a.f25698b;
        }
        interfaceC2192h2.l(spliterator.getExactSizeIfKnown());
        boolean H9 = abstractC2154a.H(spliterator, interfaceC2192h2);
        interfaceC2192h2.k();
        return H9;
    }

    public final j$.util.stream.InterfaceC2192h2 S(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        j$.util.Objects.requireNonNull(interfaceC2192h2);
        j$.util.stream.AbstractC2154a abstractC2154a = this;
        while (abstractC2154a.f25701e > 0) {
            j$.util.stream.AbstractC2154a abstractC2154a2 = abstractC2154a.f25698b;
            interfaceC2192h2 = abstractC2154a.N(abstractC2154a2.f25702f, interfaceC2192h2);
            abstractC2154a = abstractC2154a2;
        }
        return interfaceC2192h2;
    }

    public final j$.util.Spliterator T(j$.util.Spliterator spliterator) {
        return this.f25701e == 0 ? spliterator : Q(this, new j$.util.C2150o(3, spliterator), this.f25697a.f25707k);
    }

    public j$.util.stream.D0 K(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, java.util.function.IntFunction intFunction) {
        throw new java.lang.UnsupportedOperationException("Parallel evaluation is not supported");
    }

    public j$.util.Spliterator L(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        return K(abstractC2154a, spliterator, new j$.time.z(10)).spliterator();
    }
}
