package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.google.ads.ADRequestList;
import com.google.android.exoplayer2.PlaybackException;
import ja.e;
import ja.j;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class FileDataSource extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RandomAccessFile f6776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f6777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6779h;

    public static class FileDataSourceException extends DataSourceException {
        @Deprecated
        public FileDataSourceException(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public FileDataSourceException(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public FileDataSourceException(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }

        public FileDataSourceException(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th2) {
            return (th2 instanceof ErrnoException) && ((ErrnoException) th2).errno == OsConstants.EACCES;
        }
    }

    public FileDataSource() {
        super(false);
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
            r5.f6777f = r0
            r1 = 0
            java.io.RandomAccessFile r2 = r5.f6776e     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            if (r2 == 0) goto Lb
            r2.close()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
        Lb:
            r5.f6776e = r0
            boolean r0 = r5.f6779h
            if (r0 == 0) goto L16
            r5.f6779h = r1
            r5.p()
        L16:
            return
        L17:
            r2 = move-exception
            goto L22
        L19:
            r2 = move-exception
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r3 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException     // Catch: java.lang.Throwable -> L17
            r4 = 2000(0x7d0, float:2.803E-42)
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L17
            throw r3     // Catch: java.lang.Throwable -> L17
        L22:
            r5.f6776e = r0
            boolean r0 = r5.f6779h
            if (r0 == 0) goto L2d
            r5.f6779h = r1
            r5.p()
        L2d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.FileDataSource.close():void");
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6777f;
    }

    @Override // ja.h
    public final long m(j jVar) throws FileDataSourceException {
        Uri uri = jVar.f13049a;
        long j10 = jVar.f13053f;
        this.f6777f = uri;
        q(jVar);
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, ADRequestList.ORDER_R);
            this.f6776e = randomAccessFile;
            try {
                randomAccessFile.seek(j10);
                long length = jVar.f13054g;
                if (length == -1) {
                    length = this.f6776e.length() - j10;
                }
                this.f6778g = length;
                if (length < 0) {
                    throw new FileDataSourceException(null, null, 2008);
                }
                this.f6779h = true;
                r(jVar);
                return this.f6778g;
            } catch (IOException e4) {
                throw new FileDataSourceException(e4, 2000);
            }
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e10, (z.f13456a < 21 || !a.b(e10.getCause())) ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK);
        } catch (SecurityException e11) {
            throw new FileDataSourceException(e11, 2006);
        } catch (RuntimeException e12) {
            throw new FileDataSourceException(e12, 2000);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws FileDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f6778g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f6776e;
            int i12 = z.f13456a;
            int i13 = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (i13 > 0) {
                this.f6778g -= (long) i13;
                o(i13);
            }
            return i13;
        } catch (IOException e4) {
            throw new FileDataSourceException(e4, 2000);
        }
    }
}
