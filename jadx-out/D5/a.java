package D5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a implements D5.d {

    /* renamed from: a, reason: collision with root package name */
    private final int f554a;

    /* renamed from: b, reason: collision with root package name */
    private final D5.d[] f555b;

    /* renamed from: c, reason: collision with root package name */
    private final D5.b f556c;

    public a(int i9, D5.d... dVarArr) {
        this.f554a = i9;
        this.f555b = dVarArr;
        this.f556c = new D5.b(i9);
    }

    @Override // D5.d
    public java.lang.StackTraceElement[] a(java.lang.StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f554a) {
            return stackTraceElementArr;
        }
        java.lang.StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (D5.d dVar : this.f555b) {
            if (stackTraceElementArr2.length <= this.f554a) {
                break;
            }
            stackTraceElementArr2 = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > this.f554a ? this.f556c.a(stackTraceElementArr2) : stackTraceElementArr2;
    }
}
