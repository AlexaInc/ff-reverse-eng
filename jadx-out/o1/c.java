package o1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {
    public static /* synthetic */ java.lang.Void a(android.content.Context context) {
        new com.linecorp.linesdk.api.LineApiClientBuilder(context, java.lang.String.valueOf(c(context))).build().a();
        return null;
    }

    public static void b(final android.content.Context context) {
        c1.i.f(new java.util.concurrent.Callable() { // from class: o1.b
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return o1.c.a(context);
            }
        });
    }

    public static int c(android.content.Context context) {
        int identifier = context.getResources().getIdentifier("me_line_sdk_ChannelId", "integer", context.getPackageName());
        if (identifier > 0) {
            return context.getResources().getInteger(identifier);
        }
        throw new java.lang.IllegalStateException("Forget add <integer name=\"me_line_sdk_ChannelId\">your_channel_id</integer> in your values dir?");
    }
}
