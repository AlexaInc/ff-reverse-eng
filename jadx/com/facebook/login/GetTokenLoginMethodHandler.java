package com.facebook.login;

import R1.EnumC0328c;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.AbstractServiceConnectionC2211L;
import n2.W;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: d, reason: collision with root package name */
    private l f11235d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11236e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f11234f = new b(null);

    @NotNull
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new GetTokenLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler[] newArray(int i5) {
            return new GetTokenLoginMethodHandler[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c implements W.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f11237a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GetTokenLoginMethodHandler f11238b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f11239c;

        c(Bundle bundle, GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
            this.f11237a = bundle;
            this.f11238b = getTokenLoginMethodHandler;
            this.f11239c = request;
        }

        @Override // n2.W.a
        public void a(JSONObject jSONObject) {
            try {
                this.f11237a.putString("com.facebook.platform.extra.USER_ID", jSONObject != null ? jSONObject.getString("id") : null);
                this.f11238b.I(this.f11239c, this.f11237a);
            } catch (JSONException e5) {
                this.f11238b.n().p(LoginClient.Result.c.d(LoginClient.Result.f11277i, this.f11238b.n().D(), "Caught exception", e5.getMessage(), null, 8, null));
            }
        }

        @Override // n2.W.a
        public void b(R1.j jVar) {
            this.f11238b.n().p(LoginClient.Result.c.d(LoginClient.Result.f11277i, this.f11238b.n().D(), "Caught exception", jVar != null ? jVar.getMessage() : null, null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f11236e = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(getTokenLoginMethodHandler, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        getTokenLoginMethodHandler.H(request, bundle);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int D(final LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context v5 = n().v();
        if (v5 == null) {
            v5 = com.facebook.e.l();
        }
        l lVar = new l(v5, request);
        this.f11235d = lVar;
        if (!lVar.g()) {
            return 0;
        }
        n().H();
        AbstractServiceConnectionC2211L.b bVar = new AbstractServiceConnectionC2211L.b() { // from class: com.facebook.login.m
            @Override // n2.AbstractServiceConnectionC2211L.b
            public final void a(Bundle bundle) {
                GetTokenLoginMethodHandler.J(GetTokenLoginMethodHandler.this, request, bundle);
            }
        };
        l lVar2 = this.f11235d;
        if (lVar2 == null) {
            return 1;
        }
        lVar2.f(bVar);
        return 1;
    }

    public final void F(LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bundle, "result");
        String string = bundle.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            I(request, bundle);
            return;
        }
        n().H();
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(string2, "checkNotNull(...)");
        W.G(string2, new c(bundle, this, request));
    }

    public final void H(LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(request, "request");
        l lVar = this.f11235d;
        if (lVar != null) {
            lVar.f(null);
        }
        this.f11235d = null;
        n().I();
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = CollectionsKt.k();
            }
            Set<String> B5 = request.B();
            if (B5 == null) {
                B5 = L.e();
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (B5.contains("openid") && (string == null || string.length() == 0)) {
                n().W();
                return;
            }
            if (stringArrayList.containsAll(B5)) {
                F(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : B5) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                i("new_permissions", TextUtils.join(",", hashSet));
            }
            request.K(hashSet);
        }
        n().W();
    }

    public final void I(LoginClient.Request request, Bundle bundle) {
        LoginClient.Result d5;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bundle, "result");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.f11292c;
            d5 = LoginClient.Result.f11277i.b(request, aVar.a(bundle, EnumC0328c.f2233e, request.O()), aVar.c(bundle, request.z()));
        } catch (R1.j e5) {
            d5 = LoginClient.Result.c.d(LoginClient.Result.f11277i, n().D(), null, e5.getMessage(), null, 8, null);
        }
        n().q(d5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void l() {
        l lVar = this.f11235d;
        if (lVar != null) {
            lVar.b();
            lVar.f(null);
            this.f11235d = null;
        }
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String p() {
        return this.f11236e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "source");
        this.f11236e = "get_token";
    }
}
