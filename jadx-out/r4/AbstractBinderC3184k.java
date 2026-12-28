package r4;

/* renamed from: r4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3184k extends com.google.android.gms.internal.measurement.P implements r4.InterfaceC3185l {
    public AbstractBinderC3184k() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        com.google.android.gms.measurement.internal.zzpe zzpeVar = (com.google.android.gms.measurement.internal.zzpe) com.google.android.gms.internal.measurement.Q.a(parcel, com.google.android.gms.measurement.internal.zzpe.CREATOR);
        com.google.android.gms.internal.measurement.Q.c(parcel);
        q0(zzpeVar);
        return true;
    }
}
