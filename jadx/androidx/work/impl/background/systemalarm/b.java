package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import P0.InterfaceC0281b;
import Q0.A;
import Q0.C0324y;
import Q0.InterfaceC0306f;
import Y0.n;
import Y0.w;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b implements InterfaceC0306f {

    /* renamed from: f, reason: collision with root package name */
    private static final String f8762f = AbstractC0299u.i("CommandHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f8763a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f8764b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Object f8765c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0281b f8766d;

    /* renamed from: e, reason: collision with root package name */
    private final A f8767e;

    b(Context context, InterfaceC0281b interfaceC0281b, A a5) {
        this.f8763a = context;
        this.f8766d = interfaceC0281b;
        this.f8767e = a5;
    }

    static Intent b(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent c(Context context, n nVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return s(intent, nVar);
    }

    static Intent d(Context context, n nVar, boolean z5) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z5);
        return s(intent, nVar);
    }

    static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    static Intent f(Context context, n nVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return s(intent, nVar);
    }

    static Intent g(Context context, n nVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return s(intent, nVar);
    }

    static Intent h(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    private void i(Intent intent, int i5, e eVar) {
        AbstractC0299u.e().a(f8762f, "Handling constraints changed " + intent);
        new c(this.f8763a, this.f8766d, i5, eVar).a();
    }

    private void j(Intent intent, int i5, e eVar) {
        synchronized (this.f8765c) {
            try {
                n r5 = r(intent);
                AbstractC0299u e5 = AbstractC0299u.e();
                String str = f8762f;
                e5.a(str, "Handing delay met for " + r5);
                if (this.f8764b.containsKey(r5)) {
                    AbstractC0299u.e().a(str, "WorkSpec " + r5 + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    d dVar = new d(this.f8763a, i5, eVar, this.f8767e.a(r5));
                    this.f8764b.put(r5, dVar);
                    dVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k(Intent intent, int i5) {
        n r5 = r(intent);
        boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC0299u.e().a(f8762f, "Handling onExecutionCompleted " + intent + ", " + i5);
        a(r5, z5);
    }

    private void l(Intent intent, int i5, e eVar) {
        AbstractC0299u.e().a(f8762f, "Handling reschedule " + intent + ", " + i5);
        eVar.g().t();
    }

    private void m(Intent intent, int i5, e eVar) {
        n r5 = r(intent);
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f8762f;
        e5.a(str, "Handling schedule work for " + r5);
        WorkDatabase q5 = eVar.g().q();
        q5.e();
        try {
            w r6 = q5.K().r(r5.b());
            if (r6 == null) {
                AbstractC0299u.e().k(str, "Skipping scheduling " + r5 + " because it's no longer in the DB");
                return;
            }
            if (r6.f3459b.b()) {
                AbstractC0299u.e().k(str, "Skipping scheduling " + r5 + "because it is finished.");
                return;
            }
            long c5 = r6.c();
            if (r6.l()) {
                AbstractC0299u.e().a(str, "Opportunistically setting an alarm for " + r5 + "at " + c5);
                a.c(this.f8763a, q5, r5, c5);
                eVar.f().b().execute(new e.b(eVar, b(this.f8763a), i5));
            } else {
                AbstractC0299u.e().a(str, "Setting up Alarms for " + r5 + "at " + c5);
                a.c(this.f8763a, q5, r5, c5);
            }
            q5.D();
        } finally {
            q5.i();
        }
    }

    private void n(Intent intent, e eVar) {
        List<C0324y> remove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i5 = extras.getInt("KEY_WORKSPEC_GENERATION");
            remove = new ArrayList(1);
            C0324y d5 = this.f8767e.d(new n(string, i5));
            if (d5 != null) {
                remove.add(d5);
            }
        } else {
            remove = this.f8767e.remove(string);
        }
        for (C0324y c0324y : remove) {
            AbstractC0299u.e().a(f8762f, "Handing stopWork work for " + string);
            eVar.i().b(c0324y);
            a.a(this.f8763a, eVar.g().q(), c0324y.a());
            eVar.a(c0324y.a(), false);
        }
    }

    private static boolean o(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static n r(Intent intent) {
        return new n(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent s(Intent intent, n nVar) {
        intent.putExtra("KEY_WORKSPEC_ID", nVar.b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", nVar.a());
        return intent;
    }

    @Override // Q0.InterfaceC0306f
    public void a(n nVar, boolean z5) {
        synchronized (this.f8765c) {
            try {
                d dVar = (d) this.f8764b.remove(nVar);
                this.f8767e.d(nVar);
                if (dVar != null) {
                    dVar.g(z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        boolean z5;
        synchronized (this.f8765c) {
            z5 = !this.f8764b.isEmpty();
        }
        return z5;
    }

    void q(Intent intent, int i5, e eVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            i(intent, i5, eVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            l(intent, i5, eVar);
            return;
        }
        if (!o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC0299u.e().c(f8762f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m(intent, i5, eVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            j(intent, i5, eVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            n(intent, eVar);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            k(intent, i5);
            return;
        }
        AbstractC0299u.e().k(f8762f, "Ignoring intent " + intent);
    }
}
