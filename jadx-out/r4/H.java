package r4;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum H {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");


    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30475a;

    H(java.lang.String str) {
        this.f30475a = str;
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f30475a;
    }
}
