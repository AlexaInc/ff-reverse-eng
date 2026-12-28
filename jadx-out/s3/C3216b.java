package s3;

/* renamed from: s3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3216b implements w3.i {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.Status f30625a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.auth.api.signin.GoogleSignInAccount f30626b;

    public C3216b(com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, com.google.android.gms.common.api.Status status) {
        this.f30626b = googleSignInAccount;
        this.f30625a = status;
    }

    @Override // w3.i
    public com.google.android.gms.common.api.Status getStatus() {
        return this.f30625a;
    }

    public com.google.android.gms.auth.api.signin.GoogleSignInAccount i() {
        return this.f30626b;
    }
}
