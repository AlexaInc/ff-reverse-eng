package Y0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3434a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3435b;

    /* renamed from: c, reason: collision with root package name */
    private final C0.x f3436c;

    /* renamed from: d, reason: collision with root package name */
    private final C0.x f3437d;

    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, i iVar) {
            kVar.K(1, iVar.f3431a);
            kVar.D0(2, iVar.a());
            kVar.D0(3, iVar.f3433c);
        }
    }

    class b extends C0.x {
        b(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    class c extends C0.x {
        c(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public l(C0.r rVar) {
        this.f3434a = rVar;
        this.f3435b = new a(rVar);
        this.f3436c = new b(rVar);
        this.f3437d = new c(rVar);
    }

    public static List h() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.k
    public List a() {
        C0.u c5 = C0.u.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f3434a.d();
        Cursor b5 = E0.b.b(this.f3434a, c5, false, null);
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

    @Override // Y0.k
    public /* synthetic */ void b(n nVar) {
        j.b(this, nVar);
    }

    @Override // Y0.k
    public void c(i iVar) {
        this.f3434a.d();
        this.f3434a.e();
        try {
            this.f3435b.j(iVar);
            this.f3434a.D();
        } finally {
            this.f3434a.i();
        }
    }

    @Override // Y0.k
    public /* synthetic */ i d(n nVar) {
        return j.a(this, nVar);
    }

    @Override // Y0.k
    public void e(String str, int i5) {
        this.f3434a.d();
        G0.k b5 = this.f3436c.b();
        b5.K(1, str);
        b5.D0(2, i5);
        try {
            this.f3434a.e();
            try {
                b5.R();
                this.f3434a.D();
            } finally {
                this.f3434a.i();
            }
        } finally {
            this.f3436c.h(b5);
        }
    }

    @Override // Y0.k
    public void f(String str) {
        this.f3434a.d();
        G0.k b5 = this.f3437d.b();
        b5.K(1, str);
        try {
            this.f3434a.e();
            try {
                b5.R();
                this.f3434a.D();
            } finally {
                this.f3434a.i();
            }
        } finally {
            this.f3437d.h(b5);
        }
    }

    @Override // Y0.k
    public i g(String str, int i5) {
        C0.u c5 = C0.u.c("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        c5.K(1, str);
        c5.D0(2, i5);
        this.f3434a.d();
        Cursor b5 = E0.b.b(this.f3434a, c5, false, null);
        try {
            return b5.moveToFirst() ? new i(b5.getString(E0.a.e(b5, "work_spec_id")), b5.getInt(E0.a.e(b5, "generation")), b5.getInt(E0.a.e(b5, "system_id"))) : null;
        } finally {
            b5.close();
            c5.f();
        }
    }
}
