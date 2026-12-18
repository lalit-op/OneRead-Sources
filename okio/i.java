package okio;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public interface i extends Closeable {
    long K(a aVar, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close();
}
