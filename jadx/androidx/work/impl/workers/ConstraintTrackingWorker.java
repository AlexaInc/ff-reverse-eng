package androidx.work.impl.workers;

import O7.H;
import O7.g;
import O7.j0;
import U0.k;
import Y0.w;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b1.AbstractC0551a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.q;
import x7.l;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* renamed from: g, reason: collision with root package name */
    private final WorkerParameters f8842g;

    private static final class a extends CancellationException {

        /* renamed from: a, reason: collision with root package name */
        private final int f8843a;

        public a(int i5) {
            this.f8843a = i5;
        }

        public final int a() {
            return this.f8843a;
        }
    }

    static final class b extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f8844a;

        b(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return ConstraintTrackingWorker.this.new b(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f8844a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            this.f8844a = 1;
            Object u5 = constraintTrackingWorker.u(this);
            return u5 == e5 ? e5 : u5;
        }
    }

    static final class c extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8846a;

        /* renamed from: c, reason: collision with root package name */
        int f8848c;

        c(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f8846a = obj;
            this.f8848c |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.t(null, null, null, this);
        }
    }

    static final class d extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f8849a;

        /* renamed from: b, reason: collision with root package name */
        Object f8850b;

        /* renamed from: c, reason: collision with root package name */
        int f8851c;

        /* renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f8852d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f8853e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ k f8854f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ w f8855g;

        static final class a extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f8856a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f8857b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ w f8858c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f8859d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ Y4.d f8860e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, w wVar, AtomicInteger atomicInteger, Y4.d dVar, v7.c cVar) {
                super(2, cVar);
                this.f8857b = kVar;
                this.f8858c = wVar;
                this.f8859d = atomicInteger;
                this.f8860e = dVar;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return new a(this.f8857b, this.f8858c, this.f8859d, this.f8860e, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f8856a;
                if (i5 == 0) {
                    q.b(obj);
                    k kVar = this.f8857b;
                    w wVar = this.f8858c;
                    this.f8856a = 1;
                    obj = AbstractC0551a.c(kVar, wVar, this);
                    if (obj == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                this.f8859d.set(((Number) obj).intValue());
                this.f8860e.cancel(true);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.work.c cVar, k kVar, w wVar, v7.c cVar2) {
            super(2, cVar2);
            this.f8853e = cVar;
            this.f8854f = kVar;
            this.f8855g = wVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            d dVar = new d(this.f8853e, this.f8854f, this.f8855g, cVar);
            dVar.f8852d = obj;
            return dVar;
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00ec A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:28:0x0083, B:29:0x00a8, B:15:0x00ac, B:18:0x00da, B:21:0x00e2, B:22:0x00eb, B:24:0x00ec), top: B:2:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
        /* JADX WARN: Type inference failed for: r1v0, types: [O7.r0, int] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class e extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f8861a;

        /* renamed from: b, reason: collision with root package name */
        Object f8862b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8863c;

        /* renamed from: e, reason: collision with root package name */
        int f8865e;

        e(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f8863c = obj;
            this.f8865e |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.u(this);
        }
    }

    static final class f extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f8866a;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f8868c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f8869d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ w f8870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.work.c cVar, k kVar, w wVar, v7.c cVar2) {
            super(2, cVar2);
            this.f8868c = cVar;
            this.f8869d = kVar;
            this.f8870e = wVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return ConstraintTrackingWorker.this.new f(this.f8868c, this.f8869d, this.f8870e, cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f8866a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            androidx.work.c cVar = this.f8868c;
            k kVar = this.f8869d;
            w wVar = this.f8870e;
            this.f8866a = 1;
            Object t5 = constraintTrackingWorker.t(cVar, kVar, wVar, this);
            return t5 == e5 ? e5 : t5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.f8842g = workerParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(androidx.work.c r5, U0.k r6, Y0.w r7, v7.c r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof androidx.work.impl.workers.ConstraintTrackingWorker.c
            if (r0 == 0) goto L13
            r0 = r8
            androidx.work.impl.workers.ConstraintTrackingWorker$c r0 = (androidx.work.impl.workers.ConstraintTrackingWorker.c) r0
            int r1 = r0.f8848c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8848c = r1
            goto L18
        L13:
            androidx.work.impl.workers.ConstraintTrackingWorker$c r0 = new androidx.work.impl.workers.ConstraintTrackingWorker$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f8846a
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f8848c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s7.q.b(r8)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            s7.q.b(r8)
            androidx.work.impl.workers.ConstraintTrackingWorker$d r8 = new androidx.work.impl.workers.ConstraintTrackingWorker$d
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.f8848c = r3
            java.lang.Object r8 = O7.I.b(r8, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            java.lang.String r5 = "delegate: ListenableWork….cancel()\n        }\n    }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.t(androidx.work.c, U0.k, Y0.w, v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(v7.c r15) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.u(v7.c):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object n(v7.c cVar) {
        Executor b5 = b();
        Intrinsics.checkNotNullExpressionValue(b5, "backgroundExecutor");
        return g.g(j0.b(b5), new b(null), cVar);
    }
}
