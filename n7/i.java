package n7;

import android.util.Log;
import c7.l;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements a7.f<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ImageHeaderParser> f14843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a7.f<ByteBuffer, c> f14844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.b f14845c;

    public i(List list, a aVar, d7.b bVar) {
        this.f14843a = list;
        this.f14844b = aVar;
        this.f14845c = bVar;
    }

    @Override // a7.f
    public final boolean a(InputStream inputStream, a7.e eVar) {
        InputStream inputStream2 = inputStream;
        if (!((Boolean) eVar.c(h.f14842b)).booleanValue()) {
            if (com.bumptech.glide.load.a.b(this.f14845c, inputStream2, this.f14843a) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    @Override // a7.f
    public final l<c> b(InputStream inputStream, int i10, int i11, a7.e eVar) {
        byte[] byteArray;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i12 = inputStream2.read(bArr);
                if (i12 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i12);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e4) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e4);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f14844b.b(ByteBuffer.wrap(byteArray), i10, i11, eVar);
    }
}
