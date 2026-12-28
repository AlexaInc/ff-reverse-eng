package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFj1kSDK {

    @NotNull
    final Intent getCurrencyIso4217Code;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1kSDK$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements Function0<Boolean> {
        private /* synthetic */ String $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str) {
            super(0);
            this.$getRevenue = str;
        }

        @NotNull
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AFj1kSDK.this.getCurrencyIso4217Code.hasExtra(this.$getRevenue));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1kSDK$2, reason: invalid class name */
    static final class AnonymousClass2 extends G7.n implements Function0<Intent> {
        private /* synthetic */ long $AFAdRevenueData;
        private /* synthetic */ String $getMonetizationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, long j5) {
            super(0);
            this.$getMonetizationNetwork = str;
            this.$AFAdRevenueData = j5;
        }

        @NotNull
        /* renamed from: K_, reason: merged with bridge method [inline-methods] */
        public final Intent invoke() {
            return AFj1kSDK.this.getCurrencyIso4217Code.putExtra(this.$getMonetizationNetwork, this.$AFAdRevenueData);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1kSDK$3, reason: invalid class name */
    static final class AnonymousClass3 extends G7.n implements Function0<String> {
        private /* synthetic */ String $getMonetizationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str) {
            super(0);
            this.$getMonetizationNetwork = str;
        }

        /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return AFj1kSDK.this.getCurrencyIso4217Code.getStringExtra(this.$getMonetizationNetwork);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata
    /* renamed from: com.appsflyer.internal.AFj1kSDK$4, reason: invalid class name */
    static final class AnonymousClass4<T> extends G7.n implements Function0<T> {
        private /* synthetic */ String $getCurrencyIso4217Code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str) {
            super(0);
            this.$getCurrencyIso4217Code = str;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        /* renamed from: J_, reason: merged with bridge method [inline-methods] */
        public final Parcelable invoke() {
            return AFj1kSDK.this.getCurrencyIso4217Code.getParcelableExtra(this.$getCurrencyIso4217Code);
        }
    }

    public AFj1kSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.getCurrencyIso4217Code = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006a A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x001a, B:7:0x0062, B:13:0x006a, B:25:0x0057, B:30:0x0010, B:15:0x0035, B:18:0x0045, B:19:0x0050, B:21:0x004c, B:22:0x0056, B:4:0x0004), top: B:3:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0068  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T AFAdRevenueData(kotlin.jvm.functions.Function0<? extends T> r7, java.lang.String r8, T r9, boolean r10) {
        /*
            r6 = this;
            r0 = 0
            android.content.Intent r1 = r6.getCurrencyIso4217Code
            monitor-enter(r1)
            s7.p$a r2 = s7.p.b     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r2 = r7.invoke()     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r2 = s7.p.b(r2)     // Catch: java.lang.Throwable -> Lf
            goto L1a
        Lf:
            r2 = move-exception
            s7.p$a r3 = s7.p.b     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r2 = s7.q.a(r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r2 = s7.p.b(r2)     // Catch: java.lang.Throwable -> L6f
        L1a:
            java.lang.Class<java.util.ConcurrentModificationException> r3 = java.util.ConcurrentModificationException.class
            L7.b r3 = G7.D.b(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.Class<java.lang.ArrayIndexOutOfBoundsException> r4 = java.lang.ArrayIndexOutOfBoundsException.class
            L7.b r4 = G7.D.b(r4)     // Catch: java.lang.Throwable -> L6f
            r5 = 2
            L7.b[] r5 = new L7.b[r5]     // Catch: java.lang.Throwable -> L6f
            r5[r0] = r3     // Catch: java.lang.Throwable -> L6f
            r3 = 1
            r5[r3] = r4     // Catch: java.lang.Throwable -> L6f
            java.lang.Throwable r3 = s7.p.d(r2)     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L35
            goto L62
        L35:
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L4a
            L7.b r2 = G7.D.b(r2)     // Catch: java.lang.Throwable -> L4a
            boolean r2 = kotlin.collections.j.w(r5, r2)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L56
            if (r10 == 0) goto L4c
            java.lang.Object r7 = r6.AFAdRevenueData(r7, r8, r9, r0)     // Catch: java.lang.Throwable -> L4a
            goto L50
        L4a:
            r7 = move-exception
            goto L57
        L4c:
            com.appsflyer.AFLogger.afErrorLog(r8, r3, r0, r0)     // Catch: java.lang.Throwable -> L4a
            r7 = r9
        L50:
            java.lang.Object r7 = s7.p.b(r7)     // Catch: java.lang.Throwable -> L4a
        L54:
            r2 = r7
            goto L62
        L56:
            throw r3     // Catch: java.lang.Throwable -> L4a
        L57:
            s7.p$a r10 = s7.p.b     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = s7.q.a(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = s7.p.b(r7)     // Catch: java.lang.Throwable -> L6f
            goto L54
        L62:
            java.lang.Throwable r7 = s7.p.d(r2)     // Catch: java.lang.Throwable -> L6f
            if (r7 != 0) goto L6a
            r9 = r2
            goto L6d
        L6a:
            com.appsflyer.AFLogger.afErrorLog(r8, r7, r0, r0)     // Catch: java.lang.Throwable -> L6f
        L6d:
            monitor-exit(r1)
            return r9
        L6f:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFj1kSDK.AFAdRevenueData(kotlin.jvm.functions.Function0, java.lang.String, java.lang.Object, boolean):java.lang.Object");
    }

    public final <T extends Parcelable> T H_(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) AFAdRevenueData(new AnonymousClass4(str), "Error while trying to read " + str + " extra from intent", null, true);
    }

    public final Intent I_(@NotNull String str, long j5) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) AFAdRevenueData(new AnonymousClass2(str, j5), "Error while trying to write " + str + " extra to intent", null, true);
    }

    public final String getCurrencyIso4217Code(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) AFAdRevenueData(new AnonymousClass3(str), "Error while trying to read " + str + " extra from intent", null, true);
    }

    public final boolean getRevenue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) AFAdRevenueData(new AnonymousClass1(str), "Error while trying to check presence of " + str + " extra from intent", Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
