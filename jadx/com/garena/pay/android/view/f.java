package com.garena.pay.android.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends g {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getTag() != null && f.this.f12193a.h() != null) {
                f.this.f12193a.h().b(view.getTag());
            }
            f.this.f12193a.g(false);
        }
    }

    public f(Context context, c cVar) {
        super(context, cVar, Q2.e.f2129b);
    }

    private void e(d dVar) {
        View view = this.f12194b;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(Q2.d.f2117k);
            ImageView imageView = (ImageView) this.f12194b.findViewById(Q2.d.f2118l);
            TextView textView2 = (TextView) this.f12194b.findViewById(Q2.d.f2111e);
            LinearLayout linearLayout = (LinearLayout) this.f12194b.findViewById(Q2.d.f2110d);
            ((ImageView) this.f12194b.findViewById(Q2.d.f2120n)).setVisibility(8);
            c(dVar, imageView);
            textView.setText(dVar.f12186a);
            if (!TextUtils.isEmpty(dVar.f12191f)) {
                String str = "\n" + dVar.f12191f;
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(this.f12195c.getResources().getColor(Q2.b.f2103a)), 0, str.length(), 33);
                textView.append(spannableString);
            }
            if (!com.garena.pay.android.helper.d.e(dVar.f12189d)) {
                textView2.setText(dVar.f12189d);
            }
            this.f12194b.setTag(dVar.f12190e);
            linearLayout.setTag(dVar.f12190e);
            a aVar = new a();
            if (TextUtils.isEmpty(textView2.getText())) {
                this.f12194b.setOnClickListener(aVar);
            } else {
                linearLayout.setOnClickListener(aVar);
            }
        }
    }

    @Override // com.garena.pay.android.view.g
    public void d(e eVar) {
        if (eVar instanceof d) {
            e((d) eVar);
        } else {
            super.d(eVar);
        }
    }
}
