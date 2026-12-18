package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public boolean A;
    public final int B;
    public boolean C;
    public float D;
    public float E;
    public final int F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4244r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4245s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f4248w;
    public final Rect x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4249y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4250z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4255a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4255a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f4248w = paint;
        this.x = new Rect();
        this.f4249y = FunctionEval.FunctionID.EXTERNAL_FUNC;
        this.f4250z = false;
        this.A = false;
        int i10 = this.f4267n;
        this.f4243q = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f4244r = (int) ((3.0f * f10) + 0.5f);
        this.f4245s = (int) ((6.0f * f10) + 0.5f);
        this.t = (int) (64.0f * f10);
        this.f4247v = (int) ((16.0f * f10) + 0.5f);
        this.B = (int) ((1.0f * f10) + 0.5f);
        this.f4246u = (int) ((f10 * 32.0f) + 0.5f);
        this.F = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f4256b.setFocusable(true);
        this.f4256b.setOnClickListener(new a());
        this.d.setFocusable(true);
        this.d.setOnClickListener(new b());
        if (getBackground() == null) {
            this.f4250z = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final void c(float f10, int i10, boolean z10) {
        int height = getHeight();
        TextView textView = this.f4257c;
        int left = textView.getLeft();
        int i11 = this.f4247v;
        int right = textView.getRight() + i11;
        int i12 = height - this.f4244r;
        Rect rect = this.x;
        rect.set(left - i11, i12, right, height);
        super.c(f10, i10, z10);
        this.f4249y = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i11, i12, textView.getRight() + i11, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f4250z;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f4246u);
    }

    public int getTabIndicatorColor() {
        return this.f4243q;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f4257c;
        int left = textView.getLeft();
        int i10 = this.f4247v;
        int i11 = left - i10;
        int right = textView.getRight() + i10;
        int i12 = height - this.f4244r;
        Paint paint = this.f4248w;
        paint.setColor((this.f4249y << 24) | (this.f4243q & 16777215));
        float f10 = right;
        float f11 = height;
        canvas.drawRect(i11, i12, f10, f11, paint);
        if (this.f4250z) {
            paint.setColor((this.f4243q & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.B, getWidth() - getPaddingRight(), f11, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.C) {
            return false;
        }
        float x = motionEvent.getX();
        float y7 = motionEvent.getY();
        if (action == 0) {
            this.D = x;
            this.E = y7;
            this.C = false;
        } else if (action == 1) {
            TextView textView = this.f4257c;
            int left = textView.getLeft();
            int i10 = this.f4247v;
            if (x < left - i10) {
                viewPager = this.f4255a;
                currentItem = viewPager.getCurrentItem() - 1;
            } else if (x > textView.getRight() + i10) {
                viewPager = this.f4255a;
                currentItem = viewPager.getCurrentItem() + 1;
            }
            viewPager.setCurrentItem(currentItem);
        } else if (action == 2) {
            float fAbs = Math.abs(x - this.D);
            int i11 = this.F;
            if (fAbs > i11 || Math.abs(y7 - this.E) > i11) {
                this.C = true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        if (this.A) {
            return;
        }
        this.f4250z = (i10 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.A) {
            return;
        }
        this.f4250z = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        if (this.A) {
            return;
        }
        this.f4250z = i10 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.f4250z = z10;
        this.A = true;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.f4245s;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setTabIndicatorColor(int i10) {
        this.f4243q = i10;
        this.f4248w.setColor(i10);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i10) {
        setTabIndicatorColor(androidx.core.content.a.b(getContext(), i10));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i10) {
        int i11 = this.t;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setTextSpacing(i10);
    }
}
