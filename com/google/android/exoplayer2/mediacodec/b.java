package com.google.android.exoplayer2.mediacodec;

import a.m;
import android.media.MediaCodec;
import android.util.Log;
import com.my.target.ads.Reward;
import java.io.IOException;
import ka.n;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c.b {
    @Override // com.google.android.exoplayer2.mediacodec.c.b
    public final c a(c.a aVar) {
        String string;
        if (z.f13456a < 31) {
            MediaCodec mediaCodecB = null;
            try {
                mediaCodecB = f.a.b(aVar);
                m.l("configureCodec");
                mediaCodecB.configure(aVar.f6328b, aVar.d, aVar.f6330e, 0);
                m.B();
                m.l("startCodec");
                mediaCodecB.start();
                m.B();
                return new f(mediaCodecB);
            } catch (IOException | RuntimeException e4) {
                if (mediaCodecB != null) {
                    mediaCodecB.release();
                }
                throw e4;
            }
        }
        int iH = n.h(aVar.f6329c.f6183l);
        switch (iH) {
            case -2:
                string = "none";
                break;
            case -1:
                string = "unknown";
                break;
            case 0:
                string = Reward.DEFAULT;
                break;
            case 1:
                string = "audio";
                break;
            case 2:
                string = "video";
                break;
            case 3:
                string = "text";
                break;
            case 4:
                string = "image";
                break;
            case 5:
                string = "metadata";
                break;
            case 6:
                string = "camera motion";
                break;
            default:
                if (iH < 10000) {
                    string = "?";
                } else {
                    StringBuilder sb2 = new StringBuilder(20);
                    sb2.append("custom (");
                    sb2.append(iH);
                    sb2.append(")");
                    string = sb2.toString();
                }
                break;
        }
        String strValueOf = String.valueOf(string);
        Log.i("DMCodecAdapterFactory", strValueOf.length() != 0 ? "Creating an asynchronous MediaCodec adapter for track type ".concat(strValueOf) : new String("Creating an asynchronous MediaCodec adapter for track type "));
        return new a.C0060a(iH).a(aVar);
    }
}
