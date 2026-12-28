package T4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // T4.f
    public final void f1(String str, Bundle bundle, h hVar) {
        Parcel f5 = f();
        f5.writeString(str);
        c.c(f5, bundle);
        c.d(f5, hVar);
        g(2, f5);
    }
}
