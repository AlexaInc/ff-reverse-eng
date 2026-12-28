package androidx.security.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import g5.a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    final SharedPreferences f8262a;

    /* renamed from: b, reason: collision with root package name */
    final CopyOnWriteArrayList f8263b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    final String f8264c;

    /* renamed from: d, reason: collision with root package name */
    final String f8265d;

    /* renamed from: e, reason: collision with root package name */
    final Z4.a f8266e;

    /* renamed from: f, reason: collision with root package name */
    final Z4.e f8267f;

    /* renamed from: androidx.security.crypto.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0125a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8268a;

        static {
            int[] iArr = new int[c.values().length];
            f8268a = iArr;
            try {
                iArr[c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8268a[c.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8268a[c.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8268a[c.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8268a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8268a[c.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static final class b implements SharedPreferences.Editor {

        /* renamed from: a, reason: collision with root package name */
        private final a f8269a;

        /* renamed from: b, reason: collision with root package name */
        private final SharedPreferences.Editor f8270b;

        /* renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f8272d = new AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        private final List f8271c = new CopyOnWriteArrayList();

        b(a aVar, SharedPreferences.Editor editor) {
            this.f8269a = aVar;
            this.f8270b = editor;
        }

        private void a() {
            if (this.f8272d.getAndSet(false)) {
                for (String str : this.f8269a.getAll().keySet()) {
                    if (!this.f8271c.contains(str) && !this.f8269a.g(str)) {
                        this.f8270b.remove(this.f8269a.d(str));
                    }
                }
            }
        }

        private void b() {
            Iterator it = this.f8269a.f8263b.iterator();
            while (it.hasNext()) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
                Iterator it2 = this.f8271c.iterator();
                while (it2.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f8269a, (String) it2.next());
                }
            }
        }

        private void c(String str, byte[] bArr) {
            if (this.f8269a.g(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f8271c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair e5 = this.f8269a.e(str, bArr);
                this.f8270b.putString((String) e5.first, (String) e5.second);
            } catch (GeneralSecurityException e6) {
                throw new SecurityException("Could not encrypt data: " + e6.getMessage(), e6);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            a();
            this.f8270b.apply();
            b();
            this.f8271c.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f8272d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            a();
            try {
                return this.f8270b.commit();
            } finally {
                b();
                this.f8271c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z5) {
            ByteBuffer allocate = ByteBuffer.allocate(5);
            allocate.putInt(c.BOOLEAN.c());
            allocate.put(z5 ? (byte) 1 : (byte) 0);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f5) {
            ByteBuffer allocate = ByteBuffer.allocate(8);
            allocate.putInt(c.FLOAT.c());
            allocate.putFloat(f5);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i5) {
            ByteBuffer allocate = ByteBuffer.allocate(8);
            allocate.putInt(c.INT.c());
            allocate.putInt(i5);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j5) {
            ByteBuffer allocate = ByteBuffer.allocate(12);
            allocate.putInt(c.LONG.c());
            allocate.putLong(j5);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer allocate = ByteBuffer.allocate(length + 8);
            allocate.putInt(c.STRING.c());
            allocate.putInt(length);
            allocate.put(bytes);
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            if (set == null) {
                set = new y.b();
                set.add("__NULL__");
            }
            ArrayList arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer allocate = ByteBuffer.allocate(size + 4);
            allocate.putInt(c.STRING_SET.c());
            int size2 = arrayList.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList.get(i5);
                i5++;
                byte[] bArr = (byte[]) obj;
                allocate.putInt(bArr.length);
                allocate.put(bArr);
            }
            c(str, allocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            if (!this.f8269a.g(str)) {
                this.f8270b.remove(this.f8269a.d(str));
                this.f8271c.add(str);
                return this;
            }
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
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
        private final int f8280a;

        c(int i5) {
            this.f8280a = i5;
        }

        public static c b(int i5) {
            if (i5 == 0) {
                return STRING;
            }
            if (i5 == 1) {
                return STRING_SET;
            }
            if (i5 == 2) {
                return INT;
            }
            if (i5 == 3) {
                return LONG;
            }
            if (i5 == 4) {
                return FLOAT;
            }
            if (i5 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int c() {
            return this.f8280a;
        }
    }

    public enum d {
        AES256_SIV("AES256_SIV");


        /* renamed from: a, reason: collision with root package name */
        private final String f8283a;

        d(String str) {
            this.f8283a = str;
        }

        Z4.l b() {
            return Z4.m.a(this.f8283a);
        }
    }

    public enum e {
        AES256_GCM("AES256_GCM");


        /* renamed from: a, reason: collision with root package name */
        private final String f8286a;

        e(String str) {
            this.f8286a = str;
        }

        Z4.l b() {
            return Z4.m.a(this.f8286a);
        }
    }

    a(String str, String str2, SharedPreferences sharedPreferences, Z4.a aVar, Z4.e eVar) {
        this.f8264c = str;
        this.f8262a = sharedPreferences;
        this.f8265d = str2;
        this.f8266e = aVar;
        this.f8267f = eVar;
    }

    public static SharedPreferences a(Context context, String str, androidx.security.crypto.c cVar, d dVar, e eVar) {
        return b(str, cVar.a(), context, dVar, eVar);
    }

    public static SharedPreferences b(String str, String str2, Context context, d dVar, e eVar) {
        f5.b.a();
        a5.a.b();
        Context applicationContext = context.getApplicationContext();
        Z4.n d5 = new a.b().l(dVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).m("android-keystore://" + str2).f().d();
        Z4.n d6 = new a.b().l(eVar.b()).n(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).m("android-keystore://" + str2).f().d();
        return new a(str, str2, applicationContext.getSharedPreferences(str, 0), (Z4.a) d6.k(Z4.a.class), (Z4.e) d5.k(Z4.e.class));
    }

    private Object f(String str) {
        if (g(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String d5 = d(str);
            String string = this.f8262a.getString(d5, null);
            if (string == null) {
                return null;
            }
            byte[] a5 = m5.e.a(string, 0);
            Z4.a aVar = this.f8266e;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer wrap = ByteBuffer.wrap(aVar.b(a5, d5.getBytes(charset)));
            wrap.position(0);
            int i5 = wrap.getInt();
            c b5 = c.b(i5);
            if (b5 == null) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i5);
            }
            switch (C0125a.f8268a[b5.ordinal()]) {
                case 1:
                    int i6 = wrap.getInt();
                    ByteBuffer slice = wrap.slice();
                    wrap.limit(i6);
                    String charBuffer = charset.decode(slice).toString();
                    if (charBuffer.equals("__NULL__")) {
                        return null;
                    }
                    return charBuffer;
                case 2:
                    return Integer.valueOf(wrap.getInt());
                case 3:
                    return Long.valueOf(wrap.getLong());
                case 4:
                    return Float.valueOf(wrap.getFloat());
                case 5:
                    return Boolean.valueOf(wrap.get() != 0);
                case 6:
                    y.b bVar = new y.b();
                    while (wrap.hasRemaining()) {
                        int i7 = wrap.getInt();
                        ByteBuffer slice2 = wrap.slice();
                        slice2.limit(i7);
                        wrap.position(wrap.position() + i7);
                        bVar.add(StandardCharsets.UTF_8.decode(slice2).toString());
                    }
                    if (bVar.size() == 1 && "__NULL__".equals(bVar.l(0))) {
                        return null;
                    }
                    return bVar;
                default:
                    throw new SecurityException("Unhandled type for encrypted pref value: " + b5);
            }
        } catch (GeneralSecurityException e5) {
            throw new SecurityException("Could not decrypt value. " + e5.getMessage(), e5);
        }
    }

    String c(String str) {
        try {
            String str2 = new String(this.f8267f.b(m5.e.a(str, 0), this.f8264c.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e5) {
            throw new SecurityException("Could not decrypt key. " + e5.getMessage(), e5);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!g(str)) {
            return this.f8262a.contains(d(str));
        }
        throw new SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    String d(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return m5.e.d(this.f8267f.a(str.getBytes(StandardCharsets.UTF_8), this.f8264c.getBytes()));
        } catch (GeneralSecurityException e5) {
            throw new SecurityException("Could not encrypt key. " + e5.getMessage(), e5);
        }
    }

    Pair e(String str, byte[] bArr) {
        String d5 = d(str);
        return new Pair(d5, m5.e.d(this.f8266e.a(bArr, d5.getBytes(StandardCharsets.UTF_8))));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new b(this, this.f8262a.edit());
    }

    boolean g(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : this.f8262a.getAll().entrySet()) {
            if (!g(entry.getKey())) {
                String c5 = c(entry.getKey());
                hashMap.put(c5, f(c5));
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z5) {
        Object f5 = f(str);
        return f5 instanceof Boolean ? ((Boolean) f5).booleanValue() : z5;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f5) {
        Object f6 = f(str);
        return f6 instanceof Float ? ((Float) f6).floatValue() : f5;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i5) {
        Object f5 = f(str);
        return f5 instanceof Integer ? ((Integer) f5).intValue() : i5;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j5) {
        Object f5 = f(str);
        return f5 instanceof Long ? ((Long) f5).longValue() : j5;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object f5 = f(str);
        return f5 instanceof String ? (String) f5 : str2;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        Object f5 = f(str);
        Set bVar = f5 instanceof Set ? (Set) f5 : new y.b();
        return bVar.size() > 0 ? bVar : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f8263b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f8263b.remove(onSharedPreferenceChangeListener);
    }
}
