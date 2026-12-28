package r4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum H {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");


    /* renamed from: a, reason: collision with root package name */
    private final String f22927a;

    H(String str) {
        this.f22927a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f22927a;
    }
}
