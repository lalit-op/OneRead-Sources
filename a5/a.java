package a5;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.JsonReader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.n0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import h9.c0;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u9.e0;
import u9.f0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p3.a, q8.p.a, com.google.android.exoplayer2.h.a, com.google.android.exoplayer2.drm.d.b, y8.l, qd.g, zd.a.InterfaceC0246a, zb.f, qd.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f115a;

    public /* synthetic */ a(int i10) {
        this.f115a = i10;
    }

    @Override // qd.g
    public List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // p3.a, q8.p.a
    public Object apply(Object obj) {
        switch (this.f115a) {
            case 2:
                g8.b bVar = q8.p.f15492f;
                throw new SynchronizationException("Timed out while trying to open db.", (Throwable) obj);
            default:
                return Boolean.valueOf(((Cursor) obj).moveToNext());
        }
    }

    public y8.h[] b() {
        return new y8.h[]{new c0()};
    }

    @Override // zd.a.InterfaceC0246a
    public Object c(JsonReader jsonReader) throws IOException {
        switch (this.f115a) {
            case 13:
                ie.d dVar = zd.a.f19951a;
                jsonReader.beginObject();
                String strNextString = null;
                byte[] bArrDecode = null;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    if (strNextName.equals("filename")) {
                        strNextString = jsonReader.nextString();
                        if (strNextString == null) {
                            throw new NullPointerException("Null filename");
                        }
                    } else if (strNextName.equals("contents")) {
                        bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            throw new NullPointerException("Null contents");
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                String strConcat = strNextString == null ? " filename" : "";
                if (bArrDecode == null) {
                    strConcat = strConcat.concat(" contents");
                }
                if (strConcat.isEmpty()) {
                    return new yd.g(strNextString, bArrDecode);
                }
                throw new IllegalStateException("Missing required properties:".concat(strConcat));
            default:
                return zd.a.a(jsonReader);
        }
    }

    @Override // com.google.android.exoplayer2.h.a
    public com.google.android.exoplayer2.h e(Bundle bundle) {
        boolean z10 = true;
        switch (this.f115a) {
            case 4:
                n0.b.a aVar = new n0.b.a();
                long j10 = bundle.getLong(n0.b.a(0), 0L);
                ka.a.c(j10 >= 0);
                aVar.f6360a = j10;
                long j11 = bundle.getLong(n0.b.a(1), Long.MIN_VALUE);
                if (j11 != Long.MIN_VALUE && j11 < 0) {
                    z10 = false;
                }
                ka.a.c(z10);
                aVar.f6361b = j11;
                aVar.f6362c = bundle.getBoolean(n0.b.a(2), false);
                aVar.d = bundle.getBoolean(n0.b.a(3), false);
                aVar.f6363e = bundle.getBoolean(n0.b.a(4), false);
                return new n0.c(aVar);
            case 5:
                return new PlaybackException(bundle);
            case 6:
                ka.a.c(bundle.getInt(k1.a(0), -1) == 3);
                return bundle.getBoolean(k1.a(1), false) ? new k1(bundle.getBoolean(k1.a(2), false)) : new k1();
            case 7:
            case 8:
            case 9:
            default:
                b bVar = ia.k.a.f12551c;
                ia.k kVar = ia.k.f12548b;
                List listB = ka.b.b(bVar, bundle.getParcelableArrayList(Integer.toString(0, 36)), ImmutableList.of());
                ImmutableMap.b bVar2 = new ImmutableMap.b(4);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    ia.k.a aVar2 = (ia.k.a) listB.get(i10);
                    bVar2.b(aVar2.f12552a, aVar2);
                }
                return new ia.k(bVar2.a());
            case 10:
                a0 a0Var = e0.f16566e;
                f0 f0Var = f0.d;
                return new f0((e0[]) ka.b.b(a0Var, bundle.getParcelableArrayList(Integer.toString(0, 36)), ImmutableList.of()).toArray(new e0[0]));
        }
    }

    @Override // y8.l
    public y8.h[] f(Uri uri, Map map) {
        return b();
    }

    @Override // qd.f
    public Object g(qd.s sVar) {
        switch (this.f115a) {
            case 0:
                return AbtRegistrar.lambda$getComponents$0(sVar);
            default:
                Set setH = sVar.h(se.d.class);
                se.c cVar = se.c.f16078b;
                if (cVar == null) {
                    synchronized (se.c.class) {
                        cVar = se.c.f16078b;
                        if (cVar == null) {
                            cVar = new se.c();
                            se.c.f16078b = cVar;
                        }
                        break;
                    }
                }
                return new se.b(setH, cVar);
        }
    }

    @Override // zb.f
    public zb.g h(Object obj) {
        return zb.j.e(null);
    }

    @Override // com.google.android.exoplayer2.drm.d.b
    public void release() {
    }
}
