package a5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.z0;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import ka.z;
import yd.b0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p3.a, q8.p.a, ka.l.a, com.google.android.exoplayer2.h.a, MediaCodecUtil.f, se.f.a, zd.a.InterfaceC0246a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f117a;

    public /* synthetic */ c(int i10) {
        this.f117a = i10;
    }

    @Override // se.f.a
    public final String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    @Override // p3.a, q8.p.a
    public final Object apply(Object obj) {
        switch (this.f117a) {
            case 0:
                return null;
            case 1:
                g8.b bVar = q8.p.f15492f;
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            case 2:
                Cursor cursor = (Cursor) obj;
                g8.b bVar2 = q8.p.f15492f;
                if (cursor.moveToNext()) {
                    return Long.valueOf(cursor.getLong(0));
                }
                return null;
            default:
                b0 b0Var = (b0) obj;
                ce.a.f5105b.getClass();
                ie.d dVar = zd.a.f19951a;
                dVar.getClass();
                StringWriter stringWriter = new StringWriter();
                try {
                    dVar.a(b0Var, stringWriter);
                    break;
                } catch (IOException unused) {
                }
                return stringWriter.toString().getBytes(Charset.forName("UTF-8"));
        }
    }

    @Override // zd.a.InterfaceC0246a
    public final Object c(JsonReader jsonReader) throws IOException {
        ie.d dVar = zd.a.f19951a;
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            strNextName.hashCode();
            switch (strNextName) {
                case "libraryName":
                    strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null libraryName");
                    }
                    break;
                    break;
                case "arch":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null arch");
                    }
                    break;
                    break;
                case "buildId":
                    strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildId");
                    }
                    break;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String strH = strNextString == null ? " arch" : "";
        if (strNextString2 == null) {
            strH = strH.concat(" libraryName");
        }
        if (strNextString3 == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " buildId");
        }
        if (strH.isEmpty()) {
            return new yd.d(strNextString, strNextString2, strNextString3);
        }
        throw new IllegalStateException("Missing required properties:".concat(strH));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
    public final int d(Object obj) {
        Pattern pattern = MediaCodecUtil.f6311a;
        String str = ((com.google.android.exoplayer2.mediacodec.d) obj).f6331a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (z.f13456a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.h.a
    public final com.google.android.exoplayer2.h e(Bundle bundle) {
        switch (this.f117a) {
            case 4:
                Bundle bundle2 = bundle.getBundle(l1.c.b(1));
                n0 n0Var = bundle2 != null ? (n0) n0.f6344f.e(bundle2) : null;
                long j10 = bundle.getLong(l1.c.b(2), -9223372036854775807L);
                long j11 = bundle.getLong(l1.c.b(3), -9223372036854775807L);
                long j12 = bundle.getLong(l1.c.b(4), -9223372036854775807L);
                boolean z10 = bundle.getBoolean(l1.c.b(5), false);
                boolean z11 = bundle.getBoolean(l1.c.b(6), false);
                Bundle bundle3 = bundle.getBundle(l1.c.b(7));
                n0.e eVar = bundle3 != null ? (n0.e) n0.e.f6375g.e(bundle3) : null;
                boolean z12 = bundle.getBoolean(l1.c.b(8), false);
                long j13 = bundle.getLong(l1.c.b(9), 0L);
                long j14 = bundle.getLong(l1.c.b(10), -9223372036854775807L);
                int i10 = bundle.getInt(l1.c.b(11), 0);
                int i11 = bundle.getInt(l1.c.b(12), 0);
                long j15 = bundle.getLong(l1.c.b(13), 0L);
                l1.c cVar = new l1.c();
                cVar.c(l1.c.f6253s, n0Var, null, j10, j11, j12, z10, z11, eVar, j13, j14, i10, i11, j15);
                cVar.f6264l = z12;
                return cVar;
            default:
                int i12 = bundle.getInt(ia.d.e.a(0), -1);
                int[] intArray = bundle.getIntArray(ia.d.e.a(1));
                int i13 = bundle.getInt(ia.d.e.a(2), -1);
                ka.a.c(i12 >= 0 && i13 >= 0);
                intArray.getClass();
                return new ia.d.e(i12, i13, intArray);
        }
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((z0.c) obj).onRenderedFirstFrame();
    }
}
