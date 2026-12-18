package j7;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class o implements a7.f<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.bitmap.a f12912a;

    public o(com.bumptech.glide.load.resource.bitmap.a aVar) {
        this.f12912a = aVar;
    }

    @Override // a7.f
    public final boolean a(ParcelFileDescriptor parcelFileDescriptor, a7.e eVar) {
        this.f12912a.getClass();
        return true;
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, a7.e eVar) {
        com.bumptech.glide.load.resource.bitmap.a aVar = this.f12912a;
        return aVar.a(new com.bumptech.glide.load.resource.bitmap.b.C0052b(parcelFileDescriptor, aVar.d, aVar.f5579c), i10, i11, eVar, com.bumptech.glide.load.resource.bitmap.a.f5575k);
    }
}
