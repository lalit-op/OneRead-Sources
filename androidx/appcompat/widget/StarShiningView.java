package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class StarShiningView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f2154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f2155c;

    public StarShiningView(Context context) {
        super(context);
        a();
    }

    public StarShiningView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public StarShiningView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }

    public final void a() {
        this.f2153a = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.lib_rate_star);
        this.f2154b = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.lib_rate_shining_right);
        this.f2155c = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float width = (this.f2153a.getWidth() / 2.0f) + (getWidth() / 2.0f);
        float height = (getHeight() / 2.0f) - (this.f2153a.getHeight() / 2.0f);
        if (this.f2154b.getWidth() + width > getWidth()) {
            width = getWidth() - this.f2154b.getWidth();
        }
        if (height - this.f2154b.getHeight() < 0.0f) {
            height = this.f2154b.getHeight();
        }
        if (width - (getWidth() / 2.0f) > (getHeight() / 2.0f) - height) {
            width = ((getHeight() / 2.0f) + (getWidth() / 2.0f)) - height;
        } else {
            height = (getHeight() / 2.0f) - (width - (getWidth() / 2.0f));
        }
        Bitmap bitmap = this.f2154b;
        canvas.drawBitmap(bitmap, width, height - bitmap.getHeight(), this.f2155c);
    }

    public void setRtl(boolean z10) {
    }
}
