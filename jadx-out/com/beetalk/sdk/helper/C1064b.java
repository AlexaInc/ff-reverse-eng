package com.beetalk.sdk.helper;

/* renamed from: com.beetalk.sdk.helper.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1064b extends c1.f {

    /* renamed from: g, reason: collision with root package name */
    private com.beetalk.sdk.helper.C1065c.a f13359g;

    public C1064b(android.app.Activity activity) {
        this.f13359g = com.beetalk.sdk.helper.C1065c.a(activity, new com.beetalk.sdk.helper.C1065c.b() { // from class: com.beetalk.sdk.helper.a
            @Override // com.beetalk.sdk.helper.C1065c.b
            public final void a() {
                com.beetalk.sdk.helper.C1064b.this.a();
            }
        });
    }

    public static com.beetalk.sdk.helper.C1064b i(android.app.Activity activity) {
        return new com.beetalk.sdk.helper.C1064b(activity);
    }

    public void j() {
        com.beetalk.sdk.helper.C1065c.a aVar = this.f13359g;
        if (aVar != null) {
            aVar.a();
            this.f13359g = null;
        }
    }
}
