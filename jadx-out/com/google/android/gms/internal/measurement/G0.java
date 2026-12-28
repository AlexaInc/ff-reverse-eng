package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class G0 extends com.google.android.gms.internal.measurement.O implements com.google.android.gms.internal.measurement.I0 {
    G0(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final int b() {
        android.os.Parcel g9 = g(2, f());
        int readInt = g9.readInt();
        g9.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void w1(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, long j9) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        f9.writeLong(j9);
        k(1, f9);
    }
}
