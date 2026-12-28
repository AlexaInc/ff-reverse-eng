package com.facebook.login;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11413b;

    /* renamed from: c, reason: collision with root package name */
    public static final z f11414c = new z("FACEBOOK", 0, "facebook");

    /* renamed from: d, reason: collision with root package name */
    public static final z f11415d = new z("INSTAGRAM", 1, "instagram");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ z[] f11416e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.a f11417f;

    /* renamed from: a, reason: collision with root package name */
    private final String f11418a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z a(String str) {
            for (z zVar : z.values()) {
                if (Intrinsics.a(zVar.toString(), str)) {
                    return zVar;
                }
            }
            return z.f11414c;
        }

        private a() {
        }
    }

    static {
        z[] a5 = a();
        f11416e = a5;
        f11417f = y7.b.a(a5);
        f11413b = new a(null);
    }

    private z(String str, int i5, String str2) {
        this.f11418a = str2;
    }

    private static final /* synthetic */ z[] a() {
        return new z[]{f11414c, f11415d};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f11416e.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f11418a;
    }
}
