package com.garena.pay.android.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.beetalk.sdk.helper.v;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    protected c f12193a;

    /* renamed from: b, reason: collision with root package name */
    protected View f12194b;

    /* renamed from: c, reason: collision with root package name */
    protected Context f12195c;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getTag() != null && g.this.f12193a.h() != null) {
                g.this.f12193a.h().b(view.getTag());
            }
            g.this.f12193a.g(false);
        }
    }

    public g(Context context, c cVar) {
        this.f12193a = cVar;
        b(context, Q2.e.f2130c);
    }

    public View a() {
        return this.f12194b;
    }

    protected void b(Context context, int i5) {
        this.f12195c = context;
        this.f12194b = LayoutInflater.from(context).inflate(i5, (ViewGroup) null);
    }

    protected void c(e eVar, ImageView imageView) {
        if (com.garena.pay.android.helper.d.e(eVar.f12188c)) {
            imageView.setImageResource(eVar.f12187b);
        } else {
            v.c(eVar.f12188c).b(Q2.c.f2104a).a(imageView);
        }
    }

    public void d(e eVar) {
        View view = this.f12194b;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(Q2.d.f2117k);
            ImageView imageView = (ImageView) this.f12194b.findViewById(Q2.d.f2118l);
            Button button = (Button) this.f12194b.findViewById(Q2.d.f2110d);
            c(eVar, imageView);
            textView.setText(eVar.f12186a);
            if (!TextUtils.isEmpty(eVar.f12191f)) {
                String str = "  " + eVar.f12191f;
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(this.f12195c.getResources().getColor(Q2.b.f2103a)), 0, str.length(), 33);
                textView.append(spannableString);
            }
            if (!com.garena.pay.android.helper.d.e(eVar.f12189d)) {
                button.setText(eVar.f12189d);
            }
            this.f12194b.setTag(eVar.f12190e);
            button.setTag(eVar.f12190e);
            a aVar = new a();
            if (TextUtils.isEmpty(button.getText())) {
                this.f12194b.setOnClickListener(aVar);
            } else {
                button.setOnClickListener(aVar);
            }
        }
    }

    public g(Context context, c cVar, int i5) {
        this.f12193a = cVar;
        b(context, i5);
    }
}
