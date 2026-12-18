package t0;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class d extends b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f16143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16144o;

    public static class a extends b.c {
        public int[][] H;

        public a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.H = aVar.H;
            } else {
                this.H = new int[this.f16124g.length][];
            }
        }

        @Override // t0.b.c
        public void e() {
            int[][] iArr = this.H;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.H[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.H = iArr2;
        }

        public final int f(int[] iArr) {
            int[][] iArr2 = this.H;
            int i10 = this.f16125h;
            for (int i11 = 0; i11 < i10; i11++) {
                if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }
    }

    public d() {
    }

    public d(a aVar, Resources resources) {
        e(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // t0.b, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // t0.b
    public void e(b.c cVar) {
        this.f16106a = cVar;
        int i10 = this.f16111g;
        if (i10 >= 0) {
            Drawable drawableD = cVar.d(i10);
            this.f16108c = drawableD;
            if (drawableD != null) {
                c(drawableD);
            }
        }
        this.d = null;
        if (cVar instanceof a) {
            this.f16143n = (a) cVar;
        }
    }

    @Override // t0.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a(this.f16143n, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // t0.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f16144o) {
            super.mutate();
            this.f16143n.e();
            this.f16144o = true;
        }
        return this;
    }

    @Override // t0.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iF = this.f16143n.f(iArr);
        if (iF < 0) {
            iF = this.f16143n.f(StateSet.WILD_CARD);
        }
        return d(iF) || zOnStateChange;
    }
}
