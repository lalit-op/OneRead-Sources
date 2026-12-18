package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.exoplayer2.PlaybackException;
import ja.e;
import ja.j;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class AssetDataSource extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f6765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f6766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f6767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6769i;

    public static final class AssetDataSourceException extends DataSourceException {
        @Deprecated
        public AssetDataSourceException(IOException iOException) {
            super(iOException, 2000);
        }

        public AssetDataSourceException(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f6765e = context.getAssets();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0017 */
    @Override // ja.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.f6766f = r0
            r1 = 0
            java.io.InputStream r2 = r5.f6767g     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            if (r2 == 0) goto Lb
            r2.close()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
        Lb:
            r5.f6767g = r0
            boolean r0 = r5.f6769i
            if (r0 == 0) goto L16
            r5.f6769i = r1
            r5.p()
        L16:
            return
        L17:
            r2 = move-exception
            goto L22
        L19:
            r2 = move-exception
            com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException r3 = new com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException     // Catch: java.lang.Throwable -> L17
            r4 = 2000(0x7d0, float:2.803E-42)
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L17
            throw r3     // Catch: java.lang.Throwable -> L17
        L22:
            r5.f6767g = r0
            boolean r0 = r5.f6769i
            if (r0 == 0) goto L2d
            r5.f6769i = r1
            r5.p()
        L2d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.AssetDataSource.close():void");
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6766f;
    }

    @Override // ja.h
    public final long m(j jVar) throws AssetDataSourceException {
        try {
            Uri uri = jVar.f13049a;
            long j10 = jVar.f13053f;
            this.f6766f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            q(jVar);
            InputStream inputStreamOpen = this.f6765e.open(path, 1);
            this.f6767g = inputStreamOpen;
            if (inputStreamOpen.skip(j10) < j10) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j11 = jVar.f13054g;
            if (j11 != -1) {
                this.f6768h = j11;
            } else {
                long jAvailable = this.f6767g.available();
                this.f6768h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f6768h = -1L;
                }
            }
            this.f6769i = true;
            r(jVar);
            return this.f6768h;
        } catch (AssetDataSourceException e4) {
            throw e4;
        } catch (IOException e10) {
            throw new AssetDataSourceException(e10, e10 instanceof FileNotFoundException ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws AssetDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f6768h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new AssetDataSourceException(e4, 2000);
            }
        }
        InputStream inputStream = this.f6767g;
        int i12 = z.f13456a;
        int i13 = inputStream.read(bArr, i10, i11);
        if (i13 == -1) {
            return -1;
        }
        long j11 = this.f6768h;
        if (j11 != -1) {
            this.f6768h = j11 - ((long) i13);
        }
        o(i13);
        return i13;
    }
}
