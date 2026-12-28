package m3;

import Z2.f;
import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: m3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2171a {

    /* renamed from: a, reason: collision with root package name */
    private static SparseArray f21874a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f21875b;

    static {
        HashMap hashMap = new HashMap();
        f21875b = hashMap;
        hashMap.put(f.DEFAULT, 0);
        f21875b.put(f.VERY_LOW, 1);
        f21875b.put(f.HIGHEST, 2);
        for (f fVar : f21875b.keySet()) {
            f21874a.append(((Integer) f21875b.get(fVar)).intValue(), fVar);
        }
    }

    public static int a(f fVar) {
        Integer num = (Integer) f21875b.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + fVar);
    }

    public static f b(int i5) {
        f fVar = (f) f21874a.get(i5);
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i5);
    }
}
