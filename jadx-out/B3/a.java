package B3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a extends d4.AbstractC1900a implements android.os.IInterface {
    a(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void M1(com.google.android.gms.common.internal.TelemetryData telemetryData) {
        android.os.Parcel f9 = f();
        d4.c.c(f9, telemetryData);
        k(1, f9);
    }
}
