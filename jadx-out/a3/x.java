package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum x {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* renamed from: h, reason: collision with root package name */
    private static final android.util.SparseArray f6778h;

    /* renamed from: a, reason: collision with root package name */
    private final int f6780a;

    static {
        a3.x xVar = DEFAULT;
        a3.x xVar2 = UNMETERED_ONLY;
        a3.x xVar3 = UNMETERED_OR_DAILY;
        a3.x xVar4 = FAST_IF_RADIO_AWAKE;
        a3.x xVar5 = NEVER;
        a3.x xVar6 = UNRECOGNIZED;
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        f6778h = sparseArray;
        sparseArray.put(0, xVar);
        sparseArray.put(1, xVar2);
        sparseArray.put(2, xVar3);
        sparseArray.put(3, xVar4);
        sparseArray.put(4, xVar5);
        sparseArray.put(-1, xVar6);
    }

    x(int i9) {
        this.f6780a = i9;
    }
}
