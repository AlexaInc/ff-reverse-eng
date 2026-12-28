package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class D {

    /* renamed from: f, reason: collision with root package name */
    public static final T5.D.b f4441f = new T5.D.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f4442a;

    /* renamed from: b, reason: collision with root package name */
    private android.os.Messenger f4443b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4444c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.LinkedBlockingDeque f4445d;

    /* renamed from: e, reason: collision with root package name */
    private final T5.D.d f4446e;

    public static final class a extends android.os.Handler {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.coroutines.CoroutineContext f4447a;

        /* renamed from: T5.D$a$a, reason: collision with other inner class name */
        static final class C0090a extends x7.l implements kotlin.jvm.functions.Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f4448a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.lang.String f4449b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0090a(java.lang.String str, v7.InterfaceC3351c interfaceC3351c) {
                super(2, interfaceC3351c);
                this.f4449b = str;
            }

            @Override // x7.AbstractC3459a
            public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
                return new T5.D.a.C0090a(this.f4449b, interfaceC3351c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(O7.H h9, v7.InterfaceC3351c interfaceC3351c) {
                return ((T5.D.a.C0090a) create(h9, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object e9 = w7.b.e();
                int i9 = this.f4448a;
                if (i9 == 0) {
                    s7.AbstractC3244q.b(obj);
                    U5.a aVar = U5.a.f4964a;
                    this.f4448a = 1;
                    obj = aVar.c(this);
                    if (obj == e9) {
                        return e9;
                    }
                } else {
                    if (i9 != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.AbstractC3244q.b(obj);
                }
                java.util.Collection<U5.b> values = ((java.util.Map) obj).values();
                java.lang.String str = this.f4449b;
                for (U5.b bVar : values) {
                    bVar.c(new U5.b.C0107b(str));
                    android.util.Log.d("SessionLifecycleClient", "Notified " + bVar.b() + " of new session " + str);
                }
                return kotlin.Unit.f27331a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kotlin.coroutines.CoroutineContext backgroundDispatcher) {
            super(android.os.Looper.getMainLooper());
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
            this.f4447a = backgroundDispatcher;
        }

        private final void a(java.lang.String str) {
            android.util.Log.d("SessionLifecycleClient", "Session update received.");
            O7.AbstractC0532i.d(O7.I.a(this.f4447a), null, null, new T5.D.a.C0090a(str, null), 3, null);
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message msg) {
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 3) {
                android.os.Bundle data = msg.getData();
                if (data == null || (str = data.getString("SessionUpdateExtra")) == null) {
                    str = "";
                }
                a(str);
                return;
            }
            android.util.Log.w("SessionLifecycleClient", "Received unexpected event from the SessionLifecycleService: " + msg);
            super.handleMessage(msg);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static final class c extends x7.l implements kotlin.jvm.functions.Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f4450a;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.List f4452c;

        public static final class a implements java.util.Comparator {
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return u7.AbstractC3329a.a(java.lang.Long.valueOf(((android.os.Message) obj).getWhen()), java.lang.Long.valueOf(((android.os.Message) obj2).getWhen()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(java.util.List list, v7.InterfaceC3351c interfaceC3351c) {
            super(2, interfaceC3351c);
            this.f4452c = list;
        }

        @Override // x7.AbstractC3459a
        public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
            return T5.D.this.new c(this.f4452c, interfaceC3351c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(O7.H h9, v7.InterfaceC3351c interfaceC3351c) {
            return ((T5.D.c) create(h9, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object e9 = w7.b.e();
            int i9 = this.f4450a;
            if (i9 == 0) {
                s7.AbstractC3244q.b(obj);
                U5.a aVar = U5.a.f4964a;
                this.f4450a = 1;
                obj = aVar.c(this);
                if (obj == e9) {
                    return e9;
                }
            } else {
                if (i9 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.AbstractC3244q.b(obj);
            }
            java.util.Map map = (java.util.Map) obj;
            if (map.isEmpty()) {
                android.util.Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
            } else {
                java.util.Collection values = map.values();
                if (!g.x.a(values) || !values.isEmpty()) {
                    java.util.Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((U5.b) it.next()).a()) {
                            java.util.List i02 = kotlin.collections.CollectionsKt.i0(kotlin.collections.CollectionsKt.L(kotlin.collections.CollectionsKt.q(T5.D.this.l(this.f4452c, 2), T5.D.this.l(this.f4452c, 1))), new T5.D.c.a());
                            T5.D d9 = T5.D.this;
                            java.util.Iterator it2 = i02.iterator();
                            while (it2.hasNext()) {
                                d9.p((android.os.Message) it2.next());
                            }
                        }
                    }
                }
                android.util.Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
            }
            return kotlin.Unit.f27331a;
        }
    }

    public static final class d implements android.content.ServiceConnection {
        d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            android.util.Log.d("SessionLifecycleClient", "Connected to SessionLifecycleService. Queue size " + T5.D.this.f4445d.size());
            T5.D.this.f4443b = new android.os.Messenger(iBinder);
            T5.D.this.f4444c = true;
            T5.D d9 = T5.D.this;
            d9.o(d9.j());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
            android.util.Log.d("SessionLifecycleClient", "Disconnected from SessionLifecycleService");
            T5.D.this.f4443b = null;
            T5.D.this.f4444c = false;
        }
    }

    public D(kotlin.coroutines.CoroutineContext backgroundDispatcher) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f4442a = backgroundDispatcher;
        this.f4445d = new java.util.concurrent.LinkedBlockingDeque(20);
        this.f4446e = new T5.D.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.List j() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f4445d.drainTo(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final android.os.Message l(java.util.List list, int i9) {
        java.lang.Object obj;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj2 : list) {
            if (((android.os.Message) obj2).what == i9) {
                arrayList.add(obj2);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            java.lang.Object next = it.next();
            if (it.hasNext()) {
                long when = ((android.os.Message) next).getWhen();
                do {
                    java.lang.Object next2 = it.next();
                    long when2 = ((android.os.Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (android.os.Message) obj;
    }

    private final void m(android.os.Message message) {
        if (!this.f4445d.offer(message)) {
            android.util.Log.d("SessionLifecycleClient", "Failed to enqueue message " + message.what + ". Dropping.");
            return;
        }
        android.util.Log.d("SessionLifecycleClient", "Queued message " + message.what + ". Queue size " + this.f4445d.size());
    }

    private final void n(int i9) {
        java.util.List j9 = j();
        android.os.Message obtain = android.os.Message.obtain(null, i9, 0, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obtain, "obtain(null, messageCode, 0, 0)");
        j9.add(obtain);
        o(j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final O7.InterfaceC0550r0 o(java.util.List list) {
        O7.InterfaceC0550r0 d9;
        d9 = O7.AbstractC0532i.d(O7.I.a(this.f4442a), null, null, new T5.D.c(list, null), 3, null);
        return d9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(android.os.Message message) {
        if (this.f4443b == null) {
            m(message);
            return;
        }
        try {
            android.util.Log.d("SessionLifecycleClient", "Sending lifecycle " + message.what + " to service");
            android.os.Messenger messenger = this.f4443b;
            if (messenger != null) {
                messenger.send(message);
            }
        } catch (android.os.RemoteException e9) {
            android.util.Log.w("SessionLifecycleClient", "Unable to deliver message: " + message.what, e9);
            m(message);
        }
    }

    public final void h() {
        n(2);
    }

    public final void i(T5.E sessionLifecycleServiceBinder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionLifecycleServiceBinder, "sessionLifecycleServiceBinder");
        sessionLifecycleServiceBinder.a(new android.os.Messenger(new T5.D.a(this.f4442a)), this.f4446e);
    }

    public final void k() {
        n(1);
    }
}
