package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3440c;

    public Placeholder(Context context) {
        super(context);
        this.f3438a = -1;
        this.f3439b = null;
        this.f3440c = 4;
        a(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3438a = -1;
        this.f3439b = null;
        this.f3440c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3438a = -1;
        this.f3439b = null;
        this.f3440c = 4;
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f3440c);
        this.f3438a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.d);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f3438a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3438a);
                } else if (index == 1) {
                    this.f3440c = typedArrayObtainStyledAttributes.getInt(index, this.f3440c);
                }
            }
        }
    }

    public View getContent() {
        return this.f3439b;
    }

    public int getEmptyVisibility() {
        return this.f3440c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(FunctionEval.FunctionID.EXTERNAL_FUNC, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f3438a == i10) {
            return;
        }
        View view = this.f3439b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f3439b.getLayoutParams()).f3387a0 = false;
            this.f3439b = null;
        }
        this.f3438a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f3440c = i10;
    }
}
