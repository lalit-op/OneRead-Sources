package r9;

import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements k9.a.b {
    @Override // k9.a.b
    public final /* synthetic */ void a(o0.a aVar) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        return simpleName.length() != 0 ? "SCTE-35 splice command: type=".concat(simpleName) : new String("SCTE-35 splice command: type=");
    }
}
