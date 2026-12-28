package c3;

import android.content.Context;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c extends h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f9368a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1979a f9369b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1979a f9370c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9371d;

    c(Context context, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f9368a = context;
        if (interfaceC1979a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f9369b = interfaceC1979a;
        if (interfaceC1979a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f9370c = interfaceC1979a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f9371d = str;
    }

    @Override // c3.h
    public Context b() {
        return this.f9368a;
    }

    @Override // c3.h
    public String c() {
        return this.f9371d;
    }

    @Override // c3.h
    public InterfaceC1979a d() {
        return this.f9370c;
    }

    @Override // c3.h
    public InterfaceC1979a e() {
        return this.f9369b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f9368a.equals(hVar.b()) && this.f9369b.equals(hVar.e()) && this.f9370c.equals(hVar.d()) && this.f9371d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f9368a.hashCode() ^ 1000003) * 1000003) ^ this.f9369b.hashCode()) * 1000003) ^ this.f9370c.hashCode()) * 1000003) ^ this.f9371d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f9368a + ", wallClock=" + this.f9369b + ", monotonicClock=" + this.f9370c + ", backendName=" + this.f9371d + "}";
    }
}
