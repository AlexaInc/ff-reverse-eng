package com.beetalk.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0713k;
import java.io.Serializable;
import k1.C1678a;
import p1.C2266c;

/* renamed from: com.beetalk.sdk.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0693d implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private c f10184a;

    /* renamed from: b, reason: collision with root package name */
    private transient AbstractC0699g f10185b;

    /* renamed from: c, reason: collision with root package name */
    private transient AbstractActivityC0442c f10186c;

    /* renamed from: d, reason: collision with root package name */
    private transient InterfaceC0691c f10187d;

    /* renamed from: e, reason: collision with root package name */
    private transient InterfaceC0153d f10188e;

    /* renamed from: com.beetalk.sdk.d$a */
    class a implements InterfaceC0691c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC0442c f10189a;

        a(AbstractActivityC0442c abstractActivityC0442c) {
            this.f10189a = abstractActivityC0442c;
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public Activity getContext() {
            return this.f10189a;
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public void startActivityForResult(Intent intent, int i5) {
            this.f10189a.startActivityForResult(intent, i5);
        }
    }

    /* renamed from: com.beetalk.sdk.d$b */
    class b implements InterfaceC0691c {
        b() {
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public Activity getContext() {
            return C0693d.this.f10184a.h().getContext();
        }

        @Override // com.beetalk.sdk.InterfaceC0691c
        public void startActivityForResult(Intent intent, int i5) {
            C0693d.this.f10184a.h().startActivityForResult(intent, i5);
        }
    }

    /* renamed from: com.beetalk.sdk.d$c */
    public static class c implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a, reason: collision with root package name */
        private final transient InterfaceC0691c f10192a;

        /* renamed from: b, reason: collision with root package name */
        private String f10193b;

        /* renamed from: c, reason: collision with root package name */
        private int f10194c;

        /* renamed from: d, reason: collision with root package name */
        private String f10195d;

        /* renamed from: e, reason: collision with root package name */
        private final String f10196e;

        /* renamed from: f, reason: collision with root package name */
        private C0755s.i f10197f;

        /* renamed from: g, reason: collision with root package name */
        private C1678a f10198g;

        /* renamed from: h, reason: collision with root package name */
        private final String f10199h;

        /* renamed from: i, reason: collision with root package name */
        private final C2266c f10200i;

        public c(InterfaceC0691c interfaceC0691c, String str, int i5, String str2, String str3, String str4, C2266c c2266c) {
            this.f10192a = interfaceC0691c;
            this.f10193b = str;
            this.f10194c = i5;
            this.f10195d = str2;
            this.f10196e = str3;
            this.f10199h = str4;
            this.f10200i = c2266c;
        }

        public String a() {
            return this.f10195d;
        }

        public String b() {
            return this.f10196e;
        }

        public String c() {
            return this.f10193b;
        }

        public C2266c d() {
            return this.f10200i;
        }

        public String e() {
            return this.f10199h;
        }

        public int f() {
            return this.f10194c;
        }

        public C0755s.i g() {
            return this.f10197f;
        }

        public InterfaceC0691c h() {
            return this.f10192a;
        }

        public void i(C1678a c1678a) {
            this.f10198g = c1678a;
        }

        public void j(C0755s.i iVar) {
            this.f10197f = iVar;
        }
    }

    /* renamed from: com.beetalk.sdk.d$d, reason: collision with other inner class name */
    interface InterfaceC0153d {
        void a(e eVar);
    }

    /* renamed from: com.beetalk.sdk.d$e */
    public static class e implements Serializable {

        /* renamed from: h, reason: collision with root package name */
        public static final int f10201h = com.garena.pay.android.l.SUCCESS.b().intValue();
        private static final long serialVersionUID = 1;

        /* renamed from: a, reason: collision with root package name */
        final a f10202a;

        /* renamed from: b, reason: collision with root package name */
        final C1678a f10203b;

        /* renamed from: c, reason: collision with root package name */
        final String f10204c;

        /* renamed from: d, reason: collision with root package name */
        final int f10205d;

        /* renamed from: e, reason: collision with root package name */
        final String f10206e;

        /* renamed from: f, reason: collision with root package name */
        final int f10207f;

        /* renamed from: g, reason: collision with root package name */
        final String f10208g;

        /* renamed from: com.beetalk.sdk.d$e$a */
        enum a {
            SUCCESS("success"),
            CANCEL("cancel"),
            ERROR("error");


            /* renamed from: a, reason: collision with root package name */
            public final String f10213a;

            a(String str) {
                this.f10213a = str;
            }
        }

        private e(a aVar, C1678a c1678a, String str, int i5, String str2, int i6, String str3) {
            this.f10202a = aVar;
            this.f10203b = c1678a;
            this.f10204c = str;
            this.f10205d = i5;
            this.f10206e = str2;
            this.f10207f = i6;
            this.f10208g = str3;
        }

        public static e a(int i5) {
            return c("", "", i5);
        }

        static e b(int i5, String str) {
            return new e(a.ERROR, null, "", i5, null, 0, str);
        }

        static e c(String str, String str2, int i5) {
            return new e(a.ERROR, null, TextUtils.join(": ", new String[]{str, str2}), i5, null, 0, null);
        }

        public static e d(C1678a c1678a) {
            return new e(a.SUCCESS, c1678a, null, f10201h, null, 0, null);
        }

        public static boolean h(a aVar) {
            return aVar != a.SUCCESS;
        }

        public int e() {
            return this.f10205d;
        }

        public C1678a f() {
            return this.f10203b;
        }

        public boolean g() {
            return this.f10202a != a.SUCCESS;
        }

        public String toString() {
            return "Result{resultCode=" + this.f10202a + ", token=" + this.f10203b + ", errorMessage='" + this.f10204c + "', errorCode=" + this.f10205d + ", openId='" + this.f10206e + "', platform=" + this.f10207f + '}';
        }
    }

    private void c(c cVar) {
        if (cVar == null) {
            C0713k.a("request is null", new Object[0]);
            return;
        }
        C0713k.a("commenceAuth()", new Object[0]);
        if (this.f10184a != null) {
            throw new RuntimeException("Attempted to authorize while a request is pending.");
        }
        this.f10184a = cVar;
        q();
    }

    private void d() {
        l(e.a(com.garena.pay.android.l.APP_NOT_INSTALLED.b().intValue()));
    }

    private void k(c cVar) {
        C0755s.i g5 = cVar.g();
        if (g5 == C0755s.i.FACEBOOK) {
            C0713k.a("add facebook auth handler", new Object[0]);
            this.f10185b = new C0733o(this);
            return;
        }
        if (g5 == C0755s.i.GARENA) {
            C0713k.a("add garena auth handler", new Object[0]);
            this.f10185b = new C0700g0(this);
            return;
        }
        if (g5 == C0755s.i.GUEST) {
            C0713k.a("add guest auth handler", new Object[0]);
            this.f10185b = new n0(this);
            return;
        }
        if (g5 == C0755s.i.VK) {
            C0713k.a("add vk auth handler", new Object[0]);
            this.f10185b = new I0(this);
            return;
        }
        if (g5 == C0755s.i.LINE) {
            C0713k.a("add line auth handler", new Object[0]);
            this.f10185b = new r0(this);
            return;
        }
        if (g5 == C0755s.i.GOOGLE) {
            C0713k.a("add google auth handler", new Object[0]);
            this.f10185b = new j0(this);
            return;
        }
        if (g5 == C0755s.i.TWITTER) {
            C0713k.a("Add Twitter auth handler", new Object[0]);
            this.f10185b = new F0(this);
        } else if (g5 == C0755s.i.PLAY_GAMES) {
            C0713k.a("Add Google Play Games auth handler", new Object[0]);
            this.f10185b = new z0(this);
        } else if (g5 == C0755s.i.EMAIL) {
            C0713k.a("Add Email auth handler", new Object[0]);
            this.f10185b = new C0721l(this);
        }
    }

    void b() {
        AbstractC0699g abstractC0699g = this.f10185b;
        if (abstractC0699g != null) {
            abstractC0699g.a();
        }
    }

    public AbstractActivityC0442c e() {
        return this.f10186c;
    }

    public InterfaceC0691c f() {
        InterfaceC0691c interfaceC0691c = this.f10187d;
        if (interfaceC0691c != null) {
            return interfaceC0691c;
        }
        if (this.f10184a != null) {
            return new b();
        }
        return null;
    }

    public Context g() {
        return this.f10186c;
    }

    public AbstractC0699g h() {
        return this.f10185b;
    }

    boolean i() {
        return this.f10184a != null;
    }

    public c j() {
        return this.f10184a;
    }

    public void l(e eVar) {
        InterfaceC0153d interfaceC0153d = this.f10188e;
        if (interfaceC0153d != null) {
            interfaceC0153d.a(eVar);
        }
        this.f10184a = null;
        this.f10185b = null;
    }

    public boolean m(int i5, int i6, Intent intent) {
        c cVar = this.f10184a;
        if (cVar == null) {
            return false;
        }
        C0713k.a("PendingRequest %s", cVar.toString());
        return h().b(i5, i6, intent, this.f10184a);
    }

    public void n(AbstractActivityC0442c abstractActivityC0442c, c cVar) {
        this.f10186c = abstractActivityC0442c;
        this.f10187d = new a(abstractActivityC0442c);
        if (cVar == null) {
            cVar = this.f10184a;
        }
        if (cVar == null) {
            l(e.a(com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue()));
        } else {
            k(cVar);
        }
    }

    public void o(InterfaceC0153d interfaceC0153d) {
        this.f10188e = interfaceC0153d;
    }

    void p(c cVar) {
        if (i()) {
            return;
        }
        c(cVar);
    }

    protected void q() {
        C0713k.a("try one handler", new Object[0]);
        AbstractC0699g abstractC0699g = this.f10185b;
        if (abstractC0699g == null || abstractC0699g.c(this.f10184a)) {
            C0713k.a("handler started, return", new Object[0]);
        } else if (this.f10184a != null) {
            C0713k.a("all handlers fail, auth fail", new Object[0]);
            d();
        }
    }
}
