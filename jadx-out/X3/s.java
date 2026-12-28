package X3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s extends h4.AbstractBinderC2063q implements X3.t {
    public s() {
        super("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsServiceCallback");
    }

    @Override // h4.AbstractBinderC2063q
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) h4.S.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
            h4.S.b(parcel);
            o(status);
        } else if (i9 == 2) {
            com.google.android.gms.games.internal.v2.appshortcuts.zzh zzhVar = (com.google.android.gms.games.internal.v2.appshortcuts.zzh) h4.S.a(parcel, com.google.android.gms.games.internal.v2.appshortcuts.zzh.CREATOR);
            h4.S.b(parcel);
            z1(zzhVar);
        } else {
            if (i9 != 3) {
                return false;
            }
            android.content.Intent intent = (android.content.Intent) h4.S.a(parcel, android.content.Intent.CREATOR);
            h4.S.b(parcel);
            Y0(intent);
        }
        return true;
    }
}
