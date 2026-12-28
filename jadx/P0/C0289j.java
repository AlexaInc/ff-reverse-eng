package P0;

import android.app.Notification;

/* renamed from: P0.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0289j {

    /* renamed from: a, reason: collision with root package name */
    private final int f1869a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1870b;

    /* renamed from: c, reason: collision with root package name */
    private final Notification f1871c;

    public C0289j(int i5, Notification notification, int i6) {
        this.f1869a = i5;
        this.f1871c = notification;
        this.f1870b = i6;
    }

    public int a() {
        return this.f1870b;
    }

    public Notification b() {
        return this.f1871c;
    }

    public int c() {
        return this.f1869a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0289j.class != obj.getClass()) {
            return false;
        }
        C0289j c0289j = (C0289j) obj;
        if (this.f1869a == c0289j.f1869a && this.f1870b == c0289j.f1870b) {
            return this.f1871c.equals(c0289j.f1871c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f1869a * 31) + this.f1870b) * 31) + this.f1871c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f1869a + ", mForegroundServiceType=" + this.f1870b + ", mNotification=" + this.f1871c + '}';
    }
}
