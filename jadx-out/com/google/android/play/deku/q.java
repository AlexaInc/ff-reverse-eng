package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q extends com.google.android.play.deku.d implements com.google.android.play.deku.r {
    public static com.google.android.play.deku.r g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.deku.protocol.IDekuBrokerService");
        return queryLocalInterface instanceof com.google.android.play.deku.r ? (com.google.android.play.deku.r) queryLocalInterface : new com.google.android.play.deku.p(iBinder);
    }
}
