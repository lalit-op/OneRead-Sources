package ha;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12185f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12187h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f12194o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12181a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12182b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<String> f12183c = Collections.emptySet();
    public String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12184e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12186g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12188i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12189j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12190k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12191l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12192m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12193n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12195p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12196q = false;

    public static int a(int i10, int i11, String str, String str2) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }
}
