package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class W4 extends AbstractC1044p4 {

    /* renamed from: a, reason: collision with root package name */
    private final Z4 f14537a;

    /* renamed from: b, reason: collision with root package name */
    protected Z4 f14538b;

    protected W4(Z4 z42) {
        this.f14537a = z42;
        if (z42.B()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f14538b = z42.o();
    }

    private static void k(Object obj, Object obj2) {
        F5.a().b(obj.getClass()).f(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1044p4
    public final /* bridge */ /* synthetic */ AbstractC1044p4 g(byte[] bArr, int i5, int i6) {
        P4 p42 = P4.f14425c;
        int i7 = F5.f14267d;
        s(bArr, 0, i6, P4.f14425c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1044p4
    public final /* bridge */ /* synthetic */ AbstractC1044p4 h(byte[] bArr, int i5, int i6, P4 p42) {
        s(bArr, 0, i6, p42);
        return this;
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final W4 clone() {
        W4 w42 = (W4) this.f14537a.E(5, null, null);
        w42.f14538b = n();
        return w42;
    }

    public final W4 q(Z4 z42) {
        if (!this.f14537a.equals(z42)) {
            if (!this.f14538b.B()) {
                w();
            }
            k(this.f14538b, z42);
        }
        return this;
    }

    public final W4 s(byte[] bArr, int i5, int i6, P4 p42) {
        if (!this.f14538b.B()) {
            w();
        }
        try {
            F5.a().b(this.f14538b.getClass()).h(this.f14538b, bArr, 0, i6, new C1075t4(p42));
            return this;
        } catch (C0983i5 e5) {
            throw e5;
        } catch (IOException e6) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e6);
        } catch (IndexOutOfBoundsException unused) {
            throw new C0983i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final Z4 t() {
        Z4 n5 = n();
        if (n5.i()) {
            return n5;
        }
        throw new N5(n5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1100w5
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public Z4 n() {
        if (!this.f14538b.B()) {
            return this.f14538b;
        }
        this.f14538b.x();
        return this.f14538b;
    }

    protected final void v() {
        if (this.f14538b.B()) {
            return;
        }
        w();
    }

    protected void w() {
        Z4 o5 = this.f14537a.o();
        k(o5, this.f14538b);
        this.f14538b = o5;
    }
}
