package h4;

/* renamed from: h4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC2033b extends h4.AbstractBinderC2063q implements h4.InterfaceC2035c {
    public AbstractBinderC2033b() {
        super("com.google.android.gms.games.internal.connect.IGamesConnectCallbacks");
    }

    @Override // h4.AbstractBinderC2063q
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) h4.S.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
        com.google.android.gms.internal.games_v2.zzaa zzaaVar = (com.google.android.gms.internal.games_v2.zzaa) h4.S.a(parcel, com.google.android.gms.internal.games_v2.zzaa.CREATOR);
        h4.S.b(parcel);
        v1(status, zzaaVar);
        return true;
    }
}
