package androidx.room;

import C0.r;
import O7.E;
import O7.H;
import O7.I;
import O7.J;
import Q7.g;
import androidx.room.d;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import s7.q;
import x7.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0118a f8191a = new C0118a(null);

    /* renamed from: androidx.room.a$a, reason: collision with other inner class name */
    public static final class C0118a {

        /* renamed from: androidx.room.a$a$a, reason: collision with other inner class name */
        static final class C0119a extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f8192a;

            /* renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8193b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8194c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ r f8195d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String[] f8196e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ Callable f8197f;

            /* renamed from: androidx.room.a$a$a$a, reason: collision with other inner class name */
            static final class C0120a extends l implements Function2 {

                /* renamed from: a, reason: collision with root package name */
                int f8198a;

                /* renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f8199b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f8200c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ r f8201d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ R7.f f8202e;

                /* renamed from: f, reason: collision with root package name */
                final /* synthetic */ String[] f8203f;

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ Callable f8204g;

                /* renamed from: androidx.room.a$a$a$a$a, reason: collision with other inner class name */
                static final class C0121a extends l implements Function2 {

                    /* renamed from: a, reason: collision with root package name */
                    Object f8205a;

                    /* renamed from: b, reason: collision with root package name */
                    int f8206b;

                    /* renamed from: c, reason: collision with root package name */
                    final /* synthetic */ r f8207c;

                    /* renamed from: d, reason: collision with root package name */
                    final /* synthetic */ b f8208d;

                    /* renamed from: e, reason: collision with root package name */
                    final /* synthetic */ Q7.d f8209e;

                    /* renamed from: f, reason: collision with root package name */
                    final /* synthetic */ Callable f8210f;

                    /* renamed from: g, reason: collision with root package name */
                    final /* synthetic */ Q7.d f8211g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0121a(r rVar, b bVar, Q7.d dVar, Callable callable, Q7.d dVar2, v7.c cVar) {
                        super(2, cVar);
                        this.f8207c = rVar;
                        this.f8208d = bVar;
                        this.f8209e = dVar;
                        this.f8210f = callable;
                        this.f8211g = dVar2;
                    }

                    public final v7.c create(Object obj, v7.c cVar) {
                        return new C0121a(this.f8207c, this.f8208d, this.f8209e, this.f8210f, this.f8211g, cVar);
                    }

                    public final Object invoke(H h5, v7.c cVar) {
                        return create(h5, cVar).invokeSuspend(Unit.a);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
                    
                        if (r4.d(r7, r6) == r0) goto L26;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:9:0x003d, B:15:0x004b, B:17:0x0053, B:25:0x0025, B:27:0x0037), top: B:2:0x0008 }] */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:8:0x0015). Please report as a decompilation issue!!! */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = w7.b.e()
                            int r1 = r6.f8206b
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L29
                            if (r1 == r3) goto L21
                            if (r1 != r2) goto L19
                            java.lang.Object r1 = r6.f8205a
                            Q7.f r1 = (Q7.f) r1
                            s7.q.b(r7)     // Catch: java.lang.Throwable -> L17
                        L15:
                            r7 = r1
                            goto L3d
                        L17:
                            r7 = move-exception
                            goto L77
                        L19:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L21:
                            java.lang.Object r1 = r6.f8205a
                            Q7.f r1 = (Q7.f) r1
                            s7.q.b(r7)     // Catch: java.lang.Throwable -> L17
                            goto L4b
                        L29:
                            s7.q.b(r7)
                            C0.r r7 = r6.f8207c
                            androidx.room.d r7 = r7.m()
                            androidx.room.a$a$a$a$b r1 = r6.f8208d
                            r7.c(r1)
                            Q7.d r7 = r6.f8209e     // Catch: java.lang.Throwable -> L17
                            Q7.f r7 = r7.iterator()     // Catch: java.lang.Throwable -> L17
                        L3d:
                            r6.f8205a = r7     // Catch: java.lang.Throwable -> L17
                            r6.f8206b = r3     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r1 = r7.a(r6)     // Catch: java.lang.Throwable -> L17
                            if (r1 != r0) goto L48
                            goto L68
                        L48:
                            r5 = r1
                            r1 = r7
                            r7 = r5
                        L4b:
                            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L17
                            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L17
                            if (r7 == 0) goto L69
                            r1.next()     // Catch: java.lang.Throwable -> L17
                            java.util.concurrent.Callable r7 = r6.f8210f     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r7.call()     // Catch: java.lang.Throwable -> L17
                            Q7.d r4 = r6.f8211g     // Catch: java.lang.Throwable -> L17
                            r6.f8205a = r1     // Catch: java.lang.Throwable -> L17
                            r6.f8206b = r2     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r4.d(r7, r6)     // Catch: java.lang.Throwable -> L17
                            if (r7 != r0) goto L15
                        L68:
                            return r0
                        L69:
                            C0.r r7 = r6.f8207c
                            androidx.room.d r7 = r7.m()
                            androidx.room.a$a$a$a$b r0 = r6.f8208d
                            r7.n(r0)
                            kotlin.Unit r7 = kotlin.Unit.a
                            return r7
                        L77:
                            C0.r r0 = r6.f8207c
                            androidx.room.d r0 = r0.m()
                            androidx.room.a$a$a$a$b r1 = r6.f8208d
                            r0.n(r1)
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.room.a.C0118a.C0119a.C0120a.C0121a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                /* renamed from: androidx.room.a$a$a$a$b */
                public static final class b extends d.c {

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Q7.d f8212b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(String[] strArr, Q7.d dVar) {
                        super(strArr);
                        this.f8212b = dVar;
                    }

                    @Override // androidx.room.d.c
                    public void c(Set set) {
                        this.f8212b.B(Unit.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0120a(boolean z5, r rVar, R7.f fVar, String[] strArr, Callable callable, v7.c cVar) {
                    super(2, cVar);
                    this.f8200c = z5;
                    this.f8201d = rVar;
                    this.f8202e = fVar;
                    this.f8203f = strArr;
                    this.f8204g = callable;
                }

                public final v7.c create(Object obj, v7.c cVar) {
                    C0120a c0120a = new C0120a(this.f8200c, this.f8201d, this.f8202e, this.f8203f, this.f8204g, cVar);
                    c0120a.f8199b = obj;
                    return c0120a;
                }

                public final Object invoke(H h5, v7.c cVar) {
                    return create(h5, cVar).invokeSuspend(Unit.a);
                }

                public final Object invokeSuspend(Object obj) {
                    Object e5 = w7.b.e();
                    int i5 = this.f8198a;
                    if (i5 == 0) {
                        q.b(obj);
                        H h5 = (H) this.f8199b;
                        Q7.d b5 = g.b(-1, (Q7.a) null, (Function1) null, 6, (Object) null);
                        b bVar = new b(this.f8203f, b5);
                        b5.B(Unit.a);
                        android.support.v4.media.session.b.a(h5.t().b(f.f8261a));
                        E b6 = this.f8200c ? C0.f.b(this.f8201d) : C0.f.a(this.f8201d);
                        Q7.d b7 = g.b(0, (Q7.a) null, (Function1) null, 7, (Object) null);
                        O7.g.d(h5, b6, (J) null, new C0121a(this.f8201d, bVar, b5, this.f8204g, b7, null), 2, (Object) null);
                        R7.f fVar = this.f8202e;
                        this.f8198a = 1;
                        if (R7.g.j(fVar, b7, this) == e5) {
                            return e5;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q.b(obj);
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0119a(boolean z5, r rVar, String[] strArr, Callable callable, v7.c cVar) {
                super(2, cVar);
                this.f8194c = z5;
                this.f8195d = rVar;
                this.f8196e = strArr;
                this.f8197f = callable;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                C0119a c0119a = new C0119a(this.f8194c, this.f8195d, this.f8196e, this.f8197f, cVar);
                c0119a.f8193b = obj;
                return c0119a;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(R7.f fVar, v7.c cVar) {
                return create(fVar, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f8192a;
                if (i5 == 0) {
                    q.b(obj);
                    C0120a c0120a = new C0120a(this.f8194c, this.f8195d, (R7.f) this.f8193b, this.f8196e, this.f8197f, null);
                    this.f8192a = 1;
                    if (I.b(c0120a, this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.a;
            }
        }

        public /* synthetic */ C0118a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final R7.e a(r rVar, boolean z5, String[] strArr, Callable callable) {
            return R7.g.n(new C0119a(z5, rVar, strArr, callable, null));
        }

        private C0118a() {
        }
    }

    public static final R7.e a(r rVar, boolean z5, String[] strArr, Callable callable) {
        return f8191a.a(rVar, z5, strArr, callable);
    }
}
