package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum r implements I5.f {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);


    /* renamed from: a, reason: collision with root package name */
    private final int f4552a;

    r(int i9) {
        this.f4552a = i9;
    }

    @Override // I5.f
    public int getNumber() {
        return this.f4552a;
    }
}
