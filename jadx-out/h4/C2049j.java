package h4;

/* renamed from: h4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2049j extends h4.AbstractC2031a implements h4.InterfaceC2053l {
    C2049j(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.recall.IRecallService");
    }

    @Override // h4.InterfaceC2053l
    public final void C1(h4.InterfaceC2047i interfaceC2047i, java.lang.String str) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, interfaceC2047i);
        f9.writeString("unusedServerClientId");
        k(2, f9);
    }
}
