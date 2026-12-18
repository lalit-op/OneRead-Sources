package f3;

import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public final class v extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10982c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(int i10) {
        super(40);
        this.f10982c = i10;
        if (i10 == 1) {
            super(34);
            this.d = -1;
        } else {
            if (i10 == 2) {
                super(48);
                return;
            }
            if (i10 == 3) {
                super(17);
            } else if (i10 != 4) {
            } else {
                super(20);
            }
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        double d;
        int i10 = this.f10982c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                dVar.f10542h[i11] = null;
                break;
            case 1:
                Stack stack = dVar.f10556w;
                if (!stack.empty()) {
                    e3.d.a aVar = (e3.d.a) stack.pop();
                    dVar.f10551q = aVar.f10563f;
                    dVar.f10548n = aVar.f10562e;
                    dVar.f10554u = aVar.f10561c;
                    dVar.f10549o = aVar.d;
                    dVar.f10550p = aVar.f10564g;
                    dVar.f10553s = aVar.f10565h;
                    dVar.f10555v = null;
                    dVar.m(dVar.f10543i);
                    dVar.f10541g.setMatrix(aVar.f10560b);
                    dVar.k(aVar.f10559a);
                }
                dVar.f10541g.restore();
                break;
            case 2:
                break;
            case 3:
                if (i11 != 8) {
                    if (i11 == 5) {
                        d = 0.0254d;
                    } else if (i11 == 3) {
                        d = 0.01d;
                    } else if (i11 == 7) {
                        dVar.f10539e = true;
                        dVar.g();
                    } else if (i11 == 4) {
                        d = 0.254d;
                    } else if (i11 == 2) {
                        d = 0.1d;
                    } else if (i11 == 1) {
                        AffineTransform.getScaleInstance(1.0d, -1.0d);
                    } else if (i11 == 6) {
                        d = e3.d.B;
                    }
                    AffineTransform.getScaleInstance(d, d);
                } else {
                    dVar.f10539e = false;
                }
                break;
            default:
                dVar.f10552r = i11;
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10982c) {
            case 0:
                return new v((int) cVar.m(), 0);
            case 1:
                return new v((int) cVar.m(), 1);
            case 2:
                return new v((int) cVar.m(), 2);
            case 3:
                return new v((int) cVar.m(), 3);
            default:
                return new v((int) cVar.m(), 4);
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10982c;
        int i11 = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  index: 0x" + Integer.toHexString(i11);
            case 1:
                return super.toString() + "\n  savedDC: " + i11;
            case 2:
                return super.toString() + "\n  index: 0x" + Integer.toHexString(i11);
            case 3:
                return super.toString() + "\n  mode: " + i11;
            default:
                return super.toString() + "\n  mode: " + i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(int i10, int i11) {
        this(0);
        this.f10982c = i11;
        if (i11 == 1) {
            this(1);
            this.d = i10;
            return;
        }
        if (i11 == 2) {
            this(2);
            this.d = i10;
        } else if (i11 == 3) {
            this(3);
            this.d = i10;
        } else if (i11 != 4) {
            this.d = i10;
        } else {
            this(4);
            this.d = i10;
        }
    }
}
