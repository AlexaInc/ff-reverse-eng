package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f extends com.garena.pay.android.view.g {

    class a implements android.view.View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            if (view.getTag() != null && com.garena.pay.android.view.f.this.f15276a.h() != null) {
                com.garena.pay.android.view.f.this.f15276a.h().b(view.getTag());
            }
            com.garena.pay.android.view.f.this.f15276a.g(false);
        }
    }

    public f(android.content.Context context, com.garena.pay.android.view.c cVar) {
        super(context, cVar, Q2.e.f3529b);
    }

    private void e(com.garena.pay.android.view.d dVar) {
        android.view.View view = this.f15277b;
        if (view != null) {
            android.widget.TextView textView = (android.widget.TextView) view.findViewById(Q2.d.f3517k);
            android.widget.ImageView imageView = (android.widget.ImageView) this.f15277b.findViewById(Q2.d.f3518l);
            android.widget.TextView textView2 = (android.widget.TextView) this.f15277b.findViewById(Q2.d.f3511e);
            android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) this.f15277b.findViewById(Q2.d.f3510d);
            ((android.widget.ImageView) this.f15277b.findViewById(Q2.d.f3520n)).setVisibility(8);
            c(dVar, imageView);
            textView.setText(dVar.f15269a);
            if (!android.text.TextUtils.isEmpty(dVar.f15274f)) {
                java.lang.String str = "\n" + dVar.f15274f;
                android.text.SpannableString spannableString = new android.text.SpannableString(str);
                spannableString.setSpan(new android.text.style.ForegroundColorSpan(this.f15278c.getResources().getColor(Q2.b.f3503a)), 0, str.length(), 33);
                textView.append(spannableString);
            }
            if (!com.garena.pay.android.helper.d.e(dVar.f15272d)) {
                textView2.setText(dVar.f15272d);
            }
            this.f15277b.setTag(dVar.f15273e);
            linearLayout.setTag(dVar.f15273e);
            com.garena.pay.android.view.f.a aVar = new com.garena.pay.android.view.f.a();
            if (android.text.TextUtils.isEmpty(textView2.getText())) {
                this.f15277b.setOnClickListener(aVar);
            } else {
                linearLayout.setOnClickListener(aVar);
            }
        }
    }

    @Override // com.garena.pay.android.view.g
    public void d(com.garena.pay.android.view.e eVar) {
        if (eVar instanceof com.garena.pay.android.view.d) {
            e((com.garena.pay.android.view.d) eVar);
        } else {
            super.d(eVar);
        }
    }
}
