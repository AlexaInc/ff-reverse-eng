package w3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j extends java.lang.UnsupportedOperationException {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.Feature f31188a;

    public j(com.google.android.gms.common.Feature feature) {
        this.f31188a = feature;
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        return "Missing ".concat(java.lang.String.valueOf(this.f31188a));
    }
}
