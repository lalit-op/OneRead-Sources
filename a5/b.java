package a5;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.z0;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Map;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p3.a, q8.p.a, com.google.android.exoplayer2.h.a, ka.l.a, ka.l.b, ka.f, y8.l, zd.a.InterfaceC0246a, com.google.firebase.storage.q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f116a;

    public /* synthetic */ b(int i10) {
        this.f116a = i10;
    }

    @Override // ka.l.b
    public final void a(Object obj, ka.h hVar) {
    }

    @Override // ka.f
    public final void accept(Object obj) {
        ((com.google.android.exoplayer2.drm.c.a) obj).b();
    }

    @Override // p3.a, q8.p.a
    public final Object apply(Object obj) {
        switch (this.f116a) {
            case 0:
                return Boolean.valueOf(((d5.a) obj).F());
            case 1:
                return Integer.valueOf(((d5.e) obj).k());
            case 2:
                Cursor cursor = (Cursor) obj;
                g8.b bVar = q8.p.f15492f;
                return Long.valueOf(cursor.moveToNext() ? cursor.getLong(0) : 0L);
            default:
                Cursor cursor2 = (Cursor) obj;
                g8.b bVar2 = q8.p.f15492f;
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (cursor2.moveToNext()) {
                    byte[] blob = cursor2.getBlob(0);
                    arrayList.add(blob);
                    length += blob.length;
                }
                byte[] bArr = new byte[length];
                int length2 = 0;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    byte[] bArr2 = (byte[]) arrayList.get(i10);
                    System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                    length2 += bArr2.length;
                }
                return bArr;
        }
    }

    @Override // com.google.firebase.storage.q.a
    public final void b(Object obj, com.google.firebase.storage.n.a aVar) {
        ((com.google.firebase.storage.e) obj).a();
    }

    @Override // zd.a.InterfaceC0246a
    public final Object c(JsonReader jsonReader) {
        switch (this.f116a) {
            case 18:
                return zd.a.b(jsonReader);
            default:
                return zd.a.a(jsonReader);
        }
    }

    public final y8.h[] d() {
        return new y8.h[]{new h9.e(0)};
    }

    @Override // com.google.android.exoplayer2.h.a
    public final com.google.android.exoplayer2.h e(Bundle bundle) {
        v9.a.C0211a[] c0211aArr;
        switch (this.f116a) {
            case 6:
                return new n0.e(bundle.getLong(n0.e.a(0), -9223372036854775807L), bundle.getLong(n0.e.a(1), -9223372036854775807L), bundle.getLong(n0.e.a(2), -9223372036854775807L), bundle.getFloat(n0.e.a(3), -3.4028235E38f), bundle.getFloat(n0.e.a(4), -3.4028235E38f));
            case 15:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(v9.a.b(1));
                if (parcelableArrayList == null) {
                    c0211aArr = new v9.a.C0211a[0];
                } else {
                    v9.a.C0211a[] c0211aArr2 = new v9.a.C0211a[parcelableArrayList.size()];
                    for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                        c0211aArr2[i10] = (v9.a.C0211a) v9.a.C0211a.f17102h.e((Bundle) parcelableArrayList.get(i10));
                    }
                    c0211aArr = c0211aArr2;
                }
                return new v9.a(c0211aArr, bundle.getLong(v9.a.b(2), 0L), bundle.getLong(v9.a.b(3), -9223372036854775807L), bundle.getInt(v9.a.b(4)));
            case 16:
                Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
                bundle2.getClass();
                e0 e0Var = (e0) e0.f16566e.e(bundle2);
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                return intArray == null ? new ia.k.a(e0Var) : new ia.k.a(e0Var, Ints.G(intArray));
            default:
                return new la.p(bundle.getInt(la.p.a(0), 0), bundle.getInt(la.p.a(1), 0), bundle.getInt(la.p.a(2), 0), bundle.getFloat(la.p.a(3), 1.0f));
        }
    }

    @Override // y8.l
    public final y8.h[] f(Uri uri, Map map) {
        return d();
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((z0.c) obj).onSeekProcessed();
    }
}
