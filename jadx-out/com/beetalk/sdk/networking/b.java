package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public class b<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.networking.b.a f13430a = new com.beetalk.sdk.networking.b.a(null);

    @com.google.gson.annotations.SerializedName("data")
    private T data;

    @com.google.gson.annotations.SerializedName("code")
    private int code = -1;

    @com.google.gson.annotations.SerializedName("error")
    @org.jetbrains.annotations.NotNull
    private java.lang.String error = "";

    @com.google.gson.annotations.SerializedName("error_detail")
    @org.jetbrains.annotations.NotNull
    private java.lang.String errorDetail = "";

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F2.a a(java.lang.String response, java.lang.Class clazz) {
            java.lang.Object b9;
            F2.a a9;
            F2.a i9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
            try {
                s7.C3243p.a aVar = s7.C3243p.f30730b;
                b9 = s7.C3243p.b((com.beetalk.sdk.networking.b) com.beetalk.sdk.networking.h.f13441f.fromJson(response, com.google.gson.reflect.TypeToken.getParameterized(com.beetalk.sdk.networking.b.class, clazz).getType()));
            } catch (java.lang.Throwable th) {
                s7.C3243p.a aVar2 = s7.C3243p.f30730b;
                b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
            }
            java.lang.Throwable d9 = s7.C3243p.d(b9);
            if (d9 == null) {
                com.beetalk.sdk.networking.b bVar = (com.beetalk.sdk.networking.b) b9;
                if (bVar.b().length() > 0) {
                    kotlin.jvm.internal.Intrinsics.c(bVar);
                    a9 = F2.a.c(com.beetalk.sdk.networking.r.b(bVar), bVar.b(), bVar.c());
                } else {
                    java.lang.Object a10 = bVar.a();
                    if (a10 == null || (i9 = F2.a.i(a10)) == null) {
                        kotlin.jvm.internal.Intrinsics.c(bVar);
                        a9 = F2.a.c(com.beetalk.sdk.networking.r.b(bVar), bVar.b(), bVar.c());
                    } else {
                        a9 = i9;
                    }
                }
            } else {
                a9 = F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new java.lang.Exception(d9));
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "fold(...)");
            return a9;
        }

        public final F2.a b(java.lang.String response) {
            java.lang.Object b9;
            F2.a a9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
            try {
                s7.C3243p.a aVar = s7.C3243p.f30730b;
                b9 = s7.C3243p.b((com.beetalk.sdk.networking.b) com.beetalk.sdk.networking.h.f13441f.fromJson(response, (java.lang.Class) com.beetalk.sdk.networking.b.class));
            } catch (java.lang.Throwable th) {
                s7.C3243p.a aVar2 = s7.C3243p.f30730b;
                b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
            }
            java.lang.Throwable d9 = s7.C3243p.d(b9);
            if (d9 == null) {
                com.beetalk.sdk.networking.b bVar = (com.beetalk.sdk.networking.b) b9;
                if (bVar.b().length() == 0) {
                    a9 = F2.a.i(kotlin.Unit.f27331a);
                } else {
                    kotlin.jvm.internal.Intrinsics.c(bVar);
                    a9 = F2.a.c(com.beetalk.sdk.networking.r.b(bVar), bVar.b(), bVar.c());
                }
            } else {
                a9 = F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new java.lang.Exception(d9));
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "fold(...)");
            return a9;
        }

        public final F2.a c(java.lang.String response, java.lang.Class clazz) {
            java.lang.Object b9;
            com.google.gson.JsonElement jsonElement;
            java.lang.Object fromJson;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
            F2.a a9 = a(response, com.google.gson.JsonElement.class);
            if (a9.g()) {
                return new F2.a.C0023a(a9.d(), a9.e(), a9.f());
            }
            try {
                s7.C3243p.a aVar = s7.C3243p.f30730b;
                jsonElement = (com.google.gson.JsonElement) a9.j();
                fromJson = com.beetalk.sdk.networking.h.f13441f.fromJson(jsonElement, (java.lang.Class<java.lang.Object>) clazz);
            } catch (java.lang.Throwable th) {
                s7.C3243p.a aVar2 = s7.C3243p.f30730b;
                b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
            }
            if (fromJson == null) {
                throw new java.lang.IllegalArgumentException("Response data is missing");
            }
            java.lang.String jsonElement2 = jsonElement.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jsonElement2, "toString(...)");
            b9 = s7.C3243p.b(new com.beetalk.sdk.networking.p(fromJson, jsonElement2));
            java.lang.Throwable d9 = s7.C3243p.d(b9);
            F2.a i9 = d9 == null ? F2.a.i((com.beetalk.sdk.networking.p) b9) : F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, new java.lang.Exception(d9));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "fold(...)");
            return i9;
        }

        private a() {
        }
    }

    public final java.lang.Object a() {
        return this.data;
    }

    public final java.lang.String b() {
        return this.error;
    }

    public java.lang.String c() {
        return this.errorDetail;
    }
}
