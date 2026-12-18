package k9;

import com.google.android.exoplayer2.j0;
import p9.g;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13367a = new a();

    public class a implements c {
        @Override // k9.c
        public final androidx.appcompat.widget.wps.system.b a(j0 j0Var) {
            String str = j0Var.f6183l;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new l9.b();
                    case "application/x-icy":
                        return new o9.a();
                    case "application/id3":
                        return new g(null);
                    case "application/x-emsg":
                        return new m9.b();
                    case "application/x-scte35":
                        return new r9.c();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }

        @Override // k9.c
        public final boolean b(j0 j0Var) {
            String str = j0Var.f6183l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    androidx.appcompat.widget.wps.system.b a(j0 j0Var);

    boolean b(j0 j0Var);
}
