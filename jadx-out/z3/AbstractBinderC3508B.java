package z3;

/* renamed from: z3.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3508B extends f4.n implements z3.C {
    public static z3.C g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return queryLocalInterface instanceof z3.C ? (z3.C) queryLocalInterface : new z3.C3507A(iBinder);
    }
}
