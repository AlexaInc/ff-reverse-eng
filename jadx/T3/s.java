package T3;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class s {

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f2565f = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    int f2566a = 4368;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f2567b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    GoogleSignInAccount f2568c = null;

    /* renamed from: d, reason: collision with root package name */
    String f2569d = null;

    /* renamed from: e, reason: collision with root package name */
    U3.t f2570e = U3.t.f2892d;

    /* synthetic */ s(r rVar) {
    }

    public final s a(String str) {
        this.f2569d = str;
        return this;
    }

    public final s b(U3.t tVar) {
        this.f2570e = (U3.t) AbstractC2546k.l(tVar);
        return this;
    }

    public final s c(GoogleSignInAccount googleSignInAccount) {
        this.f2568c = googleSignInAccount;
        return this;
    }

    public final s d(int i5) {
        this.f2566a = 2101523;
        return this;
    }

    public final u e() {
        return new u(false, true, 17, false, this.f2566a, null, this.f2567b, false, false, false, this.f2568c, null, 0, 9, this.f2569d, this.f2570e, null);
    }
}
