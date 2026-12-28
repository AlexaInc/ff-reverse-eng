package h4;

/* renamed from: h4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC2045h extends h4.AbstractBinderC2063q implements h4.InterfaceC2047i {
    public AbstractBinderC2045h() {
        super("com.google.android.gms.games.internal.recall.IRecallCallbacks");
    }

    @Override // h4.AbstractBinderC2063q
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 2) {
            com.google.android.gms.internal.games_v2.zzau zzauVar = (com.google.android.gms.internal.games_v2.zzau) h4.S.a(parcel, com.google.android.gms.internal.games_v2.zzau.CREATOR);
            h4.S.b(parcel);
            w(zzauVar);
            return true;
        }
        if (i9 != 3) {
            return false;
        }
        com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) h4.S.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
        h4.S.b(parcel);
        W0(status);
        return true;
    }
}
