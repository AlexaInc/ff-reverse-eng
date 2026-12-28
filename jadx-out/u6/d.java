package u6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d implements u6.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30994a;

    public d() {
        this("UTF-8");
    }

    @Override // u6.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public java.lang.String a(java.io.InputStream inputStream) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.io.BufferedReader bufferedReader = null;
        try {
            java.io.BufferedReader bufferedReader2 = new java.io.BufferedReader(new java.io.InputStreamReader(inputStream, this.f30994a));
            while (true) {
                try {
                    java.lang.String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        bufferedReader2.close();
                        return sb.toString();
                    }
                    sb.append(readLine);
                } catch (java.lang.Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public d(java.lang.String str) {
        this.f30994a = str;
    }
}
