package Q0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B implements A {

    /* renamed from: b, reason: collision with root package name */
    private final Map f1954b = new LinkedHashMap();

    @Override // Q0.A
    public C0324y a(Y0.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "id");
        Map map = this.f1954b;
        Object obj = map.get(nVar);
        if (obj == null) {
            obj = new C0324y(nVar);
            map.put(nVar, obj);
        }
        return (C0324y) obj;
    }

    @Override // Q0.A
    public boolean b(Y0.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "id");
        return this.f1954b.containsKey(nVar);
    }

    @Override // Q0.A
    public /* synthetic */ C0324y c(Y0.w wVar) {
        return AbstractC0325z.a(this, wVar);
    }

    @Override // Q0.A
    public C0324y d(Y0.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "id");
        return (C0324y) this.f1954b.remove(nVar);
    }

    @Override // Q0.A
    public List remove(String str) {
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        Map map = this.f1954b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.a(((Y0.n) entry.getKey()).b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f1954b.remove((Y0.n) it.next());
        }
        return CollectionsKt.m0(linkedHashMap.values());
    }
}
