package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static com.garena.pay.android.view.a.b f15252a;

    /* renamed from: b, reason: collision with root package name */
    private static com.garena.pay.android.view.c f15253b;

    /* renamed from: com.garena.pay.android.view.a$a, reason: collision with other inner class name */
    class C0249a implements com.garena.pay.android.view.c.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.List f15254a;

        C0249a(java.util.List list) {
            this.f15254a = list;
        }

        @Override // com.garena.pay.android.view.c.b
        public void a() {
            com.garena.pay.android.view.a.f15252a.a();
        }

        @Override // com.garena.pay.android.view.c.b
        public void b(java.lang.Object obj) {
            com.garena.pay.android.view.a.b bVar;
            java.lang.Integer num = (java.lang.Integer) obj;
            if (num.intValue() > this.f15254a.size() || (bVar = com.garena.pay.android.view.a.f15252a) == null) {
                return;
            }
            bVar.b((com.garena.pay.android.data.GGPayment.Denomination) this.f15254a.get(num.intValue()));
        }
    }

    public interface b {
        void a();

        void b(com.garena.pay.android.data.GGPayment.Denomination denomination);
    }

    public static void a(boolean z9) {
        com.garena.pay.android.view.c cVar = f15253b;
        if (cVar != null) {
            cVar.g(z9);
            f15253b = null;
        }
    }

    public static void b(android.content.Context context, java.util.List list, java.lang.String str) {
        com.garena.pay.android.view.c cVar = new com.garena.pay.android.view.c(context.getApplicationContext());
        f15253b = cVar;
        cVar.k(java.lang.String.format(com.garena.pay.android.helper.d.c(context, Q2.f.f3540f), str));
        java.util.Iterator it = list.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            com.garena.pay.android.data.GGPayment.Denomination denomination = (com.garena.pay.android.data.GGPayment.Denomination) it.next();
            com.garena.pay.android.view.d dVar = new com.garena.pay.android.view.d();
            dVar.f15271c = denomination.b();
            dVar.f15269a = denomination.d();
            dVar.f15273e = java.lang.Integer.valueOf(i9);
            dVar.f15272d = denomination.e();
            dVar.f15268g = denomination.h();
            if (denomination.f() > 0) {
                dVar.f15274f = context.getString(Q2.f.f3543i, "" + denomination.f());
            }
            f15253b.b(dVar);
            i9++;
        }
        f15253b.i(new com.garena.pay.android.view.a.C0249a(list));
    }

    public static void c(com.garena.pay.android.view.a.b bVar) {
        f15252a = bVar;
    }

    public static void d(android.view.View view) {
        com.garena.pay.android.view.c cVar = f15253b;
        if (cVar == null) {
            return;
        }
        cVar.j(8);
        f15253b.e();
        f15253b.l(view);
    }
}
