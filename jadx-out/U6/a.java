package U6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements U6.b {

    /* renamed from: a, reason: collision with root package name */
    public static final U6.a f4982a = new U6.a();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.ArrayDeque f4983b = new java.util.ArrayDeque();

    private a() {
    }

    private final synchronized void b(int i9) {
        try {
            java.util.ArrayDeque arrayDeque = f4983b;
            if (i9 == arrayDeque.size()) {
                return;
            }
            int i10 = 0;
            if (i9 > arrayDeque.size()) {
                int size = i9 - arrayDeque.size();
                while (i10 < size) {
                    f4983b.addFirst(0L);
                    i10++;
                }
            } else {
                int size2 = arrayDeque.size() - i9;
                while (i10 < size2) {
                    f4983b.removeFirst();
                    i10++;
                }
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // U6.b
    public synchronized void a(int i9, long j9) {
        b(i9);
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        java.util.ArrayDeque arrayDeque = f4983b;
        arrayDeque.addLast(java.lang.Long.valueOf(elapsedRealtime));
        java.lang.Long firstTimestamp = (java.lang.Long) arrayDeque.removeFirst();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(firstTimestamp, "firstTimestamp");
        long longValue = j9 - (elapsedRealtime - firstTimestamp.longValue());
        if (longValue > 0) {
            java.lang.Thread.sleep(longValue);
        }
    }
}
