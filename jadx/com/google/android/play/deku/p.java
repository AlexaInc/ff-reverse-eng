package com.google.android.play.deku;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p extends c implements r {
    p(IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IDekuBrokerService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.deku.r
    public final void r(t tVar, String str, int i5, Bundle bundle) {
        Parcel f5 = f();
        int i6 = e.f18237a;
        if (tVar == 0) {
            f5.writeStrongBinder(null);
        } else {
            f5.writeStrongBinder(tVar);
        }
        f5.writeString(str);
        f5.writeInt(16);
        e.b(f5, bundle);
        g(1, f5);
    }
}
