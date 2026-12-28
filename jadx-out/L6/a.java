package L6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static final android.app.Activity a(android.content.Context context) {
        boolean z9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        while (true) {
            z9 = context instanceof android.app.Activity;
            if (z9 || !(context instanceof android.content.ContextWrapper)) {
                break;
            }
            context = ((android.content.ContextWrapper) context).getBaseContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "context.baseContext");
        }
        if (z9) {
            return (android.app.Activity) context;
        }
        return null;
    }
}
