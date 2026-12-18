package androidx.appcompat.widget.wps.fc.codec;

import android.media.UnsupportedSchemeException;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.e;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.measurement.zzbl;
import com.google.android.gms.internal.measurement.zzh;
import com.google.common.base.c;
import f9.j;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.UUID;
import ka.l;
import u8.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements c, e, l.a, g.c {
    public /* synthetic */ a() {
    }

    public /* synthetic */ a(b.a aVar, boolean z10) {
    }

    public static double c(double d, double d10, double d11, double d12) {
        return (d * d10) + d11 + d12;
    }

    public static RemoteException d(String str, Throwable th2) {
        zzbza.zzh(str, th2);
        return new RemoteException();
    }

    public static Object e(zzbl zzblVar, int i10, List list, int i11) {
        zzh.zzh(zzblVar.name(), i10, list);
        return list.get(i11);
    }

    public static String f(ValueEval valueEval, StringBuilder sb2, String str) {
        sb2.append(valueEval.getClass().getName());
        sb2.append(str);
        return sb2.toString();
    }

    public static String g(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ Iterator j() {
        try {
            return Arrays.asList(new kotlinx.coroutines.android.a()).iterator();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public static /* bridge */ /* synthetic */ void k(Object obj) {
        throw null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.e
    public List a(String str, boolean z10, boolean z11) {
        return MediaCodecUtil.e(str, z10, z11);
    }

    @Override // com.google.common.base.c
    public Object apply(Object obj) {
        return (j) obj;
    }

    @Override // com.google.android.exoplayer2.drm.g.c
    public g b(UUID uuid) {
        try {
            try {
                return new h(uuid);
            } catch (UnsupportedSchemeException e4) {
                throw new UnsupportedDrmException(1, e4);
            } catch (Exception e10) {
                throw new UnsupportedDrmException(2, e10);
            }
        } catch (UnsupportedDrmException unused) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 53);
            sb2.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb2.append(strValueOf);
            sb2.append(".");
            Log.e("FrameworkMediaDrm", sb2.toString());
            return new com.google.android.exoplayer2.drm.e();
        }
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        b bVar = (b) obj;
        bVar.M();
        bVar.U();
    }
}
