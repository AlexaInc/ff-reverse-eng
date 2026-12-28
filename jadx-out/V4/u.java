package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u extends V4.AbstractC0653a implements V4.w {
    u(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // V4.w
    public final void A(android.os.Bundle bundle, V4.y yVar) {
        android.os.Parcel f9 = f();
        V4.q.c(f9, bundle);
        f9.writeStrongBinder(yVar);
        g(2, f9);
    }
}
