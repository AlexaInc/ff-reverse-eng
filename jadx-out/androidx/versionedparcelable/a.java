package androidx.versionedparcelable;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final y.C3465a f11542a;

    /* renamed from: b, reason: collision with root package name */
    protected final y.C3465a f11543b;

    /* renamed from: c, reason: collision with root package name */
    protected final y.C3465a f11544c;

    public a(y.C3465a c3465a, y.C3465a c3465a2, y.C3465a c3465a3) {
        this.f11542a = c3465a;
        this.f11543b = c3465a2;
        this.f11544c = c3465a3;
    }

    private void N(L0.a aVar) {
        try {
            I(c(aVar.getClass()).getName());
        } catch (java.lang.ClassNotFoundException e9) {
            throw new java.lang.RuntimeException(aVar.getClass().getSimpleName() + " does not have a Parcelizer", e9);
        }
    }

    private java.lang.Class c(java.lang.Class cls) {
        java.lang.Class cls2 = (java.lang.Class) this.f11544c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        java.lang.Class<?> cls3 = java.lang.Class.forName(java.lang.String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f11544c.put(cls.getName(), cls3);
        return cls3;
    }

    private java.lang.reflect.Method d(java.lang.String str) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) this.f11542a.get(str);
        if (method != null) {
            return method;
        }
        java.lang.System.currentTimeMillis();
        java.lang.reflect.Method declaredMethod = java.lang.Class.forName(str, true, androidx.versionedparcelable.a.class.getClassLoader()).getDeclaredMethod("read", androidx.versionedparcelable.a.class);
        this.f11542a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private java.lang.reflect.Method e(java.lang.Class cls) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) this.f11543b.get(cls.getName());
        if (method != null) {
            return method;
        }
        java.lang.Class c9 = c(cls);
        java.lang.System.currentTimeMillis();
        java.lang.reflect.Method declaredMethod = c9.getDeclaredMethod("write", cls, androidx.versionedparcelable.a.class);
        this.f11543b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    protected abstract void A(byte[] bArr);

    public void B(byte[] bArr, int i9) {
        w(i9);
        A(bArr);
    }

    protected abstract void C(java.lang.CharSequence charSequence);

    public void D(java.lang.CharSequence charSequence, int i9) {
        w(i9);
        C(charSequence);
    }

    protected abstract void E(int i9);

    public void F(int i9, int i10) {
        w(i10);
        E(i9);
    }

    protected abstract void G(android.os.Parcelable parcelable);

    public void H(android.os.Parcelable parcelable, int i9) {
        w(i9);
        G(parcelable);
    }

    protected abstract void I(java.lang.String str);

    public void J(java.lang.String str, int i9) {
        w(i9);
        I(str);
    }

    protected void K(L0.a aVar, androidx.versionedparcelable.a aVar2) {
        try {
            e(aVar.getClass()).invoke(null, aVar, aVar2);
        } catch (java.lang.ClassNotFoundException e9) {
            throw new java.lang.RuntimeException("VersionedParcel encountered ClassNotFoundException", e9);
        } catch (java.lang.IllegalAccessException e10) {
            throw new java.lang.RuntimeException("VersionedParcel encountered IllegalAccessException", e10);
        } catch (java.lang.NoSuchMethodException e11) {
            throw new java.lang.RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
        } catch (java.lang.reflect.InvocationTargetException e12) {
            if (!(e12.getCause() instanceof java.lang.RuntimeException)) {
                throw new java.lang.RuntimeException("VersionedParcel encountered InvocationTargetException", e12);
            }
            throw ((java.lang.RuntimeException) e12.getCause());
        }
    }

    protected void L(L0.a aVar) {
        if (aVar == null) {
            I(null);
            return;
        }
        N(aVar);
        androidx.versionedparcelable.a b9 = b();
        K(aVar, b9);
        b9.a();
    }

    public void M(L0.a aVar, int i9) {
        w(i9);
        L(aVar);
    }

    protected abstract void a();

    protected abstract androidx.versionedparcelable.a b();

    public boolean f() {
        return false;
    }

    protected abstract boolean g();

    public boolean h(boolean z9, int i9) {
        return !m(i9) ? z9 : g();
    }

    protected abstract byte[] i();

    public byte[] j(byte[] bArr, int i9) {
        return !m(i9) ? bArr : i();
    }

    protected abstract java.lang.CharSequence k();

    public java.lang.CharSequence l(java.lang.CharSequence charSequence, int i9) {
        return !m(i9) ? charSequence : k();
    }

    protected abstract boolean m(int i9);

    protected L0.a n(java.lang.String str, androidx.versionedparcelable.a aVar) {
        try {
            return (L0.a) d(str).invoke(null, aVar);
        } catch (java.lang.ClassNotFoundException e9) {
            throw new java.lang.RuntimeException("VersionedParcel encountered ClassNotFoundException", e9);
        } catch (java.lang.IllegalAccessException e10) {
            throw new java.lang.RuntimeException("VersionedParcel encountered IllegalAccessException", e10);
        } catch (java.lang.NoSuchMethodException e11) {
            throw new java.lang.RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
        } catch (java.lang.reflect.InvocationTargetException e12) {
            if (e12.getCause() instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) e12.getCause());
            }
            throw new java.lang.RuntimeException("VersionedParcel encountered InvocationTargetException", e12);
        }
    }

    protected abstract int o();

    public int p(int i9, int i10) {
        return !m(i10) ? i9 : o();
    }

    protected abstract android.os.Parcelable q();

    public android.os.Parcelable r(android.os.Parcelable parcelable, int i9) {
        return !m(i9) ? parcelable : q();
    }

    protected abstract java.lang.String s();

    public java.lang.String t(java.lang.String str, int i9) {
        return !m(i9) ? str : s();
    }

    protected L0.a u() {
        java.lang.String s9 = s();
        if (s9 == null) {
            return null;
        }
        return n(s9, b());
    }

    public L0.a v(L0.a aVar, int i9) {
        return !m(i9) ? aVar : u();
    }

    protected abstract void w(int i9);

    public void x(boolean z9, boolean z10) {
    }

    protected abstract void y(boolean z9);

    public void z(boolean z9, int i9) {
        w(i9);
        y(z9);
    }
}
