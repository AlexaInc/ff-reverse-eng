package androidx.work.impl;

import C0.q;
import C0.r;
import G0.h;
import P0.InterfaceC0281b;
import Q0.C0304d;
import Q0.C0307g;
import Q0.C0308h;
import Q0.C0309i;
import Q0.C0310j;
import Q0.C0311k;
import Q0.C0312l;
import Q0.C0313m;
import Q0.C0314n;
import Q0.C0315o;
import Q0.C0316p;
import Q0.C0320u;
import Q0.T;
import Y0.C;
import Y0.InterfaceC0414b;
import Y0.InterfaceC0417e;
import Y0.k;
import Y0.p;
import Y0.s;
import Y0.x;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class WorkDatabase extends r {

    /* renamed from: p, reason: collision with root package name */
    public static final a f8741p = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G0.h c(Context context, h.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "configuration");
            h.b.a a5 = h.b.f755f.a(context);
            a5.d(bVar.f757b).c(bVar.f758c).e(true).a(true);
            return new H0.f().a(a5.b());
        }

        public final WorkDatabase b(final Context context, Executor executor, InterfaceC0281b interfaceC0281b, boolean z5) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(executor, "queryExecutor");
            Intrinsics.checkNotNullParameter(interfaceC0281b, "clock");
            return (WorkDatabase) (z5 ? q.c(context, WorkDatabase.class).c() : q.a(context, WorkDatabase.class, "androidx.work.workdb").f(new h.c() { // from class: Q0.H
                @Override // G0.h.c
                public final G0.h a(h.b bVar) {
                    G0.h c5;
                    c5 = WorkDatabase.a.c(context, bVar);
                    return c5;
                }
            })).g(executor).a(new C0304d(interfaceC0281b)).b(C0311k.f2064c).b(new C0320u(context, 2, 3)).b(C0312l.f2065c).b(C0313m.f2066c).b(new C0320u(context, 5, 6)).b(C0314n.f2067c).b(C0315o.f2068c).b(C0316p.f2069c).b(new T(context)).b(new C0320u(context, 10, 11)).b(C0307g.f2060c).b(C0308h.f2061c).b(C0309i.f2062c).b(C0310j.f2063c).b(new C0320u(context, 21, 22)).e().d();
        }

        private a() {
        }
    }

    public abstract InterfaceC0414b F();

    public abstract InterfaceC0417e G();

    public abstract k H();

    public abstract p I();

    public abstract s J();

    public abstract x K();

    public abstract C L();
}
