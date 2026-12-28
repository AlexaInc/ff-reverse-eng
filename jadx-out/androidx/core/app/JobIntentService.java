package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class JobIntentService extends android.app.Service {
    static final boolean DEBUG = false;
    static final java.lang.String TAG = "JobIntentService";
    final java.util.ArrayList<androidx.core.app.JobIntentService.b> mCompatQueue;
    androidx.core.app.JobIntentService.WorkEnqueuer mCompatWorkEnqueuer;
    androidx.core.app.JobIntentService.CommandProcessor mCurProcessor;
    androidx.core.app.JobIntentService.CompatJobEngine mJobImpl;
    static final java.lang.Object sLock = new java.lang.Object();
    static final java.util.HashMap<android.content.ComponentName, androidx.core.app.JobIntentService.WorkEnqueuer> sClassWorkEnqueuer = new java.util.HashMap<>();
    boolean mInterruptIfStopped = false;
    boolean mStopped = false;
    boolean mDestroyed = false;

    final class CommandProcessor extends android.os.AsyncTask {
        CommandProcessor() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Void doInBackground(java.lang.Void... voidArr) {
            while (true) {
                androidx.core.app.JobIntentService.GenericWorkItem dequeueWork = androidx.core.app.JobIntentService.this.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                androidx.core.app.JobIntentService.this.onHandleWork(dequeueWork.getIntent());
                dequeueWork.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(java.lang.Void r12) {
            androidx.core.app.JobIntentService.this.processorFinished();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(java.lang.Void r12) {
            androidx.core.app.JobIntentService.this.processorFinished();
        }
    }

    interface CompatJobEngine {
        android.os.IBinder a();

        androidx.core.app.JobIntentService.GenericWorkItem b();
    }

    interface GenericWorkItem {
        void a();

        android.content.Intent getIntent();
    }

    static abstract class WorkEnqueuer {

        /* renamed from: a, reason: collision with root package name */
        final android.content.ComponentName f9055a;

        /* renamed from: b, reason: collision with root package name */
        boolean f9056b;

        /* renamed from: c, reason: collision with root package name */
        int f9057c;

        WorkEnqueuer(android.content.ComponentName componentName) {
            this.f9055a = componentName;
        }

        abstract void a(android.content.Intent intent);

        void b(int i9) {
            if (!this.f9056b) {
                this.f9056b = true;
                this.f9057c = i9;
            } else {
                if (this.f9057c == i9) {
                    return;
                }
                throw new java.lang.IllegalArgumentException("Given job ID " + i9 + " is different than previous " + this.f9057c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    static final class a extends androidx.core.app.JobIntentService.WorkEnqueuer {

        /* renamed from: d, reason: collision with root package name */
        private final android.content.Context f9058d;

        /* renamed from: e, reason: collision with root package name */
        private final android.os.PowerManager.WakeLock f9059e;

        /* renamed from: f, reason: collision with root package name */
        private final android.os.PowerManager.WakeLock f9060f;

        /* renamed from: g, reason: collision with root package name */
        boolean f9061g;

        /* renamed from: h, reason: collision with root package name */
        boolean f9062h;

        a(android.content.Context context, android.content.ComponentName componentName) {
            super(componentName);
            this.f9058d = context.getApplicationContext();
            android.os.PowerManager powerManager = (android.os.PowerManager) context.getSystemService("power");
            android.os.PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f9059e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            android.os.PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f9060f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        void a(android.content.Intent intent) {
            android.content.Intent intent2 = new android.content.Intent(intent);
            intent2.setComponent(this.f9055a);
            if (this.f9058d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f9061g) {
                            this.f9061g = true;
                            if (!this.f9062h) {
                                this.f9059e.acquire(60000L);
                            }
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void c() {
            synchronized (this) {
                try {
                    if (this.f9062h) {
                        if (this.f9061g) {
                            this.f9059e.acquire(60000L);
                        }
                        this.f9062h = false;
                        this.f9060f.release();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void d() {
            synchronized (this) {
                try {
                    if (!this.f9062h) {
                        this.f9062h = true;
                        this.f9060f.acquire(600000L);
                        this.f9059e.release();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public void e() {
            synchronized (this) {
                this.f9061g = false;
            }
        }
    }

    final class b implements androidx.core.app.JobIntentService.GenericWorkItem {

        /* renamed from: a, reason: collision with root package name */
        final android.content.Intent f9063a;

        /* renamed from: b, reason: collision with root package name */
        final int f9064b;

        b(android.content.Intent intent, int i9) {
            this.f9063a = intent;
            this.f9064b = i9;
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public void a() {
            androidx.core.app.JobIntentService.this.stopSelf(this.f9064b);
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public android.content.Intent getIntent() {
            return this.f9063a;
        }
    }

    static final class c extends android.app.job.JobServiceEngine implements androidx.core.app.JobIntentService.CompatJobEngine {

        /* renamed from: a, reason: collision with root package name */
        final androidx.core.app.JobIntentService f9066a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.Object f9067b;

        /* renamed from: c, reason: collision with root package name */
        android.app.job.JobParameters f9068c;

        final class a implements androidx.core.app.JobIntentService.GenericWorkItem {

            /* renamed from: a, reason: collision with root package name */
            final android.app.job.JobWorkItem f9069a;

            a(android.app.job.JobWorkItem jobWorkItem) {
                this.f9069a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public void a() {
                synchronized (androidx.core.app.JobIntentService.c.this.f9067b) {
                    try {
                        android.app.job.JobParameters jobParameters = androidx.core.app.JobIntentService.c.this.f9068c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f9069a);
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public android.content.Intent getIntent() {
                android.content.Intent intent;
                intent = this.f9069a.getIntent();
                return intent;
            }
        }

        c(androidx.core.app.JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f9067b = new java.lang.Object();
            this.f9066a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        public android.os.IBinder a() {
            android.os.IBinder binder;
            binder = getBinder();
            return binder;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        public androidx.core.app.JobIntentService.GenericWorkItem b() {
            android.app.job.JobWorkItem dequeueWork;
            android.content.Intent intent;
            synchronized (this.f9067b) {
                try {
                    android.app.job.JobParameters jobParameters = this.f9068c;
                    if (jobParameters == null) {
                        return null;
                    }
                    dequeueWork = jobParameters.dequeueWork();
                    if (dequeueWork == null) {
                        return null;
                    }
                    intent = dequeueWork.getIntent();
                    intent.setExtrasClassLoader(this.f9066a.getClassLoader());
                    return new androidx.core.app.JobIntentService.c.a(dequeueWork);
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(android.app.job.JobParameters jobParameters) {
            this.f9068c = jobParameters;
            this.f9066a.ensureProcessorRunningLocked(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(android.app.job.JobParameters jobParameters) {
            boolean doStopCurrentWork = this.f9066a.doStopCurrentWork();
            synchronized (this.f9067b) {
                this.f9068c = null;
            }
            return doStopCurrentWork;
        }
    }

    static final class d extends androidx.core.app.JobIntentService.WorkEnqueuer {

        /* renamed from: d, reason: collision with root package name */
        private final android.app.job.JobInfo f9071d;

        /* renamed from: e, reason: collision with root package name */
        private final android.app.job.JobScheduler f9072e;

        d(android.content.Context context, android.content.ComponentName componentName, int i9) {
            super(componentName);
            b(i9);
            this.f9071d = new android.app.job.JobInfo.Builder(i9, this.f9055a).setOverrideDeadline(0L).build();
            this.f9072e = (android.app.job.JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        void a(android.content.Intent intent) {
            this.f9072e.enqueue(this.f9071d, androidx.core.app.m.a(intent));
        }
    }

    public JobIntentService() {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            this.mCompatQueue = null;
        } else {
            this.mCompatQueue = new java.util.ArrayList<>();
        }
    }

    public static void enqueueWork(android.content.Context context, java.lang.Class<?> cls, int i9, android.content.Intent intent) {
        enqueueWork(context, new android.content.ComponentName(context, cls), i9, intent);
    }

    static androidx.core.app.JobIntentService.WorkEnqueuer getWorkEnqueuer(android.content.Context context, android.content.ComponentName componentName, boolean z9, int i9) {
        androidx.core.app.JobIntentService.WorkEnqueuer aVar;
        java.util.HashMap<android.content.ComponentName, androidx.core.app.JobIntentService.WorkEnqueuer> hashMap = sClassWorkEnqueuer;
        androidx.core.app.JobIntentService.WorkEnqueuer workEnqueuer = hashMap.get(componentName);
        if (workEnqueuer != null) {
            return workEnqueuer;
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            aVar = new androidx.core.app.JobIntentService.a(context, componentName);
        } else {
            if (!z9) {
                throw new java.lang.IllegalArgumentException("Can't be here without a job id");
            }
            aVar = new androidx.core.app.JobIntentService.d(context, componentName, i9);
        }
        hashMap.put(componentName, aVar);
        return aVar;
    }

    androidx.core.app.JobIntentService.GenericWorkItem dequeueWork() {
        androidx.core.app.JobIntentService.CompatJobEngine compatJobEngine = this.mJobImpl;
        if (compatJobEngine != null) {
            return compatJobEngine.b();
        }
        synchronized (this.mCompatQueue) {
            try {
                if (this.mCompatQueue.size() <= 0) {
                    return null;
                }
                return this.mCompatQueue.remove(0);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    boolean doStopCurrentWork() {
        androidx.core.app.JobIntentService.CommandProcessor commandProcessor = this.mCurProcessor;
        if (commandProcessor != null) {
            commandProcessor.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    void ensureProcessorRunningLocked(boolean z9) {
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new androidx.core.app.JobIntentService.CommandProcessor();
            androidx.core.app.JobIntentService.WorkEnqueuer workEnqueuer = this.mCompatWorkEnqueuer;
            if (workEnqueuer != null && z9) {
                workEnqueuer.d();
            }
            this.mCurProcessor.executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, new java.lang.Void[0]);
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        androidx.core.app.JobIntentService.CompatJobEngine compatJobEngine = this.mJobImpl;
        if (compatJobEngine != null) {
            return compatJobEngine.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new androidx.core.app.JobIntentService.c(this);
            this.mCompatWorkEnqueuer = null;
        } else {
            this.mJobImpl = null;
            this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new android.content.ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        java.util.ArrayList<androidx.core.app.JobIntentService.b> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mDestroyed = true;
                this.mCompatWorkEnqueuer.c();
            }
        }
    }

    protected abstract void onHandleWork(android.content.Intent intent);

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        if (this.mCompatQueue == null) {
            return 2;
        }
        this.mCompatWorkEnqueuer.e();
        synchronized (this.mCompatQueue) {
            java.util.ArrayList<androidx.core.app.JobIntentService.b> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new android.content.Intent();
            }
            arrayList.add(new androidx.core.app.JobIntentService.b(intent, i10));
            ensureProcessorRunningLocked(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    void processorFinished() {
        java.util.ArrayList<androidx.core.app.JobIntentService.b> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.mCurProcessor = null;
                    java.util.ArrayList<androidx.core.app.JobIntentService.b> arrayList2 = this.mCompatQueue;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        ensureProcessorRunningLocked(false);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.c();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setInterruptIfStopped(boolean z9) {
        this.mInterruptIfStopped = z9;
    }

    public static void enqueueWork(android.content.Context context, android.content.ComponentName componentName, int i9, android.content.Intent intent) {
        if (intent == null) {
            throw new java.lang.IllegalArgumentException("work must not be null");
        }
        synchronized (sLock) {
            androidx.core.app.JobIntentService.WorkEnqueuer workEnqueuer = getWorkEnqueuer(context, componentName, true, i9);
            workEnqueuer.b(i9);
            workEnqueuer.a(intent);
        }
    }
}
