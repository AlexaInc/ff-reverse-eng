package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class l extends j$.time.format.m {
    @Override // j$.time.format.m
    public final j$.time.format.m d(java.lang.String str, java.lang.String str2, j$.time.format.m mVar) {
        return new j$.time.format.l(str, str2, mVar);
    }

    @Override // j$.time.format.m
    public final boolean b(char c9, char c10) {
        return j$.time.format.v.b(c9, c10);
    }

    @Override // j$.time.format.m
    public final boolean e(java.lang.CharSequence charSequence, int i9, int i10) {
        int length = this.f25108a.length();
        if (length > i10 - i9) {
            return false;
        }
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i9 + 1;
            if (!j$.time.format.v.b(this.f25108a.charAt(i11), charSequence.charAt(i9))) {
                return false;
            }
            i9 = i14;
            length = i12;
            i11 = i13;
        }
    }
}
