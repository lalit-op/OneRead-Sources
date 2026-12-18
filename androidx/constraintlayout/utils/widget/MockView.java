package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import wc.a;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f3336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f3338c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f3341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3345k;

    public MockView(Context context) {
        super(context);
        this.f3336a = new Paint();
        this.f3337b = new Paint();
        this.f3338c = new Paint();
        this.d = true;
        this.f3339e = true;
        this.f3340f = null;
        this.f3341g = new Rect();
        this.f3342h = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0, 0);
        this.f3343i = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 200, 200, 200);
        this.f3344j = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 50, 50, 50);
        this.f3345k = 4;
        a(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3336a = new Paint();
        this.f3337b = new Paint();
        this.f3338c = new Paint();
        this.d = true;
        this.f3339e = true;
        this.f3340f = null;
        this.f3341g = new Rect();
        this.f3342h = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0, 0);
        this.f3343i = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 200, 200, 200);
        this.f3344j = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 50, 50, 50);
        this.f3345k = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3336a = new Paint();
        this.f3337b = new Paint();
        this.f3338c = new Paint();
        this.d = true;
        this.f3339e = true;
        this.f3340f = null;
        this.f3341g = new Rect();
        this.f3342h = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0, 0);
        this.f3343i = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 200, 200, 200);
        this.f3344j = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, 50, 50, 50);
        this.f3345k = 4;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f18516n);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f3340f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == 0) {
                    this.f3342h = typedArrayObtainStyledAttributes.getColor(index, this.f3342h);
                } else if (index == 2) {
                    this.f3344j = typedArrayObtainStyledAttributes.getColor(index, this.f3344j);
                } else if (index == 3) {
                    this.f3343i = typedArrayObtainStyledAttributes.getColor(index, this.f3343i);
                } else if (index == 5) {
                    this.f3339e = typedArrayObtainStyledAttributes.getBoolean(index, this.f3339e);
                }
            }
        }
        if (this.f3340f == null) {
            try {
                this.f3340f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i11 = this.f3342h;
        Paint paint = this.f3336a;
        paint.setColor(i11);
        paint.setAntiAlias(true);
        int i12 = this.f3343i;
        Paint paint2 = this.f3337b;
        paint2.setColor(i12);
        paint2.setAntiAlias(true);
        this.f3338c.setColor(this.f3344j);
        this.f3345k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f3345k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f10 = width;
            float f11 = height;
            canvas.drawLine(0.0f, 0.0f, f10, f11, this.f3336a);
            canvas.drawLine(0.0f, f11, f10, 0.0f, this.f3336a);
            canvas.drawLine(0.0f, 0.0f, f10, 0.0f, this.f3336a);
            canvas.drawLine(f10, 0.0f, f10, f11, this.f3336a);
            canvas.drawLine(f10, f11, 0.0f, f11, this.f3336a);
            canvas.drawLine(0.0f, f11, 0.0f, 0.0f, this.f3336a);
        }
        String str = this.f3340f;
        if (str == null || !this.f3339e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f3337b;
        Rect rect = this.f3341g;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i10 = rect.left;
        int i11 = this.f3345k;
        rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
        canvas.drawRect(rect, this.f3338c);
        canvas.drawText(this.f3340f, fWidth, fHeight, paint);
    }
}
