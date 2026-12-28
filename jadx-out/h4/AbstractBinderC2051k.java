package h4;

/* renamed from: h4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC2051k extends h4.AbstractBinderC2063q implements h4.InterfaceC2053l {
    public static h4.InterfaceC2053l g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.recall.IRecallService");
        return queryLocalInterface instanceof h4.InterfaceC2053l ? (h4.InterfaceC2053l) queryLocalInterface : new h4.C2049j(iBinder);
    }
}
