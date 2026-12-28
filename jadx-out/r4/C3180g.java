package r4;

/* renamed from: r4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3180g extends com.google.android.gms.internal.measurement.O implements r4.InterfaceC3182i {
    C3180g(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // r4.InterfaceC3182i
    public final void h1(java.util.List list) {
        android.os.Parcel f9 = f();
        f9.writeTypedList(list);
        M1(2, f9);
    }
}
