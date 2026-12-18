package j7;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a7.g<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a7.d<Integer> f12887b = a7.d.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a7.d<Bitmap.CompressFormat> f12888c = new a7.d<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, a7.d.f169e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.b f12889a;

    public b(d7.b bVar) {
        this.f12889a = bVar;
    }

    @Override // a7.g
    public final EncodeStrategy b(a7.e eVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // a7.a
    public final boolean n(Object obj, File file, a7.e eVar) {
        FileOutputStream fileOutputStream;
        boolean z10;
        Bitmap bitmap = (Bitmap) ((c7.l) obj).get();
        a7.d<Bitmap.CompressFormat> dVar = f12888c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) eVar.c(dVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i10 = w7.f.f17566b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) eVar.c(f12887b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                d7.b bVar = this.f12889a;
                if (bVar != null) {
                    try {
                        cVar = new com.bumptech.glide.load.data.c(fileOutputStream, bVar);
                    } catch (IOException e4) {
                        e = e4;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    cVar = fileOutputStream;
                }
                bitmap.compress(compressFormat, iIntValue, cVar);
                cVar.close();
                try {
                    cVar.close();
                } catch (IOException unused3) {
                }
                z10 = true;
            } catch (IOException e10) {
                e = e10;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + w7.j.c(bitmap) + " in " + w7.f.a(jElapsedRealtimeNanos) + ", options format: " + eVar.c(dVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z10;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
