package com.google.firebase.crashlytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e implements o5.InterfaceC3044a.b {

    /* renamed from: a, reason: collision with root package name */
    private t5.InterfaceC3291a f21950a;

    /* renamed from: b, reason: collision with root package name */
    private t5.InterfaceC3291a f21951b;

    e() {
    }

    private static void b(t5.InterfaceC3291a interfaceC3291a, java.lang.String str, android.os.Bundle bundle) {
        if (interfaceC3291a == null) {
            return;
        }
        interfaceC3291a.b(str, bundle);
    }

    private void c(java.lang.String str, android.os.Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f21950a : this.f21951b, str, bundle);
    }

    @Override // o5.InterfaceC3044a.b
    public void a(int i9, android.os.Bundle bundle) {
        java.lang.String string;
        s5.f.f().i(java.lang.String.format(java.util.Locale.US, "Analytics listener received message. ID: %d, Extras: %s", java.lang.Integer.valueOf(i9), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        android.os.Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new android.os.Bundle();
        }
        c(string, bundle2);
    }

    public void d(t5.InterfaceC3291a interfaceC3291a) {
        this.f21951b = interfaceC3291a;
    }

    public void e(t5.InterfaceC3291a interfaceC3291a) {
        this.f21950a = interfaceC3291a;
    }
}
