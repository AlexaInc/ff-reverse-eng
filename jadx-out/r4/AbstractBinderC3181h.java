package r4;

/* renamed from: r4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3181h extends com.google.android.gms.internal.measurement.P implements r4.InterfaceC3182i {
    public AbstractBinderC3181h() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        java.util.ArrayList createTypedArrayList = parcel.createTypedArrayList(com.google.android.gms.measurement.internal.zzov.CREATOR);
        com.google.android.gms.internal.measurement.Q.c(parcel);
        h1(createTypedArrayList);
        return true;
    }
}
