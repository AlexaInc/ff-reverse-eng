package c4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.AbstractC0817c;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f extends AbstractC0817c {

    /* renamed from: K, reason: collision with root package name */
    private final p3.g f9394K;

    public f(Context context, Looper looper, C2539d c2539d, p3.g gVar, c.a aVar, c.b bVar) {
        super(context, looper, 68, c2539d, aVar, bVar);
        p3.f fVar = new p3.f(gVar == null ? p3.g.f22838d : gVar);
        fVar.a(b.a());
        this.f9394K = new p3.g(fVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        return this.f9394K.a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof g ? (g) queryLocalInterface : new g(iBinder);
    }
}
