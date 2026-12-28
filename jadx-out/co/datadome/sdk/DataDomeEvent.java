package co.datadome.sdk;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public class DataDomeEvent {
    private final long date = new java.util.Date().getTime();
    private final int id;
    private final java.lang.String message;
    private final java.lang.String source;

    public DataDomeEvent(int i9, java.lang.String str, java.lang.String str2) {
        this.id = i9;
        this.message = str;
        this.source = str2;
    }

    @androidx.annotation.NonNull
    public java.lang.String customJsonString() {
        return java.lang.String.format(java.util.Locale.getDefault(), "{\"id\":%d, \"message\":\"%s\", \"source\":\"%s\", \"date\":%d}", java.lang.Integer.valueOf(this.id), this.message, this.source, java.lang.Long.valueOf(this.date));
    }
}
