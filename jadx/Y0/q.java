package Y0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q implements p {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3445a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3446b;

    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, o oVar) {
            kVar.K(1, oVar.a());
            kVar.K(2, oVar.b());
        }
    }

    public q(C0.r rVar) {
        this.f3445a = rVar;
        this.f3446b = new a(rVar);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.p
    public void a(o oVar) {
        this.f3445a.d();
        this.f3445a.e();
        try {
            this.f3446b.j(oVar);
            this.f3445a.D();
        } finally {
            this.f3445a.i();
        }
    }

    @Override // Y0.p
    public List b(String str) {
        C0.u c5 = C0.u.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        c5.K(1, str);
        this.f3445a.d();
        Cursor b5 = E0.b.b(this.f3445a, c5, false, null);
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
}
