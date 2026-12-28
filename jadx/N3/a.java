package N3;

import O3.c;
import com.google.android.gms.drive.query.internal.zzx;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements c {
    @Override // O3.c
    public final /* synthetic */ Object d(Object obj) {
        return String.format("not(%s)", (String) obj);
    }

    @Override // O3.c
    public final /* synthetic */ Object e() {
        return "all()";
    }

    @Override // O3.c
    public final /* synthetic */ Object f(L3.c cVar, Object obj) {
        return String.format("contains(%s,%s)", cVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ Object g() {
        return "ownedByMe()";
    }

    @Override // O3.c
    public final /* synthetic */ Object h(L3.a aVar, Object obj) {
        return String.format("has(%s,%s)", aVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ Object i(zzx zzxVar, List list) {
        StringBuilder sb = new StringBuilder(String.valueOf(zzxVar.I2()).concat("("));
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) it.next();
            sb.append(str);
            sb.append(str2);
            str = ",";
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // O3.c
    public final /* synthetic */ Object j(zzx zzxVar, L3.a aVar, Object obj) {
        return String.format("cmp(%s,%s,%s)", zzxVar.I2(), aVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ Object k(L3.a aVar) {
        return String.format("fieldOnly(%s)", aVar.getName());
    }

    @Override // O3.c
    public final /* synthetic */ Object l(String str) {
        return String.format("fullTextSearch(%s)", str);
    }
}
