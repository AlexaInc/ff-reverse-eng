package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e extends T4.b implements T4.f {
    public static T4.f g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return queryLocalInterface instanceof T4.f ? (T4.f) queryLocalInterface : new T4.d(iBinder);
    }
}
