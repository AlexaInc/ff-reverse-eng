package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface WebViewStartUpResultBoundaryInterface {
    java.util.List<java.lang.Throwable> getBlockingStartUpLocations();

    java.lang.Long getMaxTimePerTaskInUiThreadMillis();

    java.lang.Long getTotalTimeInUiThreadMillis();
}
