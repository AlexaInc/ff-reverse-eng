package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class g {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(java.util.logging.LogRecord logRecord) {
        int intValue = logRecord.getLevel().intValue();
        java.util.logging.Level level = java.util.logging.Level.INFO;
        if (intValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }
}
