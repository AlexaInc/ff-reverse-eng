package C5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.C f439a;

    h(com.google.firebase.crashlytics.internal.common.C c9) {
        this.f439a = c9;
    }

    private static C5.i a(int i9) {
        if (i9 == 3) {
            return new C5.l();
        }
        s5.f.f().d("Could not determine SettingsJsonTransform for settings version " + i9 + ". Using default settings values.");
        return new C5.b();
    }

    public C5.d b(org.json.JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.f439a, jSONObject);
    }
}
