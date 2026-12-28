package androidx.security.crypto;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.content.SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    final android.content.SharedPreferences f11228a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.concurrent.CopyOnWriteArrayList f11229b = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f11230c;

    /* renamed from: d, reason: collision with root package name */
    final java.lang.String f11231d;

    /* renamed from: e, reason: collision with root package name */
    final Z4.a f11232e;

    /* renamed from: f, reason: collision with root package name */
    final Z4.e f11233f;

    /* renamed from: androidx.security.crypto.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0189a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11234a;

        static {
            int[] iArr = new int[androidx.security.crypto.a.c.values().length];
            f11234a = iArr;
            try {
                iArr[androidx.security.crypto.a.c.STRING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f11234a[androidx.security.crypto.a.c.INT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f11234a[androidx.security.crypto.a.c.LONG.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f11234a[androidx.security.crypto.a.c.FLOAT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f11234a[androidx.security.crypto.a.c.BOOLEAN.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f11234a[androidx.security.crypto.a.c.STRING_SET.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    private static final class b implements android.content.SharedPreferences.Editor {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.security.crypto.a f11235a;

        /* renamed from: b, reason: collision with root package name */
        private final android.content.SharedPreferences.Editor f11236b;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicBoolean f11238d = new java.util.concurrent.atomic.AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        private final java.util.List f11237c = new java.util.concurrent.CopyOnWriteArrayList();

        b(androidx.security.crypto.a aVar, android.content.SharedPreferences.Editor editor) {
            this.f11235a = aVar;
            this.f11236b = editor;
        }

        private void a() {
            if (this.f11238d.getAndSet(false)) {
                for (java.lang.String str : this.f11235a.getAll().keySet()) {
                    if (!this.f11237c.contains(str) && !this.f11235a.g(str)) {
                        this.f11236b.remove(this.f11235a.d(str));
                    }
                }
            }
        }

        private void b() {
            java.util.Iterator it = this.f11235a.f11229b.iterator();
            while (it.hasNext()) {
                android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) it.next();
                java.util.Iterator it2 = this.f11237c.iterator();
                while (it2.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f11235a, (java.lang.String) it2.next());
                }
            }
        }

        private void c(java.lang.String str, byte[] bArr) {
            if (this.f11235a.g(str)) {
                throw new java.lang.SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f11237c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                android.util.Pair e9 = this.f11235a.e(str, bArr);
                this.f11236b.putString((java.lang.String) e9.first, (java.lang.String) e9.second);
            } catch (java.security.GeneralSecurityException e10) {
                throw new java.lang.SecurityException("Could not encrypt data: " + e10.getMessage(), e10);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            a();
            this.f11236b.apply();
            b();
            this.f11237c.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor clear() {
            this.f11238d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            a();
            try {
                return this.f11236b.commit();
            } finally {
                b();
                this.f11237c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putBoolean(java.lang.String str, boolean z9) {
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(5);
            allocate.putInt(androidx.security.crypto.a.c.BOOLEAN.c());
            allocate.put(z9 ? (byte) 1 : (byte) 0);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putFloat(java.lang.String str, float f9) {
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(8);
            allocate.putInt(androidx.security.crypto.a.c.FLOAT.c());
            allocate.putFloat(f9);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putInt(java.lang.String str, int i9) {
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(8);
            allocate.putInt(androidx.security.crypto.a.c.INT.c());
            allocate.putInt(i9);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putLong(java.lang.String str, long j9) {
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(12);
            allocate.putInt(androidx.security.crypto.a.c.LONG.c());
            allocate.putLong(j9);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putString(java.lang.String str, java.lang.String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            int length = bytes.length;
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(length + 8);
            allocate.putInt(androidx.security.crypto.a.c.STRING.c());
            allocate.putInt(length);
            allocate.put(bytes);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor putStringSet(java.lang.String str, java.util.Set set) {
            if (set == null) {
                set = new y.b();
                set.add("__NULL__");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(set.size());
            int size = set.size() * 4;
            java.util.Iterator it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((java.lang.String) it.next()).getBytes(java.nio.charset.StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(size + 4);
            allocate.putInt(androidx.security.crypto.a.c.STRING_SET.c());
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                byte[] bArr = (byte[]) obj;
                allocate.putInt(bArr.length);
                allocate.put(bArr);
            }
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public android.content.SharedPreferences.Editor remove(java.lang.String str) {
            if (!this.f11235a.g(str)) {
                this.f11236b.remove(this.f11235a.d(str));
                this.f11237c.add(str);
                return this;
            }
            throw new java.lang.SecurityException(str + " is a reserved key for the encryption keyset.");
        }
    }

    private enum c {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);


        /* renamed from: a, reason: collision with root package name */
        private final int f11246a;

        c(int i9) {
            this.f11246a = i9;
        }

        public static androidx.security.crypto.a.c b(int i9) {
            if (i9 == 0) {
                return STRING;
            }
            if (i9 == 1) {
                return STRING_SET;
            }
            if (i9 == 2) {
                return INT;
            }
            if (i9 == 3) {
                return LONG;
            }
            if (i9 == 4) {
                return FLOAT;
            }
            if (i9 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int c() {
            return this.f11246a;
        }
    }

    public enum d {
        AES256_SIV("AES256_SIV");


        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f11249a;

        d(java.lang.String str) {
            this.f11249a = str;
        }

        Z4.l b() {
            return Z4.m.a(this.f11249a);
        }
    }

    public enum e {
        AES256_GCM("AES256_GCM");


        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f11252a;

        e(java.lang.String str) {
            this.f11252a = str;
        }

        Z4.l b() {
            return Z4.m.a(this.f11252a);
        }
    }

    a(java.lang.String str, java.lang.String str2, android.content.SharedPreferences sharedPreferences, Z4.a aVar, Z4.e eVar) {
        this.f11230c = str;
        this.f11228a = sharedPreferences;
        this.f11231d = str2;
        this.f11232e = aVar;
        this.f11233f = eVar;
    }

    public static android.content.SharedPreferences a(android.content.Context context, java.lang.String str, androidx.security.crypto.c cVar, androidx.security.crypto.a.d dVar, androidx.security.crypto.a.e eVar) {
        return b(str, cVar.a(), context, dVar, eVar);
    }

    public static android.content.SharedPreferences b(java.lang.String str, java.lang.String str2, android.content.Context context, androidx.security.crypto.a.d dVar, androidx.security.crypto.a.e eVar) {
        f5.b.a();
        a5.AbstractC0760a.b();
        android.content.Context applicationContext = context.getApplicationContext();
        Z4.n d9 = new g5.C2001a.b().l(dVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).m("android-keystore://" + str2).f().d();
        Z4.n d10 = new g5.C2001a.b().l(eVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).m("android-keystore://" + str2).f().d();
        return new androidx.security.crypto.a(str, str2, applicationContext.getSharedPreferences(str, 0), (Z4.a) d10.k(Z4.a.class), (Z4.e) d9.k(Z4.e.class));
    }

    private java.lang.Object f(java.lang.String str) {
        if (g(str)) {
            throw new java.lang.SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            java.lang.String d9 = d(str);
            java.lang.String string = this.f11228a.getString(d9, null);
            if (string == null) {
                return null;
            }
            byte[] a9 = m5.AbstractC2952e.a(string, 0);
            Z4.a aVar = this.f11232e;
            java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
            java.nio.ByteBuffer wrap = java.nio.ByteBuffer.wrap(aVar.b(a9, d9.getBytes(charset)));
            wrap.position(0);
            int i9 = wrap.getInt();
            androidx.security.crypto.a.c b9 = androidx.security.crypto.a.c.b(i9);
            if (b9 == null) {
                throw new java.lang.SecurityException("Unknown type ID for encrypted pref value: " + i9);
            }
            switch (androidx.security.crypto.a.C0189a.f11234a[b9.ordinal()]) {
                case 1:
                    int i10 = wrap.getInt();
                    java.nio.ByteBuffer slice = wrap.slice();
                    wrap.limit(i10);
                    java.lang.String charBuffer = charset.decode(slice).toString();
                    if (charBuffer.equals("__NULL__")) {
                        return null;
                    }
                    return charBuffer;
                case 2:
                    return java.lang.Integer.valueOf(wrap.getInt());
                case 3:
                    return java.lang.Long.valueOf(wrap.getLong());
                case 4:
                    return java.lang.Float.valueOf(wrap.getFloat());
                case 5:
                    return java.lang.Boolean.valueOf(wrap.get() != 0);
                case 6:
                    y.b bVar = new y.b();
                    while (wrap.hasRemaining()) {
                        int i11 = wrap.getInt();
                        java.nio.ByteBuffer slice2 = wrap.slice();
                        slice2.limit(i11);
                        wrap.position(wrap.position() + i11);
                        bVar.add(java.nio.charset.StandardCharsets.UTF_8.decode(slice2).toString());
                    }
                    if (bVar.size() == 1 && "__NULL__".equals(bVar.l(0))) {
                        return null;
                    }
                    return bVar;
                default:
                    throw new java.lang.SecurityException("Unhandled type for encrypted pref value: " + b9);
            }
        } catch (java.security.GeneralSecurityException e9) {
            throw new java.lang.SecurityException("Could not decrypt value. " + e9.getMessage(), e9);
        }
    }

    java.lang.String c(java.lang.String str) {
        try {
            java.lang.String str2 = new java.lang.String(this.f11233f.b(m5.AbstractC2952e.a(str, 0), this.f11230c.getBytes()), java.nio.charset.StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (java.security.GeneralSecurityException e9) {
            throw new java.lang.SecurityException("Could not decrypt key. " + e9.getMessage(), e9);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(java.lang.String str) {
        if (!g(str)) {
            return this.f11228a.contains(d(str));
        }
        throw new java.lang.SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    java.lang.String d(java.lang.String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return m5.AbstractC2952e.d(this.f11233f.a(str.getBytes(java.nio.charset.StandardCharsets.UTF_8), this.f11230c.getBytes()));
        } catch (java.security.GeneralSecurityException e9) {
            throw new java.lang.SecurityException("Could not encrypt key. " + e9.getMessage(), e9);
        }
    }

    android.util.Pair e(java.lang.String str, byte[] bArr) {
        java.lang.String d9 = d(str);
        return new android.util.Pair(d9, m5.AbstractC2952e.d(this.f11232e.a(bArr, d9.getBytes(java.nio.charset.StandardCharsets.UTF_8))));
    }

    @Override // android.content.SharedPreferences
    public android.content.SharedPreferences.Editor edit() {
        return new androidx.security.crypto.a.b(this, this.f11228a.edit());
    }

    boolean g(java.lang.String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    @Override // android.content.SharedPreferences
    public java.util.Map getAll() {
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.util.Map.Entry<java.lang.String, ?> entry : this.f11228a.getAll().entrySet()) {
            if (!g(entry.getKey())) {
                java.lang.String c9 = c(entry.getKey());
                hashMap.put(c9, f(c9));
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(java.lang.String str, boolean z9) {
        java.lang.Object f9 = f(str);
        return f9 instanceof java.lang.Boolean ? ((java.lang.Boolean) f9).booleanValue() : z9;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(java.lang.String str, float f9) {
        java.lang.Object f10 = f(str);
        return f10 instanceof java.lang.Float ? ((java.lang.Float) f10).floatValue() : f9;
    }

    @Override // android.content.SharedPreferences
    public int getInt(java.lang.String str, int i9) {
        java.lang.Object f9 = f(str);
        return f9 instanceof java.lang.Integer ? ((java.lang.Integer) f9).intValue() : i9;
    }

    @Override // android.content.SharedPreferences
    public long getLong(java.lang.String str, long j9) {
        java.lang.Object f9 = f(str);
        return f9 instanceof java.lang.Long ? ((java.lang.Long) f9).longValue() : j9;
    }

    @Override // android.content.SharedPreferences
    public java.lang.String getString(java.lang.String str, java.lang.String str2) {
        java.lang.Object f9 = f(str);
        return f9 instanceof java.lang.String ? (java.lang.String) f9 : str2;
    }

    @Override // android.content.SharedPreferences
    public java.util.Set getStringSet(java.lang.String str, java.util.Set set) {
        java.lang.Object f9 = f(str);
        java.util.Set bVar = f9 instanceof java.util.Set ? (java.util.Set) f9 : new y.b();
        return bVar.size() > 0 ? bVar : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11229b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11229b.remove(onSharedPreferenceChangeListener);
    }
}
