package f3;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10946c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(int i10) {
        super(57);
        this.f10946c = i10;
        if (i10 == 1) {
            super(16);
        } else if (i10 != 2) {
        } else {
            super(21);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10946c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                dVar.x = i11;
                break;
            case 2:
                int i12 = 2;
                if (i11 != 3) {
                    if (i11 == 4) {
                        i12 = 4;
                    } else {
                        i12 = (i11 == 1 || i11 == 2) ? 8 : 1;
                    }
                }
                dVar.f10553s = i12;
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10946c) {
            case 0:
                return new p1((int) cVar.m(), 0);
            case 1:
                return new p1((int) cVar.m(), 1);
            default:
                return new p1((int) cVar.m(), 2);
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10946c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  direction: " + i11;
            case 1:
                return super.toString() + "\n  flags: " + i11;
            default:
                return super.toString() + "\n  mode: " + i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p1(int i10, int i11) {
        this(0);
        this.f10946c = i11;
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
