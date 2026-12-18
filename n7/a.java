package n7;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import c7.l;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import w7.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements a7.f<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0170a f14800f = new C0170a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f14801g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<ImageHeaderParser> f14803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f14804c;
    public final C0170a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n7.b f14805e;

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    public static class C0170a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque f14806a;

        public b() {
            char[] cArr = j.f17576a;
            this.f14806a = new ArrayDeque(0);
        }

        public final synchronized void a(z6.d dVar) {
            dVar.f19786b = null;
            dVar.f19787c = null;
            this.f14806a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, d7.c cVar, d7.b bVar) {
        C0170a c0170a = f14800f;
        this.f14802a = context.getApplicationContext();
        this.f14803b = list;
        this.d = c0170a;
        this.f14805e = new n7.b(cVar, bVar);
        this.f14804c = f14801g;
    }

    public static int d(z6.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.f19780g / i11, cVar.f19779f / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbJ = a.a.j("Downsampling GIF, sampleSize: ", iMax, ", target dimens: [", i10, "x");
            sbJ.append(i11);
            sbJ.append("], actual dimens: [");
            sbJ.append(cVar.f19779f);
            sbJ.append("x");
            sbJ.append(cVar.f19780g);
            sbJ.append("]");
            Log.v("BufferGifDecoder", sbJ.toString());
        }
        return iMax;
    }

    @Override // a7.f
    public final boolean a(ByteBuffer byteBuffer, a7.e eVar) {
        ImageHeaderParser.ImageType imageType;
        ByteBuffer byteBuffer2 = byteBuffer;
        if (((Boolean) eVar.c(h.f14842b)).booleanValue()) {
            return false;
        }
        if (byteBuffer2 == null) {
            imageType = ImageHeaderParser.ImageType.UNKNOWN;
        } else {
            List<ImageHeaderParser> list = this.f14803b;
            int size = list.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    imageType = ImageHeaderParser.ImageType.UNKNOWN;
                    break;
                }
                ImageHeaderParser.ImageType imageTypeA = list.get(i10).a(byteBuffer2);
                if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                    imageType = imageTypeA;
                    break;
                }
                i10++;
            }
        }
        return imageType == ImageHeaderParser.ImageType.GIF;
    }

    @Override // a7.f
    public final l<c> b(ByteBuffer byteBuffer, int i10, int i11, a7.e eVar) {
        z6.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f14804c;
        synchronized (bVar) {
            z6.d dVar2 = (z6.d) bVar.f14806a.poll();
            if (dVar2 == null) {
                dVar2 = new z6.d();
            }
            dVar = dVar2;
            dVar.f19786b = null;
            Arrays.fill(dVar.f19785a, (byte) 0);
            dVar.f19787c = new z6.c();
            dVar.d = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f19786b = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            dVar.f19786b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return c(byteBuffer2, i10, i11, dVar, eVar);
        } finally {
            this.f14804c.a(dVar);
        }
    }

    public final d c(ByteBuffer byteBuffer, int i10, int i11, z6.d dVar, a7.e eVar) {
        int i12 = w7.f.f17566b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            z6.c cVarB = dVar.b();
            if (cVarB.f19777c > 0 && cVarB.f19776b == 0) {
                Bitmap.Config config = eVar.c(h.f14841a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(cVarB, i10, i11);
                C0170a c0170a = this.d;
                n7.b bVar = this.f14805e;
                c0170a.getClass();
                z6.e eVar2 = new z6.e(bVar, cVarB, byteBuffer, iD);
                eVar2.h(config);
                eVar2.b();
                Bitmap bitmapA = eVar2.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + w7.f.a(jElapsedRealtimeNanos));
                    }
                    return null;
                }
                d dVar2 = new d(new c(new c.a(new f(com.bumptech.glide.b.b(this.f14802a), eVar2, i10, i11, i7.d.f12396b, bitmapA))));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + w7.f.a(jElapsedRealtimeNanos));
                }
                return dVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + w7.f.a(jElapsedRealtimeNanos));
            }
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + w7.f.a(jElapsedRealtimeNanos));
            }
            throw th2;
        }
    }
}
