package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w extends com.google.android.play.deku.c implements android.os.IInterface {
    w(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IGameStateListener");
    }

    public final void k(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(1, f9);
    }
}
