package androidx.work.impl;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class WorkDatabase extends C0.r {

    /* renamed from: p, reason: collision with root package name */
    public static final androidx.work.impl.WorkDatabase.a f11707p = new androidx.work.impl.WorkDatabase.a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G0.h c(android.content.Context context, G0.h.b configuration) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
            G0.h.b.a a9 = G0.h.b.f1087f.a(context);
            a9.d(configuration.f1089b).c(configuration.f1090c).e(true).a(true);
            return new H0.f().a(a9.b());
        }

        public final androidx.work.impl.WorkDatabase b(final android.content.Context context, java.util.concurrent.Executor queryExecutor, P0.InterfaceC0563b clock, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clock, "clock");
            return (androidx.work.impl.WorkDatabase) (z9 ? C0.q.c(context, androidx.work.impl.WorkDatabase.class).c() : C0.q.a(context, androidx.work.impl.WorkDatabase.class, "androidx.work.workdb").f(new G0.h.c() { // from class: Q0.H
                @Override // G0.h.c
                public final G0.h a(G0.h.b bVar) {
                    G0.h c9;
                    c9 = androidx.work.impl.WorkDatabase.a.c(context, bVar);
                    return c9;
                }
            })).g(queryExecutor).a(new Q0.C0586d(clock)).b(Q0.C0593k.f3464c).b(new Q0.C0602u(context, 2, 3)).b(Q0.C0594l.f3465c).b(Q0.C0595m.f3466c).b(new Q0.C0602u(context, 5, 6)).b(Q0.C0596n.f3467c).b(Q0.C0597o.f3468c).b(Q0.C0598p.f3469c).b(new Q0.T(context)).b(new Q0.C0602u(context, 10, 11)).b(Q0.C0589g.f3460c).b(Q0.C0590h.f3461c).b(Q0.C0591i.f3462c).b(Q0.C0592j.f3463c).b(new Q0.C0602u(context, 21, 22)).e().d();
        }

        private a() {
        }
    }

    public abstract Y0.InterfaceC0722b F();

    public abstract Y0.InterfaceC0725e G();

    public abstract Y0.k H();

    public abstract Y0.p I();

    public abstract Y0.s J();

    public abstract Y0.x K();

    public abstract Y0.C L();
}
