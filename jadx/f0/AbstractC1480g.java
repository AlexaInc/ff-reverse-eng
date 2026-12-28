package f0;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1480g {

    /* renamed from: a, reason: collision with root package name */
    public static final a f18504a = new a(null);

    /* renamed from: f0.g$a */
    public static final class a {

        /* renamed from: f0.g$a$a, reason: collision with other inner class name */
        static final class C0206a extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f18505a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18506b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f18507c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0206a(List list, v7.c cVar) {
                super(2, cVar);
                this.f18507c = list;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                C0206a c0206a = new C0206a(this.f18507c, cVar);
                c0206a.f18506b = obj;
                return c0206a;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(m mVar, v7.c cVar) {
                return create(mVar, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f18505a;
                if (i5 == 0) {
                    s7.q.b(obj);
                    m mVar = (m) this.f18506b;
                    a aVar = AbstractC1480g.f18504a;
                    List list = this.f18507c;
                    this.f18505a = 1;
                    if (aVar.c(list, mVar, this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                }
                return Unit.a;
            }
        }

        /* renamed from: f0.g$a$b */
        static final class b extends x7.d {

            /* renamed from: a, reason: collision with root package name */
            Object f18508a;

            /* renamed from: b, reason: collision with root package name */
            Object f18509b;

            /* renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f18510c;

            /* renamed from: e, reason: collision with root package name */
            int f18512e;

            b(v7.c cVar) {
                super(cVar);
            }

            public final Object invokeSuspend(Object obj) {
                this.f18510c = obj;
                this.f18512e |= Integer.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* renamed from: f0.g$a$c */
        static final class c extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            Object f18513a;

            /* renamed from: b, reason: collision with root package name */
            Object f18514b;

            /* renamed from: c, reason: collision with root package name */
            Object f18515c;

            /* renamed from: d, reason: collision with root package name */
            int f18516d;

            /* renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f18517e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ List f18518f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ List f18519g;

            /* renamed from: f0.g$a$c$a, reason: collision with other inner class name */
            static final class C0207a extends x7.l implements Function1 {

                /* renamed from: a, reason: collision with root package name */
                int f18520a;

                C0207a(InterfaceC1479f interfaceC1479f, v7.c cVar) {
                    super(1, cVar);
                }

                public final v7.c create(v7.c cVar) {
                    return new C0207a(null, cVar);
                }

                public final Object invokeSuspend(Object obj) {
                    w7.b.e();
                    int i5 = this.f18520a;
                    if (i5 == 0) {
                        s7.q.b(obj);
                        this.f18520a = 1;
                        throw null;
                    }
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                    return Unit.a;
                }

                public final Object invoke(v7.c cVar) {
                    return create(cVar).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, v7.c cVar) {
                super(2, cVar);
                this.f18518f = list;
                this.f18519g = list2;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                c cVar2 = new c(this.f18518f, this.f18519g, cVar);
                cVar2.f18517e = obj;
                return cVar2;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, v7.c cVar) {
                return create(obj, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                List list;
                Iterator it;
                w7.b.e();
                int i5 = this.f18516d;
                if (i5 == 0) {
                    s7.q.b(obj);
                    obj = this.f18517e;
                    List list2 = this.f18518f;
                    list = this.f18519g;
                    it = list2.iterator();
                } else if (i5 == 1) {
                    Object obj2 = this.f18515c;
                    android.support.v4.media.session.b.a(this.f18514b);
                    Iterator it2 = (Iterator) this.f18513a;
                    List list3 = (List) this.f18517e;
                    s7.q.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        list3.add(new C0207a(null, null));
                        this.f18517e = list3;
                        this.f18513a = it2;
                        this.f18514b = null;
                        this.f18515c = null;
                        this.f18516d = 2;
                        throw null;
                    }
                    obj = obj2;
                    it = it2;
                    list = list3;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.f18513a;
                    list = (List) this.f18517e;
                    s7.q.b(obj);
                }
                if (!it.hasNext()) {
                    return obj;
                }
                android.support.v4.media.session.b.a(it.next());
                this.f18517e = list;
                this.f18513a = it;
                this.f18514b = null;
                this.f18515c = obj;
                this.f18516d = 1;
                throw null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0086 -> B:13:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0089 -> B:13:0x0069). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object c(java.util.List r7, f0.m r8, v7.c r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof f0.AbstractC1480g.a.b
                if (r0 == 0) goto L13
                r0 = r9
                f0.g$a$b r0 = (f0.AbstractC1480g.a.b) r0
                int r1 = r0.f18512e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f18512e = r1
                goto L18
            L13:
                f0.g$a$b r0 = new f0.g$a$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f18510c
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f18512e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r7 = r0.f18509b
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r0.f18508a
                G7.C r8 = (G7.C) r8
                s7.q.b(r9)     // Catch: java.lang.Throwable -> L34
                goto L69
            L34:
                r9 = move-exception
                goto L82
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                java.lang.Object r7 = r0.f18508a
                java.util.List r7 = (java.util.List) r7
                s7.q.b(r9)
                goto L60
            L46:
                s7.q.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                f0.g$a$c r2 = new f0.g$a$c
                r5 = 0
                r2.<init>(r7, r9, r5)
                r0.f18508a = r9
                r0.f18512e = r4
                java.lang.Object r7 = r8.a(r2, r0)
                if (r7 != r1) goto L5f
                goto L81
            L5f:
                r7 = r9
            L60:
                G7.C r8 = new G7.C
                r8.<init>()
                java.util.Iterator r7 = r7.iterator()
            L69:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L92
                java.lang.Object r9 = r7.next()
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                r0.f18508a = r8     // Catch: java.lang.Throwable -> L34
                r0.f18509b = r7     // Catch: java.lang.Throwable -> L34
                r0.f18512e = r3     // Catch: java.lang.Throwable -> L34
                java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L34
                if (r9 != r1) goto L69
            L81:
                return r1
            L82:
                java.lang.Object r2 = r8.a
                if (r2 != 0) goto L89
                r8.a = r9
                goto L69
            L89:
                kotlin.jvm.internal.Intrinsics.c(r2)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                s7.a.a(r2, r9)
                goto L69
            L92:
                java.lang.Object r7 = r8.a
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 != 0) goto L9b
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            L9b:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.AbstractC1480g.a.c(java.util.List, f0.m, v7.c):java.lang.Object");
        }

        public final Function2 b(List list) {
            Intrinsics.checkNotNullParameter(list, "migrations");
            return new C0206a(list, null);
        }

        private a() {
        }
    }
}
