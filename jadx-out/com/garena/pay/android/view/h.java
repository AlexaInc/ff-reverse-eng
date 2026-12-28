package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static com.garena.pay.android.view.h.b f15280a;

    /* renamed from: b, reason: collision with root package name */
    private static com.garena.pay.android.view.c f15281b;

    class a implements com.garena.pay.android.view.c.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.HashMap f15282a;

        a(java.util.HashMap hashMap) {
            this.f15282a = hashMap;
        }

        @Override // com.garena.pay.android.view.c.b
        public void a() {
            com.garena.pay.android.view.h.f15280a.a();
        }

        @Override // com.garena.pay.android.view.c.b
        public void b(java.lang.Object obj) {
            com.garena.pay.android.view.h.b bVar;
            java.lang.String str = (java.lang.String) obj;
            if (str == null || (bVar = com.garena.pay.android.view.h.f15280a) == null) {
                return;
            }
            bVar.b((com.garena.pay.android.q) this.f15282a.get(str));
        }
    }

    public interface b {
        void a();

        void b(com.garena.pay.android.q qVar);
    }

    public static void a(boolean z9) {
        com.garena.pay.android.view.c cVar = f15281b;
        if (cVar != null) {
            cVar.g(z9);
        }
    }

    public static void b(android.app.Activity activity, java.util.HashMap hashMap) {
        com.garena.pay.android.view.c cVar = f15281b;
        if (cVar != null) {
            cVar.g(false);
        }
        com.garena.pay.android.view.c cVar2 = new com.garena.pay.android.view.c(activity);
        f15281b = cVar2;
        cVar2.k(com.garena.pay.android.helper.d.c(activity, Q2.f.f3544j));
        for (java.util.Map.Entry entry : hashMap.entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            com.garena.pay.android.q qVar = (com.garena.pay.android.q) entry.getValue();
            java.lang.String j9 = qVar.j();
            int c9 = qVar.l().c();
            java.lang.String c10 = (c9 & 1) == 1 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f3538d) : (c9 & 2) == 2 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f3537c) : (c9 & 4) == 4 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f3539e) : "";
            java.lang.String i9 = qVar.i(activity);
            if (com.garena.pay.android.helper.d.e(j9)) {
                f15281b.c(i9, qVar.k(), com.garena.pay.android.helper.d.c(activity, Q2.f.f3542h), c10, str);
            } else {
                f15281b.d(i9, qVar.j(), com.garena.pay.android.helper.d.c(activity, Q2.f.f3542h), c10, str);
            }
        }
        f15281b.i(new com.garena.pay.android.view.h.a(hashMap));
    }

    public static void c(com.garena.pay.android.view.h.b bVar) {
        f15280a = bVar;
    }

    public static void d(android.view.View view) {
        f15281b.j(8);
        f15281b.e();
        f15281b.l(view);
    }
}
