package alldocumentreader.office.viewer.filereader.view.shadow;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import c7.f;
import com.bumptech.glide.i;
import com.bumptech.glide.j;
import fd.b;
import j7.h;
import j7.q;
import p.c;
import p.e;
import p.g;
import s7.d;

/* JADX INFO: loaded from: classes.dex */
public class ShadowLayout extends FrameLayout {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public float H;
    public int I;
    public int J;
    public float K;
    public float L;
    public boolean M;
    public Drawable N;
    public int O;
    public int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f1154a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TextView f1155a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1156b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1157b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1158c;
    public int c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f1159d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1160e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f1161e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1162f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Paint f1163f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1164g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Path f1165g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1166h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View.OnClickListener f1167h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1175p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f1178s;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1181w;
    public GradientDrawable x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f1182y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f1183z;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            ShadowLayout shadowLayout = ShadowLayout.this;
            shadowLayout.removeOnLayoutChangeListener(this);
            shadowLayout.setSelected(shadowLayout.isSelected());
        }
    }

    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1178s = new RectF();
        this.f1180v = true;
        this.B = -101;
        this.K = -1.0f;
        this.L = -1.0f;
        this.O = -101;
        this.P = -1;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, rb.a.f15831f);
        this.f1181w = typedArrayObtainStyledAttributes.getInt(23, 1);
        if (d()) {
            this.I = typedArrayObtainStyledAttributes.getColor(25, -101);
            this.K = typedArrayObtainStyledAttributes.getDimension(29, -1.0f);
            float dimension = typedArrayObtainStyledAttributes.getDimension(28, -1.0f);
            this.L = dimension;
            if (this.I == -101) {
                throw new UnsupportedOperationException(b.t("AWgPcABNNWQ15MC6Hk8sRWxEc1MLTAROJiyKnOHox76VvcBzEXI1azVfG28/bxrls7w=", "ccaiuSsd"));
            }
            float f10 = this.K;
            if (f10 == -1.0f) {
                throw new UnsupportedOperationException(b.t("KmgncDFNCmRV5PK6Hk91RQVENlM4TH9OAyyCnMbo1r6+vehzIHIKa1VfLmEgaGZpPnQf5fC8", "FCYFTerq"));
            }
            if ((f10 == -1.0f && dimension != -1.0f) || (f10 != -1.0f && dimension == -1.0f)) {
                throw new UnsupportedOperationException(b.t("lr3R5/GovrrW6OGatLrX6I251KHFLKi/1OmVu7qu/efProq7wOTii2LkwKq2sfbms6fdvNlTJWE1b0NMM3ksdQZfBmw6cy5yP2sdXzdhG2hkaVZ0K+/xjAJoVWQ9dw9hC28bdDpoNl8jdApvOGU3ZFJzWkcicA==", "Q4RCd0ws"));
            }
            Paint paint = new Paint();
            this.f1163f0 = paint;
            paint.setAntiAlias(true);
            this.f1163f0.setColor(this.I);
            this.f1163f0.setStyle(Paint.Style.STROKE);
            this.f1163f0.setPathEffect(new DashPathEffect(new float[]{this.K, this.L}, 0.0f));
            this.f1165g0 = new Path();
        } else {
            this.f1180v = !typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f1170k = !typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f1171l = !typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f1173n = !typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f1172m = !typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f1162f = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
            this.f1164g = typedArrayObtainStyledAttributes.getDimension(6, -1.0f);
            this.f1168i = typedArrayObtainStyledAttributes.getDimension(5, -1.0f);
            this.f1166h = typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
            this.f1169j = typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(19, 0.0f);
            this.f1158c = dimension2;
            if (dimension2 == 0.0f) {
                this.f1180v = false;
            }
            this.d = typedArrayObtainStyledAttributes.getDimension(20, 0.0f);
            this.f1160e = typedArrayObtainStyledAttributes.getDimension(21, 0.0f);
            this.f1156b = typedArrayObtainStyledAttributes.getColor(13, -7829368);
            this.f1179u = typedArrayObtainStyledAttributes.getBoolean(22, true);
            this.A = -1;
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(10);
            if (drawable != null) {
                if (drawable instanceof ColorDrawable) {
                    this.A = ((ColorDrawable) drawable).getColor();
                } else {
                    this.f1182y = drawable;
                }
            }
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(12);
            if (drawable2 != null) {
                if (drawable2 instanceof ColorDrawable) {
                    this.B = ((ColorDrawable) drawable2).getColor();
                } else {
                    this.f1183z = drawable2;
                }
            }
            if (this.B != -101 && this.f1182y != null) {
                throw new UnsupportedOperationException(b.t("gL3y5/Coqbq2UyVhMG89TAd5OXU2XxtsCWwSeSB1IUIFYyZnFm84blRfOXIhZa+x+ObWp628/+XphZqh9OXQiIyu8+fZrh5oUWQidxhhM28TdAloLl8fYS9vBnQNYTZrA3IidQpkqLGu5s2nt4DI5N6Uvq78586uv6Lv6Mays5fS7/GMgb/I6ZG7qb/J5saBj4Pr5Pq6mqLK6Pqy", "yVCkVsOU"));
            }
            if (this.f1182y == null && this.f1183z != null) {
                throw new UnsupportedOperationException(b.t("3b2J596onrq2UyJhN29GTDt5GHUEX15sGWwKeSl1DEJYY11nOG8PblRfPnImZdSxxOb3p5+8uuX5hYKh/eX9iNGuiOf3riloUWQldx9hSG8vdChoHF9aYT9vHnQEYRtrXnJZdSRkn7Gu5sqnsICz5OKUn67O54uuo5vV58+HnpeP74qMr7//6ZG7rr/O5r2Bs4PK5Mi605v45+KH", "bb96Jzsq"));
            }
            this.I = typedArrayObtainStyledAttributes.getColor(25, -101);
            int color = typedArrayObtainStyledAttributes.getColor(26, -101);
            this.J = color;
            if (this.I == -101 && color != -101) {
                throw new UnsupportedOperationException(b.t("gL3y5/Coqbq2UyVhMG89TAd5OXU2XxtsJ3MHcgFrE0MLbCJyO3Q/dVXl/J6ygO3v2oyzv8fp0rudhfvowL6RvcpTJWEAbzpMUXkidSBfImw5cyJyLWsWQxdsHHKLsejm5Kc=", "tBuDxsnv"));
            }
            this.H = typedArrayObtainStyledAttributes.getDimension(27, (int) ((getContext().getResources().getDisplayMetrics().density * 1.0f) + 0.5f));
            this.K = typedArrayObtainStyledAttributes.getDimension(29, -1.0f);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(28, -1.0f);
            this.L = dimension3;
            float f11 = this.K;
            if ((f11 == -1.0f && dimension3 != -1.0f) || (f11 != -1.0f && dimension3 == -1.0f)) {
                throw new UnsupportedOperationException(b.t("or2N5+Sosrq26NOatLqO6OS5kaH2LNO/w+nKu66uxuf7rta71eTuiwLk8qq2sa/m2qeYvOpTXmEibxxMJ3kXdTJfWmwvcyJyX2svXzdhQmgNaRN0GO+KjBVoCmQpdzRhP29HdC9oOl9DdDhvOGVuZDtzH0cRcA==", "tiF2pVHO"));
            }
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(11);
            if (drawable3 != null) {
                if (drawable3 instanceof ColorDrawable) {
                    this.O = ((ColorDrawable) drawable3).getColor();
                } else {
                    this.N = drawable3;
                }
            }
            this.C = typedArrayObtainStyledAttributes.getColor(24, -101);
            this.D = typedArrayObtainStyledAttributes.getColor(3, -101);
            int color2 = typedArrayObtainStyledAttributes.getColor(9, -101);
            this.E = color2;
            if (this.C != -101 && color2 == -101) {
                throw new UnsupportedOperationException(b.t("lr3R5/GovrrWUxBhN28fTFJ5XXU3XyVsLnMiYUV0Nm8ebxzm3ZC/j8jozbe2p+PourLdvM/l8oWYoe3mp62chf/n1YiDrfjo2bIraDJkB3d/YUtvNnQSaB1fM25TQxpsHXI=", "qV7uYSQ3"));
            }
            int i11 = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.F = i11;
            if (i11 % 45 != 0) {
                throw new IllegalArgumentException(b.t("KGkjZQVybWdCYSlpMW4+IBRlJ3UrchZzSidVbl9sJidEYTl0FmkvdURlbXQ7IChlRmF2bTdsB2kabFEgV2ZjNDU=", "3uPDj48C"));
            }
            if (this.f1181w == 3) {
                if (this.A == -101 || this.B == -101) {
                    throw new NullPointerException(b.t("lr3R5/GovrrWUxBhN28fTFJ5XXU359eEt7D45tSi1brL79KMgL/f6fG7kK7t59Wu172N59eoqbrXUyRhA29FTBN5AXURXzJsD2wZeTx1HEJSY1lnMW84bjXl3oyDvY3n5qiKuuNTMmE0bw9MMnkHdUdfWmwcbCx5PnU4QgZjWWcAbxtuAV8uciVlnbHN5uin3Ly+5PuUqbjr6e6cj4mA5fK8", "QLg2nVaN"));
                }
                if (this.f1182y != null) {
                    this.f1181w = 1;
                }
            }
            this.P = typedArrayObtainStyledAttributes.getResourceId(2, -1);
            this.f1157b0 = typedArrayObtainStyledAttributes.getColor(31, -101);
            this.c0 = typedArrayObtainStyledAttributes.getColor(32, -101);
            this.f1159d0 = typedArrayObtainStyledAttributes.getString(30);
            this.f1161e0 = typedArrayObtainStyledAttributes.getString(33);
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.M = z10;
            setClickable(z10);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (d()) {
            return;
        }
        Paint paint2 = new Paint();
        this.f1154a = paint2;
        paint2.setAntiAlias(true);
        this.f1154a.setStyle(Paint.Style.FILL);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.x = gradientDrawable;
        int i12 = this.A;
        gradientDrawable.setColors(new int[]{i12, i12});
        int i13 = this.I;
        if (i13 != -101) {
            this.G = i13;
        }
        g();
    }

    public final void a() {
        View view;
        if (this.f1181w != 1 || (view = this.t) == null) {
            return;
        }
        if (this.M) {
            Drawable drawable = this.f1182y;
            if (drawable != null) {
                h(drawable, b.t("EWgPbgJlCXc5dBtoEGwBY1hhUGxl", "XGSpoutJ"));
            } else if (view.getBackground() != null) {
                this.t.getBackground().setAlpha(0);
            }
            GradientDrawable gradientDrawable = this.x;
            int i10 = this.A;
            gradientDrawable.setColors(new int[]{i10, i10});
        } else if (this.O != -101) {
            if (this.f1182y != null) {
                view.getBackground().setAlpha(0);
            }
            GradientDrawable gradientDrawable2 = this.x;
            int i11 = this.O;
            gradientDrawable2.setColors(new int[]{i11, i11});
        } else {
            Drawable drawable2 = this.N;
            if (drawable2 == null) {
                return;
            }
            h(drawable2, b.t("B2gsbgNlHndZdC5oF2wjYw1hNGxl", "1hnZiKTf"));
            this.x.setColors(new int[]{Color.parseColor(b.t("UTBeMFUwajAw", "lOhYFv5i")), Color.parseColor(b.t("RzB9MFQwfTAw", "Z44YN2QU"))});
        }
        postInvalidate();
    }

    public final float[] b(int i10) {
        float f10 = this.f1164g;
        if (f10 == -1.0f) {
            f10 = this.f1162f;
        }
        int i11 = (int) f10;
        int i12 = i10 / 2;
        if (i11 > i12) {
            i11 = i12;
        }
        float f11 = this.f1166h;
        if (f11 == -1.0f) {
            f11 = this.f1162f;
        }
        int i13 = (int) f11;
        if (i13 > i12) {
            i13 = i12;
        }
        float f12 = this.f1169j;
        if (f12 == -1.0f) {
            f12 = this.f1162f;
        }
        int i14 = (int) f12;
        if (i14 > i12) {
            i14 = i12;
        }
        float f13 = this.f1168i;
        int i15 = f13 == -1.0f ? (int) this.f1162f : (int) f13;
        if (i15 <= i12) {
            i12 = i15;
        }
        float f14 = i11;
        float f15 = i13;
        float f16 = i14;
        float f17 = i12;
        return new float[]{f14, f14, f15, f15, f16, f16, f17, f17};
    }

    public final void c(GradientDrawable gradientDrawable) {
        GradientDrawable.Orientation orientation;
        if (this.M) {
            int i10 = this.D;
            gradientDrawable.setColors(i10 == -101 ? new int[]{this.C, this.E} : new int[]{this.C, i10, this.E});
            int i11 = this.F;
            if (i11 < 0) {
                this.F = (i11 % 360) + 360;
            }
            switch ((this.F % 360) / 45) {
                case 0:
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    break;
                case 1:
                    orientation = GradientDrawable.Orientation.BL_TR;
                    break;
                case 2:
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    break;
                case 3:
                    orientation = GradientDrawable.Orientation.BR_TL;
                    break;
                case 4:
                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    break;
                case 5:
                    orientation = GradientDrawable.Orientation.TR_BL;
                    break;
                case 6:
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    break;
                case 7:
                    orientation = GradientDrawable.Orientation.TL_BR;
                    break;
                default:
                    return;
            }
            gradientDrawable.setOrientation(orientation);
        }
    }

    public final boolean d() {
        return this.f1181w == 4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = this.f1178s;
        int i10 = (int) (rectF.bottom - rectF.top);
        if (getChildAt(0) != null) {
            if (this.f1164g == -1.0f && this.f1168i == -1.0f && this.f1166h == -1.0f && this.f1169j == -1.0f) {
                float f10 = i10 / 2;
                if (this.f1162f > f10) {
                    Path path = new Path();
                    path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
                    canvas.clipPath(path);
                } else {
                    Path path2 = new Path();
                    float f11 = this.f1162f;
                    path2.addRoundRect(rectF, f11, f11, Path.Direction.CW);
                    canvas.clipPath(path2);
                }
            } else {
                float[] fArrB = b(i10);
                Path path3 = new Path();
                path3.addRoundRect(this.f1174o, this.f1175p, getWidth() - this.f1176q, getHeight() - this.f1177r, fArrB, Path.Direction.CW);
                canvas.clipPath(path3);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (d()) {
            throw new RuntimeException(b.t("F2gscAFNImRV5PW6GU8ORTlEF1MKTDpOMiywuMPl1YGMrvXoyr6qvZ7m4KSxsdTm5qc=", "rxnRwTNP"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0163  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0170  */
    public final void f(int i10, int i11) {
        String str;
        String str2;
        float fAbs;
        float fAbs2;
        if (!this.f1180v) {
            if (getChildAt(0) == null) {
                Drawable drawable = this.f1182y;
                if (drawable != null) {
                    this.t = this;
                    if (this.M) {
                        h(drawable, b.t("AWUaQgRjMWcibw1uN0MHbUNhdA==", "b2QXsDJ0"));
                        return;
                    } else {
                        a();
                        return;
                    }
                }
                str = "RzB9MFQwfTAw";
                str2 = "csPu3Psp";
            } else {
                str = "UTBeMFUwajAw";
                str2 = "KhOX0TeB";
            }
            setBackgroundColor(Color.parseColor(b.t(str, str2)));
            return;
        }
        int i12 = this.f1156b;
        if (Color.alpha(i12) == 255) {
            String hexString = Integer.toHexString(Color.red(i12));
            String hexString2 = Integer.toHexString(Color.green(i12));
            String hexString3 = Integer.toHexString(Color.blue(i12));
            if (hexString.length() == 1) {
                hexString = b.t("MA==", "XsfICo7F").concat(hexString);
            }
            if (hexString2.length() == 1) {
                hexString2 = b.t("MA==", "OfirRFpv").concat(hexString2);
            }
            if (hexString3.length() == 1) {
                hexString3 = b.t("MA==", "DzfdL2h8").concat(hexString3);
            }
            String strConcat = b.t("RzJh", "rRgIxw1T") + hexString + hexString2 + hexString3;
            if (!strConcat.startsWith(b.t("Iw==", "MJ3XSGEj"))) {
                strConcat = b.t("Iw==", "RwueWVde").concat(strConcat);
            }
            this.f1156b = Color.parseColor(strConcat);
        }
        float f10 = this.f1162f;
        float f11 = this.f1158c;
        float f12 = this.d;
        float f13 = this.f1160e;
        int i13 = this.f1156b;
        float f14 = f12 / 4.0f;
        float f15 = f13 / 4.0f;
        int i14 = i10 / 4;
        if (i14 == 0) {
            i14 = 1;
        }
        int i15 = i11 / 4;
        if (i15 == 0) {
            i15 = 1;
        }
        float f16 = f10 / 4.0f;
        float f17 = f11 / 4.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF rectF = new RectF(this.f1170k ? f17 : Math.max(Math.max(Math.max(f16, this.f1164g), Math.max(f16, this.f1168i)), f17) / 2.0f, this.f1172m ? f17 : Math.max(Math.max(Math.max(f16, this.f1164g), Math.max(f16, this.f1166h)), f17) / 2.0f, this.f1171l ? i14 - f17 : i14 - (Math.max(Math.max(Math.max(f16, this.f1166h), Math.max(f16, this.f1169j)), f17) / 2.0f), this.f1173n ? i15 - f17 : i15 - (Math.max(Math.max(Math.max(f16, this.f1168i), Math.max(f16, this.f1169j)), f17) / 2.0f));
        if (this.f1179u) {
            if (f15 > 0.0f) {
                rectF.top += f15;
                fAbs = rectF.bottom - f15;
            } else if (f15 < 0.0f) {
                rectF.top = Math.abs(f15) + rectF.top;
                fAbs = rectF.bottom - Math.abs(f15);
            } else {
                if (f14 > 0.0f) {
                    rectF.left += f14;
                    fAbs2 = rectF.right - f14;
                } else if (f14 < 0.0f) {
                    rectF.left = Math.abs(f14) + rectF.left;
                    fAbs2 = rectF.right - Math.abs(f14);
                }
                rectF.right = fAbs2;
            }
            rectF.bottom = fAbs;
            if (f14 > 0.0f) {
                rectF.left += f14;
                fAbs2 = rectF.right - f14;
            } else if (f14 < 0.0f) {
                rectF.left = Math.abs(f14) + rectF.left;
                fAbs2 = rectF.right - Math.abs(f14);
            }
            rectF.right = fAbs2;
        } else {
            rectF.top -= f15;
            rectF.bottom -= f15;
            rectF.right -= f14;
            rectF.left -= f14;
        }
        this.f1154a.setColor(0);
        if (!isInEditMode()) {
            this.f1154a.setShadowLayer(f17 / 2.0f, f14, f15, i13);
        }
        if (this.f1168i == -1.0f && this.f1164g == -1.0f && this.f1166h == -1.0f && this.f1169j == -1.0f) {
            canvas.drawRoundRect(rectF, f16, f16, this.f1154a);
        } else {
            RectF rectF2 = this.f1178s;
            rectF2.left = this.f1174o;
            rectF2.top = this.f1175p;
            rectF2.right = getWidth() - this.f1176q;
            rectF2.bottom = getHeight() - this.f1177r;
            this.f1154a.setAntiAlias(true);
            float f18 = this.f1164g;
            if (f18 == -1.0f) {
                f18 = this.f1162f;
            }
            int i16 = ((int) f18) / 4;
            float f19 = this.f1168i;
            if (f19 == -1.0f) {
                f19 = this.f1162f;
            }
            int i17 = ((int) f19) / 4;
            float f20 = this.f1166h;
            if (f20 == -1.0f) {
                f20 = this.f1162f;
            }
            int i18 = ((int) f20) / 4;
            float f21 = this.f1169j;
            float f22 = i16;
            float f23 = i18;
            float f24 = (f21 == -1.0f ? (int) this.f1162f : (int) f21) / 4;
            float f25 = i17;
            float[] fArr = {f22, f22, f23, f23, f24, f24, f25, f25};
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(path, this.f1154a);
        }
        setBackground(new BitmapDrawable(bitmapCreateBitmap));
    }

    public final void g() {
        if (this.f1180v) {
            float f10 = this.f1158c;
            if (f10 > 0.0f) {
                if (this.f1179u) {
                    int iAbs = (int) (Math.abs(this.d) + f10);
                    int iAbs2 = (int) (Math.abs(this.f1160e) + this.f1158c);
                    if (this.f1170k) {
                        this.f1174o = iAbs;
                    } else {
                        this.f1174o = 0;
                    }
                    if (this.f1172m) {
                        this.f1175p = iAbs2;
                    } else {
                        this.f1175p = 0;
                    }
                    if (this.f1171l) {
                        this.f1176q = iAbs;
                    } else {
                        this.f1176q = 0;
                    }
                    if (this.f1173n) {
                        this.f1177r = iAbs2;
                    } else {
                        this.f1177r = 0;
                    }
                } else {
                    float fAbs = Math.abs(this.f1160e);
                    float f11 = this.f1158c;
                    if (fAbs > f11) {
                        if (this.f1160e > 0.0f) {
                            this.f1160e = f11;
                        } else {
                            this.f1160e = 0.0f - f11;
                        }
                    }
                    float fAbs2 = Math.abs(this.d);
                    float f12 = this.f1158c;
                    if (fAbs2 > f12) {
                        if (this.d > 0.0f) {
                            this.d = f12;
                        } else {
                            this.d = 0.0f - f12;
                        }
                    }
                    if (this.f1172m) {
                        this.f1175p = (int) (f12 - this.f1160e);
                    } else {
                        this.f1175p = 0;
                    }
                    if (this.f1173n) {
                        this.f1177r = (int) (this.f1160e + f12);
                    } else {
                        this.f1177r = 0;
                    }
                    if (this.f1171l) {
                        this.f1176q = (int) (f12 - this.d);
                    } else {
                        this.f1176q = 0;
                    }
                    if (this.f1170k) {
                        this.f1174o = (int) (f12 + this.d);
                    } else {
                        this.f1174o = 0;
                    }
                }
                setPadding(this.f1174o, this.f1175p, this.f1176q, this.f1177r);
            }
        }
    }

    public float getCornerRadius() {
        return this.f1162f;
    }

    public float getShadowLimit() {
        return this.f1158c;
    }

    public final void h(Drawable drawable, String str) {
        i iVarF;
        t7.a iVar;
        i iVarF2;
        t7.a eVar;
        this.t.setTag(R.id.action_container, str);
        View view = this.t;
        if (view == null || drawable == null) {
            return;
        }
        float f10 = this.f1164g;
        if (f10 == -1.0f && this.f1168i == -1.0f && this.f1166h == -1.0f && this.f1169j == -1.0f) {
            float f11 = this.f1162f;
            if (f11 == 0.0f) {
                view.addOnLayoutChangeListener(new p.b(view, drawable, str));
                if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
                    return;
                }
                j jVarE = com.bumptech.glide.b.e(view);
                jVarE.getClass();
                iVarF2 = (i) ((i) new i(jVarE.f5363a, jVarE, Drawable.class, jVarE.f5364b).t(drawable).p(new d().d(f.f5023a)).k(new h())).f(view.getMeasuredWidth(), view.getMeasuredHeight());
                eVar = new c(view);
            } else {
                view.addOnLayoutChangeListener(new p.d(view, drawable, f11, str));
                if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
                    return;
                }
                iVarF2 = com.bumptech.glide.b.e(view).j(drawable).m(new h(), new q((int) f11)).f(view.getMeasuredWidth(), view.getMeasuredHeight());
                eVar = new e(view);
            }
            iVarF2.s(eVar);
            return;
        }
        if (f10 == -1.0f) {
            f10 = this.f1162f;
        }
        int i10 = (int) f10;
        float f12 = this.f1168i;
        if (f12 == -1.0f) {
            f12 = this.f1162f;
        }
        int i11 = (int) f12;
        float f13 = this.f1166h;
        if (f13 == -1.0f) {
            f13 = this.f1162f;
        }
        int i12 = (int) f13;
        float f14 = this.f1169j;
        float f15 = i10;
        float f16 = i11;
        float f17 = i12;
        float f18 = f14 == -1.0f ? (int) this.f1162f : (int) f14;
        if (f15 == 0.0f && f16 == 0.0f && f17 == 0.0f && f18 == 0.0f) {
            view.addOnLayoutChangeListener(new p.f(view, drawable, str));
            if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
                return;
            }
            iVarF = (i) com.bumptech.glide.b.e(view).j(drawable).f(view.getMeasuredWidth(), view.getMeasuredHeight());
            iVar = new g(view);
        } else {
            p.a aVar = new p.a(view.getContext(), f15, f16, f17, f18);
            view.addOnLayoutChangeListener(new p.h(view, drawable, aVar, str));
            if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
                return;
            }
            iVarF = ((i) com.bumptech.glide.b.e(view).j(drawable).k(aVar)).f(view.getMeasuredWidth(), view.getMeasuredHeight());
            iVar = new p.i(view, str);
        }
        iVarF.s(iVar);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        Path path;
        float f11;
        super.onDraw(canvas);
        if (d()) {
            int width = getWidth();
            int height = getHeight();
            Paint paint = this.f1163f0;
            if (width > height) {
                paint.setStrokeWidth(height);
                this.f1165g0.reset();
                f11 = height / 2;
                this.f1165g0.moveTo(0.0f, f11);
                path = this.f1165g0;
                f10 = width;
            } else {
                paint.setStrokeWidth(width);
                this.f1165g0.reset();
                f10 = width / 2;
                this.f1165g0.moveTo(f10, 0.0f);
                float f12 = height;
                path = this.f1165g0;
                f11 = f12;
            }
            path.lineTo(f10, f11);
            canvas.drawPath(this.f1165g0, this.f1163f0);
            return;
        }
        RectF rectF = this.f1178s;
        rectF.left = this.f1174o;
        rectF.top = this.f1175p;
        rectF.right = getWidth() - this.f1176q;
        rectF.bottom = getHeight() - this.f1177r;
        int i10 = (int) (rectF.bottom - rectF.top);
        if (this.I != -101) {
            float f13 = i10 / 2;
            if (this.H > f13) {
                this.H = f13;
            }
        }
        if (this.f1182y == null && this.f1183z == null) {
            float[] fArrB = b(i10);
            if (this.f1181w != 3) {
                this.x.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                if (this.I != -101) {
                    if (this.K != -1.0f) {
                        this.x.setStroke(Math.round(this.H), this.G, this.K, this.L);
                    } else {
                        this.x.setStroke(Math.round(this.H), this.G);
                    }
                }
                this.x.setCornerRadii(fArrB);
                this.x.draw(canvas);
                return;
            }
            int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_activated}, new int[0]};
            int i11 = this.A;
            int i12 = this.B;
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{i12, i12, i12, i11});
            RoundRectShape roundRectShape = new RoundRectShape(fArrB, null, null);
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            shapeDrawable.setShape(roundRectShape);
            shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
            if (this.I != -101) {
                if (this.K != -1.0f) {
                    this.x.setStroke(Math.round(this.H), this.G, this.K, this.L);
                } else {
                    this.x.setStroke(Math.round(this.H), this.G);
                }
            }
            this.x.setCornerRadii(fArrB);
            if (this.C != -101) {
                c(this.x);
            }
            this.t.setBackground(new RippleDrawable(colorStateList, this.x, shapeDrawable));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        Drawable drawable;
        String str;
        String str2;
        super.onFinishInflate();
        if (d()) {
            if (getChildAt(0) != null) {
                throw new UnsupportedOperationException(b.t("AWgPcABNNWQ15MC6Hk8sRWxEc1MLTAROc++JjJO41ebmr4iM5OX3kCZpHXc=", "65wXD4dn"));
            }
            return;
        }
        int i10 = this.P;
        if (i10 != -1) {
            TextView textView = (TextView) findViewById(i10);
            this.f1155a0 = textView;
            if (textView == null) {
                throw new NullPointerException(b.t("JGhXZD53dWFJbz90tYmP5OKNkojAaFpfJGkFZBJlAHQhaVN3vry16J+3raH95I6dvbvm5d6a0ZrC6N6EoLroaRPlqqgCaFhkX3cGYSpvRHS/hoU=", "2pw6Q9dR"));
            }
            if (this.f1157b0 == -101) {
                this.f1157b0 = textView.getCurrentTextColor();
            }
            if (this.c0 == -101) {
                this.c0 = this.f1155a0.getCurrentTextColor();
            }
            this.f1155a0.setTextColor(this.f1157b0);
            if (!TextUtils.isEmpty(this.f1159d0)) {
                this.f1155a0.setText(this.f1159d0);
            }
        }
        this.t = getChildAt(0);
        if (this.f1182y != null && this.f1180v && this.f1158c > 0.0f && getChildAt(0) == null) {
            throw new UnsupportedOperationException(b.t("HW84IBdoInVcZG1hMGRqYUZjPmkuZFMh", "keFJIsYo"));
        }
        if (this.t == null) {
            this.t = this;
            this.f1180v = false;
        }
        if (this.t != null) {
            if (this.f1181w == 2) {
                drawable = this.f1182y;
                str = "C24LaQppPmh5bitsNXRl";
                str2 = "msBpgp43";
            } else {
                if (!this.M) {
                    h(this.N, b.t("LW4haR9pP2h5bixsMnRl", "O3BgqLhj"));
                    int i11 = this.O;
                    if (i11 != -101) {
                        this.x.setColors(new int[]{i11, i11});
                        return;
                    }
                    return;
                }
                drawable = this.f1182y;
                str = "PW4OaQRpOWh5bixsMnRl";
                str2 = "dURHjJfX";
            }
            h(drawable, b.t(str, str2));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (d()) {
            setBackgroundColor(Color.parseColor(b.t("UTBeMFUwajAw", "73eaQuuo")));
            return;
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        f(i10, i11);
        if (this.C != -101) {
            c(this.x);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        TextView textView3;
        int i10 = this.f1181w;
        if (i10 == 3) {
            if (this.M) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TextView textView4 = this.f1155a0;
                    if (textView4 != null) {
                        textView4.setTextColor(this.c0);
                        if (!TextUtils.isEmpty(this.f1161e0)) {
                            textView2 = this.f1155a0;
                            str2 = this.f1161e0;
                            textView2.setText(str2);
                        }
                    }
                } else if ((action == 1 || action == 3) && (textView3 = this.f1155a0) != null) {
                    textView3.setTextColor(this.f1157b0);
                    if (!TextUtils.isEmpty(this.f1159d0)) {
                        textView2 = this.f1155a0;
                        str2 = this.f1159d0;
                        textView2.setText(str2);
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        if ((this.B != -101 || this.J != -101 || this.f1183z != null) && this.M && i10 == 1) {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                int i11 = this.B;
                if (i11 != -101) {
                    this.x.setColors(new int[]{i11, i11});
                }
                int i12 = this.J;
                if (i12 != -101) {
                    this.G = i12;
                }
                Drawable drawable = this.f1183z;
                if (drawable != null) {
                    h(drawable, b.t("Fm4TbwNjI0VGZSR0", "k4yGvK17"));
                }
                postInvalidate();
                TextView textView5 = this.f1155a0;
                if (textView5 != null) {
                    textView5.setTextColor(this.c0);
                    if (!TextUtils.isEmpty(this.f1161e0)) {
                        textView = this.f1155a0;
                        str = this.f1161e0;
                        textView.setText(str);
                    }
                }
            } else if (action2 == 1 || action2 == 3) {
                GradientDrawable gradientDrawable = this.x;
                int i13 = this.A;
                gradientDrawable.setColors(new int[]{i13, i13});
                if (this.C != -101) {
                    c(this.x);
                }
                int i14 = this.I;
                if (i14 != -101) {
                    this.G = i14;
                }
                Drawable drawable2 = this.f1182y;
                if (drawable2 != null) {
                    h(drawable2, b.t("HW46bxBjMkUmZRZ0", "GFplS3sj"));
                }
                postInvalidate();
                TextView textView6 = this.f1155a0;
                if (textView6 != null) {
                    textView6.setTextColor(this.f1157b0);
                    if (!TextUtils.isEmpty(this.f1159d0)) {
                        textView = this.f1155a0;
                        str = this.f1159d0;
                        textView.setText(str);
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        e();
        super.setClickable(z10);
        this.M = z10;
        a();
        if (this.M) {
            super.setOnClickListener(this.f1167h0);
        }
        GradientDrawable gradientDrawable = this.x;
        if (gradientDrawable == null || this.C == -101 || this.E == -101) {
            return;
        }
        c(gradientDrawable);
    }

    public void setCornerRadius(int i10) {
        e();
        this.f1162f = i10;
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        f(getWidth(), getHeight());
    }

    public void setLayoutBackground(int i10) {
        e();
        if (this.M) {
            if (this.f1183z != null) {
                throw new UnsupportedOperationException(b.t("gL3y5/Coqbq2UyVhMG89TAd5OXU2XxtsGGwgeT51P0IFYyZnFm84blRfOXIhZa+x+ObWp628/+jhgaW431MjYQBvOkwFeSJ1RF8lbAtsK3kJdSJCI2MYZzVvNG415fqegoDq59+fqbiw5PW6vaLW6O+y", "GUUeGAQK"));
            }
            this.A = i10;
            this.C = -101;
            this.D = -101;
            this.E = -101;
            if (this.f1181w != 2) {
                this.x.setColors(new int[]{i10, i10});
            } else if (!isSelected()) {
                GradientDrawable gradientDrawable = this.x;
                int i11 = this.A;
                gradientDrawable.setColors(new int[]{i11, i11});
            }
            postInvalidate();
        }
    }

    public void setLayoutBackgroundTrue(int i10) {
        e();
        if (this.f1182y != null) {
            throw new UnsupportedOperationException(b.t("lr3R5/GovrrWUxBhN28fTFJ5XXU3XyVsLmwZeVh1FUITYwVnF28vbjTlyZ61gM/vj4zapsLk9Y4iaBlkWHctYQtvG3Q6aDZfPGEBbyZ0KmFQa1VyLHUjZC50CnVS5dCelIDJ596fvrjQ5MC6uqL06Lqy", "qx7acMEu"));
        }
        this.B = i10;
        if (this.f1181w == 2 && isSelected()) {
            GradientDrawable gradientDrawable = this.x;
            int i11 = this.B;
            gradientDrawable.setColors(new int[]{i11, i11});
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f1167h0 = onClickListener;
        if (this.M) {
            super.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        TextView textView;
        String str;
        super.setSelected(z10);
        if (getWidth() == 0) {
            addOnLayoutChangeListener(new a());
            return;
        }
        if (this.f1181w == 2) {
            if (z10) {
                int i10 = this.B;
                if (i10 != -101) {
                    this.x.setColors(new int[]{i10, i10});
                }
                int i11 = this.J;
                if (i11 != -101) {
                    this.G = i11;
                }
                Drawable drawable = this.f1183z;
                if (drawable != null) {
                    h(drawable, b.t("F2U5UwFsKGNEZWQ=", "nsPEy6LV"));
                }
                TextView textView2 = this.f1155a0;
                if (textView2 != null) {
                    textView2.setTextColor(this.c0);
                    if (!TextUtils.isEmpty(this.f1161e0)) {
                        textView = this.f1155a0;
                        str = this.f1161e0;
                        textView.setText(str);
                    }
                }
            } else {
                GradientDrawable gradientDrawable = this.x;
                int i12 = this.A;
                gradientDrawable.setColors(new int[]{i12, i12});
                if (this.C != -101) {
                    c(this.x);
                }
                int i13 = this.I;
                if (i13 != -101) {
                    this.G = i13;
                }
                Drawable drawable2 = this.f1182y;
                if (drawable2 != null) {
                    h(drawable2, b.t("AmUFUyxsDGNEZWQ=", "zyqqIin4"));
                }
                TextView textView3 = this.f1155a0;
                if (textView3 != null) {
                    textView3.setTextColor(this.f1157b0);
                    if (!TextUtils.isEmpty(this.f1159d0)) {
                        textView = this.f1155a0;
                        str = this.f1159d0;
                        textView.setText(str);
                    }
                }
            }
            postInvalidate();
        }
    }

    public void setShadowColor(int i10) {
        e();
        this.f1156b = i10;
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        f(getWidth(), getHeight());
    }

    public void setShadowHidden(boolean z10) {
        e();
        this.f1180v = !z10;
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        f(getWidth(), getHeight());
    }

    public void setShadowHiddenBottom(boolean z10) {
        e();
        this.f1173n = !z10;
        g();
    }

    public void setShadowHiddenLeft(boolean z10) {
        e();
        this.f1170k = !z10;
        g();
    }

    public void setShadowHiddenRight(boolean z10) {
        e();
        this.f1171l = !z10;
        g();
    }

    public void setShadowHiddenTop(boolean z10) {
        e();
        this.f1172m = !z10;
        g();
    }

    public void setShadowLimit(int i10) {
        e();
        if (this.f1180v) {
            this.f1158c = i10;
            g();
        }
    }

    public void setShadowOffsetX(float f10) {
        e();
        if (this.f1180v) {
            float fAbs = Math.abs(f10);
            float f11 = this.f1158c;
            if (fAbs <= f11) {
                this.d = f10;
            } else if (f10 > 0.0f) {
                this.d = f11;
            } else {
                f10 = -f11;
                this.d = f10;
            }
            g();
        }
    }

    public void setShadowOffsetY(float f10) {
        e();
        if (this.f1180v) {
            float fAbs = Math.abs(f10);
            float f11 = this.f1158c;
            if (fAbs <= f11) {
                this.f1160e = f10;
            } else if (f10 > 0.0f) {
                this.f1160e = f11;
            } else {
                f10 = -f11;
                this.f1160e = f10;
            }
            g();
        }
    }

    public void setStrokeColor(int i10) {
        e();
        this.I = i10;
        if (this.f1181w != 2) {
            this.G = i10;
        } else if (!isSelected()) {
            i10 = this.I;
            this.G = i10;
        }
        postInvalidate();
    }

    public void setStrokeColorTrue(int i10) {
        e();
        this.J = i10;
        if (this.f1181w == 2 && isSelected()) {
            this.G = this.J;
        }
        postInvalidate();
    }

    public void setStrokeWidth(float f10) {
        e();
        this.H = f10;
        postInvalidate();
    }
}
