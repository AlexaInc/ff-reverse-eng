package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f extends h4.AbstractBinderC2063q implements U3.g {
    public f() {
        super("com.google.android.gms.games.internal.IGamesClient");
    }

    @Override // h4.AbstractBinderC2063q
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 1001) {
            return false;
        }
        com.google.android.gms.internal.games_v2.zzan zzb = zzb();
        parcel2.writeNoException();
        int i11 = h4.S.f24414b;
        parcel2.writeInt(1);
        zzb.writeToParcel(parcel2, 1);
        return true;
    }
}
