package com.beetalk.sdk.sns;

import F2.a;
import G7.D;
import android.app.Activity;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0704b;
import com.beetalk.sdk.helper.J;
import com.beetalk.sdk.helper.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f10861a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ L7.i[] f10862b = {D.d(new G7.p(r.class, "availablePlatforms", "getAvailablePlatforms()Ljava/util/List;", 0))};

    /* renamed from: c, reason: collision with root package name */
    private static final J f10863c;

    @Metadata
    static final class a extends G7.n implements Function0<F2.a> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10864b = new a();

        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final F2.a invoke() {
            a.C0017a b5 = F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, "not supported platform type");
            Intrinsics.checkNotNullExpressionValue(b5, "failure(...)");
            return b5;
        }
    }

    static {
        r rVar = new r();
        f10861a = rVar;
        f10863c = new J(rVar, CollectionsKt.k());
    }

    private r() {
    }

    private final List c() {
        return (List) f10863c.a(this, f10862b[0]);
    }

    public static final void d(Activity activity, final boolean z5, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.sns.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                B1.b e5;
                e5 = r.e(z5);
                return e5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B1.b e(boolean z5) {
        B1.b bVar = new B1.b(g.a(z5));
        r rVar = f10861a;
        List b5 = bVar.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.v(b5, 10));
        Iterator it = b5.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((B1.a) it.next()).d()));
        }
        rVar.h(arrayList);
        return bVar;
    }

    public static final void f(Activity activity, int i5, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        SocialMediaProfileAuthActivity.f10820k1.c(activity, i5, eVar);
    }

    public static final void g(Activity activity, B1.a aVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aVar, "socialProfile");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        if (!f10861a.c().contains(Integer.valueOf(aVar.d()))) {
            com.beetalk.sdk.exts.d.b(eVar, a.f10864b);
        } else {
            M.c(activity, new C0704b(activity), o.f10857a.g(activity, aVar), eVar);
        }
    }

    private final void h(List list) {
        f10863c.b(this, f10862b[0], list);
    }

    public static final void i(Activity activity, final int i5, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.sns.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer j5;
                j5 = r.j(i5);
                return j5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer j(int i5) {
        return Integer.valueOf(g.c(i5));
    }
}
