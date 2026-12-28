package E1;

import android.webkit.JavascriptInterface;
import com.beetalk.sdk.widget.d;
import com.beetalk.sdk.widget.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements e {

    /* renamed from: c, reason: collision with root package name */
    public static final C0015a f385c = new C0015a(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.widget.a f386a;

    /* renamed from: b, reason: collision with root package name */
    private final String f387b;

    @Metadata
    /* renamed from: E1.a$a, reason: collision with other inner class name */
    public static final class C0015a {
        public /* synthetic */ C0015a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0015a() {
        }
    }

    public a(@NotNull com.beetalk.sdk.widget.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "webView");
        this.f386a = aVar;
        this.f387b = "msdk";
    }

    @JavascriptInterface
    public final void getApiVersion(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        Intrinsics.checkNotNullParameter(str2, "callbackFunctionName");
        d.c(new d(this.f386a, str2, str), 1, null, 2, null);
    }

    @Override // com.beetalk.sdk.widget.e
    public String getName() {
        return this.f387b;
    }
}
