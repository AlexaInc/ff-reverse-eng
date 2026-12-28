package f0;

/* renamed from: f0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1950g {

    /* renamed from: a, reason: collision with root package name */
    public static final f0.AbstractC1950g.a f23661a = new f0.AbstractC1950g.a(null);

    /* renamed from: f0.g$a */
    public static final class a {

        /* renamed from: f0.g$a$a, reason: collision with other inner class name */
        static final class C0304a extends x7.l implements kotlin.jvm.functions.Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f23662a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ java.lang.Object f23663b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ java.util.List f23664c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0304a(java.util.List list, v7.InterfaceC3351c interfaceC3351c) {
                super(2, interfaceC3351c);
                this.f23664c = list;
            }

            @Override // x7.AbstractC3459a
            public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
                f0.AbstractC1950g.a.C0304a c0304a = new f0.AbstractC1950g.a.C0304a(this.f23664c, interfaceC3351c);
                c0304a.f23663b = obj;
                return c0304a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(f0.m mVar, v7.InterfaceC3351c interfaceC3351c) {
                return ((f0.AbstractC1950g.a.C0304a) create(mVar, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object e9 = w7.b.e();
                int i9 = this.f23662a;
                if (i9 == 0) {
                    s7.AbstractC3244q.b(obj);
                    f0.m mVar = (f0.m) this.f23663b;
                    f0.AbstractC1950g.a aVar = f0.AbstractC1950g.f23661a;
                    java.util.List list = this.f23664c;
                    this.f23662a = 1;
                    if (aVar.c(list, mVar, this) == e9) {
                        return e9;
                    }
                } else {
                    if (i9 != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.AbstractC3244q.b(obj);
                }
                return kotlin.Unit.f27331a;
            }
        }

        /* renamed from: f0.g$a$b */
        static final class b extends x7.AbstractC3462d {

            /* renamed from: a, reason: collision with root package name */
            java.lang.Object f23665a;

            /* renamed from: b, reason: collision with root package name */
            java.lang.Object f23666b;

            /* renamed from: c, reason: collision with root package name */
            /* synthetic */ java.lang.Object f23667c;

            /* renamed from: e, reason: collision with root package name */
            int f23669e;

            b(v7.InterfaceC3351c interfaceC3351c) {
                super(interfaceC3351c);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                this.f23667c = obj;
                this.f23669e |= Integer.MIN_VALUE;
                return f0.AbstractC1950g.a.this.c(null, null, this);
            }
        }

        /* renamed from: f0.g$a$c */
        static final class c extends x7.l implements kotlin.jvm.functions.Function2 {

            /* renamed from: a, reason: collision with root package name */
            java.lang.Object f23670a;

            /* renamed from: b, reason: collision with root package name */
            java.lang.Object f23671b;

            /* renamed from: c, reason: collision with root package name */
            java.lang.Object f23672c;

            /* renamed from: d, reason: collision with root package name */
            int f23673d;

            /* renamed from: e, reason: collision with root package name */
            /* synthetic */ java.lang.Object f23674e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ java.util.List f23675f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ java.util.List f23676g;

            /* renamed from: f0.g$a$c$a, reason: collision with other inner class name */
            static final class C0305a extends x7.l implements kotlin.jvm.functions.Function1 {

                /* renamed from: a, reason: collision with root package name */
                int f23677a;

                C0305a(f0.InterfaceC1949f interfaceC1949f, v7.InterfaceC3351c interfaceC3351c) {
                    super(1, interfaceC3351c);
                }

                public final v7.InterfaceC3351c create(v7.InterfaceC3351c interfaceC3351c) {
                    return new f0.AbstractC1950g.a.c.C0305a(null, interfaceC3351c);
                }

                @Override // x7.AbstractC3459a
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    w7.b.e();
                    int i9 = this.f23677a;
                    if (i9 == 0) {
                        s7.AbstractC3244q.b(obj);
                        this.f23677a = 1;
                        throw null;
                    }
                    if (i9 != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.AbstractC3244q.b(obj);
                    return kotlin.Unit.f27331a;
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Object invoke(v7.InterfaceC3351c interfaceC3351c) {
                    return ((f0.AbstractC1950g.a.c.C0305a) create(interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(java.util.List list, java.util.List list2, v7.InterfaceC3351c interfaceC3351c) {
                super(2, interfaceC3351c);
                this.f23675f = list;
                this.f23676g = list2;
            }

            @Override // x7.AbstractC3459a
            public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
                f0.AbstractC1950g.a.c cVar = new f0.AbstractC1950g.a.c(this.f23675f, this.f23676g, interfaceC3351c);
                cVar.f23674e = obj;
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
                return ((f0.AbstractC1950g.a.c) create(obj, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.util.List list;
                java.util.Iterator it;
                w7.b.e();
                int i9 = this.f23673d;
                if (i9 == 0) {
                    s7.AbstractC3244q.b(obj);
                    obj = this.f23674e;
                    java.util.List list2 = this.f23675f;
                    list = this.f23676g;
                    it = list2.iterator();
                } else if (i9 == 1) {
                    java.lang.Object obj2 = this.f23672c;
                    android.support.v4.media.session.b.a(this.f23671b);
                    java.util.Iterator it2 = (java.util.Iterator) this.f23670a;
                    java.util.List list3 = (java.util.List) this.f23674e;
                    s7.AbstractC3244q.b(obj);
                    if (((java.lang.Boolean) obj).booleanValue()) {
                        list3.add(new f0.AbstractC1950g.a.c.C0305a(null, null));
                        this.f23674e = list3;
                        this.f23670a = it2;
                        this.f23671b = null;
                        this.f23672c = null;
                        this.f23673d = 2;
                        throw null;
                    }
                    obj = obj2;
                    it = it2;
                    list = list3;
                } else {
                    if (i9 != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (java.util.Iterator) this.f23670a;
                    list = (java.util.List) this.f23674e;
                    s7.AbstractC3244q.b(obj);
                }
                if (!it.hasNext()) {
                    return obj;
                }
                android.support.v4.media.session.b.a(it.next());
                this.f23674e = list;
                this.f23670a = it;
                this.f23671b = null;
                this.f23672c = obj;
                this.f23673d = 1;
                throw null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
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
        public final java.lang.Object c(java.util.List r7, f0.m r8, v7.InterfaceC3351c r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof f0.AbstractC1950g.a.b
                if (r0 == 0) goto L13
                r0 = r9
                f0.g$a$b r0 = (f0.AbstractC1950g.a.b) r0
                int r1 = r0.f23669e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f23669e = r1
                goto L18
            L13:
                f0.g$a$b r0 = new f0.g$a$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f23667c
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f23669e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r7 = r0.f23666b
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r0.f23665a
                G7.C r8 = (G7.C) r8
                s7.AbstractC3244q.b(r9)     // Catch: java.lang.Throwable -> L34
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
                java.lang.Object r7 = r0.f23665a
                java.util.List r7 = (java.util.List) r7
                s7.AbstractC3244q.b(r9)
                goto L60
            L46:
                s7.AbstractC3244q.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                f0.g$a$c r2 = new f0.g$a$c
                r5 = 0
                r2.<init>(r7, r9, r5)
                r0.f23665a = r9
                r0.f23669e = r4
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
                r0.f23665a = r8     // Catch: java.lang.Throwable -> L34
                r0.f23666b = r7     // Catch: java.lang.Throwable -> L34
                r0.f23669e = r3     // Catch: java.lang.Throwable -> L34
                java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L34
                if (r9 != r1) goto L69
            L81:
                return r1
            L82:
                java.lang.Object r2 = r8.f1230a
                if (r2 != 0) goto L89
                r8.f1230a = r9
                goto L69
            L89:
                kotlin.jvm.internal.Intrinsics.c(r2)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                s7.AbstractC3228a.a(r2, r9)
                goto L69
            L92:
                java.lang.Object r7 = r8.f1230a
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 != 0) goto L9b
                kotlin.Unit r7 = kotlin.Unit.f27331a
                return r7
            L9b:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.AbstractC1950g.a.c(java.util.List, f0.m, v7.c):java.lang.Object");
        }

        public final kotlin.jvm.functions.Function2 b(java.util.List migrations) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new f0.AbstractC1950g.a.C0304a(migrations, null);
        }

        private a() {
        }
    }
}
