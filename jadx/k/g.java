package k;

import k.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends c {

    /* renamed from: a, reason: collision with root package name */
    private final String f19564a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19565b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f19566c;

    static final class b extends c.a {

        /* renamed from: a, reason: collision with root package name */
        private String f19567a;

        /* renamed from: b, reason: collision with root package name */
        private String f19568b;

        /* renamed from: c, reason: collision with root package name */
        private Boolean f19569c;

        b() {
        }

        @Override // k.c.a
        c a() {
            String str = "";
            if (this.f19567a == null) {
                str = " id";
            }
            if (this.f19568b == null) {
                str = str + " providerPackageName";
            }
            if (this.f19569c == null) {
                str = str + " limitAdTrackingEnabled";
            }
            if (str.isEmpty()) {
                return new g(this.f19567a, this.f19568b, this.f19569c.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k.c.a
        c.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null id");
            }
            this.f19567a = str;
            return this;
        }

        @Override // k.c.a
        c.a c(boolean z5) {
            this.f19569c = Boolean.valueOf(z5);
            return this;
        }

        @Override // k.c.a
        c.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null providerPackageName");
            }
            this.f19568b = str;
            return this;
        }
    }

    @Override // k.c
    public String b() {
        return this.f19564a;
    }

    @Override // k.c
    public String c() {
        return this.f19565b;
    }

    @Override // k.c
    public boolean d() {
        return this.f19566c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f19564a.equals(cVar.b()) && this.f19565b.equals(cVar.c()) && this.f19566c == cVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19564a.hashCode() ^ 1000003) * 1000003) ^ this.f19565b.hashCode()) * 1000003) ^ (this.f19566c ? 1231 : 1237);
    }

    public String toString() {
        return "AdvertisingIdInfo{id=" + this.f19564a + ", providerPackageName=" + this.f19565b + ", limitAdTrackingEnabled=" + this.f19566c + "}";
    }

    private g(String str, String str2, boolean z5) {
        this.f19564a = str;
        this.f19565b = str2;
        this.f19566c = z5;
    }
}
