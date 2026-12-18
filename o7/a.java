package o7;

import a7.e;
import android.graphics.Bitmap;
import c7.l;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f14990a = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14991b = 100;

    @Override // o7.b
    public final l<byte[]> i(l<Bitmap> lVar, e eVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        lVar.get().compress(this.f14990a, this.f14991b, byteArrayOutputStream);
        lVar.b();
        return new k7.b(byteArrayOutputStream.toByteArray());
    }
}
