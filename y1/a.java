package y1;

import a.j;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ErrorConstants;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18830b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f18831c = new a(7);
    public static final a d = new a(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f18832e = new a(23);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f18833f = new a(29);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f18834g = new a(36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18835h = new a(42);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18836a;

    public a(int i10) {
        this.f18836a = i10;
    }

    public static a b(int i10) {
        if (i10 == 0) {
            return f18830b;
        }
        if (i10 == 7) {
            return f18831c;
        }
        if (i10 == 15) {
            return d;
        }
        if (i10 == 23) {
            return f18832e;
        }
        if (i10 == 29) {
            return f18833f;
        }
        if (i10 == 36) {
            return f18834g;
        }
        if (i10 == 42) {
            return f18835h;
        }
        System.err.println("Warning - unexpected error code (" + i10 + ")");
        return new a(i10);
    }

    public final String a() {
        int i10 = this.f18836a;
        return ErrorConstants.isValidCode(i10) ? ErrorConstants.getText(i10) : j.h("unknown error code (", i10, ")");
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(a.class.getName());
        stringBuffer.append(" [");
        stringBuffer.append(a());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
