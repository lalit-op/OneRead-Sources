package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes2.dex */
public class i extends k8 {
    public static final int DEFAULT_HEIGHT = 20;
    private int fixedHeight;

    public i(Context context) {
        this(context, null);
    }

    public i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.fixedHeight = -1;
        this.fixedHeight = d9.a(20, context);
    }

    @Override // com.my.target.k8, android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.fixedHeight >= 0) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setFixedHeight(int i10) {
        this.fixedHeight = i10;
    }

    @Override // com.my.target.k8, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        int paddingTop;
        int width;
        int i10 = this.fixedHeight;
        int height = 0;
        if (i10 >= 0) {
            paddingTop = (i10 - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
        } else {
            paddingTop = -1;
        }
        if (paddingTop >= 0) {
            if (bitmap != null) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = 0;
            }
            setMeasuredDimension(getPaddingRight() + getPaddingLeft() + ((int) (paddingTop * (height > 0 ? width / height : 0.0f))), this.fixedHeight);
        }
        super.setImageBitmap(bitmap);
    }

    @Override // com.my.target.k8, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        int paddingTop;
        int intrinsicWidth;
        int i10 = this.fixedHeight;
        int intrinsicHeight = 0;
        if (i10 >= 0) {
            paddingTop = (i10 - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
        } else {
            paddingTop = -1;
        }
        if (paddingTop >= 0) {
            if (drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
                intrinsicHeight = drawable.getIntrinsicHeight();
            } else {
                intrinsicWidth = 0;
            }
            setMeasuredDimension(getPaddingRight() + getPaddingLeft() + ((int) (paddingTop * (intrinsicHeight > 0 ? intrinsicWidth / intrinsicHeight : 0.0f))), this.fixedHeight);
        }
        super.setImageDrawable(drawable);
    }
}
