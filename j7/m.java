package j7;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m implements a7.f<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f12909a = new c();

    @Override // a7.f
    public final /* bridge */ /* synthetic */ boolean a(InputStream inputStream, a7.e eVar) {
        return true;
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(InputStream inputStream, int i10, int i11, a7.e eVar) throws IOException {
        InputStream inputStream2 = inputStream;
        AtomicReference<byte[]> atomicReference = w7.a.f17551a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        AtomicReference<byte[]> atomicReference2 = w7.a.f17551a;
        byte[] andSet = atomicReference2.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i12 = inputStream2.read(andSet);
            if (i12 < 0) {
                atomicReference2.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return this.f12909a.b(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i10, i11, eVar);
            }
            byteArrayOutputStream.write(andSet, 0, i12);
        }
    }
}
