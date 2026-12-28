package P7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements T7.u {
    @Override // T7.u
    public java.lang.String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // T7.u
    public O7.D0 b(java.util.List list) {
        android.os.Looper mainLooper = android.os.Looper.getMainLooper();
        if (mainLooper != null) {
            return new P7.c(P7.e.a(mainLooper, true), null, 2, null);
        }
        throw new java.lang.IllegalStateException("The main looper is not available");
    }

    @Override // T7.u
    public int c() {
        return 1073741823;
    }
}
