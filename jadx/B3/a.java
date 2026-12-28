package B3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;
import d4.AbstractC1459a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends AbstractC1459a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void M1(TelemetryData telemetryData) {
        Parcel f5 = f();
        d4.c.c(f5, telemetryData);
        k(1, f5);
    }
}
