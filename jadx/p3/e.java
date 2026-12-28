package p3;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import t3.C2382g;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e extends a.AbstractC0184a {
    e() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0184a
    public final /* synthetic */ a.f a(Context context, Looper looper, C2539d c2539d, Object obj, c.a aVar, c.b bVar) {
        return new C2382g(context, looper, c2539d, (GoogleSignInOptions) obj, aVar, bVar);
    }
}
