package n4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.c1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.o0;
import java.util.ArrayList;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p3.a, com.google.android.exoplayer2.h.a, ka.f, y8.l, p9.g.a, se.f.a, me.a.InterfaceC0164a, zd.a.InterfaceC0246a, com.google.firebase.storage.q.a, ka.l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14735a;

    public /* synthetic */ m(int i10) {
        this.f14735a = i10;
    }

    @Override // se.f.a
    public String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    @Override // ka.f
    public void accept(Object obj) {
        ((com.google.android.exoplayer2.drm.c.a) obj).a();
    }

    @Override // p3.a, q8.p.a
    public Object apply(Object obj) {
        switch (this.f14735a) {
            case 1:
                return ((d5.a) obj).g();
            default:
                return Long.valueOf(((d5.e) obj).T());
        }
    }

    @Override // com.google.firebase.storage.q.a
    public void b(Object obj, com.google.firebase.storage.n.a aVar) {
        ((com.google.firebase.storage.d) obj).a();
    }

    @Override // zd.a.InterfaceC0246a
    public Object c(JsonReader jsonReader) {
        return zd.a.b(jsonReader);
    }

    @Override // me.a.InterfaceC0164a
    public void d(me.b bVar) {
    }

    @Override // com.google.android.exoplayer2.h.a
    public com.google.android.exoplayer2.h e(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        switch (this.f14735a) {
            case 3:
                return new ExoPlaybackException(bundle);
            case 4:
                j0 j0Var = j0.G;
                j0.a aVar = new j0.a();
                if (bundle != null) {
                    ClassLoader classLoader = ka.b.class.getClassLoader();
                    int i10 = z.f13456a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(j0.c(0));
                j0 j0Var2 = j0.G;
                String str = j0Var2.f6173a;
                if (string == null) {
                    string = str;
                }
                aVar.f6196a = string;
                String string2 = bundle.getString(j0.c(1));
                if (string2 == null) {
                    string2 = j0Var2.f6174b;
                }
                aVar.f6197b = string2;
                String string3 = bundle.getString(j0.c(2));
                if (string3 == null) {
                    string3 = j0Var2.f6175c;
                }
                aVar.f6198c = string3;
                aVar.d = bundle.getInt(j0.c(3), j0Var2.d);
                aVar.f6199e = bundle.getInt(j0.c(4), j0Var2.f6176e);
                aVar.f6200f = bundle.getInt(j0.c(5), j0Var2.f6177f);
                aVar.f6201g = bundle.getInt(j0.c(6), j0Var2.f6178g);
                String string4 = bundle.getString(j0.c(7));
                if (string4 == null) {
                    string4 = j0Var2.f6180i;
                }
                aVar.f6202h = string4;
                k9.a aVar2 = (k9.a) bundle.getParcelable(j0.c(8));
                if (aVar2 == null) {
                    aVar2 = j0Var2.f6181j;
                }
                aVar.f6203i = aVar2;
                String string5 = bundle.getString(j0.c(9));
                if (string5 == null) {
                    string5 = j0Var2.f6182k;
                }
                aVar.f6204j = string5;
                String string6 = bundle.getString(j0.c(10));
                if (string6 == null) {
                    string6 = j0Var2.f6183l;
                }
                aVar.f6205k = string6;
                aVar.f6206l = bundle.getInt(j0.c(11), j0Var2.f6184m);
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                while (true) {
                    byte[] byteArray = bundle.getByteArray(j0.d(i11));
                    if (byteArray == null) {
                        aVar.f6207m = arrayList;
                        aVar.f6208n = (com.google.android.exoplayer2.drm.b) bundle.getParcelable(j0.c(13));
                        aVar.f6209o = bundle.getLong(j0.c(14), j0Var2.f6187p);
                        aVar.f6210p = bundle.getInt(j0.c(15), j0Var2.f6188q);
                        aVar.f6211q = bundle.getInt(j0.c(16), j0Var2.f6189r);
                        aVar.f6212r = bundle.getFloat(j0.c(17), j0Var2.f6190s);
                        aVar.f6213s = bundle.getInt(j0.c(18), j0Var2.t);
                        aVar.t = bundle.getFloat(j0.c(19), j0Var2.f6191u);
                        aVar.f6214u = bundle.getByteArray(j0.c(20));
                        aVar.f6215v = bundle.getInt(j0.c(21), j0Var2.f6193w);
                        aVar.f6216w = (la.b) ka.b.c(la.b.f13806f, bundle.getBundle(j0.c(22)));
                        aVar.x = bundle.getInt(j0.c(23), j0Var2.f6194y);
                        aVar.f6217y = bundle.getInt(j0.c(24), j0Var2.f6195z);
                        aVar.f6218z = bundle.getInt(j0.c(25), j0Var2.A);
                        aVar.A = bundle.getInt(j0.c(26), j0Var2.B);
                        aVar.B = bundle.getInt(j0.c(27), j0Var2.C);
                        aVar.C = bundle.getInt(j0.c(28), j0Var2.D);
                        aVar.D = bundle.getInt(j0.c(29), j0Var2.E);
                        return new j0(aVar);
                    }
                    arrayList.add(byteArray);
                    i11++;
                }
                break;
            case 5:
                o0.a aVar3 = new o0.a();
                aVar3.f6441a = bundle.getCharSequence(o0.a(0));
                aVar3.f6442b = bundle.getCharSequence(o0.a(1));
                aVar3.f6443c = bundle.getCharSequence(o0.a(2));
                aVar3.d = bundle.getCharSequence(o0.a(3));
                aVar3.f6444e = bundle.getCharSequence(o0.a(4));
                aVar3.f6445f = bundle.getCharSequence(o0.a(5));
                aVar3.f6446g = bundle.getCharSequence(o0.a(6));
                aVar3.f6447h = (Uri) bundle.getParcelable(o0.a(7));
                byte[] byteArray2 = bundle.getByteArray(o0.a(10));
                Integer numValueOf = bundle.containsKey(o0.a(29)) ? Integer.valueOf(bundle.getInt(o0.a(29))) : null;
                aVar3.f6450k = byteArray2 != null ? (byte[]) byteArray2.clone() : null;
                aVar3.f6451l = numValueOf;
                aVar3.f6452m = (Uri) bundle.getParcelable(o0.a(11));
                aVar3.x = bundle.getCharSequence(o0.a(22));
                aVar3.f6462y = bundle.getCharSequence(o0.a(23));
                aVar3.f6463z = bundle.getCharSequence(o0.a(24));
                aVar3.C = bundle.getCharSequence(o0.a(27));
                aVar3.D = bundle.getCharSequence(o0.a(28));
                aVar3.E = bundle.getCharSequence(o0.a(30));
                aVar3.F = bundle.getBundle(o0.a(1000));
                boolean zContainsKey = bundle.containsKey(o0.a(8));
                a0 a0Var = c1.f5946a;
                if (zContainsKey && (bundle3 = bundle.getBundle(o0.a(8))) != null) {
                    aVar3.f6448i = (c1) a0Var.e(bundle3);
                }
                if (bundle.containsKey(o0.a(9)) && (bundle2 = bundle.getBundle(o0.a(9))) != null) {
                    aVar3.f6449j = (c1) a0Var.e(bundle2);
                }
                if (bundle.containsKey(o0.a(12))) {
                    aVar3.f6453n = Integer.valueOf(bundle.getInt(o0.a(12)));
                }
                if (bundle.containsKey(o0.a(13))) {
                    aVar3.f6454o = Integer.valueOf(bundle.getInt(o0.a(13)));
                }
                if (bundle.containsKey(o0.a(14))) {
                    aVar3.f6455p = Integer.valueOf(bundle.getInt(o0.a(14)));
                }
                if (bundle.containsKey(o0.a(15))) {
                    aVar3.f6456q = Boolean.valueOf(bundle.getBoolean(o0.a(15)));
                }
                if (bundle.containsKey(o0.a(16))) {
                    aVar3.f6457r = Integer.valueOf(bundle.getInt(o0.a(16)));
                }
                if (bundle.containsKey(o0.a(17))) {
                    aVar3.f6458s = Integer.valueOf(bundle.getInt(o0.a(17)));
                }
                if (bundle.containsKey(o0.a(18))) {
                    aVar3.t = Integer.valueOf(bundle.getInt(o0.a(18)));
                }
                if (bundle.containsKey(o0.a(19))) {
                    aVar3.f6459u = Integer.valueOf(bundle.getInt(o0.a(19)));
                }
                if (bundle.containsKey(o0.a(20))) {
                    aVar3.f6460v = Integer.valueOf(bundle.getInt(o0.a(20)));
                }
                if (bundle.containsKey(o0.a(21))) {
                    aVar3.f6461w = Integer.valueOf(bundle.getInt(o0.a(21)));
                }
                if (bundle.containsKey(o0.a(25))) {
                    aVar3.A = Integer.valueOf(bundle.getInt(o0.a(25)));
                }
                if (bundle.containsKey(o0.a(26))) {
                    aVar3.B = Integer.valueOf(bundle.getInt(o0.a(26)));
                }
                return new o0(aVar3);
            case 7:
                ka.a.c(bundle.getInt(i1.a(0), -1) == 2);
                int i12 = bundle.getInt(i1.a(1), 5);
                float f10 = bundle.getFloat(i1.a(2), -1.0f);
                return f10 == -1.0f ? new i1(i12) : new i1(i12, f10);
            case 8:
                int i13 = bundle.getInt(l1.b.g(0), 0);
                long j10 = bundle.getLong(l1.b.g(1), -9223372036854775807L);
                long j11 = bundle.getLong(l1.b.g(2), 0L);
                boolean z10 = bundle.getBoolean(l1.b.g(3));
                Bundle bundle4 = bundle.getBundle(l1.b.g(4));
                v9.a aVar4 = bundle4 != null ? (v9.a) v9.a.f17096i.e(bundle4) : v9.a.f17094g;
                l1.b bVar = new l1.b();
                bVar.h(null, null, i13, j10, j11, aVar4, z10);
                return bVar;
            case 15:
                long j12 = bundle.getLong(v9.a.C0211a.b(0));
                int i14 = bundle.getInt(v9.a.C0211a.b(1), -1);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(v9.a.C0211a.b(2));
                int[] intArray = bundle.getIntArray(v9.a.C0211a.b(3));
                long[] longArray = bundle.getLongArray(v9.a.C0211a.b(4));
                long j13 = bundle.getLong(v9.a.C0211a.b(5));
                boolean z11 = bundle.getBoolean(v9.a.C0211a.b(6));
                int[] iArr = intArray == null ? new int[0] : intArray;
                Uri[] uriArr = new Uri[0];
                if (parcelableArrayList != null) {
                    uriArr = (Uri[]) parcelableArrayList.toArray(uriArr);
                }
                return new v9.a.C0211a(j12, i14, iArr, uriArr, longArray == null ? new long[0] : longArray, j13, z11);
            default:
                ia.l lVar = ia.l.f12554z;
                return new ia.l(new ia.l.a(bundle));
        }
    }

    @Override // y8.l
    public y8.h[] f(Uri uri, Map map) {
        return g();
    }

    public y8.h[] g() {
        return new y8.h[]{new i9.a()};
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        switch (this.f14735a) {
            case 0:
                ((u8.b) obj).x();
                break;
            default:
                u8.b bVar = (u8.b) obj;
                bVar.u();
                bVar.A();
                break;
        }
    }
}
