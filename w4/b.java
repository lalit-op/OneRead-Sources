package w4;

import a.m;
import androidx.lifecycle.f;
import androidx.lifecycle.k;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import java.io.PrintWriter;
import t3.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f17497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0214b f17498b;

    public static class a<D> extends k<D> {
        @Override // androidx.lifecycle.k, androidx.lifecycle.LiveData
        public final void c(D d) {
            super.c(d);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #0 : ");
            m.o(sb2, null);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: w4.b$b, reason: collision with other inner class name */
    public static class C0214b extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f17499c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i<a> f17500b = new i<>();

        /* JADX INFO: renamed from: w4.b$b$a */
        public static class a {
        }

        @Override // androidx.lifecycle.o
        public final void a() {
            i<a> iVar = this.f17500b;
            if (iVar.f() > 0) {
                iVar.g(0).getClass();
                throw null;
            }
            int i10 = iVar.d;
            Object[] objArr = iVar.f16216c;
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = null;
            }
            iVar.d = 0;
            iVar.f16214a = false;
        }
    }

    public b(f fVar, q qVar) {
        this.f17497a = fVar;
        Object obj = C0214b.f17499c;
        String canonicalName = C0214b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        o oVarA = qVar.f3892a.get(strConcat);
        if (!C0214b.class.isInstance(oVarA)) {
            oVarA = obj instanceof p ? ((p) obj).a() : new C0214b();
            o oVarPut = qVar.f3892a.put(strConcat, oVarA);
            if (oVarPut != null) {
                oVarPut.a();
            }
        }
        this.f17498b = (C0214b) oVarA;
    }

    @Deprecated
    public final void b(String str, PrintWriter printWriter) {
        i<a> iVar = this.f17498b.f17500b;
        if (iVar.f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (iVar.f() <= 0) {
                return;
            }
            a aVarG = iVar.g(0);
            printWriter.print(str);
            printWriter.print("  #");
            if (iVar.f16214a) {
                iVar.c();
            }
            printWriter.print(iVar.f16215b[0]);
            printWriter.print(": ");
            printWriter.println(aVarG.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        m.o(sb2, this.f17497a);
        sb2.append("}}");
        return sb2.toString();
    }
}
