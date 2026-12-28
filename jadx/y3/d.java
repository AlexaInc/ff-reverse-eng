package y3;

import android.net.Uri;
import com.google.android.gms.common.data.DataHolder;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected final DataHolder f24070a;

    /* renamed from: b, reason: collision with root package name */
    protected int f24071b;

    /* renamed from: c, reason: collision with root package name */
    private int f24072c;

    public d(DataHolder dataHolder, int i5) {
        this.f24070a = (DataHolder) AbstractC2546k.l(dataHolder);
        v(i5);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (AbstractC2544i.a(Integer.valueOf(dVar.f24071b), Integer.valueOf(this.f24071b)) && AbstractC2544i.a(Integer.valueOf(dVar.f24072c), Integer.valueOf(this.f24072c)) && dVar.f24070a == this.f24070a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f24071b), Integer.valueOf(this.f24072c), this.f24070a);
    }

    protected boolean i(String str) {
        return this.f24070a.I2(str, this.f24071b, this.f24072c);
    }

    protected float l(String str) {
        return this.f24070a.R2(str, this.f24071b, this.f24072c);
    }

    protected int m(String str) {
        return this.f24070a.J2(str, this.f24071b, this.f24072c);
    }

    protected long n(String str) {
        return this.f24070a.K2(str, this.f24071b, this.f24072c);
    }

    protected String o(String str) {
        return this.f24070a.N2(str, this.f24071b, this.f24072c);
    }

    public boolean p(String str) {
        return this.f24070a.P2(str);
    }

    protected boolean q(String str) {
        return this.f24070a.Q2(str, this.f24071b, this.f24072c);
    }

    protected Uri r(String str) {
        String N22 = this.f24070a.N2(str, this.f24071b, this.f24072c);
        if (N22 == null) {
            return null;
        }
        return Uri.parse(N22);
    }

    protected final void v(int i5) {
        boolean z5 = false;
        if (i5 >= 0 && i5 < this.f24070a.getCount()) {
            z5 = true;
        }
        AbstractC2546k.p(z5);
        this.f24071b = i5;
        this.f24072c = this.f24070a.O2(i5);
    }
}
