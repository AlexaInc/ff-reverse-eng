package com.beetalk.sdk;

import android.app.Activity;
import android.content.Intent;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0713k;
import java.io.Serializable;
import java.util.UUID;
import p1.C2266c;

/* renamed from: com.beetalk.sdk.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0697f implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0691c f10240a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10241b = UUID.randomUUID().toString();

    /* renamed from: c, reason: collision with root package name */
    private int f10242c;

    /* renamed from: d, reason: collision with root package name */
    private C0755s.h f10243d;

    /* renamed from: e, reason: collision with root package name */
    private String f10244e;

    /* renamed from: f, reason: collision with root package name */
    private String f10245f;

    /* renamed from: g, reason: collision with root package name */
    private C0755s f10246g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10247h;

    /* renamed from: i, reason: collision with root package name */
    private final C2266c f10248i;

    /* renamed from: com.beetalk.sdk.f$a */
    class a implements InterfaceC0691c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10249a;

        a(Activity activity) {
            this.f10249a = activity;
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public Activity getContext() {
            return this.f10249a;
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public void startActivityForResult(Intent intent, int i5) {
            C0713k.a(this.f10249a.getClass().getName(), new Object[0]);
            this.f10249a.startActivityForResult(intent, i5);
        }
    }

    /* renamed from: com.beetalk.sdk.f$b */
    class b implements InterfaceC0691c {
        b() {
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public Activity getContext() {
            return C0697f.this.f10240a.getContext();
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public void startActivityForResult(Intent intent, int i5) {
            C0697f.this.f10240a.startActivityForResult(intent, i5);
        }
    }

    public C0697f(Activity activity, C0755s.h hVar, int i5, String str, String str2, C2266c c2266c) {
        this.f10242c = i5;
        this.f10243d = hVar;
        this.f10244e = str;
        this.f10247h = str2;
        this.f10248i = c2266c;
        this.f10240a = new a(activity);
    }

    public InterfaceC0691c b() {
        return this.f10240a;
    }

    public C0693d.c c() {
        C0693d.c cVar = new C0693d.c(new b(), this.f10241b, this.f10242c, this.f10244e, this.f10245f, this.f10247h, this.f10248i);
        cVar.i(this.f10246g.H());
        cVar.j(this.f10246g.F());
        return cVar;
    }

    public String d() {
        return this.f10247h;
    }

    public int e() {
        return this.f10242c;
    }

    public C0755s f() {
        return this.f10246g;
    }

    public void g(String str) {
        this.f10244e = str;
    }

    public void h(String str) {
        this.f10245f = str;
    }

    public void i(int i5) {
        this.f10242c = i5;
    }

    public void j(C0755s c0755s) {
        this.f10246g = c0755s;
    }
}
