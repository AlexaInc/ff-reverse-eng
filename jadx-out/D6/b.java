package D6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b implements D6.a {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f563a;

    public b(android.content.Context context, java.lang.String str) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("Context must not be null");
        }
        this.f563a = context.getSharedPreferences(str, 0);
    }

    @Override // D6.a
    public boolean a(android.content.SharedPreferences.Editor editor) {
        editor.apply();
        return true;
    }

    @Override // D6.a
    public android.content.SharedPreferences.Editor edit() {
        return this.f563a.edit();
    }

    @Override // D6.a
    public android.content.SharedPreferences get() {
        return this.f563a;
    }
}
