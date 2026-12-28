package R3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum a implements com.google.android.gms.fido.fido2.api.common.a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ES384(-35),
    ES512(-36);


    /* renamed from: a, reason: collision with root package name */
    private final int f2283a;

    a(int i5) {
        this.f2283a = i5;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int a() {
        return this.f2283a;
    }
}
