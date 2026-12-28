package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class e {
    public static S.f.a a(android.content.Context context, android.net.Uri uri) {
        return android.os.Build.VERSION.SDK_INT < 24 ? new S.f.b(context, uri) : new S.f.c(context, uri);
    }
}
