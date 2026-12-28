package Y0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: Y0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0415c implements InterfaceC0414b {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f3423a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.j f3424b;

    /* renamed from: Y0.c$a */
    class a extends C0.j {
        a(C0.r rVar) {
            super(rVar);
        }

        @Override // C0.x
        protected String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // C0.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(G0.k kVar, C0413a c0413a) {
            kVar.K(1, c0413a.b());
            kVar.K(2, c0413a.a());
        }
    }

    public C0415c(C0.r rVar) {
        this.f3423a = rVar;
        this.f3424b = new a(rVar);
    }

    public static List e() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y0.InterfaceC0414b
    public void a(C0413a c0413a) {
        this.f3423a.d();
        this.f3423a.e();
        try {
            this.f3424b.j(c0413a);
            this.f3423a.D();
        } finally {
            this.f3423a.i();
        }
    }

    @Override // Y0.InterfaceC0414b
    public List b(String str) {
        C0.u c5 = C0.u.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        c5.K(1, str);
        this.f3423a.d();
        Cursor b5 = E0.b.b(this.f3423a, c5, false, null);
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

    @Override // Y0.InterfaceC0414b
    public boolean c(String str) {
        C0.u c5 = C0.u.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        c5.K(1, str);
        this.f3423a.d();
        boolean z5 = false;
        Cursor b5 = E0.b.b(this.f3423a, c5, false, null);
        try {
            if (b5.moveToFirst()) {
                z5 = b5.getInt(0) != 0;
            }
            return z5;
        } finally {
            b5.close();
            c5.f();
        }
    }

    @Override // Y0.InterfaceC0414b
    public boolean d(String str) {
        C0.u c5 = C0.u.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        c5.K(1, str);
        this.f3423a.d();
        boolean z5 = false;
        Cursor b5 = E0.b.b(this.f3423a, c5, false, null);
        try {
            if (b5.moveToFirst()) {
                z5 = b5.getInt(0) != 0;
            }
            return z5;
        } finally {
            b5.close();
            c5.f();
        }
    }
}
