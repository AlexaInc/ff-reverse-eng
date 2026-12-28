package com.beetalk.sdk.registration;

import android.webkit.JavascriptInterface;
import com.beetalk.sdk.registration.RegistrationFormWebDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: com.beetalk.sdk.registration.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0751p implements com.beetalk.sdk.helper.y, com.beetalk.sdk.widget.e {

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.widget.a f10749a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10750b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10751c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10752d;

    /* renamed from: e, reason: collision with root package name */
    private final Function1 f10753e;

    /* renamed from: f, reason: collision with root package name */
    private final String f10754f;

    /* renamed from: g, reason: collision with root package name */
    private final S f10755g;

    @Metadata
    /* renamed from: com.beetalk.sdk.registration.p$a */
    /* synthetic */ class a extends G7.a implements Function1<Object, Unit> {
        a(Object obj) {
            super(1, obj, com.beetalk.sdk.widget.d.class, "onResult", "onResult(Ljava/lang/Object;Landroid/webkit/ValueCallback;)V", 0);
        }

        public final void a(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "p0");
            com.beetalk.sdk.widget.d.c((com.beetalk.sdk.widget.d) ((G7.a) this).receiver, obj, null, 2, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.a;
        }
    }

    public C0751p(@NotNull com.beetalk.sdk.widget.a aVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super RegistrationFormWebDialog.UserInteractionResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(aVar, "webView");
        Intrinsics.checkNotNullParameter(str, "gameRequirementJson");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "policyRegion");
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.f10749a = aVar;
        this.f10750b = str;
        this.f10751c = str2;
        this.f10752d = str3;
        this.f10753e = function1;
        this.f10754f = "msdkRegistrationForm";
        this.f10755g = new S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C0751p c0751p, RegistrationFormWebDialog.UserInteractionResult userInteractionResult) {
        Intrinsics.checkNotNullParameter(c0751p, "this$0");
        Intrinsics.checkNotNullParameter(userInteractionResult, "$result");
        c0751p.f10753e.invoke(userInteractionResult);
        c0751p.f10749a.a();
    }

    @Override // com.beetalk.sdk.helper.y
    public void a() {
        this.f10755g.c();
    }

    @Override // com.beetalk.sdk.widget.e
    public String getName() {
        return this.f10754f;
    }

    @JavascriptInterface
    public final void getRequirement(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        Intrinsics.checkNotNullParameter(str2, "callbackFunctionName");
        this.f10755g.d(this.f10750b, this.f10752d, this.f10751c, new a(new com.beetalk.sdk.widget.d(this.f10749a, str2, str)));
    }

    @JavascriptInterface
    public final void onExit(boolean z5, boolean z6, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        final RegistrationFormWebDialog.UserInteractionResult userInteractionResult = new RegistrationFormWebDialog.UserInteractionResult(z5, z6, str);
        g2.o.f18894m.execute(new Runnable() { // from class: com.beetalk.sdk.registration.o
            @Override // java.lang.Runnable
            public final void run() {
                C0751p.c(C0751p.this, userInteractionResult);
            }
        });
    }
}
