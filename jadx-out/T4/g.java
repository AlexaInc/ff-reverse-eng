package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g extends T4.b implements T4.h {
    public g() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // T4.b
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        android.os.Bundle bundle = (android.os.Bundle) T4.c.a(parcel, android.os.Bundle.CREATOR);
        T4.c.b(parcel);
        N0(bundle);
        return true;
    }
}
