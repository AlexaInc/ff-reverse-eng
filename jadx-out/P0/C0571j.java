package P0;

/* renamed from: P0.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0571j {

    /* renamed from: a, reason: collision with root package name */
    private final int f3257a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3258b;

    /* renamed from: c, reason: collision with root package name */
    private final android.app.Notification f3259c;

    public C0571j(int i9, android.app.Notification notification, int i10) {
        this.f3257a = i9;
        this.f3259c = notification;
        this.f3258b = i10;
    }

    public int a() {
        return this.f3258b;
    }

    public android.app.Notification b() {
        return this.f3259c;
    }

    public int c() {
        return this.f3257a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || P0.C0571j.class != obj.getClass()) {
            return false;
        }
        P0.C0571j c0571j = (P0.C0571j) obj;
        if (this.f3257a == c0571j.f3257a && this.f3258b == c0571j.f3258b) {
            return this.f3259c.equals(c0571j.f3259c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f3257a * 31) + this.f3258b) * 31) + this.f3259c.hashCode();
    }

    public java.lang.String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f3257a + ", mForegroundServiceType=" + this.f3258b + ", mNotification=" + this.f3259c + '}';
    }
}
