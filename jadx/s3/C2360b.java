package s3;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import w3.i;

/* renamed from: s3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2360b implements i {

    /* renamed from: a, reason: collision with root package name */
    private final Status f23034a;

    /* renamed from: b, reason: collision with root package name */
    private final GoogleSignInAccount f23035b;

    public C2360b(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f23035b = googleSignInAccount;
        this.f23034a = status;
    }

    @Override // w3.i
    public Status getStatus() {
        return this.f23034a;
    }

    public GoogleSignInAccount i() {
        return this.f23035b;
    }
}
