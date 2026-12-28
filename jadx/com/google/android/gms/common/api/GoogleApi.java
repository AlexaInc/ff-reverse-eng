package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
import x3.AbstractC2489p;
import x3.BinderC2472T;
import x3.C2457D;
import x3.C2462I;
import x3.C2474a;
import x3.C2475b;
import x3.C2479f;
import x3.C2495v;
import x3.InterfaceC2487n;
import z3.AbstractC2546k;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class GoogleApi implements HasApiKey {

    /* renamed from: a, reason: collision with root package name */
    private final Context f12699a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12700b;

    /* renamed from: c, reason: collision with root package name */
    private final I3.a f12701c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f12702d;

    /* renamed from: e, reason: collision with root package name */
    private final a.d f12703e;

    /* renamed from: f, reason: collision with root package name */
    private final C2475b f12704f;

    /* renamed from: g, reason: collision with root package name */
    private final Looper f12705g;

    /* renamed from: h, reason: collision with root package name */
    private final int f12706h;

    /* renamed from: i, reason: collision with root package name */
    private final c f12707i;

    /* renamed from: j, reason: collision with root package name */
    private final InterfaceC2487n f12708j;

    /* renamed from: k, reason: collision with root package name */
    protected final C2479f f12709k;

    public static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final a f12710c = new C0183a().a();

        /* renamed from: a, reason: collision with root package name */
        public final InterfaceC2487n f12711a;

        /* renamed from: b, reason: collision with root package name */
        public final Looper f12712b;

        /* renamed from: com.google.android.gms.common.api.GoogleApi$a$a, reason: collision with other inner class name */
        public static class C0183a {

            /* renamed from: a, reason: collision with root package name */
            private InterfaceC2487n f12713a;

            /* renamed from: b, reason: collision with root package name */
            private Looper f12714b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f12713a == null) {
                    this.f12713a = new C2474a();
                }
                if (this.f12714b == null) {
                    this.f12714b = Looper.getMainLooper();
                }
                return new a(this.f12713a, this.f12714b);
            }

            public C0183a b(InterfaceC2487n interfaceC2487n) {
                AbstractC2546k.m(interfaceC2487n, "StatusExceptionMapper must not be null.");
                this.f12713a = interfaceC2487n;
                return this;
            }
        }

        private a(InterfaceC2487n interfaceC2487n, Account account, Looper looper) {
            this.f12711a = interfaceC2487n;
            this.f12712b = looper;
        }
    }

    public GoogleApi(Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        this(activity, activity, aVar, dVar, aVar2);
    }

    private final com.google.android.gms.common.api.internal.a u(int i5, com.google.android.gms.common.api.internal.a aVar) {
        aVar.l();
        this.f12709k.C(this, i5, aVar);
        return aVar;
    }

    private final Task v(int i5, AbstractC2489p abstractC2489p) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f12709k.D(this, i5, abstractC2489p, taskCompletionSource, this.f12708j);
        return taskCompletionSource.a();
    }

    @Override // com.google.android.gms.common.api.HasApiKey
    public final C2475b f() {
        return this.f12704f;
    }

    public c g() {
        return this.f12707i;
    }

    protected C2539d.a h() {
        Set set;
        GoogleSignInAccount V02;
        C2539d.a aVar = new C2539d.a();
        a.d dVar = this.f12703e;
        aVar.d((!(dVar instanceof a.d.InterfaceC0185a) || (V02 = ((a.d.InterfaceC0185a) dVar).V0()) == null) ? null : V02.J2());
        a.d dVar2 = this.f12703e;
        if (dVar2 instanceof a.d.InterfaceC0185a) {
            GoogleSignInAccount V03 = ((a.d.InterfaceC0185a) dVar2).V0();
            set = V03 == null ? Collections.EMPTY_SET : V03.Q2();
        } else {
            set = Collections.EMPTY_SET;
        }
        aVar.c(set);
        aVar.e(this.f12699a.getClass().getName());
        aVar.b(this.f12699a.getPackageName());
        return aVar;
    }

    public Task i(AbstractC2489p abstractC2489p) {
        return v(2, abstractC2489p);
    }

    public Task j(AbstractC2489p abstractC2489p) {
        return v(0, abstractC2489p);
    }

    public com.google.android.gms.common.api.internal.a k(com.google.android.gms.common.api.internal.a aVar) {
        u(1, aVar);
        return aVar;
    }

    public Task l(AbstractC2489p abstractC2489p) {
        return v(1, abstractC2489p);
    }

    protected String m(Context context) {
        return null;
    }

    public a.d n() {
        return this.f12703e;
    }

    public Context o() {
        return this.f12699a;
    }

    protected String p() {
        return this.f12700b;
    }

    public Looper q() {
        return this.f12705g;
    }

    public final int r() {
        return this.f12706h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a.f s(Looper looper, C2457D c2457d) {
        C2539d a5 = h().a();
        a.f a6 = ((a.AbstractC0184a) AbstractC2546k.l(this.f12702d.a())).a(this.f12699a, looper, a5, this.f12703e, c2457d, c2457d);
        I3.a aVar = this.f12701c;
        if (aVar != null && (a6 instanceof AbstractC0816b)) {
            ((AbstractC0816b) a6).P(aVar);
            return a6;
        }
        String p5 = p();
        if (p5 != null && (a6 instanceof AbstractC0816b)) {
            ((AbstractC0816b) a6).Q(p5);
        }
        return a6;
    }

    public final BinderC2472T t(Context context, Handler handler) {
        return new BinderC2472T(context, handler, h().a());
    }

    private GoogleApi(Context context, Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        I3.a aVar3;
        AttributionSource attributionSource;
        AbstractC2546k.m(context, "Null context is not permitted.");
        AbstractC2546k.m(aVar, "Api must not be null.");
        AbstractC2546k.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC2546k.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f12699a = context2;
        int i5 = Build.VERSION.SDK_INT;
        String c5 = i5 >= 30 ? androidx.core.content.b.c(context) : m(context);
        this.f12700b = c5;
        if (i5 >= 31) {
            attributionSource = context.getAttributionSource();
            aVar3 = new I3.a(attributionSource);
        } else {
            aVar3 = null;
        }
        this.f12701c = aVar3;
        this.f12702d = aVar;
        this.f12703e = dVar;
        this.f12705g = aVar2.f12712b;
        C2475b a5 = C2475b.a(aVar, dVar, c5);
        this.f12704f = a5;
        this.f12707i = new C2462I(this);
        C2479f v5 = C2479f.v(context2);
        this.f12709k = v5;
        this.f12706h = v5.l();
        this.f12708j = aVar2.f12711a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C2495v.u(activity, v5, a5);
        }
        v5.H(this);
    }

    public GoogleApi(Context context, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
