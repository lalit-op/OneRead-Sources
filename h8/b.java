package h8;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.util.Base64;
import android.util.JsonReader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.exoplayer2.h;
import com.google.android.exoplayer2.k0;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import h9.w;
import ie.d;
import j8.j;
import j8.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import ka.f;
import q8.p;
import qd.s;
import u9.y;
import y8.l;
import yd.c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p.a, h.a, l, MediaCodecUtil.f, f, se.f.a, zd.a.InterfaceC0246a, qd.f, ka.l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11843a;

    public /* synthetic */ b(int i10) {
        this.f11843a = i10;
    }

    @Override // se.f.a
    public String a(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (i10 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return (i10 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
        }
        return "auto";
    }

    @Override // ka.f
    public void accept(Object obj) {
        ((y.b) obj).f16721b.release();
    }

    @Override // q8.p.a
    public Object apply(Object obj) {
        int i10 = 3;
        switch (this.f11843a) {
            case 1:
                g8.b bVar = p.f15492f;
                return (List) p.J(((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b(i10));
            case 2:
                g8.b bVar2 = p.f15492f;
                throw new SynchronizationException("Timed out while trying to acquire the lock.", (Throwable) obj);
            default:
                Cursor cursor = (Cursor) obj;
                g8.b bVar3 = p.f15492f;
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    j.a aVarA = r.a();
                    aVarA.b(cursor.getString(1));
                    aVarA.c(t8.a.b(cursor.getInt(2)));
                    String string = cursor.getString(3);
                    aVarA.f12958b = string == null ? null : Base64.decode(string, 0);
                    arrayList.add(aVarA.a());
                }
                return arrayList;
        }
    }

    public y8.h[] b() {
        return new y8.h[]{new w()};
    }

    @Override // zd.a.InterfaceC0246a
    public Object c(JsonReader jsonReader) throws IOException {
        d dVar = zd.a.f19951a;
        jsonReader.beginObject();
        String strNextString = null;
        Integer numValueOf = null;
        c0 c0VarD = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    c0VarD = zd.a.d(jsonReader, new a5.a(14));
                    break;
                case "name":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null name");
                    }
                    break;
                    break;
                case "importance":
                    numValueOf = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String strH = strNextString == null ? " name" : "";
        if (numValueOf == null) {
            strH = strH.concat(" importance");
        }
        if (c0VarD == null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " frames");
        }
        if (strH.isEmpty()) {
            return new yd.r(strNextString, numValueOf.intValue(), c0VarD);
        }
        throw new IllegalStateException("Missing required properties:".concat(strH));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
    public int d(Object obj) {
        Pattern pattern = MediaCodecUtil.f6311a;
        return ((com.google.android.exoplayer2.mediacodec.d) obj).f6331a.startsWith("OMX.google") ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.h.a
    public h e(Bundle bundle) {
        switch (this.f11843a) {
            case 4:
                ka.a.c(bundle.getInt(k0.a(0), -1) == 0);
                return bundle.getBoolean(k0.a(1), false) ? new k0(bundle.getBoolean(k0.a(2), false)) : new k0();
            case 11:
                y9.a aVar = y9.a.f19047r;
                y9.a.C0223a c0223a = new y9.a.C0223a();
                CharSequence charSequence = bundle.getCharSequence(y9.a.a(0));
                if (charSequence != null) {
                    c0223a.f19065a = charSequence;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(y9.a.a(1));
                if (alignment != null) {
                    c0223a.f19067c = alignment;
                }
                Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(y9.a.a(2));
                if (alignment2 != null) {
                    c0223a.d = alignment2;
                }
                Bitmap bitmap = (Bitmap) bundle.getParcelable(y9.a.a(3));
                if (bitmap != null) {
                    c0223a.f19066b = bitmap;
                }
                if (bundle.containsKey(y9.a.a(4)) && bundle.containsKey(y9.a.a(5))) {
                    float f10 = bundle.getFloat(y9.a.a(4));
                    int i10 = bundle.getInt(y9.a.a(5));
                    c0223a.f19068e = f10;
                    c0223a.f19069f = i10;
                }
                if (bundle.containsKey(y9.a.a(6))) {
                    c0223a.f19070g = bundle.getInt(y9.a.a(6));
                }
                if (bundle.containsKey(y9.a.a(7))) {
                    c0223a.f19071h = bundle.getFloat(y9.a.a(7));
                }
                if (bundle.containsKey(y9.a.a(8))) {
                    c0223a.f19072i = bundle.getInt(y9.a.a(8));
                }
                if (bundle.containsKey(y9.a.a(10)) && bundle.containsKey(y9.a.a(9))) {
                    float f11 = bundle.getFloat(y9.a.a(10));
                    int i11 = bundle.getInt(y9.a.a(9));
                    c0223a.f19074k = f11;
                    c0223a.f19073j = i11;
                }
                if (bundle.containsKey(y9.a.a(11))) {
                    c0223a.f19075l = bundle.getFloat(y9.a.a(11));
                }
                if (bundle.containsKey(y9.a.a(12))) {
                    c0223a.f19076m = bundle.getFloat(y9.a.a(12));
                }
                if (bundle.containsKey(y9.a.a(13))) {
                    c0223a.f19078o = bundle.getInt(y9.a.a(13));
                    c0223a.f19077n = true;
                }
                if (!bundle.getBoolean(y9.a.a(14), false)) {
                    c0223a.f19077n = false;
                }
                if (bundle.containsKey(y9.a.a(15))) {
                    c0223a.f19079p = bundle.getInt(y9.a.a(15));
                }
                if (bundle.containsKey(y9.a.a(16))) {
                    c0223a.f19080q = bundle.getFloat(y9.a.a(16));
                }
                return c0223a.a();
            default:
                return new la.b(bundle.getInt(la.b.a(0), -1), bundle.getInt(la.b.a(1), -1), bundle.getInt(la.b.a(2), -1), bundle.getByteArray(la.b.a(3)));
        }
    }

    @Override // y8.l
    public y8.h[] f(Uri uri, Map map) {
        return b();
    }

    @Override // qd.f
    public Object g(s sVar) {
        switch (this.f11843a) {
            case 0:
                return ExecutorsRegistrar.f8391c.get();
            default:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(sVar);
        }
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        switch (this.f11843a) {
            case 0:
                ((u8.b) obj).H();
                break;
            default:
                ((u8.b) obj).G();
                break;
        }
    }
}
