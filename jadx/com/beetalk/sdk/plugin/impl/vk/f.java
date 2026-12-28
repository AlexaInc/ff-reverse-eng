package com.beetalk.sdk.plugin.impl.vk;

import W.X;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.v;
import com.beetalk.sdk.plugin.impl.vk.e;
import com.beetalk.sdk.vk.VkShareDialogParam;
import g2.o;
import java.util.ArrayList;
import kotlin.text.StringsKt;
import w1.C2434a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private TextView f10569a;

    /* renamed from: b, reason: collision with root package name */
    private VkShareDialogParam f10570b;

    /* renamed from: c, reason: collision with root package name */
    private e.a f10571c;

    /* renamed from: d, reason: collision with root package name */
    private final d f10572d;

    /* renamed from: e, reason: collision with root package name */
    View.OnClickListener f10573e = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.f10572d.dismissAllowingStateLoss();
            if (f.this.f10571c != null) {
                f.this.f10571c.a();
            }
        }
    }

    class b implements com.beetalk.sdk.plugin.b<C2434a> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ R2.a f10575a;

        b(R2.a aVar) {
            this.f10575a = aVar;
        }

        @Override // com.beetalk.sdk.plugin.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPluginResult(C2434a c2434a) {
            v.c(c2434a.a()).d().a(this.f10575a.f2266b);
            this.f10575a.f2268d.setText(c2434a.b() + " " + c2434a.c());
            this.f10575a.f2275k.setText(c2434a.d());
        }
    }

    class c implements View.OnClickListener {

        class a implements g2.f {

            /* renamed from: a, reason: collision with root package name */
            e.a f10578a;

            a() {
                this.f10578a = f.this.f10571c;
            }

            @Override // g2.f
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(o oVar) {
                if (oVar.u()) {
                    Exception q5 = oVar.q();
                    if (q5 != null) {
                        C0713k.c(q5.getLocalizedMessage(), new Object[0]);
                    }
                    e.a aVar = this.f10578a;
                    if (aVar != null) {
                        aVar.b(com.garena.pay.android.l.NETWORK_EXCEPTION);
                    }
                } else {
                    Integer num = (Integer) oVar.r();
                    if (num == null) {
                        C0713k.i("post succeeds, but post id is null", new Object[0]);
                        e.a aVar2 = this.f10578a;
                        if (aVar2 != null) {
                            aVar2.b(com.garena.pay.android.l.UNKNOWN_ERROR);
                        }
                        return null;
                    }
                    e.a aVar3 = f.this.f10571c;
                    if (aVar3 != null) {
                        aVar3.c(num.intValue());
                    }
                    f.this.f10572d.dismissAllowingStateLoss();
                }
                f.this.j(false);
                return null;
            }
        }

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.j(true);
            f.this.f10570b.o().k(new a(), o.f18894m);
        }
    }

    public interface d {
        void dismissAllowingStateLoss();
    }

    public f(d dVar) {
        this.f10572d = dVar;
    }

    private void e(R2.a aVar) {
        l.g(new b(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z5) {
        TextView textView = this.f10569a;
        if (textView != null) {
            textView.setEnabled(!z5);
        }
    }

    private void l(R2.a aVar) {
        int i5;
        ImageView imageView = aVar.f2274j;
        if (this.f10570b.l() != null) {
            i5 = 0;
            v.b(this.f10570b.l()).e(6.0f).c(false).a(imageView);
        } else {
            i5 = 8;
        }
        imageView.setVisibility(i5);
    }

    private void m(R2.a aVar) {
        EditText editText = aVar.f2273i;
        String n5 = this.f10570b.n();
        String m5 = this.f10570b.m();
        if (TextUtils.isEmpty(n5) && TextUtils.isEmpty(m5)) {
            editText.setVisibility(8);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(n5)) {
            arrayList.add(new SpannableString(n5));
        }
        if (!TextUtils.isEmpty(m5)) {
            arrayList.add(l.d(m5));
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            CharSequence charSequence = (CharSequence) obj;
            if (!TextUtils.isEmpty(charSequence)) {
                spannableStringBuilder.append(charSequence).append((CharSequence) " ");
            }
        }
        StringsKt.M0(spannableStringBuilder);
        editText.setEnabled(true);
        editText.setText(spannableStringBuilder);
    }

    public void f() {
        e.a aVar = this.f10571c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public View g(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        R2.a c5 = R2.a.c(layoutInflater);
        c5.f2267c.setOnClickListener(new a());
        c5.f2270f.setImageResource(Q2.c.f2106c);
        TextView textView = c5.f2272h;
        this.f10569a = textView;
        X.t0(textView, ColorStateList.valueOf(l.c()));
        this.f10569a.setText("Create");
        this.f10569a.setOnClickListener(this.f10573e);
        if (bundle != null) {
            this.f10570b = (VkShareDialogParam) bundle.getParcelable("SharingParam");
        }
        l(c5);
        e(c5);
        m(c5);
        return c5.b();
    }

    public void h(Bundle bundle) {
        bundle.putParcelable("SharingParam", this.f10570b);
    }

    public void i(VkShareDialogParam vkShareDialogParam) {
        this.f10570b = vkShareDialogParam;
    }

    public void k(e.a aVar) {
        this.f10571c = aVar;
    }
}
