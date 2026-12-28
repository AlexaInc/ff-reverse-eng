package z3;

/* renamed from: z3.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3507A extends f4.AbstractC1954a implements z3.C {
    C3507A(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // z3.C
    public final com.google.android.gms.common.zzr P0(com.google.android.gms.common.zzp zzpVar) {
        android.os.Parcel g9 = g();
        f4.o.c(g9, zzpVar);
        android.os.Parcel f9 = f(6, g9);
        com.google.android.gms.common.zzr zzrVar = (com.google.android.gms.common.zzr) f4.o.b(f9, com.google.android.gms.common.zzr.CREATOR);
        f9.recycle();
        return zzrVar;
    }

    @Override // z3.C
    public final boolean e() {
        android.os.Parcel f9 = f(7, g());
        boolean a9 = f4.o.a(f9);
        f9.recycle();
        return a9;
    }

    @Override // z3.C
    public final com.google.android.gms.common.zzr n1(com.google.android.gms.common.zzp zzpVar) {
        android.os.Parcel g9 = g();
        f4.o.c(g9, zzpVar);
        android.os.Parcel f9 = f(8, g9);
        com.google.android.gms.common.zzr zzrVar = (com.google.android.gms.common.zzr) f4.o.b(f9, com.google.android.gms.common.zzr.CREATOR);
        f9.recycle();
        return zzrVar;
    }

    @Override // z3.C
    public final boolean p(com.google.android.gms.common.zzt zztVar, P3.a aVar) {
        android.os.Parcel g9 = g();
        f4.o.c(g9, zztVar);
        f4.o.d(g9, aVar);
        android.os.Parcel f9 = f(5, g9);
        boolean a9 = f4.o.a(f9);
        f9.recycle();
        return a9;
    }
}
