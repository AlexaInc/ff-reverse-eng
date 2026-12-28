package com.vk.id.tracking.tracer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class TrackingDeps$crashReporter$1 implements com.vk.id.tracking.core.CrashReporter {
    TrackingDeps$crashReporter$1() {
    }

    @Override // com.vk.id.tracking.core.CrashReporter
    public <T> T runReportingCrashes(kotlin.jvm.functions.Function1<? super java.lang.Throwable, ? extends T> errorValueProvider, kotlin.jvm.functions.Function0<? extends T> action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(errorValueProvider, "errorValueProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        try {
            return (T) action.invoke();
        } catch (java.lang.Throwable th) {
            return (T) errorValueProvider.invoke(th);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|(1:(1:(2:11|12)(2:14|15))(3:16|17|18))(3:19|20|(1:23)(1:22))))|27|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        r0.L$0 = null;
        r0.label = 2;
        r8 = r6.invoke(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.vk.id.tracking.core.CrashReporter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object runReportingCrashesSuspend(kotlin.jvm.functions.Function2<? super java.lang.Throwable, ? super v7.InterfaceC3351c<? super T>, ? extends java.lang.Object> r6, kotlin.jvm.functions.Function1<? super v7.InterfaceC3351c<? super T>, ? extends java.lang.Object> r7, v7.InterfaceC3351c<? super T> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1
            if (r0 == 0) goto L13
            r0 = r8
            com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1 r0 = (com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1 r0 = new com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            s7.AbstractC3244q.b(r8)
            goto L59
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            s7.AbstractC3244q.b(r8)     // Catch: java.lang.Throwable -> L3c
            return r8
        L3c:
            r7 = move-exception
            goto L4d
        L3e:
            s7.AbstractC3244q.b(r8)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3c
            r0.label = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r6 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L3c
            if (r6 != r1) goto L4c
            goto L58
        L4c:
            return r6
        L4d:
            r8 = 0
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r8 = r6.invoke(r7, r0)
            if (r8 != r1) goto L59
        L58:
            return r1
        L59:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1.runReportingCrashesSuspend(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, v7.c):java.lang.Object");
    }
}
