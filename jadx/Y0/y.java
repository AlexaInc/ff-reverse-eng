package Y0;

import P0.C0283d;
import P0.EnumC0280a;
import P0.EnumC0300v;
import P0.L;
import Y0.w;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y implements x {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3484a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3485b;

    /* renamed from: c, reason: collision with root package name */
    private final C0.i f3486c;

    /* renamed from: d, reason: collision with root package name */
    private final C0.x f3487d;

    /* renamed from: e, reason: collision with root package name */
    private final C0.x f3488e;

    /* renamed from: f, reason: collision with root package name */
    private final C0.x f3489f;

    /* renamed from: g, reason: collision with root package name */
    private final C0.x f3490g;

    /* renamed from: h, reason: collision with root package name */
    private final C0.x f3491h;

    /* renamed from: i, reason: collision with root package name */
    private final C0.x f3492i;

    /* renamed from: j, reason: collision with root package name */
    private final C0.x f3493j;

    /* renamed from: k, reason: collision with root package name */
    private final C0.x f3494k;

    /* renamed from: l, reason: collision with root package name */
    private final C0.x f3495l;

    /* renamed from: m, reason: collision with root package name */
    private final C0.x f3496m;

    /* renamed from: n, reason: collision with root package name */
    private final C0.x f3497n;

    /* renamed from: o, reason: collision with root package name */
    private final C0.x f3498o;

    /* renamed from: p, reason: collision with root package name */
    private final C0.x f3499p;

    /* renamed from: q, reason: collision with root package name */
    private final C0.x f3500q;

    /* renamed from: r, reason: collision with root package name */
    private final C0.x f3501r;

    class a extends C0.x {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    class b extends C0.x {
        b(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    class c extends C0.x {
        c(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    class d extends C0.x {
        d(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class e extends C0.x {
        e(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class f extends C0.x {
        f(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    class g extends C0.x {
        g(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    class h extends C0.x {
        h(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    class i extends C0.j {
        i(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, w wVar) {
            kVar.K(1, wVar.f3458a);
            E e5 = E.f3416a;
            kVar.D0(2, E.k(wVar.f3459b));
            kVar.K(3, wVar.f3460c);
            kVar.K(4, wVar.f3461d);
            kVar.K0(5, androidx.work.b.i(wVar.f3462e));
            kVar.K0(6, androidx.work.b.i(wVar.f3463f));
            kVar.D0(7, wVar.f3464g);
            kVar.D0(8, wVar.f3465h);
            kVar.D0(9, wVar.f3466i);
            kVar.D0(10, wVar.f3468k);
            kVar.D0(11, E.a(wVar.f3469l));
            kVar.D0(12, wVar.f3470m);
            kVar.D0(13, wVar.f3471n);
            kVar.D0(14, wVar.f3472o);
            kVar.D0(15, wVar.f3473p);
            kVar.D0(16, wVar.f3474q ? 1L : 0L);
            kVar.D0(17, E.i(wVar.f3475r));
            kVar.D0(18, wVar.i());
            kVar.D0(19, wVar.f());
            kVar.D0(20, wVar.g());
            kVar.D0(21, wVar.h());
            kVar.D0(22, wVar.j());
            if (wVar.k() == null) {
                kVar.y1(23);
            } else {
                kVar.K(23, wVar.k());
            }
            C0283d c0283d = wVar.f3467j;
            kVar.D0(24, E.h(c0283d.f()));
            kVar.K0(25, E.c(c0283d.e()));
            kVar.D0(26, c0283d.i() ? 1L : 0L);
            kVar.D0(27, c0283d.j() ? 1L : 0L);
            kVar.D0(28, c0283d.h() ? 1L : 0L);
            kVar.D0(29, c0283d.k() ? 1L : 0L);
            kVar.D0(30, c0283d.b());
            kVar.D0(31, c0283d.a());
            kVar.K0(32, E.j(c0283d.c()));
        }
    }

    class j implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0.u f3511a;

        j(C0.u uVar) {
            this.f3511a = uVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Boolean bool;
            Cursor b5 = E0.b.b(y.this.f3484a, this.f3511a, false, null);
            try {
                if (b5.moveToFirst()) {
                    bool = Boolean.valueOf(b5.getInt(0) != 0);
                } else {
                    bool = Boolean.FALSE;
                }
                b5.close();
                return bool;
            } catch (Throwable th) {
                b5.close();
                throw th;
            }
        }

        protected void finalize() {
            this.f3511a.f();
        }
    }

    class k extends C0.i {
        k(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    class l extends C0.x {
        l(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class m extends C0.x {
        m(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    class n extends C0.x {
        n(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    class o extends C0.x {
        o(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    class p extends C0.x {
        p(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class q extends C0.x {
        q(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    class r extends C0.x {
        r(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public y(C0.r rVar) {
        this.f3484a = rVar;
        this.f3485b = new i(rVar);
        this.f3486c = new k(rVar);
        this.f3487d = new l(rVar);
        this.f3488e = new m(rVar);
        this.f3489f = new n(rVar);
        this.f3490g = new o(rVar);
        this.f3491h = new p(rVar);
        this.f3492i = new q(rVar);
        this.f3493j = new r(rVar);
        this.f3494k = new a(rVar);
        this.f3495l = new b(rVar);
        this.f3496m = new c(rVar);
        this.f3497n = new d(rVar);
        this.f3498o = new e(rVar);
        this.f3499p = new f(rVar);
        this.f3500q = new g(rVar);
        this.f3501r = new h(rVar);
    }

    public static List B() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.x
    public void a(String str) {
        this.f3484a.d();
        G0.k b5 = this.f3487d.b();
        b5.K(1, str);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3487d.h(b5);
        }
    }

    @Override // Y0.x
    public void b(w wVar) {
        this.f3484a.d();
        this.f3484a.e();
        try {
            this.f3485b.j(wVar);
            this.f3484a.D();
        } finally {
            this.f3484a.i();
        }
    }

    @Override // Y0.x
    public void c(String str) {
        this.f3484a.d();
        G0.k b5 = this.f3490g.b();
        b5.K(1, str);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3490g.h(b5);
        }
    }

    @Override // Y0.x
    public int d(String str, long j5) {
        this.f3484a.d();
        G0.k b5 = this.f3497n.b();
        b5.D0(1, j5);
        b5.K(2, str);
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3497n.h(b5);
        }
    }

    @Override // Y0.x
    public List e(String str) {
        C0.u c5 = C0.u.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        c5.K(1, str);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                arrayList.add(new w.b(b5.getString(0), E.g(b5.getInt(1))));
            }
            return arrayList;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.x
    public R7.e f() {
        return androidx.room.a.a(this.f3484a, false, new String[]{"workspec"}, new j(C0.u.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)));
    }

    @Override // Y0.x
    public List g(long j5) {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        c5.D0(1, j5);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i5 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j6 = b5.getLong(e11);
                long j7 = b5.getLong(e12);
                long j8 = b5.getLong(e13);
                int i6 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j9 = b5.getLong(e16);
                long j10 = b5.getLong(e17);
                int i7 = i5;
                long j11 = b5.getLong(i7);
                int i8 = e5;
                int i9 = e19;
                long j12 = b5.getLong(i9);
                e19 = i9;
                int i10 = e20;
                boolean z5 = b5.getInt(i10) != 0;
                e20 = i10;
                int i11 = e21;
                P0.D f5 = E.f(b5.getInt(i11));
                e21 = i11;
                int i12 = e22;
                int i13 = b5.getInt(i12);
                e22 = i12;
                int i14 = e23;
                int i15 = b5.getInt(i14);
                e23 = i14;
                int i16 = e24;
                long j13 = b5.getLong(i16);
                e24 = i16;
                int i17 = e25;
                int i18 = b5.getInt(i17);
                e25 = i17;
                int i19 = e26;
                int i20 = b5.getInt(i19);
                e26 = i19;
                int i21 = e27;
                String string4 = b5.isNull(i21) ? null : b5.getString(i21);
                e27 = i21;
                int i22 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i22));
                e28 = i22;
                int i23 = e29;
                Z0.x l5 = E.l(b5.getBlob(i23));
                e29 = i23;
                int i24 = e30;
                boolean z6 = b5.getInt(i24) != 0;
                e30 = i24;
                int i25 = e31;
                boolean z7 = b5.getInt(i25) != 0;
                e31 = i25;
                int i26 = e32;
                boolean z8 = b5.getInt(i26) != 0;
                e32 = i26;
                int i27 = e33;
                boolean z9 = b5.getInt(i27) != 0;
                e33 = i27;
                int i28 = e34;
                long j14 = b5.getLong(i28);
                e34 = i28;
                int i29 = e35;
                long j15 = b5.getLong(i29);
                e35 = i29;
                int i30 = e36;
                e36 = i30;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j6, j7, j8, new C0283d(l5, e37, z6, z7, z8, z9, j14, j15, E.b(b5.getBlob(i30))), i6, d5, j9, j10, j11, j12, z5, f5, i13, i15, j13, i18, i20, string4));
                e5 = i8;
                i5 = i7;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public List h(int i5) {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        c5.D0(1, i5);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i6 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j5 = b5.getLong(e11);
                long j6 = b5.getLong(e12);
                long j7 = b5.getLong(e13);
                int i7 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j8 = b5.getLong(e16);
                long j9 = b5.getLong(e17);
                int i8 = i6;
                long j10 = b5.getLong(i8);
                int i9 = e5;
                int i10 = e19;
                long j11 = b5.getLong(i10);
                e19 = i10;
                int i11 = e20;
                boolean z5 = b5.getInt(i11) != 0;
                e20 = i11;
                int i12 = e21;
                P0.D f5 = E.f(b5.getInt(i12));
                e21 = i12;
                int i13 = e22;
                int i14 = b5.getInt(i13);
                e22 = i13;
                int i15 = e23;
                int i16 = b5.getInt(i15);
                e23 = i15;
                int i17 = e24;
                long j12 = b5.getLong(i17);
                e24 = i17;
                int i18 = e25;
                int i19 = b5.getInt(i18);
                e25 = i18;
                int i20 = e26;
                int i21 = b5.getInt(i20);
                e26 = i20;
                int i22 = e27;
                String string4 = b5.isNull(i22) ? null : b5.getString(i22);
                e27 = i22;
                int i23 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i23));
                e28 = i23;
                int i24 = e29;
                Z0.x l5 = E.l(b5.getBlob(i24));
                e29 = i24;
                int i25 = e30;
                boolean z6 = b5.getInt(i25) != 0;
                e30 = i25;
                int i26 = e31;
                boolean z7 = b5.getInt(i26) != 0;
                e31 = i26;
                int i27 = e32;
                boolean z8 = b5.getInt(i27) != 0;
                e32 = i27;
                int i28 = e33;
                boolean z9 = b5.getInt(i28) != 0;
                e33 = i28;
                int i29 = e34;
                long j13 = b5.getLong(i29);
                e34 = i29;
                int i30 = e35;
                long j14 = b5.getLong(i30);
                e35 = i30;
                int i31 = e36;
                e36 = i31;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j5, j6, j7, new C0283d(l5, e37, z6, z7, z8, z9, j13, j14, E.b(b5.getBlob(i31))), i7, d5, j8, j9, j10, j11, z5, f5, i14, i16, j12, i19, i21, string4));
                e5 = i9;
                i6 = i8;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public void i(String str, int i5) {
        this.f3484a.d();
        G0.k b5 = this.f3501r.b();
        b5.D0(1, i5);
        b5.K(2, str);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3501r.h(b5);
        }
    }

    @Override // Y0.x
    public List j() {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i5 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j5 = b5.getLong(e11);
                long j6 = b5.getLong(e12);
                long j7 = b5.getLong(e13);
                int i6 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j8 = b5.getLong(e16);
                long j9 = b5.getLong(e17);
                int i7 = i5;
                long j10 = b5.getLong(i7);
                int i8 = e5;
                int i9 = e19;
                long j11 = b5.getLong(i9);
                e19 = i9;
                int i10 = e20;
                boolean z5 = b5.getInt(i10) != 0;
                e20 = i10;
                int i11 = e21;
                P0.D f5 = E.f(b5.getInt(i11));
                e21 = i11;
                int i12 = e22;
                int i13 = b5.getInt(i12);
                e22 = i12;
                int i14 = e23;
                int i15 = b5.getInt(i14);
                e23 = i14;
                int i16 = e24;
                long j12 = b5.getLong(i16);
                e24 = i16;
                int i17 = e25;
                int i18 = b5.getInt(i17);
                e25 = i17;
                int i19 = e26;
                int i20 = b5.getInt(i19);
                e26 = i19;
                int i21 = e27;
                String string4 = b5.isNull(i21) ? null : b5.getString(i21);
                e27 = i21;
                int i22 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i22));
                e28 = i22;
                int i23 = e29;
                Z0.x l5 = E.l(b5.getBlob(i23));
                e29 = i23;
                int i24 = e30;
                boolean z6 = b5.getInt(i24) != 0;
                e30 = i24;
                int i25 = e31;
                boolean z7 = b5.getInt(i25) != 0;
                e31 = i25;
                int i26 = e32;
                boolean z8 = b5.getInt(i26) != 0;
                e32 = i26;
                int i27 = e33;
                boolean z9 = b5.getInt(i27) != 0;
                e33 = i27;
                int i28 = e34;
                long j13 = b5.getLong(i28);
                e34 = i28;
                int i29 = e35;
                long j14 = b5.getLong(i29);
                e35 = i29;
                int i30 = e36;
                e36 = i30;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j5, j6, j7, new C0283d(l5, e37, z6, z7, z8, z9, j13, j14, E.b(b5.getBlob(i30))), i6, d5, j8, j9, j10, j11, z5, f5, i13, i15, j12, i18, i20, string4));
                e5 = i8;
                i5 = i7;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public void k(String str, androidx.work.b bVar) {
        this.f3484a.d();
        G0.k b5 = this.f3491h.b();
        b5.K0(1, androidx.work.b.i(bVar));
        b5.K(2, str);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3491h.h(b5);
        }
    }

    @Override // Y0.x
    public void l(String str, long j5) {
        this.f3484a.d();
        G0.k b5 = this.f3492i.b();
        b5.D0(1, j5);
        b5.K(2, str);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3492i.h(b5);
        }
    }

    @Override // Y0.x
    public List m() {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE state=1", 0);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i5 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j5 = b5.getLong(e11);
                long j6 = b5.getLong(e12);
                long j7 = b5.getLong(e13);
                int i6 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j8 = b5.getLong(e16);
                long j9 = b5.getLong(e17);
                int i7 = i5;
                long j10 = b5.getLong(i7);
                int i8 = e5;
                int i9 = e19;
                long j11 = b5.getLong(i9);
                e19 = i9;
                int i10 = e20;
                boolean z5 = b5.getInt(i10) != 0;
                e20 = i10;
                int i11 = e21;
                P0.D f5 = E.f(b5.getInt(i11));
                e21 = i11;
                int i12 = e22;
                int i13 = b5.getInt(i12);
                e22 = i12;
                int i14 = e23;
                int i15 = b5.getInt(i14);
                e23 = i14;
                int i16 = e24;
                long j12 = b5.getLong(i16);
                e24 = i16;
                int i17 = e25;
                int i18 = b5.getInt(i17);
                e25 = i17;
                int i19 = e26;
                int i20 = b5.getInt(i19);
                e26 = i19;
                int i21 = e27;
                String string4 = b5.isNull(i21) ? null : b5.getString(i21);
                e27 = i21;
                int i22 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i22));
                e28 = i22;
                int i23 = e29;
                Z0.x l5 = E.l(b5.getBlob(i23));
                e29 = i23;
                int i24 = e30;
                boolean z6 = b5.getInt(i24) != 0;
                e30 = i24;
                int i25 = e31;
                boolean z7 = b5.getInt(i25) != 0;
                e31 = i25;
                int i26 = e32;
                boolean z8 = b5.getInt(i26) != 0;
                e32 = i26;
                int i27 = e33;
                boolean z9 = b5.getInt(i27) != 0;
                e33 = i27;
                int i28 = e34;
                long j13 = b5.getLong(i28);
                e34 = i28;
                int i29 = e35;
                long j14 = b5.getLong(i29);
                e35 = i29;
                int i30 = e36;
                e36 = i30;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j5, j6, j7, new C0283d(l5, e37, z6, z7, z8, z9, j13, j14, E.b(b5.getBlob(i30))), i6, d5, j8, j9, j10, j11, z5, f5, i13, i15, j12, i18, i20, string4));
                e5 = i8;
                i5 = i7;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public int n(L l5, String str) {
        this.f3484a.d();
        G0.k b5 = this.f3488e.b();
        b5.D0(1, E.k(l5));
        b5.K(2, str);
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3488e.h(b5);
        }
    }

    @Override // Y0.x
    public List o(String str) {
        C0.u c5 = C0.u.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        c5.K(1, str);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                arrayList.add(b5.getString(0));
            }
            return arrayList;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.x
    public List p() {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i5 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j5 = b5.getLong(e11);
                long j6 = b5.getLong(e12);
                long j7 = b5.getLong(e13);
                int i6 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j8 = b5.getLong(e16);
                long j9 = b5.getLong(e17);
                int i7 = i5;
                long j10 = b5.getLong(i7);
                int i8 = e5;
                int i9 = e19;
                long j11 = b5.getLong(i9);
                e19 = i9;
                int i10 = e20;
                boolean z5 = b5.getInt(i10) != 0;
                e20 = i10;
                int i11 = e21;
                P0.D f5 = E.f(b5.getInt(i11));
                e21 = i11;
                int i12 = e22;
                int i13 = b5.getInt(i12);
                e22 = i12;
                int i14 = e23;
                int i15 = b5.getInt(i14);
                e23 = i14;
                int i16 = e24;
                long j12 = b5.getLong(i16);
                e24 = i16;
                int i17 = e25;
                int i18 = b5.getInt(i17);
                e25 = i17;
                int i19 = e26;
                int i20 = b5.getInt(i19);
                e26 = i19;
                int i21 = e27;
                String string4 = b5.isNull(i21) ? null : b5.getString(i21);
                e27 = i21;
                int i22 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i22));
                e28 = i22;
                int i23 = e29;
                Z0.x l5 = E.l(b5.getBlob(i23));
                e29 = i23;
                int i24 = e30;
                boolean z6 = b5.getInt(i24) != 0;
                e30 = i24;
                int i25 = e31;
                boolean z7 = b5.getInt(i25) != 0;
                e31 = i25;
                int i26 = e32;
                boolean z8 = b5.getInt(i26) != 0;
                e32 = i26;
                int i27 = e33;
                boolean z9 = b5.getInt(i27) != 0;
                e33 = i27;
                int i28 = e34;
                long j13 = b5.getLong(i28);
                e34 = i28;
                int i29 = e35;
                long j14 = b5.getLong(i29);
                e35 = i29;
                int i30 = e36;
                e36 = i30;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j5, j6, j7, new C0283d(l5, e37, z6, z7, z8, z9, j13, j14, E.b(b5.getBlob(i30))), i6, d5, j8, j9, j10, j11, z5, f5, i13, i15, j12, i18, i20, string4));
                e5 = i8;
                i5 = i7;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public L q(String str) {
        C0.u c5 = C0.u.c("SELECT state FROM workspec WHERE id=?", 1);
        c5.K(1, str);
        this.f3484a.d();
        L l5 = null;
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            if (b5.moveToFirst()) {
                Integer valueOf = b5.isNull(0) ? null : Integer.valueOf(b5.getInt(0));
                if (valueOf != null) {
                    E e5 = E.f3416a;
                    l5 = E.g(valueOf.intValue());
                }
            }
            return l5;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.x
    public w r(String str) {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        w wVar;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE id=?", 1);
        c5.K(1, str);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            if (b5.moveToFirst()) {
                wVar = new w(b5.getString(e5), E.g(b5.getInt(e6)), b5.getString(e7), b5.getString(e8), androidx.work.b.b(b5.getBlob(e9)), androidx.work.b.b(b5.getBlob(e10)), b5.getLong(e11), b5.getLong(e12), b5.getLong(e13), new C0283d(E.l(b5.getBlob(e29)), E.e(b5.getInt(e28)), b5.getInt(e30) != 0, b5.getInt(e31) != 0, b5.getInt(e32) != 0, b5.getInt(e33) != 0, b5.getLong(e34), b5.getLong(e35), E.b(b5.getBlob(e36))), b5.getInt(e14), E.d(b5.getInt(e15)), b5.getLong(e16), b5.getLong(e17), b5.getLong(e18), b5.getLong(e19), b5.getInt(e20) != 0, E.f(b5.getInt(e21)), b5.getInt(e22), b5.getInt(e23), b5.getLong(e24), b5.getInt(e25), b5.getInt(e26), b5.isNull(e27) ? null : b5.getString(e27));
            } else {
                wVar = null;
            }
            b5.close();
            uVar.f();
            return wVar;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public int s(String str) {
        this.f3484a.d();
        G0.k b5 = this.f3494k.b();
        b5.K(1, str);
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3494k.h(b5);
        }
    }

    @Override // Y0.x
    public int t(String str) {
        this.f3484a.d();
        G0.k b5 = this.f3489f.b();
        b5.K(1, str);
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3489f.h(b5);
        }
    }

    @Override // Y0.x
    public List u(String str) {
        C0.u c5 = C0.u.c("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        c5.K(1, str);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                arrayList.add(androidx.work.b.b(b5.getBlob(0)));
            }
            return arrayList;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.x
    public int v(String str) {
        this.f3484a.d();
        G0.k b5 = this.f3493j.b();
        b5.K(1, str);
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3493j.h(b5);
        }
    }

    @Override // Y0.x
    public int w() {
        C0.u c5 = C0.u.c("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            return b5.moveToFirst() ? b5.getInt(0) : 0;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.x
    public void x(String str, int i5) {
        this.f3484a.d();
        G0.k b5 = this.f3496m.b();
        b5.K(1, str);
        b5.D0(2, i5);
        try {
            this.f3484a.e();
            try {
                b5.R();
                this.f3484a.D();
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3496m.h(b5);
        }
    }

    @Override // Y0.x
    public List y(int i5) {
        C0.u uVar;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        int e16;
        int e17;
        int e18;
        C0.u c5 = C0.u.c("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        c5.D0(1, i5);
        this.f3484a.d();
        Cursor b5 = E0.b.b(this.f3484a, c5, false, null);
        try {
            e5 = E0.a.e(b5, "id");
            e6 = E0.a.e(b5, "state");
            e7 = E0.a.e(b5, "worker_class_name");
            e8 = E0.a.e(b5, "input_merger_class_name");
            e9 = E0.a.e(b5, "input");
            e10 = E0.a.e(b5, "output");
            e11 = E0.a.e(b5, "initial_delay");
            e12 = E0.a.e(b5, "interval_duration");
            e13 = E0.a.e(b5, "flex_duration");
            e14 = E0.a.e(b5, "run_attempt_count");
            e15 = E0.a.e(b5, "backoff_policy");
            e16 = E0.a.e(b5, "backoff_delay_duration");
            e17 = E0.a.e(b5, "last_enqueue_time");
            e18 = E0.a.e(b5, "minimum_retention_duration");
            uVar = c5;
        } catch (Throwable th) {
            th = th;
            uVar = c5;
        }
        try {
            int e19 = E0.a.e(b5, "schedule_requested_at");
            int e20 = E0.a.e(b5, "run_in_foreground");
            int e21 = E0.a.e(b5, "out_of_quota_policy");
            int e22 = E0.a.e(b5, "period_count");
            int e23 = E0.a.e(b5, "generation");
            int e24 = E0.a.e(b5, "next_schedule_time_override");
            int e25 = E0.a.e(b5, "next_schedule_time_override_generation");
            int e26 = E0.a.e(b5, "stop_reason");
            int e27 = E0.a.e(b5, "trace_tag");
            int e28 = E0.a.e(b5, "required_network_type");
            int e29 = E0.a.e(b5, "required_network_request");
            int e30 = E0.a.e(b5, "requires_charging");
            int e31 = E0.a.e(b5, "requires_device_idle");
            int e32 = E0.a.e(b5, "requires_battery_not_low");
            int e33 = E0.a.e(b5, "requires_storage_not_low");
            int e34 = E0.a.e(b5, "trigger_content_update_delay");
            int e35 = E0.a.e(b5, "trigger_max_content_delay");
            int e36 = E0.a.e(b5, "content_uri_triggers");
            int i6 = e18;
            ArrayList arrayList = new ArrayList(b5.getCount());
            while (b5.moveToNext()) {
                String string = b5.getString(e5);
                L g5 = E.g(b5.getInt(e6));
                String string2 = b5.getString(e7);
                String string3 = b5.getString(e8);
                androidx.work.b b6 = androidx.work.b.b(b5.getBlob(e9));
                androidx.work.b b7 = androidx.work.b.b(b5.getBlob(e10));
                long j5 = b5.getLong(e11);
                long j6 = b5.getLong(e12);
                long j7 = b5.getLong(e13);
                int i7 = b5.getInt(e14);
                EnumC0280a d5 = E.d(b5.getInt(e15));
                long j8 = b5.getLong(e16);
                long j9 = b5.getLong(e17);
                int i8 = i6;
                long j10 = b5.getLong(i8);
                int i9 = e5;
                int i10 = e19;
                long j11 = b5.getLong(i10);
                e19 = i10;
                int i11 = e20;
                boolean z5 = b5.getInt(i11) != 0;
                e20 = i11;
                int i12 = e21;
                P0.D f5 = E.f(b5.getInt(i12));
                e21 = i12;
                int i13 = e22;
                int i14 = b5.getInt(i13);
                e22 = i13;
                int i15 = e23;
                int i16 = b5.getInt(i15);
                e23 = i15;
                int i17 = e24;
                long j12 = b5.getLong(i17);
                e24 = i17;
                int i18 = e25;
                int i19 = b5.getInt(i18);
                e25 = i18;
                int i20 = e26;
                int i21 = b5.getInt(i20);
                e26 = i20;
                int i22 = e27;
                String string4 = b5.isNull(i22) ? null : b5.getString(i22);
                e27 = i22;
                int i23 = e28;
                EnumC0300v e37 = E.e(b5.getInt(i23));
                e28 = i23;
                int i24 = e29;
                Z0.x l5 = E.l(b5.getBlob(i24));
                e29 = i24;
                int i25 = e30;
                boolean z6 = b5.getInt(i25) != 0;
                e30 = i25;
                int i26 = e31;
                boolean z7 = b5.getInt(i26) != 0;
                e31 = i26;
                int i27 = e32;
                boolean z8 = b5.getInt(i27) != 0;
                e32 = i27;
                int i28 = e33;
                boolean z9 = b5.getInt(i28) != 0;
                e33 = i28;
                int i29 = e34;
                long j13 = b5.getLong(i29);
                e34 = i29;
                int i30 = e35;
                long j14 = b5.getLong(i30);
                e35 = i30;
                int i31 = e36;
                e36 = i31;
                arrayList.add(new w(string, g5, string2, string3, b6, b7, j5, j6, j7, new C0283d(l5, e37, z6, z7, z8, z9, j13, j14, E.b(b5.getBlob(i31))), i7, d5, j8, j9, j10, j11, z5, f5, i14, i16, j12, i19, i21, string4));
                e5 = i9;
                i6 = i8;
            }
            b5.close();
            uVar.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            b5.close();
            uVar.f();
            throw th;
        }
    }

    @Override // Y0.x
    public int z() {
        this.f3484a.d();
        G0.k b5 = this.f3498o.b();
        try {
            this.f3484a.e();
            try {
                int R5 = b5.R();
                this.f3484a.D();
                return R5;
            } finally {
                this.f3484a.i();
            }
        } finally {
            this.f3498o.h(b5);
        }
    }
}
