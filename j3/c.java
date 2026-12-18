package j3;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.o;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.ads.zzcei;
import com.google.android.gms.internal.ads.zzcft;
import com.google.android.gms.internal.ads.zzfis;
import com.google.android.gms.internal.base.zac;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import mb.l;
import wb.d7;
import wb.k3;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.appcompat.widget.wps.system.h, a7.a, zzcft, zzfis, l, k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12735a;

    public /* synthetic */ c() {
        this.f12735a = new HashMap();
    }

    public /* synthetic */ c(Object obj) {
        this.f12735a = obj;
    }

    @Override // wb.k3
    public final void a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((d7) this.f12735a).h(str, i10, th2, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mb.l
    public final void accept(Object obj, Object obj2) {
        o oVar = (o) this.f12735a;
        com.google.android.gms.common.api.a<p> aVar = ob.c.f15080a;
        ob.a aVar2 = (ob.a) ((ob.d) obj).getService();
        Parcel parcelZaa = aVar2.zaa();
        zac.zac(parcelZaa, oVar);
        aVar2.zad(1, parcelZaa);
        ((zb.h) obj2).b(null);
    }

    @Override // a7.a
    public final boolean n(Object obj, File file, a7.e eVar) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = (InputStream) obj;
        byte[] bArr = (byte[]) ((d7.b) this.f12735a).c(65536, byte[].class);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                while (true) {
                    try {
                        int i10 = inputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    } catch (IOException e4) {
                        e = e4;
                        fileOutputStream2 = fileOutputStream;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException unused) {
                            }
                        }
                        ((d7.b) this.f12735a).put(bArr);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        ((d7.b) this.f12735a).put(bArr);
                        throw th;
                    }
                }
                fileOutputStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                ((d7.b) this.f12735a).put(bArr);
                return true;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e10) {
            e = e10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfis
    public final void zza(int i10, long j10) {
        ((va.h) this.f12735a).f17126h.zzd(i10, System.currentTimeMillis() - j10);
    }

    @Override // com.google.android.gms.internal.ads.zzcft
    public final void zza(boolean z10) {
        zzcei zzceiVar = ((com.google.android.gms.ads.internal.overlay.b) this.f12735a).f7061c;
        if (zzceiVar != null) {
            zzceiVar.zzX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfis
    public final void zzb(int i10, long j10, String str) {
        ((va.h) this.f12735a).f17126h.zze(i10, System.currentTimeMillis() - j10, str);
    }
}
