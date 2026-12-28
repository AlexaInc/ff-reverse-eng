package M3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j extends M3.h implements L3.a {

    /* renamed from: e, reason: collision with root package name */
    public static final M3.e f2494e = new M3.k();

    public j(int i9) {
        super("parents", java.util.Collections.EMPTY_SET, java.util.Arrays.asList("parentsExtra", "dbInstanceId", "parentsExtraHolder"), 4100000);
    }

    @Override // M3.h, L3.b
    protected final /* synthetic */ java.lang.Object b(android.os.Bundle bundle) {
        return b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // M3.h
    /* renamed from: c */
    public final java.util.Collection b(android.os.Bundle bundle) {
        java.util.Collection b9 = super.b(bundle);
        if (b9 == null) {
            return null;
        }
        return new java.util.HashSet(b9);
    }
}
