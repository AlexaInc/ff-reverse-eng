package M3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends L3.e {
    public c(java.lang.String str, int i9) {
        super(str, i9);
    }

    @Override // L3.b
    protected final /* synthetic */ java.lang.Object b(android.os.Bundle bundle) {
        return new java.util.Date(bundle.getLong(getName()));
    }
}
