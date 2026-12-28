package a2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k extends android.os.AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6566a;

    /* renamed from: b, reason: collision with root package name */
    private final java.io.File f6567b;

    /* renamed from: c, reason: collision with root package name */
    private final a2.k.a f6568c;

    public interface a {
        void a(java.io.File file);
    }

    public k(java.lang.String uriStr, java.io.File destFile, a2.k.a onSuccess) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destFile, "destFile");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.f6566a = uriStr;
        this.f6567b = destFile;
        this.f6568c = onSuccess;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.lang.Boolean doInBackground(java.lang.String... args) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        try {
            java.net.URL url = new java.net.URL(this.f6566a);
            int contentLength = url.openConnection().getContentLength();
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(url.openStream());
            byte[] bArr = new byte[contentLength];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(new java.io.FileOutputStream(this.f6567b));
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
            dataOutputStream.close();
            return java.lang.Boolean.TRUE;
        } catch (java.lang.Exception unused) {
            return java.lang.Boolean.FALSE;
        }
    }

    protected void b(boolean z9) {
        if (z9) {
            this.f6568c.a(this.f6567b);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(java.lang.Object obj) {
        b(((java.lang.Boolean) obj).booleanValue());
    }
}
