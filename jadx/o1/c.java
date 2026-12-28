package o1;

import android.content.Context;
import c1.i;
import com.linecorp.linesdk.api.LineApiClientBuilder;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {
    public static /* synthetic */ Void a(Context context) {
        new LineApiClientBuilder(context, String.valueOf(c(context))).build().a();
        return null;
    }

    public static void b(final Context context) {
        i.f(new Callable() { // from class: o1.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c.a(context);
            }
        });
    }

    public static int c(Context context) {
        int identifier = context.getResources().getIdentifier("me_line_sdk_ChannelId", "integer", context.getPackageName());
        if (identifier > 0) {
            return context.getResources().getInteger(identifier);
        }
        throw new IllegalStateException("Forget add <integer name=\"me_line_sdk_ChannelId\">your_channel_id</integer> in your values dir?");
    }
}
