package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.exoplayer2.PlaybackException;
import ja.e;
import ja.j;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class RawResourceDataSource extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f6797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f6799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AssetFileDescriptor f6800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileInputStream f6801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6803k;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        public RawResourceDataSourceException(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }

        @Deprecated
        public RawResourceDataSourceException(Throwable th2) {
            super(th2, 2000);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f6797e = context.getResources();
        this.f6798f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("rawresource:///");
        sb2.append(i10);
        return Uri.parse(sb2.toString());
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
            r5.f6799g = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f6801i     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            if (r3 == 0) goto Ld
            r3.close()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
        Ld:
            r5.f6801i = r0
            android.content.res.AssetFileDescriptor r3 = r5.f6800h     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            if (r3 == 0) goto L16
            r3.close()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
        L16:
            r5.f6800h = r0
            boolean r0 = r5.f6803k
            if (r0 == 0) goto L21
            r5.f6803k = r2
            r5.p()
        L21:
            return
        L22:
            r1 = move-exception
            goto L2b
        L24:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r4 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L22
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L22
            throw r4     // Catch: java.lang.Throwable -> L22
        L2b:
            r5.f6800h = r0
            boolean r0 = r5.f6803k
            if (r0 == 0) goto L36
            r5.f6803k = r2
            r5.p()
        L36:
            throw r1
        L37:
            r3 = move-exception
            goto L40
        L39:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r4 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L37
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L37
            throw r4     // Catch: java.lang.Throwable -> L37
        L40:
            r5.f6801i = r0
            android.content.res.AssetFileDescriptor r4 = r5.f6800h     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            if (r4 == 0) goto L49
            r4.close()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
        L49:
            r5.f6800h = r0
            boolean r0 = r5.f6803k
            if (r0 == 0) goto L54
            r5.f6803k = r2
            r5.p()
        L54:
            throw r3
        L55:
            r1 = move-exception
            goto L5e
        L57:
            r3 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r4 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L55
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L55
            throw r4     // Catch: java.lang.Throwable -> L55
        L5e:
            r5.f6800h = r0
            boolean r0 = r5.f6803k
            if (r0 == 0) goto L69
            r5.f6803k = r2
            r5.p()
        L69:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.RawResourceDataSource.close():void");
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6799g;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ja.h
    public final long m(j jVar) throws RawResourceDataSourceException {
        int identifier;
        Uri uri = jVar.f13049a;
        this.f6799g = uri;
        boolean zEquals = TextUtils.equals("rawresource", uri.getScheme());
        Resources resources = this.f6797e;
        if (zEquals) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                lastPathSegment.getClass();
                identifier = Integer.parseInt(lastPathSegment);
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK);
            }
        } else {
            if (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1) {
                String lastPathSegment2 = uri.getLastPathSegment();
                lastPathSegment2.getClass();
                if (lastPathSegment2.matches("\\d+")) {
                    String lastPathSegment3 = uri.getLastPathSegment();
                    lastPathSegment3.getClass();
                    identifier = Integer.parseInt(lastPathSegment3);
                }
            }
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK);
            }
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            String host = uri.getHost();
            String strValueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":"));
            String strValueOf2 = String.valueOf(path);
            identifier = resources.getIdentifier(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), "raw", this.f6798f);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
            }
        }
        q(jVar);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(identifier);
            this.f6800h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf3 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 24);
                sb2.append("Resource is compressed: ");
                sb2.append(strValueOf3);
                throw new RawResourceDataSourceException(sb2.toString(), null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f6801i = fileInputStream;
            long j10 = jVar.f13053f;
            try {
                if (length != -1 && j10 > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
                long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (jSkip != j10) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f6802j = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f6802j = size;
                        if (size < 0) {
                            throw new RawResourceDataSourceException(null, null, 2008);
                        }
                    }
                } else {
                    long j11 = length - jSkip;
                    this.f6802j = j11;
                    if (j11 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
                long j12 = jVar.f13054g;
                if (j12 != -1) {
                    long j13 = this.f6802j;
                    this.f6802j = j13 == -1 ? j12 : Math.min(j13, j12);
                }
                this.f6803k = true;
                r(jVar);
                return j12 != -1 ? j12 : this.f6802j;
            } catch (RawResourceDataSourceException e4) {
                throw e4;
            } catch (IOException e10) {
                throw new RawResourceDataSourceException(null, e10, 2000);
            }
        } catch (Resources.NotFoundException e11) {
            throw new RawResourceDataSourceException(null, e11, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws RawResourceDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f6802j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new RawResourceDataSourceException(null, e4, 2000);
            }
        }
        FileInputStream fileInputStream = this.f6801i;
        int i12 = z.f13456a;
        int i13 = fileInputStream.read(bArr, i10, i11);
        if (i13 == -1) {
            if (this.f6802j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f6802j;
        if (j11 != -1) {
            this.f6802j = j11 - ((long) i13);
        }
        o(i13);
        return i13;
    }
}
