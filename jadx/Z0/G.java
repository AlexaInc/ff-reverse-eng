package Z0;

import O7.j0;
import P0.AbstractC0299u;
import P0.InterfaceC0290k;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3611a;

    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f3612a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f3613b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Y0.w f3614c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC0290k f3615d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f3616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.c cVar, Y0.w wVar, InterfaceC0290k interfaceC0290k, Context context, v7.c cVar2) {
            super(2, cVar2);
            this.f3613b = cVar;
            this.f3614c = wVar;
            this.f3615d = interfaceC0290k;
            this.f3616e = context;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return new a(this.f3613b, this.f3614c, this.f3615d, this.f3616e, cVar);
        }

        public final Object invoke(O7.H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            if (r8 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r7.f3612a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r8)
                return r8
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                s7.q.b(r8)
                goto L37
            L1e:
                s7.q.b(r8)
                androidx.work.c r8 = r7.f3613b
                Y4.d r8 = r8.c()
                java.lang.String r1 = "worker.getForegroundInfoAsync()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
                androidx.work.c r1 = r7.f3613b
                r7.f3612a = r3
                java.lang.Object r8 = Q0.Z.d(r8, r1, r7)
                if (r8 != r0) goto L37
                goto L76
            L37:
                P0.j r8 = (P0.C0289j) r8
                if (r8 == 0) goto L78
                java.lang.String r1 = Z0.G.a()
                Y0.w r3 = r7.f3614c
                P0.u r4 = P0.AbstractC0299u.e()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "Updating notification for "
                r5.append(r6)
                java.lang.String r3 = r3.f3460c
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                r4.a(r1, r3)
                P0.k r1 = r7.f3615d
                android.content.Context r3 = r7.f3616e
                androidx.work.c r4 = r7.f3613b
                java.util.UUID r4 = r4.d()
                Y4.d r8 = r1.a(r3, r4, r8)
                java.lang.String r1 = "foregroundUpdater.setFor…orker.id, foregroundInfo)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
                r7.f3612a = r2
                java.lang.Object r8 = androidx.concurrent.futures.e.b(r8, r7)
                if (r8 != r0) goto L77
            L76:
                return r0
            L77:
                return r8
            L78:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "Worker was marked important ("
                r8.append(r0)
                Y0.w r0 = r7.f3614c
                java.lang.String r0 = r0.f3460c
                r8.append(r0)
                java.lang.String r0 = ") but did not provide ForegroundInfo"
                r8.append(r0)
                java.lang.String r8 = r8.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Z0.G.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        String i5 = AbstractC0299u.i("WorkForegroundRunnable");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"WorkForegroundRunnable\")");
        f3611a = i5;
    }

    public static final Object b(Context context, Y0.w wVar, androidx.work.c cVar, InterfaceC0290k interfaceC0290k, a1.c cVar2, v7.c cVar3) {
        if (!wVar.f3474q || Build.VERSION.SDK_INT >= 31) {
            return Unit.a;
        }
        Executor b5 = cVar2.b();
        Intrinsics.checkNotNullExpressionValue(b5, "taskExecutor.mainThreadExecutor");
        Object g5 = O7.g.g(j0.b(b5), new a(cVar, wVar, interfaceC0290k, context, null), cVar3);
        return g5 == w7.b.e() ? g5 : Unit.a;
    }
}
