package com.vk.id.tracking.core;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface CrashReporter {
    <T> T runReportingCrashes(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, ? extends T> function1, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends T> function0);

    <T> java.lang.Object runReportingCrashesSuspend(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Throwable, ? super v7.InterfaceC3351c<? super T>, ? extends java.lang.Object> function2, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super v7.InterfaceC3351c<? super T>, ? extends java.lang.Object> function1, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super T> interfaceC3351c);
}
