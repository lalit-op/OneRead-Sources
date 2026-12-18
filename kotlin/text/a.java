package kotlin.text;

import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f13524a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.f.e(charsetForName, "forName(\"UTF-8\")");
        f13524a = charsetForName;
        kotlin.jvm.internal.f.e(Charset.forName(CharEncoding.UTF_16), "forName(\"UTF-16\")");
        kotlin.jvm.internal.f.e(Charset.forName(CharEncoding.UTF_16BE), "forName(\"UTF-16BE\")");
        kotlin.jvm.internal.f.e(Charset.forName(CharEncoding.UTF_16LE), "forName(\"UTF-16LE\")");
        kotlin.jvm.internal.f.e(Charset.forName(CharEncoding.US_ASCII), "forName(\"US-ASCII\")");
        kotlin.jvm.internal.f.e(Charset.forName(CharEncoding.ISO_8859_1), "forName(\"ISO-8859-1\")");
    }
}
