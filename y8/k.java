package y8;

import com.google.android.exoplayer2.ParserException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    @Pure
    public static void a(String str, boolean z10) throws ParserException {
        if (!z10) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }
}
