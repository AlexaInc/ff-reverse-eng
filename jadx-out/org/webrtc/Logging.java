package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Logging {
    private static final java.util.logging.Logger fallbackLogger = createFallbackLogger();
    private static org.webrtc.Loggable loggable;
    private static org.webrtc.Logging.Severity loggableSeverity;
    private static volatile boolean loggingEnabled;

    public enum Severity {
        LS_VERBOSE,
        LS_INFO,
        LS_WARNING,
        LS_ERROR,
        LS_NONE
    }

    private static java.util.logging.Logger createFallbackLogger() {
        java.util.logging.Logger logger = java.util.logging.Logger.getLogger("org.webrtc.Logging");
        logger.setLevel(java.util.logging.Level.ALL);
        return logger;
    }

    public static void d(java.lang.String str, java.lang.String str2) {
        log(org.webrtc.Logging.Severity.LS_INFO, str, str2);
    }

    static void deleteInjectedLoggable() {
        loggable = null;
    }

    public static void e(java.lang.String str, java.lang.String str2) {
        log(org.webrtc.Logging.Severity.LS_ERROR, str, str2);
    }

    public static void enableLogThreads() {
        nativeEnableLogThreads();
    }

    public static void enableLogTimeStamps() {
        nativeEnableLogTimeStamps();
    }

    public static synchronized void enableLogToDebugOutput(org.webrtc.Logging.Severity severity) {
        synchronized (org.webrtc.Logging.class) {
            if (loggable != null) {
                throw new java.lang.IllegalStateException("Logging to native debug output not supported while Loggable is injected. Delete the Loggable before calling this method.");
            }
            nativeEnableLogToDebugOutput(severity.ordinal());
            loggingEnabled = true;
        }
    }

    private static java.lang.String getStackTraceString(java.lang.Throwable th) {
        if (th == null) {
            return "";
        }
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        th.printStackTrace(new java.io.PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    static void injectLoggable(org.webrtc.Loggable loggable2, org.webrtc.Logging.Severity severity) {
        if (loggable2 != null) {
            loggable = loggable2;
            loggableSeverity = severity;
        }
    }

    public static void log(org.webrtc.Logging.Severity severity, java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            throw new java.lang.IllegalArgumentException("Logging tag or message may not be null.");
        }
        if (loggable != null) {
            if (severity.ordinal() < loggableSeverity.ordinal()) {
                return;
            }
            loggable.onLogMessage(str2, severity, str);
        } else {
            if (loggingEnabled) {
                nativeLog(severity.ordinal(), str, str2);
                return;
            }
            int ordinal = severity.ordinal();
            java.util.logging.Level level = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? java.util.logging.Level.FINE : java.util.logging.Level.SEVERE : java.util.logging.Level.WARNING : java.util.logging.Level.INFO;
            fallbackLogger.log(level, str + ": " + str2);
        }
    }

    private static native void nativeEnableLogThreads();

    private static native void nativeEnableLogTimeStamps();

    private static native void nativeEnableLogToDebugOutput(int i9);

    private static native void nativeLog(int i9, java.lang.String str, java.lang.String str2);

    public static void v(java.lang.String str, java.lang.String str2) {
        log(org.webrtc.Logging.Severity.LS_VERBOSE, str, str2);
    }

    public static void w(java.lang.String str, java.lang.String str2) {
        log(org.webrtc.Logging.Severity.LS_WARNING, str, str2);
    }

    public static void e(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        org.webrtc.Logging.Severity severity = org.webrtc.Logging.Severity.LS_ERROR;
        log(severity, str, str2);
        log(severity, str, th.toString());
        log(severity, str, getStackTraceString(th));
    }

    public static void w(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        org.webrtc.Logging.Severity severity = org.webrtc.Logging.Severity.LS_WARNING;
        log(severity, str, str2);
        log(severity, str, th.toString());
        log(severity, str, getStackTraceString(th));
    }
}
