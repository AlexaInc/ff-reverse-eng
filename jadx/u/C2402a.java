package u;

import java.util.HashMap;
import java.util.Map;
import u.C2403b;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2402a extends C2403b {

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f23107e = new HashMap();

    public boolean contains(Object obj) {
        return this.f23107e.containsKey(obj);
    }

    @Override // u.C2403b
    protected C2403b.c d(Object obj) {
        return (C2403b.c) this.f23107e.get(obj);
    }

    @Override // u.C2403b
    public Object h(Object obj, Object obj2) {
        C2403b.c d5 = d(obj);
        if (d5 != null) {
            return d5.f23113b;
        }
        this.f23107e.put(obj, g(obj, obj2));
        return null;
    }

    @Override // u.C2403b
    public Object j(Object obj) {
        Object j5 = super.j(obj);
        this.f23107e.remove(obj);
        return j5;
    }

    public Map.Entry k(Object obj) {
        if (contains(obj)) {
            return ((C2403b.c) this.f23107e.get(obj)).f23115d;
        }
        return null;
    }
}
