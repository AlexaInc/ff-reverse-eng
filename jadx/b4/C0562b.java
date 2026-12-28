package b4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.internal.AbstractC0817c;
import p3.AbstractC2281b;
import p3.AbstractC2282c;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;

/* renamed from: b4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0562b extends AbstractC0817c {

    /* renamed from: K, reason: collision with root package name */
    private final Bundle f9067K;

    public C0562b(Context context, Looper looper, C2539d c2539d, AbstractC2282c abstractC2282c, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 16, c2539d, interfaceC2478e, interfaceC2483j);
        this.f9067K = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        return this.f9067K;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return AbstractC0820j.f12944a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final boolean n() {
        C2539d k02 = k0();
        return (TextUtils.isEmpty(k02.b()) || k02.e(AbstractC2281b.f22832a).isEmpty()) ? false : true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return queryLocalInterface instanceof c ? (c) queryLocalInterface : new c(iBinder);
    }
}
