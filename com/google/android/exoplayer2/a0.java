package com.google.android.exoplayer2;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.JsonReader;
import com.google.common.collect.ImmutableList;
import com.google.firebase.FirebaseCommonRegistrar;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements ka.l.a, h.a, ka.f, y8.l, se.f.a, zd.a.InterfaceC0246a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5794a;

    public /* synthetic */ a0(int i10) {
        this.f5794a = i10;
    }

    @Override // se.f.a
    public final String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
    }

    @Override // ka.f
    public final void accept(Object obj) {
        ((com.google.android.exoplayer2.drm.c.a) obj).c();
    }

    public final y8.h[] b() {
        return new y8.h[]{new h9.a()};
    }

    @Override // zd.a.InterfaceC0246a
    public final Object c(JsonReader jsonReader) throws IOException {
        switch (this.f5794a) {
            case 12:
                return zd.a.e(jsonReader);
            default:
                ie.d dVar = zd.a.f19951a;
                yd.o.a aVar = new yd.o.a();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "name":
                            String strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                throw new NullPointerException("Null name");
                            }
                            aVar.f19520c = strNextString;
                            break;
                            break;
                        case "size":
                            aVar.f19519b = Long.valueOf(jsonReader.nextLong());
                            break;
                        case "uuid":
                            aVar.d = new String(Base64.decode(jsonReader.nextString(), 2), yd.b0.f19426a);
                            break;
                        case "baseAddress":
                            aVar.f19518a = Long.valueOf(jsonReader.nextLong());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return aVar.a();
        }
    }

    @Override // com.google.android.exoplayer2.h.a
    public final h e(Bundle bundle) {
        h hVarE;
        switch (this.f5794a) {
            case 1:
                String string = bundle.getString(n0.a(0), "");
                string.getClass();
                Bundle bundle2 = bundle.getBundle(n0.a(1));
                n0.e eVar = bundle2 == null ? n0.e.f6374f : (n0.e) n0.e.f6375g.e(bundle2);
                Bundle bundle3 = bundle.getBundle(n0.a(2));
                o0 o0Var = bundle3 == null ? o0.H : (o0) o0.I.e(bundle3);
                Bundle bundle4 = bundle.getBundle(n0.a(3));
                return new n0(string, bundle4 == null ? n0.c.f6364g : (n0.c) n0.b.f6355f.e(bundle4), null, eVar, o0Var);
            case 2:
                ka.a.c(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                float f10 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                return f10 == -1.0f ? new w0() : new w0(f10);
            case 3:
                int i10 = bundle.getInt(Integer.toString(0, 36), -1);
                if (i10 == 0) {
                    hVarE = k0.d.e(bundle);
                } else if (i10 == 1) {
                    hVarE = w0.f6899c.e(bundle);
                } else if (i10 == 2) {
                    hVarE = i1.d.e(bundle);
                } else {
                    if (i10 != 3) {
                        throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.a(31, "Unknown RatingType: ", i10));
                    }
                    hVarE = k1.d.e(bundle);
                }
                return (c1) hVarE;
            case 4:
                u9.e0 e0Var = (u9.e0) ka.b.c(u9.e0.f16566e, bundle.getBundle(m1.a.a(0)));
                e0Var.getClass();
                int[] intArray = bundle.getIntArray(m1.a.a(1));
                int i11 = e0Var.f16567a;
                return new m1.a(e0Var, (int[]) com.google.common.base.d.a(intArray, new int[i11]), bundle.getInt(m1.a.a(2), -1), (boolean[]) com.google.common.base.d.a(bundle.getBooleanArray(m1.a.a(3)), new boolean[i11]));
            default:
                return new u9.e0(bundle.getString(Integer.toString(1, 36), ""), (j0[]) ka.b.b(j0.H, bundle.getParcelableArrayList(Integer.toString(0, 36)), ImmutableList.of()).toArray(new j0[0]));
        }
    }

    @Override // y8.l
    public final y8.h[] f(Uri uri, Map map) {
        return b();
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((z0.c) obj).onPlayerError(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), PlaybackException.ERROR_CODE_TIMEOUT));
    }
}
