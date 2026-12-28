package g5;

/* renamed from: g5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2004d implements Z4.q {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences.Editor f24212a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f24213b;

    public C2004d(android.content.Context context, java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("keysetName cannot be null");
        }
        this.f24213b = str;
        android.content.Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f24212a = android.preference.PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f24212a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // Z4.q
    public void a(l5.t tVar) {
        if (!this.f24212a.putString(this.f24213b, m5.k.b(tVar.toByteArray())).commit()) {
            throw new java.io.IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // Z4.q
    public void b(l5.C2899C c2899c) {
        if (!this.f24212a.putString(this.f24213b, m5.k.b(c2899c.toByteArray())).commit()) {
            throw new java.io.IOException("Failed to write to SharedPreferences");
        }
    }
}
