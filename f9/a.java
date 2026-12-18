package f9;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayList;
import java.util.Arrays;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11109a;

    /* JADX INFO: renamed from: f9.a$a, reason: collision with other inner class name */
    public static final class C0114a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f11111c;
        public final ArrayList d;

        public C0114a(int i10, long j10) {
            super(i10);
            this.f11110b = j10;
            this.f11111c = new ArrayList();
            this.d = new ArrayList();
        }

        public final C0114a b(int i10) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0114a c0114a = (C0114a) arrayList.get(i11);
                if (c0114a.f11109a == i10) {
                    return c0114a;
                }
            }
            return null;
        }

        public final b c(int i10) {
            ArrayList arrayList = this.f11111c;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) arrayList.get(i11);
                if (bVar.f11109a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // f9.a
        public final String toString() {
            String strA = a.a(this.f11109a);
            String string = Arrays.toString(this.f11111c.toArray());
            String string2 = Arrays.toString(this.d.toArray());
            StringBuilder sbF = a.a.f(a.j.f(string2, a.j.f(string, a.j.f(strA, 22))), strA, " leaves: ", string, " containers: ");
            sbF.append(string2);
            return sbF.toString();
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f11112b;

        public b(int i10, q qVar) {
            super(i10);
            this.f11112b = qVar;
        }
    }

    public a(int i10) {
        this.f11109a = i10;
    }

    public static String a(int i10) {
        char c4 = (char) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        char c10 = (char) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        char c11 = (char) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        char c12 = (char) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append(c4);
        sb2.append(c10);
        sb2.append(c11);
        sb2.append(c12);
        return sb2.toString();
    }

    public String toString() {
        return a(this.f11109a);
    }
}
