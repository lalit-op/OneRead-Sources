package w8;

import android.media.MediaCodec;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f17581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f17582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17583c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f17584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f17588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f17589j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f17590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaCodec.CryptoInfo.Pattern f17591b = new MediaCodec.CryptoInfo.Pattern(0, 0);

        public a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f17590a = cryptoInfo;
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f17588i = cryptoInfo;
        this.f17589j = z.f13456a >= 24 ? new a(cryptoInfo) : null;
    }
}
