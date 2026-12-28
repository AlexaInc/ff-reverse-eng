package com.beetalk.sdk.registration;

import com.beetalk.sdk.helper.C0713k;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S {

    /* renamed from: b, reason: collision with root package name */
    public static final a f10670b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final g2.e f10671a = new g2.e();

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "gameRequirementJson");
            Intrinsics.checkNotNullParameter(str2, "userRequirementJson");
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("game_requirement", JsonParser.parseString(str));
                jsonObject.add("user_requirement", JsonParser.parseString(str2));
                String jsonElement = jsonObject.toString();
                Intrinsics.c(jsonElement);
                return jsonElement;
            } catch (Exception e5) {
                C0713k.c("Failed to create registration requirement JSON: " + e5.getMessage(), new Object[0]);
                return "{\"error\":\"error_server\"}";
            }
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(str2, "$accessToken");
        Intrinsics.checkNotNullParameter(str3, "$gameRequirementJson");
        return f10670b.a(str3, x1.b.f23869a.f(str, str2).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, g2.o oVar) {
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Intrinsics.checkNotNullParameter(oVar, "task");
        if (oVar.u() || oVar.s()) {
            function1.invoke("{\"error\":\"error_server\"}");
        } else {
            Object r5 = oVar.r();
            Intrinsics.c(r5);
            function1.invoke(r5);
        }
        return Unit.a;
    }

    public final void c() {
        this.f10671a.a();
    }

    public final void d(final String str, final String str2, final String str3, final Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "gameRequirementJson");
        Intrinsics.checkNotNullParameter(str2, "region");
        Intrinsics.checkNotNullParameter(str3, "accessToken");
        Intrinsics.checkNotNullParameter(function1, "callback");
        g2.o.f18891j.k(new Callable() { // from class: com.beetalk.sdk.registration.P
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String e5;
                e5 = S.e(str2, str3, str);
                return e5;
            }
        }, this.f10671a.c()).j(new g2.f() { // from class: com.beetalk.sdk.registration.Q
            @Override // g2.f
            public final Object a(g2.o oVar) {
                Unit f5;
                f5 = S.f(function1, oVar);
                return f5;
            }
        }, this.f10671a.c());
    }
}
