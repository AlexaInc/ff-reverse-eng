package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p extends com.google.android.play.deku.c implements com.google.android.play.deku.r {
    p(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IDekuBrokerService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.deku.r
    public final void r(com.google.android.play.deku.t tVar, java.lang.String str, int i9, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        int i10 = com.google.android.play.deku.e.f21320a;
        if (tVar == 0) {
            f9.writeStrongBinder(null);
        } else {
            f9.writeStrongBinder(tVar);
        }
        f9.writeString(str);
        f9.writeInt(16);
        com.google.android.play.deku.e.b(f9, bundle);
        g(1, f9);
    }
}
