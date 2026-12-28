package t5;

/* renamed from: t5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3293c implements t5.InterfaceC3291a, com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource {

    /* renamed from: a, reason: collision with root package name */
    private u5.InterfaceC3325a f30822a;

    private static java.lang.String c(java.lang.String str, android.os.Bundle bundle) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        for (java.lang.String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    public void a(u5.InterfaceC3325a interfaceC3325a) {
        this.f30822a = interfaceC3325a;
        s5.f.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // t5.InterfaceC3291a
    public void b(java.lang.String str, android.os.Bundle bundle) {
        u5.InterfaceC3325a interfaceC3325a = this.f30822a;
        if (interfaceC3325a != null) {
            try {
                interfaceC3325a.a("$A$:" + c(str, bundle));
            } catch (org.json.JSONException unused) {
                s5.f.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
