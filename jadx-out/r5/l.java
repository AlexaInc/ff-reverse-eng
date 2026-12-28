package r5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class l implements java.util.concurrent.Executor {

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.logging.Logger f30544f = java.util.logging.Logger.getLogger(r5.l.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f30545a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Deque f30546b = new java.util.ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private r5.l.c f30547c = r5.l.c.IDLE;

    /* renamed from: d, reason: collision with root package name */
    private long f30548d = 0;

    /* renamed from: e, reason: collision with root package name */
    private final r5.l.b f30549e = new r5.l.b(this, null);

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Runnable f30550a;

        a(java.lang.Runnable runnable) {
            this.f30550a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30550a.run();
        }

        public java.lang.String toString() {
            return this.f30550a.toString();
        }
    }

    private final class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Runnable f30552a;

        private b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
        
            r8.f30552a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
        
            r8.f30552a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            r5.l.f30544f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f30552a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a() {
            /*
                r8 = this;
                r0 = 0
                r1 = 0
            L2:
                r5.l r2 = r5.l.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = r5.l.a(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                r5.l r0 = r5.l.this     // Catch: java.lang.Throwable -> L20
                r5.l$c r0 = r5.l.b(r0)     // Catch: java.lang.Throwable -> L20
                r5.l$c r3 = r5.l.c.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L48
            L20:
                r0 = move-exception
                goto L7d
            L22:
                r5.l r0 = r5.l.this     // Catch: java.lang.Throwable -> L20
                r5.l.e(r0)     // Catch: java.lang.Throwable -> L20
                r5.l r0 = r5.l.this     // Catch: java.lang.Throwable -> L20
                r5.l.c(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                r5.l r3 = r5.l.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = r5.l.a(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.f30552a = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                r5.l r0 = r5.l.this     // Catch: java.lang.Throwable -> L20
                r5.l$c r3 = r5.l.c.IDLE     // Catch: java.lang.Throwable -> L20
                r5.l.c(r0, r3)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.f30552a     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.f30552a = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r0 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = r5.l.f()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.f30552a     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.f30552a = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r0     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L88:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.l.b.a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (java.lang.Error e9) {
                synchronized (r5.l.this.f30546b) {
                    r5.l.this.f30547c = r5.l.c.IDLE;
                    throw e9;
                }
            }
        }

        public java.lang.String toString() {
            java.lang.Runnable runnable = this.f30552a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + r5.l.this.f30547c + "}";
        }

        /* synthetic */ b(r5.l lVar, r5.l.a aVar) {
            this();
        }
    }

    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    l(java.util.concurrent.Executor executor) {
        this.f30545a = (java.util.concurrent.Executor) z3.AbstractC3519k.l(executor);
    }

    static /* synthetic */ long e(r5.l lVar) {
        long j9 = lVar.f30548d;
        lVar.f30548d = 1 + j9;
        return j9;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0066 A[ADDED_TO_REGION] */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(java.lang.Runnable r8) {
        /*
            r7 = this;
            z3.AbstractC3519k.l(r8)
            java.util.Deque r0 = r7.f30546b
            monitor-enter(r0)
            r5.l$c r1 = r7.f30547c     // Catch: java.lang.Throwable -> L6d
            r5.l$c r2 = r5.l.c.RUNNING     // Catch: java.lang.Throwable -> L6d
            if (r1 == r2) goto L6f
            r5.l$c r2 = r5.l.c.QUEUED     // Catch: java.lang.Throwable -> L6d
            if (r1 != r2) goto L11
            goto L6f
        L11:
            long r3 = r7.f30548d     // Catch: java.lang.Throwable -> L6d
            r5.l$a r1 = new r5.l$a     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6d
            java.util.Deque r8 = r7.f30546b     // Catch: java.lang.Throwable -> L6d
            r8.add(r1)     // Catch: java.lang.Throwable -> L6d
            r5.l$c r8 = r5.l.c.QUEUING     // Catch: java.lang.Throwable -> L6d
            r7.f30547c = r8     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.concurrent.Executor r0 = r7.f30545a     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            r5.l$b r5 = r7.f30549e     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            r0.execute(r5)     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            r5.l$c r0 = r7.f30547c
            if (r0 == r8) goto L2e
            return
        L2e:
            java.util.Deque r0 = r7.f30546b
            monitor-enter(r0)
            long r5 = r7.f30548d     // Catch: java.lang.Throwable -> L3e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L40
            r5.l$c r1 = r7.f30547c     // Catch: java.lang.Throwable -> L3e
            if (r1 != r8) goto L40
            r7.f30547c = r2     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r8 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r8
        L44:
            r8 = move-exception
            goto L47
        L46:
            r8 = move-exception
        L47:
            java.util.Deque r2 = r7.f30546b
            monitor-enter(r2)
            r5.l$c r0 = r7.f30547c     // Catch: java.lang.Throwable -> L55
            r5.l$c r3 = r5.l.c.IDLE     // Catch: java.lang.Throwable -> L55
            if (r0 == r3) goto L57
            r5.l$c r3 = r5.l.c.QUEUING     // Catch: java.lang.Throwable -> L55
            if (r0 != r3) goto L61
            goto L57
        L55:
            r8 = move-exception
            goto L6b
        L57:
            java.util.Deque r0 = r7.f30546b     // Catch: java.lang.Throwable -> L55
            boolean r0 = r0.removeLastOccurrence(r1)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            r0 = 1
            goto L62
        L61:
            r0 = 0
        L62:
            boolean r1 = r8 instanceof java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L6a
            if (r0 != 0) goto L6a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            return
        L6a:
            throw r8     // Catch: java.lang.Throwable -> L55
        L6b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            throw r8
        L6d:
            r8 = move-exception
            goto L76
        L6f:
            java.util.Deque r1 = r7.f30546b     // Catch: java.lang.Throwable -> L6d
            r1.add(r8)     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            return
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.l.execute(java.lang.Runnable):void");
    }

    public java.lang.String toString() {
        return "SequentialExecutor@" + java.lang.System.identityHashCode(this) + "{" + this.f30545a + "}";
    }
}
