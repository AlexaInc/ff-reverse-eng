package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final T5.t f4557a = new T5.t();

    private t() {
    }

    private final T5.s a(java.lang.String str, int i9, int i10, boolean z9) {
        return new T5.s(str, i9, i10, z9);
    }

    static /* synthetic */ T5.s b(T5.t tVar, java.lang.String str, int i9, int i10, boolean z9, int i11, java.lang.Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return tVar.a(str, i9, i10, z9);
    }

    public final java.util.List c(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        int i9 = context.getApplicationInfo().uid;
        java.lang.String str = context.getApplicationInfo().processName;
        java.lang.Object systemService = context.getSystemService("activity");
        android.app.ActivityManager activityManager = systemService instanceof android.app.ActivityManager ? (android.app.ActivityManager) systemService : null;
        java.util.List<android.app.ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = kotlin.collections.CollectionsKt.k();
        }
        java.util.List L9 = kotlin.collections.CollectionsKt.L(runningAppProcesses);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : L9) {
            if (((android.app.ActivityManager.RunningAppProcessInfo) obj).uid == i9) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            java.lang.Object obj2 = arrayList.get(i10);
            i10++;
            android.app.ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (android.app.ActivityManager.RunningAppProcessInfo) obj2;
            java.lang.String str2 = runningAppProcessInfo.processName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "runningAppProcessInfo.processName");
            arrayList2.add(new T5.s(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, kotlin.jvm.internal.Intrinsics.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public final T5.s d(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        int myPid = android.os.Process.myPid();
        java.util.Iterator it = c(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((T5.s) obj).b() == myPid) {
                break;
            }
        }
        T5.s sVar = (T5.s) obj;
        return sVar == null ? b(this, e(), myPid, 0, false, 12, null) : sVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        r0 = android.app.Application.getProcessName();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e() {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 <= r1) goto L10
            java.lang.String r0 = s5.h.a()
            java.lang.String r1 = "myProcessName()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L10:
            r1 = 28
            if (r0 < r1) goto L1b
            java.lang.String r0 = X2.d.a()
            if (r0 == 0) goto L1b
            return r0
        L1b:
            java.lang.String r0 = com.google.android.gms.common.util.q.a()
            if (r0 == 0) goto L22
            return r0
        L22:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T5.t.e():java.lang.String");
    }
}
