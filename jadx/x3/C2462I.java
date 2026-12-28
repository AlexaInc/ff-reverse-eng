package x3;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApi;

/* renamed from: x3.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2462I extends AbstractC2496w {

    /* renamed from: c, reason: collision with root package name */
    private final GoogleApi f23898c;

    public C2462I(GoogleApi googleApi) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f23898c = googleApi;
    }

    @Override // com.google.android.gms.common.api.c
    public final com.google.android.gms.common.api.internal.a a(com.google.android.gms.common.api.internal.a aVar) {
        return this.f23898c.k(aVar);
    }

    @Override // com.google.android.gms.common.api.c
    public final Context c() {
        return this.f23898c.o();
    }

    @Override // com.google.android.gms.common.api.c
    public final Looper d() {
        return this.f23898c.q();
    }
}
