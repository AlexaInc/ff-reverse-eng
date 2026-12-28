package C5;

/* loaded from: /home/user/ff_apk/classes3.dex */
class b implements C5.i {
    b() {
    }

    static C5.d b(com.google.firebase.crashlytics.internal.common.C c9) {
        return new C5.d(c9.a() + 3600000, new C5.d.b(8, 4), new C5.d.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // C5.i
    public C5.d a(com.google.firebase.crashlytics.internal.common.C c9, org.json.JSONObject jSONObject) {
        return b(c9);
    }
}
