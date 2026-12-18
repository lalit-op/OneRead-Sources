package f3;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10958c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(int i10) {
        super(18);
        this.f10958c = i10;
        if (i10 != 1) {
        } else {
            super(58);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10958c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                dVar.f10549o = i11;
                break;
            default:
                dVar.f10551q = i11;
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10958c) {
            case 0:
                return new q1((int) cVar.m(), 0);
            default:
                return new q1((int) cVar.m(), 1);
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10958c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  mode: " + i11;
            default:
                return super.toString() + "\n  limit: " + i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q1(int i10, int i11) {
        this(0);
        this.f10958c = i11;
        if (i11 != 1) {
            this.d = i10;
        } else {
            this(1);
            this.d = i10;
        }
    }
}
