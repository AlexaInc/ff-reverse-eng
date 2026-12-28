package com.beetalk.sdk.networking;

import F2.a;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.p;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10347a = new a(null);

    @SerializedName("data")
    private T data;

    @SerializedName("code")
    private int code = -1;

    @SerializedName("error")
    @NotNull
    private String error = "";

    @SerializedName("error_detail")
    @NotNull
    private String errorDetail = "";

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F2.a a(String str, Class cls) {
            Object b5;
            F2.a a5;
            F2.a i5;
            Intrinsics.checkNotNullParameter(str, "response");
            Intrinsics.checkNotNullParameter(cls, "clazz");
            try {
                p.a aVar = s7.p.b;
                b5 = s7.p.b((b) h.f10358f.fromJson(str, TypeToken.getParameterized(b.class, new Type[]{cls}).getType()));
            } catch (Throwable th) {
                p.a aVar2 = s7.p.b;
                b5 = s7.p.b(s7.q.a(th));
            }
            Throwable d5 = s7.p.d(b5);
            if (d5 == null) {
                b bVar = (b) b5;
                if (bVar.b().length() > 0) {
                    Intrinsics.c(bVar);
                    a5 = F2.a.c(r.b(bVar), bVar.b(), bVar.c());
                } else {
                    Object a6 = bVar.a();
                    if (a6 == null || (i5 = F2.a.i(a6)) == null) {
                        Intrinsics.c(bVar);
                        a5 = F2.a.c(r.b(bVar), bVar.b(), bVar.c());
                    } else {
                        a5 = i5;
                    }
                }
            } else {
                a5 = F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new Exception(d5));
            }
            Intrinsics.checkNotNullExpressionValue(a5, "fold(...)");
            return a5;
        }

        public final F2.a b(String str) {
            Object b5;
            F2.a a5;
            Intrinsics.checkNotNullParameter(str, "response");
            try {
                p.a aVar = s7.p.b;
                b5 = s7.p.b((b) h.f10358f.fromJson(str, b.class));
            } catch (Throwable th) {
                p.a aVar2 = s7.p.b;
                b5 = s7.p.b(s7.q.a(th));
            }
            Throwable d5 = s7.p.d(b5);
            if (d5 == null) {
                b bVar = (b) b5;
                if (bVar.b().length() == 0) {
                    a5 = F2.a.i(Unit.a);
                } else {
                    Intrinsics.c(bVar);
                    a5 = F2.a.c(r.b(bVar), bVar.b(), bVar.c());
                }
            } else {
                a5 = F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new Exception(d5));
            }
            Intrinsics.checkNotNullExpressionValue(a5, "fold(...)");
            return a5;
        }

        public final F2.a c(String str, Class cls) {
            Object b5;
            JsonElement jsonElement;
            Object fromJson;
            Intrinsics.checkNotNullParameter(str, "response");
            Intrinsics.checkNotNullParameter(cls, "clazz");
            F2.a a5 = a(str, JsonElement.class);
            if (a5.g()) {
                return new a.C0017a(a5.d(), a5.e(), a5.f());
            }
            try {
                p.a aVar = s7.p.b;
                jsonElement = (JsonElement) a5.j();
                fromJson = h.f10358f.fromJson(jsonElement, cls);
            } catch (Throwable th) {
                p.a aVar2 = s7.p.b;
                b5 = s7.p.b(s7.q.a(th));
            }
            if (fromJson == null) {
                throw new IllegalArgumentException("Response data is missing");
            }
            String jsonElement2 = jsonElement.toString();
            Intrinsics.checkNotNullExpressionValue(jsonElement2, "toString(...)");
            b5 = s7.p.b(new p(fromJson, jsonElement2));
            Throwable d5 = s7.p.d(b5);
            F2.a i5 = d5 == null ? F2.a.i((p) b5) : F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new Exception(d5));
            Intrinsics.checkNotNullExpressionValue(i5, "fold(...)");
            return i5;
        }

        private a() {
        }
    }

    public final Object a() {
        return this.data;
    }

    public final String b() {
        return this.error;
    }

    public String c() {
        return this.errorDetail;
    }
}
