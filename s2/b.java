package s2;

import android.graphics.RectF;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ee.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f15972e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15975c;
    public Object d;

    public b(int i10) {
        this.f15973a = 0;
        this.f15974b = -16777216;
        this.d = Integer.valueOf(i10);
    }

    public final byte[] a() {
        return ((Mac) this.f15975c).doFinal();
    }

    public final void b(int i10) {
        this.f15975c = Integer.valueOf(i10);
    }

    public final void c(int i10) {
        this.d = Integer.valueOf(i10);
    }

    @Override // ee.b
    public final StackTraceElement[] d(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f15974b) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrD = stackTraceElementArr;
        for (ee.b bVar : (ee.b[]) this.f15975c) {
            if (stackTraceElementArrD.length <= this.f15974b) {
                break;
            }
            stackTraceElementArrD = bVar.d(stackTraceElementArr);
        }
        return stackTraceElementArrD.length > this.f15974b ? ((ee.a) this.d).d(stackTraceElementArrD) : stackTraceElementArrD;
    }

    public final String toString() {
        switch (this.f15973a) {
            case 2:
                return "SearchTaskResult{txt='" + ((String) this.f15975c) + "', pageNumber=" + this.f15974b + ", searchBoxes=" + Arrays.toString((RectF[]) this.d) + '}';
            default:
                return super.toString();
        }
    }

    public b(String str) {
        this.f15973a = 3;
        this.d = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.f15975c = mac;
            this.f15974b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e4) {
            throw new RuntimeException(e4);
        }
    }

    public b(String str, int i10, RectF[] rectFArr) {
        this.f15973a = 2;
        this.f15975c = str;
        this.f15974b = i10;
        this.d = rectFArr;
    }

    public b(ee.b[] bVarArr) {
        this.f15973a = 1;
        this.f15974b = 1024;
        this.f15975c = bVarArr;
        this.d = new ee.a();
    }
}
