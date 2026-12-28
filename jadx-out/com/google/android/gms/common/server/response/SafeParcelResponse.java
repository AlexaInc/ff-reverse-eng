package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SafeParcelResponse extends com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.response.SafeParcelResponse> CREATOR = new com.google.android.gms.common.server.response.e();

    /* renamed from: a, reason: collision with root package name */
    private final int f16087a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Parcel f16088b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16089c = 2;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.server.response.zan f16090d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16091e;

    /* renamed from: f, reason: collision with root package name */
    private int f16092f;

    /* renamed from: g, reason: collision with root package name */
    private int f16093g;

    SafeParcelResponse(int i9, android.os.Parcel parcel, com.google.android.gms.common.server.response.zan zanVar) {
        this.f16087a = i9;
        this.f16088b = (android.os.Parcel) z3.AbstractC3519k.l(parcel);
        this.f16090d = zanVar;
        this.f16091e = zanVar == null ? null : zanVar.I2();
        this.f16092f = 2;
    }

    private final void v(java.lang.StringBuilder sb, java.util.Map map, android.os.Parcel parcel) {
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        for (java.util.Map.Entry entry : map.entrySet()) {
            sparseArray.put(((com.google.android.gms.common.server.response.FastJsonResponse.Field) entry.getValue()).O2(), entry);
        }
        sb.append('{');
        int M9 = A3.a.M(parcel);
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            java.util.Map.Entry entry2 = (java.util.Map.Entry) sparseArray.get(A3.a.w(D9));
            if (entry2 != null) {
                if (z9) {
                    sb.append(",");
                }
                java.lang.String str = (java.lang.String) entry2.getKey();
                com.google.android.gms.common.server.response.FastJsonResponse.Field field = (com.google.android.gms.common.server.response.FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.V2()) {
                    int i9 = field.f16079d;
                    switch (i9) {
                        case 0:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, java.lang.Integer.valueOf(A3.a.F(parcel, D9))));
                            break;
                        case 1:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, A3.a.c(parcel, D9)));
                            break;
                        case 2:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, java.lang.Long.valueOf(A3.a.H(parcel, D9))));
                            break;
                        case 3:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, java.lang.Float.valueOf(A3.a.B(parcel, D9))));
                            break;
                        case 4:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, java.lang.Double.valueOf(A3.a.z(parcel, D9))));
                            break;
                        case 5:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, A3.a.a(parcel, D9)));
                            break;
                        case 6:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, java.lang.Boolean.valueOf(A3.a.x(parcel, D9))));
                            break;
                        case 7:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, A3.a.q(parcel, D9)));
                            break;
                        case 8:
                        case 9:
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, A3.a.g(parcel, D9)));
                            break;
                        case 10:
                            android.os.Bundle f9 = A3.a.f(parcel, D9);
                            java.util.HashMap hashMap = new java.util.HashMap();
                            for (java.lang.String str2 : f9.keySet()) {
                                hashMap.put(str2, (java.lang.String) z3.AbstractC3519k.l(f9.getString(str2)));
                            }
                            y(sb, field, com.google.android.gms.common.server.response.FastJsonResponse.p(field, hashMap));
                            break;
                        case 11:
                            throw new java.lang.IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new java.lang.IllegalArgumentException("Unknown field out type = " + i9);
                    }
                } else if (field.f16080e) {
                    sb.append("[");
                    switch (field.f16079d) {
                        case 0:
                            com.google.android.gms.common.util.b.e(sb, A3.a.k(parcel, D9));
                            break;
                        case 1:
                            com.google.android.gms.common.util.b.g(sb, A3.a.d(parcel, D9));
                            break;
                        case 2:
                            com.google.android.gms.common.util.b.f(sb, A3.a.m(parcel, D9));
                            break;
                        case 3:
                            com.google.android.gms.common.util.b.d(sb, A3.a.j(parcel, D9));
                            break;
                        case 4:
                            com.google.android.gms.common.util.b.c(sb, A3.a.i(parcel, D9));
                            break;
                        case 5:
                            com.google.android.gms.common.util.b.g(sb, A3.a.b(parcel, D9));
                            break;
                        case 6:
                            com.google.android.gms.common.util.b.h(sb, A3.a.e(parcel, D9));
                            break;
                        case 7:
                            com.google.android.gms.common.util.b.i(sb, A3.a.r(parcel, D9));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new java.lang.UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            android.os.Parcel[] o9 = A3.a.o(parcel, D9);
                            int length = o9.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                if (i10 > 0) {
                                    sb.append(",");
                                }
                                o9[i10].setDataPosition(0);
                                v(sb, field.T2(), o9[i10]);
                            }
                            break;
                        default:
                            throw new java.lang.IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f16079d) {
                        case 0:
                            sb.append(A3.a.F(parcel, D9));
                            break;
                        case 1:
                            sb.append(A3.a.c(parcel, D9));
                            break;
                        case 2:
                            sb.append(A3.a.H(parcel, D9));
                            break;
                        case 3:
                            sb.append(A3.a.B(parcel, D9));
                            break;
                        case 4:
                            sb.append(A3.a.z(parcel, D9));
                            break;
                        case 5:
                            sb.append(A3.a.a(parcel, D9));
                            break;
                        case 6:
                            sb.append(A3.a.x(parcel, D9));
                            break;
                        case 7:
                            java.lang.String q9 = A3.a.q(parcel, D9);
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.m.a(q9));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] g9 = A3.a.g(parcel, D9);
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.a(g9));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] g10 = A3.a.g(parcel, D9);
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.b(g10));
                            sb.append("\"");
                            break;
                        case 10:
                            android.os.Bundle f10 = A3.a.f(parcel, D9);
                            java.util.Set<java.lang.String> keySet = f10.keySet();
                            sb.append("{");
                            boolean z10 = true;
                            for (java.lang.String str3 : keySet) {
                                if (!z10) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(com.google.android.gms.common.util.m.a(f10.getString(str3)));
                                sb.append("\"");
                                z10 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            android.os.Parcel n9 = A3.a.n(parcel, D9);
                            n9.setDataPosition(0);
                            v(sb, field.T2(), n9);
                            break;
                        default:
                            throw new java.lang.IllegalStateException("Unknown field type out");
                    }
                }
                z9 = true;
            }
        }
        if (parcel.dataPosition() == M9) {
            sb.append('}');
            return;
        }
        throw new A3.a.C0007a("Overread allowed size end=" + M9, parcel);
    }

    private static final void w(java.lang.StringBuilder sb, int i9, java.lang.Object obj) {
        switch (i9) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.m.a(z3.AbstractC3519k.l(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.c.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.c.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                com.google.android.gms.common.util.n.a(sb, (java.util.HashMap) z3.AbstractC3519k.l(obj));
                return;
            case 11:
                throw new java.lang.IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new java.lang.IllegalArgumentException("Unknown type = " + i9);
        }
    }

    private static final void y(java.lang.StringBuilder sb, com.google.android.gms.common.server.response.FastJsonResponse.Field field, java.lang.Object obj) {
        if (!field.f16078c) {
            w(sb, field.f16077b, obj);
            return;
        }
        java.util.ArrayList arrayList = (java.util.ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            w(sb, field.f16077b, arrayList.get(i9));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final java.util.Map i() {
        com.google.android.gms.common.server.response.zan zanVar = this.f16090d;
        if (zanVar == null) {
            return null;
        }
        return zanVar.J2((java.lang.String) z3.AbstractC3519k.l(this.f16091e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final java.lang.Object m(java.lang.String str) {
        throw new java.lang.UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean o(java.lang.String str) {
        throw new java.lang.UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final android.os.Parcel r() {
        int i9 = this.f16092f;
        if (i9 == 0) {
            int a9 = A3.b.a(this.f16088b);
            this.f16093g = a9;
            A3.b.b(this.f16088b, a9);
            this.f16092f = 2;
        } else if (i9 == 1) {
            A3.b.b(this.f16088b, this.f16093g);
            this.f16092f = 2;
        }
        return this.f16088b;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final java.lang.String toString() {
        z3.AbstractC3519k.m(this.f16090d, "Cannot convert to JSON on client side.");
        android.os.Parcel r9 = r();
        r9.setDataPosition(0);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(100);
        v(sb, (java.util.Map) z3.AbstractC3519k.l(this.f16090d.J2((java.lang.String) z3.AbstractC3519k.l(this.f16091e))), r9);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16087a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.t(parcel, 2, r(), false);
        int i11 = this.f16089c;
        A3.b.u(parcel, 3, i11 != 0 ? i11 != 1 ? this.f16090d : this.f16090d : null, i9, false);
        A3.b.b(parcel, a9);
    }
}
