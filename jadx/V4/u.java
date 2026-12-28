package V4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u extends AbstractC0345a implements w {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // V4.w
    public final void A(Bundle bundle, y yVar) {
        Parcel f5 = f();
        q.c(f5, bundle);
        f5.writeStrongBinder(yVar);
        g(2, f5);
    }
}
