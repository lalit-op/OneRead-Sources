package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 extends CoroutineDispatcher {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13552c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f3.o0 f13553e;

    public final void Y() {
        long j10 = this.f13552c - 4294967296L;
        this.f13552c = j10;
        if (j10 <= 0 && this.d) {
            shutdown();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Serializable, java.lang.Object[]] */
    public final void Z(z<?> zVar) {
        f3.o0 o0Var = this.f13553e;
        if (o0Var == null) {
            o0Var = new f3.o0();
            this.f13553e = o0Var;
        }
        Object[] objArr = (Object[]) o0Var.d;
        int i10 = o0Var.f10928c;
        objArr[i10] = zVar;
        int length = (objArr.length - 1) & (i10 + 1);
        o0Var.f10928c = length;
        int i11 = o0Var.f10927b;
        if (length == i11) {
            int length2 = objArr.length;
            ?? r3 = new Object[length2 << 1];
            fh.b.Y(objArr, r3, 0, i11, 0, 10);
            Object[] objArr2 = (Object[]) o0Var.d;
            int length3 = objArr2.length;
            int i12 = o0Var.f10927b;
            fh.b.Y(objArr2, r3, length3 - i12, 0, i12, 4);
            o0Var.d = r3;
            o0Var.f10927b = 0;
            o0Var.f10928c = length2;
        }
    }

    public final void a0(boolean z10) {
        this.f13552c = (z10 ? 4294967296L : 1L) + this.f13552c;
        if (z10) {
            return;
        }
        this.d = true;
    }

    public final boolean b0() {
        f3.o0 o0Var = this.f13553e;
        if (o0Var == null) {
            return false;
        }
        int i10 = o0Var.f10927b;
        Object obj = null;
        if (i10 != o0Var.f10928c) {
            Object[] objArr = (Object[]) o0Var.d;
            Object obj2 = objArr[i10];
            objArr[i10] = null;
            o0Var.f10927b = (i10 + 1) & (objArr.length - 1);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            obj = obj2;
        }
        z zVar = (z) obj;
        if (zVar == null) {
            return false;
        }
        zVar.run();
        return true;
    }

    public void shutdown() {
    }
}
