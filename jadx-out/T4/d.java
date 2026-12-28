package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d extends T4.a implements T4.f {
    d(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // T4.f
    public final void f1(java.lang.String str, android.os.Bundle bundle, T4.h hVar) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        T4.c.c(f9, bundle);
        T4.c.d(f9, hVar);
        g(2, f9);
    }
}
