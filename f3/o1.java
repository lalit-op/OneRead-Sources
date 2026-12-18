package f3;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10929c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(int i10) {
        super(37);
        this.f10929c = i10;
        if (i10 == 1) {
            super(98);
        } else if (i10 != 2) {
        } else {
            super(19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10;
        j0 j0Var;
        int i11 = this.f10929c;
        int i12 = this.d;
        switch (i11) {
            case 0:
                if (i12 < 0) {
                    j0[] j0VarArr = x1.f10988a;
                    if (i12 >= 0) {
                        throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Value does not represent a stock object: ", i12));
                    }
                    int i13 = Integer.MIN_VALUE ^ i12;
                    if (i13 >= 20) {
                        throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Stock object is out of bounds: ", i13));
                    }
                    j0Var = x1.f10988a[i13];
                    if (j0Var == null) {
                        throw new UnsupportedOperationException(alldocumentreader.office.viewer.filereader.utils.d.b("Stock object not yet supported: ", i13));
                    }
                } else {
                    j0Var = dVar.f10542h[i12];
                }
                if (j0Var != null) {
                    j0Var.a(dVar);
                    return;
                }
                return;
            case 1:
                return;
            default:
                if (i12 != 2) {
                    i10 = i12 != 1 ? 0 : 1;
                }
                dVar.f10548n = i10;
                return;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10929c) {
            case 0:
                return new o1((int) cVar.m(), 0);
            case 1:
                return new o1((int) cVar.m(), 1);
            default:
                return new o1((int) cVar.m(), 2);
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10929c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  index: 0x" + Integer.toHexString(i11);
            case 1:
                return super.toString() + "\n  mode: " + i11;
            default:
                return super.toString() + "\n  mode: " + i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o1(int i10, int i11) {
        this(0);
        this.f10929c = i11;
        if (i11 == 1) {
            this(1);
            this.d = i10;
        } else if (i11 != 2) {
            this.d = i10;
        } else {
            this(2);
            this.d = i10;
        }
    }
}
