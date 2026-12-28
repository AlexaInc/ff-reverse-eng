package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface TracingControllerBoundaryInterface {
    boolean isTracing();

    void start(int i9, java.util.Collection<java.lang.String> collection, int i10) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException;

    boolean stop(java.io.OutputStream outputStream, java.util.concurrent.Executor executor);
}
