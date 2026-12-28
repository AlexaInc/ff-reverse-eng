package com.vk.id.captcha.c.a;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.c.a.a$a, reason: collision with other inner class name */
    public static final class C0286a extends com.vk.id.captcha.c.a.a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.captcha.c.a.a.C0286a.C0287a f23056a = new com.vk.id.captcha.c.a.a.C0286a.C0287a(null);

        /* renamed from: b, reason: collision with root package name */
        public float f23057b;

        /* renamed from: c, reason: collision with root package name */
        public float f23058c;

        /* renamed from: d, reason: collision with root package name */
        public float f23059d;

        /* renamed from: e, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        private final java.lang.String f23060e;

        @kotlin.Metadata
        /* renamed from: com.vk.id.captcha.c.a.a$a$a, reason: collision with other inner class name */
        public static final class C0287a {
            private C0287a() {
            }

            @org.jetbrains.annotations.NotNull
            public final com.vk.id.captcha.c.a.a.C0286a a(@org.jetbrains.annotations.NotNull float[] fArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fArr, "");
                return new com.vk.id.captcha.c.a.a.C0286a(fArr[0], fArr[1], fArr[2]);
            }

            public /* synthetic */ C0287a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public C0286a(float f9, float f10, float f11) {
            super(null);
            this.f23057b = f9;
            this.f23058c = f10;
            this.f23059d = f11;
            this.f23060e = "accelerometer";
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final java.lang.String a() {
            return this.f23060e;
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final org.json.JSONObject b() {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("x", java.lang.Float.valueOf(this.f23057b));
            jSONObject.put("y", java.lang.Float.valueOf(this.f23058c));
            jSONObject.put("z", java.lang.Float.valueOf(this.f23059d));
            return jSONObject;
        }

        public final boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.captcha.c.a.a.C0286a)) {
                return false;
            }
            com.vk.id.captcha.c.a.a.C0286a c0286a = (com.vk.id.captcha.c.a.a.C0286a) obj;
            return java.lang.Float.compare(this.f23057b, c0286a.f23057b) == 0 && java.lang.Float.compare(this.f23058c, c0286a.f23058c) == 0 && java.lang.Float.compare(this.f23059d, c0286a.f23059d) == 0;
        }

        public final int hashCode() {
            return (((java.lang.Float.floatToIntBits(this.f23057b) * 31) + java.lang.Float.floatToIntBits(this.f23058c)) * 31) + java.lang.Float.floatToIntBits(this.f23059d);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String toString() {
            return "a(b=" + this.f23057b + ", c=" + this.f23058c + ", d=" + this.f23059d + ')';
        }
    }

    @kotlin.Metadata
    public static final class b extends com.vk.id.captcha.c.a.a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.captcha.c.a.a.b.C0288a f23061a = new com.vk.id.captcha.c.a.a.b.C0288a(null);

        /* renamed from: b, reason: collision with root package name */
        public float f23062b;

        /* renamed from: c, reason: collision with root package name */
        public float f23063c;

        /* renamed from: d, reason: collision with root package name */
        public float f23064d;

        /* renamed from: e, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        private final java.lang.String f23065e;

        @kotlin.Metadata
        /* renamed from: com.vk.id.captcha.c.a.a$b$a, reason: collision with other inner class name */
        public static final class C0288a {
            private C0288a() {
            }

            @org.jetbrains.annotations.NotNull
            public final com.vk.id.captcha.c.a.a.b a(@org.jetbrains.annotations.NotNull float[] fArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fArr, "");
                return new com.vk.id.captcha.c.a.a.b(fArr[0], fArr[1], fArr[2]);
            }

            public /* synthetic */ C0288a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b(float f9, float f10, float f11) {
            super(null);
            this.f23062b = f9;
            this.f23063c = f10;
            this.f23064d = f11;
            this.f23065e = "gyroscope";
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final java.lang.String a() {
            return this.f23065e;
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final org.json.JSONObject b() {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("x", java.lang.Float.valueOf(this.f23062b));
            jSONObject.put("y", java.lang.Float.valueOf(this.f23063c));
            jSONObject.put("z", java.lang.Float.valueOf(this.f23064d));
            return jSONObject;
        }

        public final boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.captcha.c.a.a.b)) {
                return false;
            }
            com.vk.id.captcha.c.a.a.b bVar = (com.vk.id.captcha.c.a.a.b) obj;
            return java.lang.Float.compare(this.f23062b, bVar.f23062b) == 0 && java.lang.Float.compare(this.f23063c, bVar.f23063c) == 0 && java.lang.Float.compare(this.f23064d, bVar.f23064d) == 0;
        }

        public final int hashCode() {
            return (((java.lang.Float.floatToIntBits(this.f23062b) * 31) + java.lang.Float.floatToIntBits(this.f23063c)) * 31) + java.lang.Float.floatToIntBits(this.f23064d);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String toString() {
            return "b(b=" + this.f23062b + ", c=" + this.f23063c + ", d=" + this.f23064d + ')';
        }
    }

    @kotlin.Metadata
    public static final class c extends com.vk.id.captcha.c.a.a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.captcha.c.a.a.c.C0289a f23066a = new com.vk.id.captcha.c.a.a.c.C0289a(null);

        /* renamed from: b, reason: collision with root package name */
        public float f23067b;

        /* renamed from: c, reason: collision with root package name */
        public float f23068c;

        /* renamed from: d, reason: collision with root package name */
        public float f23069d;

        /* renamed from: e, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        private final java.lang.String f23070e;

        @kotlin.Metadata
        /* renamed from: com.vk.id.captcha.c.a.a$c$a, reason: collision with other inner class name */
        public static final class C0289a {
            private C0289a() {
            }

            @org.jetbrains.annotations.NotNull
            public final com.vk.id.captcha.c.a.a.c a(@org.jetbrains.annotations.NotNull float[] fArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fArr, "");
                float f9 = fArr[0];
                return new com.vk.id.captcha.c.a.a.c(f9, f9, f9);
            }

            public /* synthetic */ C0289a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public c(float f9, float f10, float f11) {
            super(null);
            this.f23067b = f9;
            this.f23068c = f10;
            this.f23069d = f11;
            this.f23070e = "motion";
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final java.lang.String a() {
            return this.f23070e;
        }

        @Override // com.vk.id.captcha.c.a.a
        @org.jetbrains.annotations.NotNull
        public final org.json.JSONObject b() {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("alpha", java.lang.Float.valueOf(this.f23067b));
            jSONObject.put("beta", java.lang.Float.valueOf(this.f23068c));
            jSONObject.put("gamma", java.lang.Float.valueOf(this.f23069d));
            return jSONObject;
        }

        public final boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.captcha.c.a.a.c)) {
                return false;
            }
            com.vk.id.captcha.c.a.a.c cVar = (com.vk.id.captcha.c.a.a.c) obj;
            return java.lang.Float.compare(this.f23067b, cVar.f23067b) == 0 && java.lang.Float.compare(this.f23068c, cVar.f23068c) == 0 && java.lang.Float.compare(this.f23069d, cVar.f23069d) == 0;
        }

        public final int hashCode() {
            return (((java.lang.Float.floatToIntBits(this.f23067b) * 31) + java.lang.Float.floatToIntBits(this.f23068c)) * 31) + java.lang.Float.floatToIntBits(this.f23069d);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String toString() {
            return "c(a=" + this.f23067b + ", b=" + this.f23068c + ", c=" + this.f23069d + ')';
        }
    }

    private a() {
    }

    @org.jetbrains.annotations.NotNull
    public abstract java.lang.String a();

    @org.jetbrains.annotations.NotNull
    public abstract org.json.JSONObject b();

    public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
