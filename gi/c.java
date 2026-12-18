package gi;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f11650a = File.separator;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f11651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f11652c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        f11651b = charsetForName;
        f11652c = charsetForName;
    }
}
