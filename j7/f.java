package j7;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a7.f<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.bitmap.a f12893a;

    public f(com.bumptech.glide.load.resource.bitmap.a aVar) {
        this.f12893a = aVar;
    }

    @Override // a7.f
    public final boolean a(ByteBuffer byteBuffer, a7.e eVar) {
        this.f12893a.getClass();
        return true;
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, a7.e eVar) {
        AtomicReference<byte[]> atomicReference = w7.a.f17551a;
        w7.a.C0215a c0215a = new w7.a.C0215a(byteBuffer);
        com.bumptech.glide.load.resource.bitmap.a.C0051a c0051a = com.bumptech.glide.load.resource.bitmap.a.f5575k;
        com.bumptech.glide.load.resource.bitmap.a aVar = this.f12893a;
        return aVar.a(new com.bumptech.glide.load.resource.bitmap.b.a(aVar.f5579c, c0215a, aVar.d), i10, i11, eVar, c0051a);
    }
}
