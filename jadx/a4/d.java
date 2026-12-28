package a4;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d extends AbstractC0438a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // a4.f
    public final boolean I(boolean z5) {
        Parcel f5 = f();
        c.a(f5, true);
        Parcel g5 = g(2, f5);
        boolean b5 = c.b(g5);
        g5.recycle();
        return b5;
    }

    @Override // a4.f
    public final String a() {
        Parcel g5 = g(1, f());
        String readString = g5.readString();
        g5.recycle();
        return readString;
    }
}
