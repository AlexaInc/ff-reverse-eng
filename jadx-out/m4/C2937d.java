package m4;

/* renamed from: m4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2937d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f28796a;

    public C2937d(java.lang.String str) {
        this.f28796a = ("UID: [" + android.os.Process.myUid() + "]  PID: [" + android.os.Process.myPid() + "] ").concat(str);
    }

    private static java.lang.String e(java.lang.String str, java.lang.String str2, java.lang.Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = java.lang.String.format(java.util.Locale.US, str2, objArr);
            } catch (java.util.IllegalFormatException e9) {
                android.util.Log.e("PlayCore", "Unable to format ".concat(java.lang.String.valueOf(str2)), e9);
                str2 = str2 + " [" + android.text.TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    public final int a(java.lang.String str, java.lang.Object... objArr) {
        if (android.util.Log.isLoggable("PlayCore", 6)) {
            return android.util.Log.e("PlayCore", e(this.f28796a, "onError(%d)", objArr));
        }
        return 0;
    }

    public final int b(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
        if (android.util.Log.isLoggable("PlayCore", 6)) {
            return android.util.Log.e("PlayCore", e(this.f28796a, str, objArr), th);
        }
        return 0;
    }

    public final int c(java.lang.String str, java.lang.Object... objArr) {
        if (android.util.Log.isLoggable("PlayCore", 4)) {
            return android.util.Log.i("PlayCore", e(this.f28796a, str, objArr));
        }
        return 0;
    }

    public final int d(java.lang.String str, java.lang.Object... objArr) {
        if (android.util.Log.isLoggable("PlayCore", 5)) {
            return android.util.Log.w("PlayCore", e(this.f28796a, str, objArr));
        }
        return 0;
    }
}
