package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G0 extends O implements I0 {
    G0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final int b() {
        Parcel g5 = g(2, f());
        int readInt = g5.readInt();
        g5.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void w1(String str, String str2, Bundle bundle, long j5) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        Q.d(f5, bundle);
        f5.writeLong(j5);
        k(1, f5);
    }
}
