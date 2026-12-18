package h6;

import a.j;
import j6.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<i> f11805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f11806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f11807c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11808e;

    public c(ArrayList arrayList, char c4, double d, String str, String str2) {
        this.f11805a = arrayList;
        this.f11806b = c4;
        this.f11807c = d;
        this.d = str;
        this.f11808e = str2;
    }

    public static int a(char c4, String str, String str2) {
        return str2.hashCode() + j.g(str, (c4 + 0) * 31, 31);
    }

    public final int hashCode() {
        return a(this.f11806b, this.f11808e, this.d);
    }
}
