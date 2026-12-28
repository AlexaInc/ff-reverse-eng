package t3;

/* renamed from: t3.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3283s extends c4.AbstractC0978a implements android.os.IInterface {
    C3283s(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void M1(t3.InterfaceC3282r interfaceC3282r, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        android.os.Parcel f9 = f();
        c4.d.d(f9, interfaceC3282r);
        c4.d.c(f9, googleSignInOptions);
        g(102, f9);
    }

    public final void k(t3.InterfaceC3282r interfaceC3282r, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        android.os.Parcel f9 = f();
        c4.d.d(f9, interfaceC3282r);
        c4.d.c(f9, googleSignInOptions);
        g(103, f9);
    }
}
