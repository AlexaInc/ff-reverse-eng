package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.common.internal.InterfaceC0819e;
import java.util.Set;
import w3.k;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.AbstractC2546k;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0184a f12730a;

    /* renamed from: b, reason: collision with root package name */
    private final g f12731b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12732c;

    /* renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0184a extends e {
        public f a(Context context, Looper looper, C2539d c2539d, Object obj, c.a aVar, c.b bVar) {
            return b(context, looper, c2539d, obj, aVar, bVar);
        }

        public f b(Context context, Looper looper, C2539d c2539d, Object obj, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {

        /* renamed from: q, reason: collision with root package name */
        public static final b f12733q = new b(null);

        /* renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0185a extends d {
            GoogleSignInAccount V0();
        }

        public static final class b implements d {
            /* synthetic */ b(k kVar) {
            }
        }
    }

    public static abstract class e {
    }

    public interface f extends b {
        Set a();

        void b(InterfaceC0819e interfaceC0819e, Set set);

        void c(String str);

        boolean d();

        String e();

        void f(AbstractC0816b.c cVar);

        void g();

        void h(AbstractC0816b.e eVar);

        boolean i();

        boolean j();

        int k();

        Feature[] l();

        String m();

        boolean n();
    }

    public static final class g extends c {
    }

    public a(String str, AbstractC0184a abstractC0184a, g gVar) {
        AbstractC2546k.m(abstractC0184a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC2546k.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f12732c = str;
        this.f12730a = abstractC0184a;
        this.f12731b = gVar;
    }

    public final AbstractC0184a a() {
        return this.f12730a;
    }

    public final c b() {
        return this.f12731b;
    }

    public final String c() {
        return this.f12732c;
    }
}
