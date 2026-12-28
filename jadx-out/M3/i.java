package M3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i extends L3.b {
    public i(java.lang.String str, java.util.Collection collection, java.util.Collection collection2, int i9) {
        super(str, collection, collection2, i9);
    }

    @Override // L3.b
    protected final /* synthetic */ java.lang.Object b(android.os.Bundle bundle) {
        return (com.google.android.gms.common.internal.ReflectedParcelable) bundle.getParcelable(getName());
    }
}
