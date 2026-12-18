package af;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f272b = -1;

    public c(FileInputStream fileInputStream) {
        if (fileInputStream instanceof BufferedInputStream) {
            this.f271a = fileInputStream;
        } else {
            this.f271a = new BufferedInputStream(fileInputStream);
        }
    }

    @Override // af.b
    public final void a(int i10) throws IOException {
        if (this.f272b != -1) {
            throw new IOException("Unread not possible");
        }
        this.f272b = i10;
    }

    @Override // af.b
    public final int read() {
        int i10 = this.f272b;
        if (i10 == -1) {
            return this.f271a.read();
        }
        this.f272b = -1;
        return i10;
    }

    @Override // af.b
    public final int read(byte[] bArr) {
        return this.f271a.read(bArr);
    }
}
