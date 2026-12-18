package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import c7.l;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class VideoDecoder<T> implements a7.f<T, Bitmap> {
    public static final a7.d<Long> d = new a7.d<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a7.d<Integer> f5563e = new a7.d<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f5564f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<T> f5565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.c f5566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f5567c = f5564f;

    public static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public class a implements a7.d.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f5568a = ByteBuffer.allocate(8);

        @Override // a7.d.b
        public final void a(byte[] bArr, Long l10, MessageDigest messageDigest) {
            Long l11 = l10;
            messageDigest.update(bArr);
            synchronized (this.f5568a) {
                this.f5568a.position(0);
                messageDigest.update(this.f5568a.putLong(l11.longValue()).array());
            }
        }
    }

    public class b implements a7.d.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f5569a = ByteBuffer.allocate(4);

        @Override // a7.d.b
        public final void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f5569a) {
                this.f5569a.position(0);
                messageDigest.update(this.f5569a.putInt(num2.intValue()).array());
            }
        }
    }

    public static final class c implements f<AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public final void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    public static final class d implements f<ByteBuffer> {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public final void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new com.bumptech.glide.load.resource.bitmap.d(byteBuffer));
        }
    }

    public static class e {
    }

    public interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    public static final class g implements f<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        public final void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public VideoDecoder(d7.c cVar, f<T> fVar) {
        this.f5566b = cVar;
        this.f5565a = fVar;
    }

    public static Bitmap c(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, DownsampleStrategy downsampleStrategy) {
        Bitmap frameAtTime;
        if (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f5554b) {
            frameAtTime = null;
        } else {
            try {
                int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (i15 == 90 || i15 == 270) {
                    i14 = i13;
                    i13 = i14;
                }
                float fB = downsampleStrategy.b(i13, i14, i11, i12);
                frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i13 * fB), Math.round(fB * i14));
            } catch (Throwable th2) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
                }
                frameAtTime = null;
            }
        }
        if (frameAtTime == null) {
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(j10, i10);
        }
        if (frameAtTime != null) {
            return frameAtTime;
        }
        throw new VideoDecoderException();
    }

    @Override // a7.f
    public final boolean a(T t, a7.e eVar) {
        return true;
    }

    @Override // a7.f
    public final l<Bitmap> b(T t, int i10, int i11, a7.e eVar) throws IOException {
        long jLongValue = ((Long) eVar.c(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) eVar.c(f5563e);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) eVar.c(DownsampleStrategy.d);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f5555c;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        this.f5567c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f5565a.a(mediaMetadataRetriever, t);
            return j7.d.a(c(mediaMetadataRetriever, jLongValue, num.intValue(), i10, i11, downsampleStrategy2), this.f5566b);
        } finally {
            mediaMetadataRetriever.release();
        }
    }
}
