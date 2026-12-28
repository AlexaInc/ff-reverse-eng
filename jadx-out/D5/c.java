package D5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c implements D5.d {

    /* renamed from: a, reason: collision with root package name */
    private final int f558a;

    public c(int i9) {
        this.f558a = i9;
    }

    private static boolean b(java.lang.StackTraceElement[] stackTraceElementArr, int i9, int i10) {
        int i11 = i10 - i9;
        if (i10 + i11 > stackTraceElementArr.length) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!stackTraceElementArr[i9 + i12].equals(stackTraceElementArr[i10 + i12])) {
                return false;
            }
        }
        return true;
    }

    private static java.lang.StackTraceElement[] c(java.lang.StackTraceElement[] stackTraceElementArr, int i9) {
        int i10;
        java.util.HashMap hashMap = new java.util.HashMap();
        java.lang.StackTraceElement[] stackTraceElementArr2 = new java.lang.StackTraceElement[stackTraceElementArr.length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i11 < stackTraceElementArr.length) {
            java.lang.StackTraceElement stackTraceElement = stackTraceElementArr[i11];
            java.lang.Integer num = (java.lang.Integer) hashMap.get(stackTraceElement);
            if (num == null || !b(stackTraceElementArr, num.intValue(), i11)) {
                stackTraceElementArr2[i12] = stackTraceElementArr[i11];
                i12++;
                i10 = i11;
                i13 = 1;
            } else {
                int intValue = i11 - num.intValue();
                if (i13 < i9) {
                    java.lang.System.arraycopy(stackTraceElementArr, i11, stackTraceElementArr2, i12, intValue);
                    i12 += intValue;
                    i13++;
                }
                i10 = (intValue - 1) + i11;
            }
            hashMap.put(stackTraceElement, java.lang.Integer.valueOf(i11));
            i11 = i10 + 1;
        }
        java.lang.StackTraceElement[] stackTraceElementArr3 = new java.lang.StackTraceElement[i12];
        java.lang.System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i12);
        return stackTraceElementArr3;
    }

    @Override // D5.d
    public java.lang.StackTraceElement[] a(java.lang.StackTraceElement[] stackTraceElementArr) {
        java.lang.StackTraceElement[] c9 = c(stackTraceElementArr, this.f558a);
        return c9.length < stackTraceElementArr.length ? c9 : stackTraceElementArr;
    }
}
