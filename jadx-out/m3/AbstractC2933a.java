package m3;

/* renamed from: m3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2933a {

    /* renamed from: a, reason: collision with root package name */
    private static android.util.SparseArray f28792a = new android.util.SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static java.util.HashMap f28793b;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f28793b = hashMap;
        hashMap.put(Z2.f.DEFAULT, 0);
        f28793b.put(Z2.f.VERY_LOW, 1);
        f28793b.put(Z2.f.HIGHEST, 2);
        for (Z2.f fVar : f28793b.keySet()) {
            f28792a.append(((java.lang.Integer) f28793b.get(fVar)).intValue(), fVar);
        }
    }

    public static int a(Z2.f fVar) {
        java.lang.Integer num = (java.lang.Integer) f28793b.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        throw new java.lang.IllegalStateException("PriorityMapping is missing known Priority value " + fVar);
    }

    public static Z2.f b(int i9) {
        Z2.f fVar = (Z2.f) f28792a.get(i9);
        if (fVar != null) {
            return fVar;
        }
        throw new java.lang.IllegalArgumentException("Unknown Priority for value " + i9);
    }
}
