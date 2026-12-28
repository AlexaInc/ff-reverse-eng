package j4;

import java.util.Arrays;

/* renamed from: j4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1656h {

    /* renamed from: a, reason: collision with root package name */
    Object[] f19524a = new Object[8];

    /* renamed from: b, reason: collision with root package name */
    int f19525b = 0;

    /* renamed from: c, reason: collision with root package name */
    C1655g f19526c;

    public final C1656h a(Object obj, Object obj2) {
        int i5 = this.f19525b + 1;
        Object[] objArr = this.f19524a;
        int length = objArr.length;
        int i6 = i5 + i5;
        if (i6 > length) {
            this.f19524a = Arrays.copyOf(objArr, AbstractC1650b.a(length, i6));
        }
        X.a(obj, obj2);
        Object[] objArr2 = this.f19524a;
        int i7 = this.f19525b;
        int i8 = i7 + i7;
        objArr2[i8] = obj;
        objArr2[i8 + 1] = obj2;
        this.f19525b = i7 + 1;
        return this;
    }

    public final AbstractC1657i b() {
        C1655g c1655g = this.f19526c;
        if (c1655g != null) {
            throw c1655g.a();
        }
        C1665q i5 = C1665q.i(this.f19525b, this.f19524a, this);
        C1655g c1655g2 = this.f19526c;
        if (c1655g2 == null) {
            return i5;
        }
        throw c1655g2.a();
    }
}
