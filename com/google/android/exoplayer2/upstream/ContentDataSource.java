package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ApplicationMediaCapabilities;
import android.net.Uri;
import android.os.Bundle;
import com.google.ads.ADRequestList;
import com.google.android.exoplayer2.PlaybackException;
import ja.e;
import ja.j;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class ContentDataSource extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f6770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f6771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f6772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f6773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6775j;

    public static class ContentDataSourceException extends DataSourceException {
        @Deprecated
        public ContentDataSourceException(IOException iOException) {
            this(iOException, 2000);
        }

        public ContentDataSourceException(IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public static final class a {
        public static void a(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", new ApplicationMediaCapabilities.Builder().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f6770e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0037 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0055 */
    @Override // ja.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.f6771f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f6773h     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            if (r3 == 0) goto Ld
            r3.close()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
        Ld:
            r5.f6773h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f6772g     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            if (r3 == 0) goto L16
            r3.close()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
        L16:
            r5.f6772g = r0
            boolean r0 = r5.f6775j
            if (r0 == 0) goto L21
            r5.f6775j = r2
            r5.p()
        L21:
            return
        L22:
            r1 = move-exception
            goto L2b
        L24:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L22
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L22
            throw r4     // Catch: java.lang.Throwable -> L22
        L2b:
            r5.f6772g = r0
            boolean r0 = r5.f6775j
            if (r0 == 0) goto L36
            r5.f6775j = r2
            r5.p()
        L36:
            throw r1
        L37:
            r3 = move-exception
            goto L40
        L39:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L37
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L37
            throw r4     // Catch: java.lang.Throwable -> L37
        L40:
            r5.f6773h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f6772g     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            if (r4 == 0) goto L49
            r4.close()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
        L49:
            r5.f6772g = r0
            boolean r0 = r5.f6775j
            if (r0 == 0) goto L54
            r5.f6775j = r2
            r5.p()
        L54:
            throw r3
        L55:
            r1 = move-exception
            goto L5e
        L57:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L55
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L55
            throw r4     // Catch: java.lang.Throwable -> L55
        L5e:
            r5.f6772g = r0
            boolean r0 = r5.f6775j
            if (r0 == 0) goto L69
            r5.f6775j = r2
            r5.p()
        L69:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.ContentDataSource.close():void");
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6771f;
    }

    @Override // ja.h
    public final long m(j jVar) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = jVar.f13049a;
            this.f6771f = uri;
            q(jVar);
            boolean zEquals = "content".equals(jVar.f13049a.getScheme());
            ContentResolver contentResolver = this.f6770e;
            if (zEquals) {
                Bundle bundle = new Bundle();
                if (z.f13456a >= 31) {
                    a.a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, ADRequestList.ORDER_R);
            }
            this.f6772g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new ContentDataSourceException(new IOException(sb2.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f6773h = fileInputStream;
            long j10 = jVar.f13053f;
            if (length != -1 && j10 > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
            if (jSkip != j10) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f6774i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f6774i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j11 = length - jSkip;
                this.f6774i = j11;
                if (j11 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long j12 = jVar.f13054g;
            if (j12 != -1) {
                long j13 = this.f6774i;
                this.f6774i = j13 == -1 ? j12 : Math.min(j13, j12);
            }
            this.f6775j = true;
            r(jVar);
            return j12 != -1 ? j12 : this.f6774i;
        } catch (ContentDataSourceException e4) {
            throw e4;
        } catch (IOException e10) {
            throw new ContentDataSourceException(e10, e10 instanceof FileNotFoundException ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws ContentDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f6774i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new ContentDataSourceException(e4, 2000);
            }
        }
        FileInputStream fileInputStream = this.f6773h;
        int i12 = z.f13456a;
        int i13 = fileInputStream.read(bArr, i10, i11);
        if (i13 == -1) {
            return -1;
        }
        long j11 = this.f6774i;
        if (j11 != -1) {
            this.f6774i = j11 - ((long) i13);
        }
        o(i13);
        return i13;
    }
}
