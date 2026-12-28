package i3;

/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2103d implements i3.x {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f24830a;

    /* renamed from: b, reason: collision with root package name */
    private final j3.InterfaceC2308d f24831b;

    /* renamed from: c, reason: collision with root package name */
    private final i3.f f24832c;

    public C2103d(android.content.Context context, j3.InterfaceC2308d interfaceC2308d, i3.f fVar) {
        this.f24830a = context;
        this.f24831b = interfaceC2308d;
        this.f24832c = fVar;
    }

    private boolean d(android.app.job.JobScheduler jobScheduler, int i9, int i10) {
        java.util.Iterator<android.app.job.JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            android.app.job.JobInfo next = it.next();
            int i11 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i9) {
                if (i11 >= i10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i3.x
    public void a(b3.p pVar, int i9) {
        b(pVar, i9, false);
    }

    @Override // i3.x
    public void b(b3.p pVar, int i9, boolean z9) {
        android.content.ComponentName componentName = new android.content.ComponentName(this.f24830a, (java.lang.Class<?>) com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService.class);
        android.app.job.JobScheduler jobScheduler = (android.app.job.JobScheduler) this.f24830a.getSystemService("jobscheduler");
        int c9 = c(pVar);
        if (!z9 && d(jobScheduler, c9, i9)) {
            f3.AbstractC1953a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long d02 = this.f24831b.d0(pVar);
        android.app.job.JobInfo.Builder c10 = this.f24832c.c(new android.app.job.JobInfo.Builder(c9, componentName), pVar.d(), d02, i9);
        android.os.PersistableBundle persistableBundle = new android.os.PersistableBundle();
        persistableBundle.putInt("attemptNumber", i9);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", m3.AbstractC2933a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", android.util.Base64.encodeToString(pVar.c(), 0));
        }
        c10.setExtras(persistableBundle);
        f3.AbstractC1953a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, java.lang.Integer.valueOf(c9), java.lang.Long.valueOf(this.f24832c.g(pVar.d(), d02, i9)), java.lang.Long.valueOf(d02), java.lang.Integer.valueOf(i9));
        jobScheduler.schedule(c10.build());
    }

    int c(b3.p pVar) {
        java.util.zip.Adler32 adler32 = new java.util.zip.Adler32();
        adler32.update(this.f24830a.getPackageName().getBytes(java.nio.charset.Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(java.nio.charset.Charset.forName("UTF-8")));
        adler32.update(java.nio.ByteBuffer.allocate(4).putInt(m3.AbstractC2933a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
