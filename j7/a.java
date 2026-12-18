package j7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class a<DataType> implements a7.f<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7.f<DataType, Bitmap> f12885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f12886b;

    public a(Resources resources, a7.f<DataType, Bitmap> fVar) {
        this.f12886b = resources;
        this.f12885a = fVar;
    }

    @Override // a7.f
    public final boolean a(DataType datatype, a7.e eVar) {
        return this.f12885a.a(datatype, eVar);
    }

    @Override // a7.f
    public final c7.l<BitmapDrawable> b(DataType datatype, int i10, int i11, a7.e eVar) {
        c7.l<Bitmap> lVarB = this.f12885a.b(datatype, i10, i11, eVar);
        if (lVarB == null) {
            return null;
        }
        return new n(this.f12886b, lVarB);
    }
}
