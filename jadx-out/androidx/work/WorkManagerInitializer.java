package androidx.work;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class WorkManagerInitializer implements J0.a {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f11638a = P0.AbstractC0581u.i("WrkMgrInitializer");

    @Override // J0.a
    public java.util.List a() {
        return java.util.Collections.EMPTY_LIST;
    }

    @Override // J0.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public P0.M b(android.content.Context context) {
        P0.AbstractC0581u.e().a(f11638a, "Initializing WorkManager with default configuration.");
        P0.M.f(context, new androidx.work.a.C0196a().a());
        return P0.M.e(context);
    }
}
