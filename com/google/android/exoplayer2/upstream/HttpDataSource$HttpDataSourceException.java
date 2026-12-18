package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.PlaybackException;
import ja.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final j dataSpec;
    public final int type;

    @Deprecated
    public HttpDataSource$HttpDataSourceException(j jVar, int i10) {
        this(jVar, 2000, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$HttpDataSourceException(j jVar, int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(i10);
        this.dataSpec = jVar;
        this.type = i11;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, j jVar, int i10) {
        this(iOException, jVar, 2000, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$HttpDataSourceException(IOException iOException, j jVar, int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(iOException, i10);
        this.dataSpec = jVar;
        this.type = i11;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, j jVar, int i10) {
        this(str, jVar, 2000, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$HttpDataSourceException(String str, j jVar, int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(str, i10);
        this.dataSpec = jVar;
        this.type = i11;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, j jVar, int i10) {
        this(str, iOException, jVar, 2000, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, j jVar, int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(str, iOException, i10);
        this.dataSpec = jVar;
        this.type = i11;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(final IOException iOException, final j jVar, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK;
        } else {
            i11 = (message == null || !a0.a.Q(message).matches("cleartext.*not permitted.*")) ? 2001 : PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
        }
        return i11 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, jVar) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, jVar, i11, i10);
    }
}
