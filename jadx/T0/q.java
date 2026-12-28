package T0;

import P0.AbstractC0299u;
import P0.C0283d;
import P0.EnumC0280a;
import P0.EnumC0300v;
import P0.InterfaceC0281b;
import Y0.w;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class q {

    /* renamed from: d, reason: collision with root package name */
    private static final String f2484d = AbstractC0299u.i("SystemJobInfoConverter");

    /* renamed from: a, reason: collision with root package name */
    private final ComponentName f2485a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0281b f2486b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2487c;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2488a;

        static {
            int[] iArr = new int[EnumC0300v.values().length];
            f2488a = iArr;
            try {
                iArr[EnumC0300v.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2488a[EnumC0300v.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2488a[EnumC0300v.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2488a[EnumC0300v.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2488a[EnumC0300v.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    q(Context context, InterfaceC0281b interfaceC0281b, boolean z5) {
        this.f2486b = interfaceC0281b;
        this.f2485a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f2487c = z5;
    }

    private static JobInfo.TriggerContentUri b(C0283d.b bVar) {
        boolean b5 = bVar.b();
        f.a();
        return p.a(bVar.a(), b5 ? 1 : 0);
    }

    static int c(EnumC0300v enumC0300v) {
        int i5 = a.f2488a[enumC0300v.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        if (i5 != 4) {
            if (i5 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        AbstractC0299u.e().a(f2484d, "API version too low. Cannot convert network type value " + enumC0300v);
        return 1;
    }

    static void d(JobInfo.Builder builder, EnumC0300v enumC0300v) {
        if (Build.VERSION.SDK_INT < 30 || enumC0300v != EnumC0300v.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(enumC0300v));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(w wVar, int i5) {
        String k5;
        C0283d c0283d = wVar.f3467j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", wVar.f3458a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", wVar.f());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", wVar.n());
        JobInfo.Builder extras = new JobInfo.Builder(i5, this.f2485a).setRequiresCharging(c0283d.i()).setRequiresDeviceIdle(c0283d.j()).setExtras(persistableBundle);
        NetworkRequest d5 = c0283d.d();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28 || d5 == null) {
            d(extras, c0283d.f());
        } else {
            r.a(extras, d5);
        }
        if (!c0283d.j()) {
            extras.setBackoffCriteria(wVar.f3470m, wVar.f3469l == EnumC0280a.LINEAR ? 0 : 1);
        }
        long max = Math.max(wVar.c() - this.f2486b.a(), 0L);
        if (i6 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!wVar.f3474q && this.f2487c) {
            extras.setImportantWhileForeground(true);
        }
        if (i6 >= 24 && c0283d.g()) {
            Iterator it = c0283d.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((C0283d.b) it.next()));
            }
            extras.setTriggerContentUpdateDelay(c0283d.b());
            extras.setTriggerContentMaxDelay(c0283d.a());
        }
        extras.setPersisted(false);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            extras.setRequiresBatteryNotLow(c0283d.h());
            extras.setRequiresStorageNotLow(c0283d.k());
        }
        boolean z5 = wVar.f3468k > 0;
        boolean z6 = max > 0;
        if (i7 >= 31 && wVar.f3474q && !z5 && !z6) {
            extras.setExpedited(true);
        }
        if (i7 >= 35 && (k5 = wVar.k()) != null) {
            extras.setTraceTag(k5);
        }
        return extras.build();
    }
}
