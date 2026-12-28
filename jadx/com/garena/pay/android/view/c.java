package com.garena.pay.android.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.garena.pay.android.view.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private com.garena.pay.android.view.b f12177a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f12178b;

    /* renamed from: d, reason: collision with root package name */
    private b f12180d;

    /* renamed from: e, reason: collision with root package name */
    private ViewGroup f12181e;

    /* renamed from: c, reason: collision with root package name */
    private final List f12179c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private String f12182f = "";

    /* renamed from: g, reason: collision with root package name */
    private int f12183g = 0;

    class a implements b.c {
        a() {
        }

        @Override // com.garena.pay.android.view.b.c
        public void a() {
            c.this.f12180d.a();
        }
    }

    public interface b {
        void a();

        void b(Object obj);
    }

    public c(Context context) {
        this.f12178b = context;
    }

    private void f() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.f12178b).inflate(Q2.e.f2131d, new LinearLayout(this.f12178b));
        this.f12181e = viewGroup;
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(Q2.d.f2119m);
        TextView textView = (TextView) this.f12181e.findViewById(Q2.d.f2116j);
        textView.setVisibility(com.garena.pay.android.helper.d.e(this.f12182f) ? 8 : 0);
        textView.setText(this.f12182f);
        this.f12181e.findViewById(Q2.d.f2108b).setVisibility(this.f12183g);
        for (e eVar : this.f12179c) {
            g fVar = eVar instanceof d ? new f(this.f12178b, this) : new g(this.f12178b, this);
            fVar.d(eVar);
            linearLayout.addView(fVar.a());
        }
    }

    public void b(e eVar) {
        this.f12179c.add(eVar);
    }

    public void c(String str, int i5, String str2, String str3, Object obj) {
        e eVar = new e();
        eVar.f12187b = i5;
        eVar.f12186a = str;
        eVar.f12190e = obj;
        eVar.f12189d = str2;
        this.f12179c.add(eVar);
    }

    public void d(String str, String str2, String str3, String str4, Object obj) {
        e eVar = new e();
        eVar.f12188c = str2;
        eVar.f12186a = str;
        eVar.f12190e = obj;
        eVar.f12189d = str3;
        eVar.f12191f = str4;
        this.f12179c.add(eVar);
    }

    public void e() {
        f();
    }

    public void g(boolean z5) {
        com.garena.pay.android.view.b bVar = this.f12177a;
        if (bVar != null) {
            if (z5) {
                bVar.d();
            } else {
                bVar.h();
            }
        }
    }

    public b h() {
        return this.f12180d;
    }

    public void i(b bVar) {
        this.f12180d = bVar;
    }

    public void j(int i5) {
        this.f12183g = i5;
    }

    public void k(String str) {
        this.f12182f = str;
    }

    public void l(View view) {
        com.garena.pay.android.view.b bVar = new com.garena.pay.android.view.b(this.f12181e, false, false);
        this.f12177a = bVar;
        bVar.f(new a());
        this.f12177a.g(view);
    }
}
