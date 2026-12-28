package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private com.garena.pay.android.view.b f15260a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f15261b;

    /* renamed from: d, reason: collision with root package name */
    private com.garena.pay.android.view.c.b f15263d;

    /* renamed from: e, reason: collision with root package name */
    private android.view.ViewGroup f15264e;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f15262c = new java.util.ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private java.lang.String f15265f = "";

    /* renamed from: g, reason: collision with root package name */
    private int f15266g = 0;

    class a implements com.garena.pay.android.view.b.c {
        a() {
        }

        @Override // com.garena.pay.android.view.b.c
        public void a() {
            com.garena.pay.android.view.c.this.f15263d.a();
        }
    }

    public interface b {
        void a();

        void b(java.lang.Object obj);
    }

    public c(android.content.Context context) {
        this.f15261b = context;
    }

    private void f() {
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) android.view.LayoutInflater.from(this.f15261b).inflate(Q2.e.f3531d, new android.widget.LinearLayout(this.f15261b));
        this.f15264e = viewGroup;
        android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) viewGroup.findViewById(Q2.d.f3519m);
        android.widget.TextView textView = (android.widget.TextView) this.f15264e.findViewById(Q2.d.f3516j);
        textView.setVisibility(com.garena.pay.android.helper.d.e(this.f15265f) ? 8 : 0);
        textView.setText(this.f15265f);
        this.f15264e.findViewById(Q2.d.f3508b).setVisibility(this.f15266g);
        for (com.garena.pay.android.view.e eVar : this.f15262c) {
            com.garena.pay.android.view.g fVar = eVar instanceof com.garena.pay.android.view.d ? new com.garena.pay.android.view.f(this.f15261b, this) : new com.garena.pay.android.view.g(this.f15261b, this);
            fVar.d(eVar);
            linearLayout.addView(fVar.a());
        }
    }

    public void b(com.garena.pay.android.view.e eVar) {
        this.f15262c.add(eVar);
    }

    public void c(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, java.lang.Object obj) {
        com.garena.pay.android.view.e eVar = new com.garena.pay.android.view.e();
        eVar.f15270b = i9;
        eVar.f15269a = str;
        eVar.f15273e = obj;
        eVar.f15272d = str2;
        this.f15262c.add(eVar);
    }

    public void d(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.Object obj) {
        com.garena.pay.android.view.e eVar = new com.garena.pay.android.view.e();
        eVar.f15271c = str2;
        eVar.f15269a = str;
        eVar.f15273e = obj;
        eVar.f15272d = str3;
        eVar.f15274f = str4;
        this.f15262c.add(eVar);
    }

    public void e() {
        f();
    }

    public void g(boolean z9) {
        com.garena.pay.android.view.b bVar = this.f15260a;
        if (bVar != null) {
            if (z9) {
                bVar.d();
            } else {
                bVar.h();
            }
        }
    }

    public com.garena.pay.android.view.c.b h() {
        return this.f15263d;
    }

    public void i(com.garena.pay.android.view.c.b bVar) {
        this.f15263d = bVar;
    }

    public void j(int i9) {
        this.f15266g = i9;
    }

    public void k(java.lang.String str) {
        this.f15265f = str;
    }

    public void l(android.view.View view) {
        com.garena.pay.android.view.b bVar = new com.garena.pay.android.view.b(this.f15264e, false, false);
        this.f15260a = bVar;
        bVar.f(new com.garena.pay.android.view.c.a());
        this.f15260a.g(view);
    }
}
