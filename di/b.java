package di;

import ai.d;
import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T extends ai.d> extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f10415b;

    public b(j jVar, ZipParameters zipParameters, char[] cArr) {
        this.f10414a = jVar;
        this.f10415b = (T) b(zipParameters, cArr);
    }

    public void a() {
        this.f10414a.f10428c = true;
    }

    public abstract ai.d b(ZipParameters zipParameters, char[] cArr);

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10414a.getClass();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.f10414a.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        j jVar = this.f10414a;
        jVar.getClass();
        jVar.write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f10415b.b(i10, i11, bArr);
        this.f10414a.write(bArr, i10, i11);
    }
}
