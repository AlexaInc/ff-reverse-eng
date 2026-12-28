package t3;

/* renamed from: t3.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BinderC3284t extends t3.AbstractBinderC3279o {

    /* renamed from: g, reason: collision with root package name */
    private final android.content.Context f30815g;

    public BinderC3284t(android.content.Context context) {
        this.f30815g = context;
    }

    private final void g() {
        if (com.google.android.gms.common.util.s.a(this.f30815g, android.os.Binder.getCallingUid())) {
            return;
        }
        throw new java.lang.SecurityException("Calling UID " + android.os.Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // t3.InterfaceC3280p
    public final void L() {
        g();
        t3.C3266b b9 = t3.C3266b.b(this.f30815g);
        com.google.android.gms.auth.api.signin.GoogleSignInAccount c9 = b9.c();
        com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15656l;
        if (c9 != null) {
            googleSignInOptions = b9.d();
        }
        com.google.android.gms.auth.api.signin.b a9 = com.google.android.gms.auth.api.signin.a.a(this.f30815g, googleSignInOptions);
        if (c9 != null) {
            a9.x();
        } else {
            a9.y();
        }
    }

    @Override // t3.InterfaceC3280p
    public final void s() {
        g();
        t3.C3278n.b(this.f30815g).c();
    }
}
