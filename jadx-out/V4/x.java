package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class x extends V4.p implements V4.y {
    public x() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }

    @Override // V4.p
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        android.os.Bundle bundle = (android.os.Bundle) V4.q.a(parcel, android.os.Bundle.CREATOR);
        V4.q.b(parcel);
        o0(bundle);
        return true;
    }
}
