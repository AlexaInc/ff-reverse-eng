package D5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b implements D5.d {

    /* renamed from: a, reason: collision with root package name */
    private final int f557a;

    public b(int i9) {
        this.f557a = i9;
    }

    @Override // D5.d
    public java.lang.StackTraceElement[] a(java.lang.StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i9 = this.f557a;
        if (length <= i9) {
            return stackTraceElementArr;
        }
        int i10 = i9 / 2;
        int i11 = i9 - i10;
        java.lang.StackTraceElement[] stackTraceElementArr2 = new java.lang.StackTraceElement[i9];
        java.lang.System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i11);
        java.lang.System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i10, stackTraceElementArr2, i11, i10);
        return stackTraceElementArr2;
    }
}
