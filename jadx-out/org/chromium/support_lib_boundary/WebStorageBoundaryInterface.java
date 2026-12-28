package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface WebStorageBoundaryInterface {
    void deleteBrowsingData(java.util.concurrent.Executor executor, java.lang.Runnable runnable);

    java.lang.String deleteBrowsingDataForSite(java.lang.String str, java.util.concurrent.Executor executor, java.lang.Runnable runnable);
}
