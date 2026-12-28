package com.google.android.gms.common.server.response;

import A3.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.m;
import com.google.android.gms.common.util.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final int f13004a;

    /* renamed from: b, reason: collision with root package name */
    private final Parcel f13005b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13006c = 2;

    /* renamed from: d, reason: collision with root package name */
    private final zan f13007d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13008e;

    /* renamed from: f, reason: collision with root package name */
    private int f13009f;

    /* renamed from: g, reason: collision with root package name */
    private int f13010g;

    SafeParcelResponse(int i5, Parcel parcel, zan zanVar) {
        this.f13004a = i5;
        this.f13005b = (Parcel) AbstractC2546k.l(parcel);
        this.f13007d = zanVar;
        this.f13008e = zanVar == null ? null : zanVar.I2();
        this.f13009f = 2;
    }

    private final void v(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).O2(), entry);
        }
        sb.append('{');
        int M5 = A3.a.M(parcel);
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(A3.a.w(D5));
            if (entry2 != null) {
                if (z5) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.V2()) {
                    int i5 = field.f12996d;
                    switch (i5) {
                        case 0:
                            y(sb, field, FastJsonResponse.p(field, Integer.valueOf(A3.a.F(parcel, D5))));
                            break;
                        case 1:
                            y(sb, field, FastJsonResponse.p(field, A3.a.c(parcel, D5)));
                            break;
                        case 2:
                            y(sb, field, FastJsonResponse.p(field, Long.valueOf(A3.a.H(parcel, D5))));
                            break;
                        case 3:
                            y(sb, field, FastJsonResponse.p(field, Float.valueOf(A3.a.B(parcel, D5))));
                            break;
                        case 4:
                            y(sb, field, FastJsonResponse.p(field, Double.valueOf(A3.a.z(parcel, D5))));
                            break;
                        case 5:
                            y(sb, field, FastJsonResponse.p(field, A3.a.a(parcel, D5)));
                            break;
                        case 6:
                            y(sb, field, FastJsonResponse.p(field, Boolean.valueOf(A3.a.x(parcel, D5))));
                            break;
                        case 7:
                            y(sb, field, FastJsonResponse.p(field, A3.a.q(parcel, D5)));
                            break;
                        case 8:
                        case 9:
                            y(sb, field, FastJsonResponse.p(field, A3.a.g(parcel, D5)));
                            break;
                        case 10:
                            Bundle f5 = A3.a.f(parcel, D5);
                            HashMap hashMap = new HashMap();
                            for (String str2 : f5.keySet()) {
                                hashMap.put(str2, (String) AbstractC2546k.l(f5.getString(str2)));
                            }
                            y(sb, field, FastJsonResponse.p(field, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i5);
                    }
                } else if (field.f12997e) {
                    sb.append("[");
                    switch (field.f12996d) {
                        case 0:
                            com.google.android.gms.common.util.b.e(sb, A3.a.k(parcel, D5));
                            break;
                        case 1:
                            com.google.android.gms.common.util.b.g(sb, A3.a.d(parcel, D5));
                            break;
                        case 2:
                            com.google.android.gms.common.util.b.f(sb, A3.a.m(parcel, D5));
                            break;
                        case 3:
                            com.google.android.gms.common.util.b.d(sb, A3.a.j(parcel, D5));
                            break;
                        case 4:
                            com.google.android.gms.common.util.b.c(sb, A3.a.i(parcel, D5));
                            break;
                        case 5:
                            com.google.android.gms.common.util.b.g(sb, A3.a.b(parcel, D5));
                            break;
                        case 6:
                            com.google.android.gms.common.util.b.h(sb, A3.a.e(parcel, D5));
                            break;
                        case 7:
                            com.google.android.gms.common.util.b.i(sb, A3.a.r(parcel, D5));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] o5 = A3.a.o(parcel, D5);
                            int length = o5.length;
                            for (int i6 = 0; i6 < length; i6++) {
                                if (i6 > 0) {
                                    sb.append(",");
                                }
                                o5[i6].setDataPosition(0);
                                v(sb, field.T2(), o5[i6]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f12996d) {
                        case 0:
                            sb.append(A3.a.F(parcel, D5));
                            break;
                        case 1:
                            sb.append(A3.a.c(parcel, D5));
                            break;
                        case 2:
                            sb.append(A3.a.H(parcel, D5));
                            break;
                        case 3:
                            sb.append(A3.a.B(parcel, D5));
                            break;
                        case 4:
                            sb.append(A3.a.z(parcel, D5));
                            break;
                        case 5:
                            sb.append(A3.a.a(parcel, D5));
                            break;
                        case 6:
                            sb.append(A3.a.x(parcel, D5));
                            break;
                        case 7:
                            String q5 = A3.a.q(parcel, D5);
                            sb.append("\"");
                            sb.append(m.a(q5));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] g5 = A3.a.g(parcel, D5);
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.a(g5));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] g6 = A3.a.g(parcel, D5);
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.b(g6));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle f6 = A3.a.f(parcel, D5);
                            Set<String> keySet = f6.keySet();
                            sb.append("{");
                            boolean z6 = true;
                            for (String str3 : keySet) {
                                if (!z6) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(m.a(f6.getString(str3)));
                                sb.append("\"");
                                z6 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel n5 = A3.a.n(parcel, D5);
                            n5.setDataPosition(0);
                            v(sb, field.T2(), n5);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z5 = true;
            }
        }
        if (parcel.dataPosition() == M5) {
            sb.append('}');
            return;
        }
        throw new a.C0007a("Overread allowed size end=" + M5, parcel);
    }

    private static final void w(StringBuilder sb, int i5, Object obj) {
        switch (i5) {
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
                sb.append(m.a(AbstractC2546k.l(obj).toString()));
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
                n.a(sb, (HashMap) AbstractC2546k.l(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i5);
        }
    }

    private static final void y(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.f12995c) {
            w(sb, field.f12994b, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 != 0) {
                sb.append(",");
            }
            w(sb, field.f12994b, arrayList.get(i5));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map i() {
        zan zanVar = this.f13007d;
        if (zanVar == null) {
            return null;
        }
        return zanVar.J2((String) AbstractC2546k.l(this.f13008e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object m(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean o(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel r() {
        int i5 = this.f13009f;
        if (i5 == 0) {
            int a5 = A3.b.a(this.f13005b);
            this.f13010g = a5;
            A3.b.b(this.f13005b, a5);
            this.f13009f = 2;
        } else if (i5 == 1) {
            A3.b.b(this.f13005b, this.f13010g);
            this.f13009f = 2;
        }
        return this.f13005b;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        AbstractC2546k.m(this.f13007d, "Cannot convert to JSON on client side.");
        Parcel r5 = r();
        r5.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        v(sb, (Map) AbstractC2546k.l(this.f13007d.J2((String) AbstractC2546k.l(this.f13008e))), r5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f13004a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.t(parcel, 2, r(), false);
        int i7 = this.f13006c;
        A3.b.u(parcel, 3, i7 != 0 ? i7 != 1 ? this.f13007d : this.f13007d : null, i5, false);
        A3.b.b(parcel, a5);
    }
}
