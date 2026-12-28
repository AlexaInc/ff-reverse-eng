package Y0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D implements C {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3411a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3412b;

    /* renamed from: c, reason: collision with root package name */
    private final C0.x f3413c;

    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, A a5) {
            kVar.K(1, a5.a());
            kVar.K(2, a5.b());
        }
    }

    class b extends C0.x {
        b(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public D(C0.r rVar) {
        this.f3411a = rVar;
        this.f3412b = new a(rVar);
        this.f3413c = new b(rVar);
    }

    public static List d() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.C
    public List a(String str) {
        C0.u c5 = C0.u.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        c5.K(1, str);
        this.f3411a.d();
        Cursor b5 = E0.b.b(this.f3411a, c5, false, null);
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

    @Override // Y0.C
    public void b(A a5) {
        this.f3411a.d();
        this.f3411a.e();
        try {
            this.f3412b.j(a5);
            this.f3411a.D();
        } finally {
            this.f3411a.i();
        }
    }

    @Override // Y0.C
    public /* synthetic */ void c(String str, Set set) {
        B.a(this, str, set);
    }
}
