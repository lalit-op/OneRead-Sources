package j7;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a7.f<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f12894a = new c();

    @Override // a7.f
    public final /* bridge */ /* synthetic */ boolean a(ByteBuffer byteBuffer, a7.e eVar) {
        return true;
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, a7.e eVar) {
        return this.f12894a.b(ImageDecoder.createSource(byteBuffer), i10, i11, eVar);
    }
}
