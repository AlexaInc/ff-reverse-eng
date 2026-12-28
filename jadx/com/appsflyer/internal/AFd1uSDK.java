package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFc1cSDK;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1uSDK implements AFd1zSDK {

    @NotNull
    private final AFc1gSDK getCurrencyIso4217Code;

    public AFd1uSDK(@NotNull AFc1gSDK aFc1gSDK) {
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        this.getCurrencyIso4217Code = aFc1gSDK;
    }

    private final File getMonetizationNetwork() {
        Context context = this.getCurrencyIso4217Code.getRevenue;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final int AFAdRevenueData() {
        Iterator<T> it = getMediationNetwork().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((AFc1cSDK) it.next()).getCurrencyIso4217Code;
        }
        return i5;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final boolean getCurrencyIso4217Code() {
        return getCurrencyIso4217Code(new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:4:0x0002, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:24:0x006c, B:26:0x0072, B:31:0x004a, B:33:0x0074, B:35:0x007a, B:12:0x001b, B:14:0x0021, B:16:0x002f, B:18:0x0042), top: B:3:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[SYNTHETIC] */
    @Override // com.appsflyer.internal.AFd1zSDK
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.appsflyer.internal.AFc1cSDK> getMediationNetwork() {
        /*
            r14 = this;
            r1 = 1
            monitor-enter(r14)
            java.io.File r0 = r14.getMonetizationNetwork()     // Catch: java.lang.Throwable -> L70
            r2 = 0
            if (r0 == 0) goto L78
            java.io.File[] r3 = r0.listFiles()     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L78
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L70
            r4.<init>()     // Catch: java.lang.Throwable -> L70
            int r5 = r3.length     // Catch: java.lang.Throwable -> L70
            r6 = 0
            r7 = 0
        L17:
            if (r7 >= r5) goto L74
            r0 = r3[r7]     // Catch: java.lang.Throwable -> L70
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L69
            java.lang.String r8 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L46
            r8.<init>()     // Catch: java.lang.Throwable -> L46
            int r9 = r0.length     // Catch: java.lang.Throwable -> L46
            r10 = 0
        L2d:
            if (r10 >= r9) goto L6a
            r11 = r0[r10]     // Catch: java.lang.Throwable -> L46
            com.appsflyer.internal.AFc1cSDK$AFa1vSDK r12 = com.appsflyer.internal.AFc1cSDK.AFa1vSDK     // Catch: java.lang.Throwable -> L46
            java.lang.String r12 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: java.lang.Throwable -> L46
            java.lang.String r11 = C7.f.d(r11, r2, r1, r2)     // Catch: java.lang.Throwable -> L46
            com.appsflyer.internal.AFc1cSDK r11 = com.appsflyer.internal.AFc1cSDK.AFa1vSDK.getCurrencyIso4217Code(r11)     // Catch: java.lang.Throwable -> L46
            if (r11 == 0) goto L48
            r8.add(r11)     // Catch: java.lang.Throwable -> L46
            goto L48
        L46:
            r0 = move-exception
            goto L4a
        L48:
            int r10 = r10 + r1
            goto L2d
        L4a:
            com.appsflyer.AFLogger r8 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L70
            com.appsflyer.internal.AFg1cSDK r9 = com.appsflyer.internal.AFg1cSDK.EXCEPTION_MANAGER     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r10.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r11 = "Could not get stored exceptions\n "
            r10.append(r11)     // Catch: java.lang.Throwable -> L70
            r10.append(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L70
            r12 = 4
            r13 = 0
            r11 = 0
            com.appsflyer.internal.AFh1ySDK.v$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L70
        L69:
            r8 = r2
        L6a:
            if (r8 == 0) goto L72
            r4.add(r8)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r0 = move-exception
            goto L80
        L72:
            int r7 = r7 + r1
            goto L17
        L74:
            java.util.List r2 = kotlin.collections.CollectionsKt.w(r4)     // Catch: java.lang.Throwable -> L70
        L78:
            if (r2 != 0) goto L7e
            java.util.List r2 = kotlin.collections.CollectionsKt.k()     // Catch: java.lang.Throwable -> L70
        L7e:
            monitor-exit(r14)
            return r2
        L80:
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1uSDK.getMediationNetwork():java.util.List");
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final String getRevenue(@NotNull Throwable th, @NotNull String str) {
        String str2;
        File file;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        synchronized (this) {
            File monetizationNetwork = getMonetizationNetwork();
            str2 = null;
            if (monetizationNetwork != null) {
                file = new File(monetizationNetwork, "6.17.3");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } else {
                file = null;
            }
            if (file != null) {
                try {
                    AFc1cSDK AFAdRevenueData = AFd1pSDK.AFAdRevenueData(th, str);
                    String str3 = AFAdRevenueData.getRevenue;
                    File file2 = new File(file, str3);
                    if (file2.exists()) {
                        AFc1cSDK.AFa1vSDK aFa1vSDK = AFc1cSDK.AFa1vSDK;
                        AFc1cSDK currencyIso4217Code = AFc1cSDK.AFa1vSDK.getCurrencyIso4217Code(C7.f.d(file2, (Charset) null, 1, (Object) null));
                        if (currencyIso4217Code != null) {
                            currencyIso4217Code.getCurrencyIso4217Code++;
                            AFAdRevenueData = currencyIso4217Code;
                        }
                    }
                    C7.f.f(file2, AFAdRevenueData.getMediationNetwork(), (Charset) null, 2, (Object) null);
                    str2 = str3;
                } catch (Exception e5) {
                    AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not cache exception\n " + e5.getMessage(), false, 4, null);
                }
            }
        }
        return str2;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final boolean getCurrencyIso4217Code(@NotNull String... strArr) {
        boolean z5;
        Intrinsics.checkNotNullParameter(strArr, "");
        synchronized (this) {
            try {
                File monetizationNetwork = getMonetizationNetwork();
                z5 = true;
                if (monetizationNetwork != null) {
                    if (strArr.length == 0) {
                        AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                        z5 = C7.f.j(monetizationNetwork);
                    } else {
                        AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions except for: " + kotlin.collections.j.L(strArr, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), false, 4, null);
                        File[] listFiles = monetizationNetwork.listFiles();
                        if (listFiles != null) {
                            Intrinsics.checkNotNullExpressionValue(listFiles, "");
                            ArrayList arrayList = new ArrayList();
                            for (File file : listFiles) {
                                if (!kotlin.collections.j.w(strArr, file.getName())) {
                                    arrayList.add(file);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
                            int size = arrayList.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayList.get(i5);
                                i5++;
                                File file2 = (File) obj;
                                Intrinsics.checkNotNullExpressionValue(file2, "");
                                arrayList2.add(Boolean.valueOf(C7.f.j(file2)));
                            }
                            Set q02 = CollectionsKt.q0(arrayList2);
                            if (q02.isEmpty()) {
                                q02 = kotlin.collections.L.d(Boolean.TRUE);
                            }
                            if (q02.size() != 1 || !((Boolean) CollectionsKt.N(q02)).booleanValue()) {
                                z5 = false;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    public final void getMediationNetwork(int i5, int i6) {
        File[] listFiles;
        synchronized (this) {
            try {
                File monetizationNetwork = getMonetizationNetwork();
                if (monetizationNetwork != null && (listFiles = monetizationNetwork.listFiles()) != null) {
                    Intrinsics.checkNotNullExpressionValue(listFiles, "");
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    for (File file : listFiles) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "");
                        int mediationNetwork = AFk1zSDK.getMediationNetwork(name);
                        if (i5 > mediationNetwork || mediationNetwork > i6) {
                            arrayList.add(file);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
                    int size = arrayList.size();
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        File file2 = (File) obj;
                        Intrinsics.checkNotNullExpressionValue(file2, "");
                        arrayList2.add(Boolean.valueOf(C7.f.j(file2)));
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
