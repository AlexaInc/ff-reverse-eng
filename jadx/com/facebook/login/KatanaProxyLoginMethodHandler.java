package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC0504h;
import com.facebook.login.LoginClient;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2210K;
import n2.C2220g;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {

    /* renamed from: e, reason: collision with root package name */
    private final String f11244e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f11243f = new b(null);

    @NotNull
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new KatanaProxyLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler[] newArray(int i5) {
            return new KatanaProxyLoginMethodHandler[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f11244e = "katana_proxy_auth";
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean C() {
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int D(LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z5 = com.facebook.e.f11129r && C2220g.a() != null && request.v().b();
        String a5 = LoginClient.f11245v.a();
        AbstractActivityC0504h v5 = n().v();
        String O5 = request.O();
        Set B5 = request.B();
        boolean H5 = request.H();
        boolean D5 = request.D();
        EnumC0784d p5 = request.p();
        if (p5 == null) {
            p5 = EnumC0784d.f11324b;
        }
        EnumC0784d enumC0784d = p5;
        String m5 = m(request.i());
        String l5 = request.l();
        String y5 = request.y();
        boolean C5 = request.C();
        boolean E5 = request.E();
        boolean T5 = request.T();
        String z6 = request.z();
        String m6 = request.m();
        EnumC0781a n5 = request.n();
        List o5 = C2210K.o(v5, O5, B5, a5, H5, D5, enumC0784d, m5, l5, z5, y5, C5, E5, T5, z6, m6, n5 != null ? n5.name() : null);
        i("e2e", a5);
        Iterator it = o5.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5++;
            if (W((Intent) it.next(), LoginClient.f11245v.b())) {
                return i5;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String p() {
        return this.f11244e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "source");
        this.f11244e = "katana_proxy_auth";
    }
}
