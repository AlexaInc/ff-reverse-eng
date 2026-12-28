package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    protected com.garena.pay.android.view.c f15276a;

    /* renamed from: b, reason: collision with root package name */
    protected android.view.View f15277b;

    /* renamed from: c, reason: collision with root package name */
    protected android.content.Context f15278c;

    class a implements android.view.View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            if (view.getTag() != null && com.garena.pay.android.view.g.this.f15276a.h() != null) {
                com.garena.pay.android.view.g.this.f15276a.h().b(view.getTag());
            }
            com.garena.pay.android.view.g.this.f15276a.g(false);
        }
    }

    public g(android.content.Context context, com.garena.pay.android.view.c cVar) {
        this.f15276a = cVar;
        b(context, Q2.e.f3530c);
    }

    public android.view.View a() {
        return this.f15277b;
    }

    protected void b(android.content.Context context, int i9) {
        this.f15278c = context;
        this.f15277b = android.view.LayoutInflater.from(context).inflate(i9, (android.view.ViewGroup) null);
    }

    protected void c(com.garena.pay.android.view.e eVar, android.widget.ImageView imageView) {
        if (com.garena.pay.android.helper.d.e(eVar.f15271c)) {
            imageView.setImageResource(eVar.f15270b);
        } else {
            com.beetalk.sdk.helper.v.c(eVar.f15271c).b(Q2.c.f3504a).a(imageView);
        }
    }

    public void d(com.garena.pay.android.view.e eVar) {
        android.view.View view = this.f15277b;
        if (view != null) {
            android.widget.TextView textView = (android.widget.TextView) view.findViewById(Q2.d.f3517k);
            android.widget.ImageView imageView = (android.widget.ImageView) this.f15277b.findViewById(Q2.d.f3518l);
            android.widget.Button button = (android.widget.Button) this.f15277b.findViewById(Q2.d.f3510d);
            c(eVar, imageView);
            textView.setText(eVar.f15269a);
            if (!android.text.TextUtils.isEmpty(eVar.f15274f)) {
                java.lang.String str = "  " + eVar.f15274f;
                android.text.SpannableString spannableString = new android.text.SpannableString(str);
                spannableString.setSpan(new android.text.style.ForegroundColorSpan(this.f15278c.getResources().getColor(Q2.b.f3503a)), 0, str.length(), 33);
                textView.append(spannableString);
            }
            if (!com.garena.pay.android.helper.d.e(eVar.f15272d)) {
                button.setText(eVar.f15272d);
            }
            this.f15277b.setTag(eVar.f15273e);
            button.setTag(eVar.f15273e);
            com.garena.pay.android.view.g.a aVar = new com.garena.pay.android.view.g.a();
            if (android.text.TextUtils.isEmpty(button.getText())) {
                this.f15277b.setOnClickListener(aVar);
            } else {
                button.setOnClickListener(aVar);
            }
        }
    }

    public g(android.content.Context context, com.garena.pay.android.view.c cVar, int i9) {
        this.f15276a = cVar;
        b(context, i9);
    }
}
