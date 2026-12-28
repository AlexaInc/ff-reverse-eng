package z3;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import f4.AbstractC1484a;

/* renamed from: z3.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2534A extends AbstractC1484a implements C {
    C2534A(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // z3.C
    public final zzr P0(zzp zzpVar) {
        Parcel g5 = g();
        f4.o.c(g5, zzpVar);
        Parcel f5 = f(6, g5);
        zzr zzrVar = (zzr) f4.o.b(f5, zzr.CREATOR);
        f5.recycle();
        return zzrVar;
    }

    @Override // z3.C
    public final boolean e() {
        Parcel f5 = f(7, g());
        boolean a5 = f4.o.a(f5);
        f5.recycle();
        return a5;
    }

    @Override // z3.C
    public final zzr n1(zzp zzpVar) {
        Parcel g5 = g();
        f4.o.c(g5, zzpVar);
        Parcel f5 = f(8, g5);
        zzr zzrVar = (zzr) f4.o.b(f5, zzr.CREATOR);
        f5.recycle();
        return zzrVar;
    }

    @Override // z3.C
    public final boolean p(zzt zztVar, P3.a aVar) {
        Parcel g5 = g();
        f4.o.c(g5, zztVar);
        f4.o.d(g5, aVar);
        Parcel f5 = f(5, g5);
        boolean a5 = f4.o.a(f5);
        f5.recycle();
        return a5;
    }
}
