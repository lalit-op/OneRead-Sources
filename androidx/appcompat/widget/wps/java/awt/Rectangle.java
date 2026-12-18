package androidx.appcompat.widget.wps.java.awt;

import a.j;
import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle extends Rectangle2D implements Serializable {
    private static final long serialVersionUID = -4345857070255674764L;
    public int height;
    public int width;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2535y;

    public Rectangle() {
        this(0, 0, 0, 0);
    }

    public Rectangle(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public Rectangle(int i10, int i11, int i12, int i13) {
        this.x = i10;
        this.f2535y = i11;
        this.width = i12;
        this.height = i13;
    }

    public Rectangle(Point point) {
        this(point.x, point.y, 0, 0);
    }

    public Rectangle(Point point, Dimension dimension) {
        this(point.x, point.y, dimension.width, dimension.height);
    }

    public Rectangle(Dimension dimension) {
        this(0, 0, dimension.width, dimension.height);
    }

    public Rectangle(Rectangle rectangle) {
        this(rectangle.x, rectangle.f2535y, rectangle.width, rectangle.height);
    }

    public static int a(double d, boolean z10) {
        if (d <= -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        if (d >= 2.147483647E9d) {
            return com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        return (int) (z10 ? Math.ceil(d) : Math.floor(d));
    }

    private static native void initIDs();

    public void add(int i10, int i11) {
        int i12 = this.width;
        int i13 = this.height;
        if ((i12 | i13) < 0) {
            this.x = i10;
            this.f2535y = i11;
            this.height = 0;
            this.width = 0;
            return;
        }
        int i14 = this.x;
        int i15 = this.f2535y;
        long j10 = ((long) i12) + ((long) i14);
        long j11 = ((long) i13) + ((long) i15);
        if (i14 > i10) {
            i14 = i10;
        }
        if (i15 > i11) {
            i15 = i11;
        }
        long j12 = i10;
        if (j10 < j12) {
            j10 = j12;
        }
        long j13 = i11;
        if (j11 < j13) {
            j11 = j13;
        }
        long j14 = j10 - ((long) i14);
        long j15 = j11 - ((long) i15);
        if (j14 > 2147483647L) {
            j14 = 2147483647L;
        }
        if (j15 > 2147483647L) {
            j15 = 2147483647L;
        }
        reshape(i14, i15, (int) j14, (int) j15);
    }

    public void add(Point point) {
        add(point.x, point.y);
    }

    public void add(Rectangle rectangle) {
        long j10 = this.width;
        long j11 = this.height;
        if ((j10 | j11) < 0) {
            reshape(rectangle.x, rectangle.f2535y, rectangle.width, rectangle.height);
        }
        long j12 = rectangle.width;
        long j13 = rectangle.height;
        if ((j12 | j13) < 0) {
            return;
        }
        int i10 = this.x;
        int i11 = this.f2535y;
        long j14 = j10 + ((long) i10);
        long j15 = j11 + ((long) i11);
        int i12 = rectangle.x;
        int i13 = rectangle.f2535y;
        long j16 = j12 + ((long) i12);
        long j17 = j13 + ((long) i13);
        if (i10 > i12) {
            i10 = i12;
        }
        if (i11 > i13) {
            i11 = i13;
        }
        if (j14 < j16) {
            j14 = j16;
        }
        if (j15 < j17) {
            j15 = j17;
        }
        long j18 = j14 - ((long) i10);
        long j19 = j15 - ((long) i11);
        if (j18 > 2147483647L) {
            j18 = 2147483647L;
        }
        if (j19 > 2147483647L) {
            j19 = 2147483647L;
        }
        reshape(i10, i11, (int) j18, (int) j19);
    }

    public boolean contains(int i10, int i11) {
        return inside(i10, i11);
    }

    public boolean contains(int i10, int i11, int i12, int i13) {
        int i14 = this.width;
        int i15 = this.height;
        if ((i14 | i15 | i12 | i13) < 0) {
            return false;
        }
        int i16 = this.x;
        int i17 = this.f2535y;
        if (i10 < i16 || i11 < i17) {
            return false;
        }
        int i18 = i14 + i16;
        int i19 = i12 + i10;
        if (i19 <= i10) {
            if (i18 >= i16 || i19 > i18) {
                return false;
            }
        } else if (i18 >= i16 && i19 > i18) {
            return false;
        }
        int i20 = i15 + i17;
        int i21 = i13 + i11;
        if (i21 <= i11) {
            return i20 < i17 && i21 <= i20;
        }
        return i20 < i17 || i21 <= i20;
    }

    public boolean contains(Point point) {
        return contains(point.x, point.y);
    }

    public boolean contains(Rectangle rectangle) {
        return contains(rectangle.x, rectangle.f2535y, rectangle.width, rectangle.height);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
    public Rectangle2D createIntersection(Rectangle2D rectangle2D) {
        if (rectangle2D instanceof Rectangle) {
            return intersection((Rectangle) rectangle2D);
        }
        Rectangle2D.Double r0 = new Rectangle2D.Double();
        Rectangle2D.intersect(this, rectangle2D, r0);
        return r0;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
    public Rectangle2D createUnion(Rectangle2D rectangle2D) {
        if (rectangle2D instanceof Rectangle) {
            return union((Rectangle) rectangle2D);
        }
        Rectangle2D.Double r0 = new Rectangle2D.Double();
        Rectangle2D.union(this, rectangle2D, r0);
        return r0;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
    public boolean equals(Object obj) {
        if (!(obj instanceof Rectangle)) {
            return super.equals(obj);
        }
        Rectangle rectangle = (Rectangle) obj;
        return this.x == rectangle.x && this.f2535y == rectangle.f2535y && this.width == rectangle.width && this.height == rectangle.height;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public Rectangle getBounds() {
        return new Rectangle(this.x, this.f2535y, this.width, this.height);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D, androidx.appcompat.widget.wps.java.awt.b
    public Rectangle2D getBounds2D() {
        return new Rectangle(this.x, this.f2535y, this.width, this.height);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public double getHeight() {
        return this.height;
    }

    public Point getLocation() {
        return new Point(this.x, this.f2535y);
    }

    public Dimension getSize() {
        return new Dimension(this.width, this.height);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public double getWidth() {
        return this.width;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public double getX() {
        return this.x;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public double getY() {
        return this.f2535y;
    }

    public void grow(int i10, int i11) {
        long j10;
        long j11;
        long j12 = this.x;
        long j13 = this.f2535y;
        long j14 = ((long) this.width) + j12;
        long j15 = ((long) this.height) + j13;
        long j16 = i10;
        long j17 = j12 - j16;
        long j18 = i11;
        long j19 = j13 - j18;
        long j20 = j14 + j16;
        long j21 = j15 + j18;
        long j22 = 2147483647L;
        if (j20 < j17) {
            j10 = j20 - j17;
            if (j10 < -2147483648L) {
                j10 = -2147483648L;
            }
            if (j17 < -2147483648L) {
                j17 = -2147483648L;
            } else if (j17 > 2147483647L) {
                j17 = 2147483647L;
            }
        } else {
            if (j17 < -2147483648L) {
                j17 = -2147483648L;
            } else if (j17 > 2147483647L) {
                j17 = 2147483647L;
            }
            j10 = j20 - j17;
            if (j10 < -2147483648L) {
                j10 = -2147483648L;
            } else if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
        }
        if (j21 < j19) {
            j11 = j21 - j19;
            if (j11 < -2147483648L) {
                j11 = -2147483648L;
            }
            if (j19 < -2147483648L) {
                j22 = j11;
                j19 = -2147483648L;
            } else {
                if (j19 > 2147483647L) {
                    j19 = 2147483647L;
                }
                j22 = j11;
            }
        } else {
            if (j19 < -2147483648L) {
                j19 = -2147483648L;
            } else if (j19 > 2147483647L) {
                j19 = 2147483647L;
            }
            j11 = j21 - j19;
            if (j11 < -2147483648L) {
                j22 = -2147483648L;
            } else if (j11 <= 2147483647L) {
                j22 = j11;
            }
        }
        reshape((int) j17, (int) j19, (int) j10, (int) j22);
    }

    @Deprecated
    public boolean inside(int i10, int i11) {
        int i12 = this.width;
        int i13 = this.height;
        if ((i12 | i13) < 0) {
            return false;
        }
        int i14 = this.x;
        int i15 = this.f2535y;
        if (i10 < i14 || i11 < i15) {
            return false;
        }
        int i16 = i12 + i14;
        int i17 = i13 + i15;
        if (i16 < i14 || i16 > i10) {
            return i17 < i15 || i17 > i11;
        }
        return false;
    }

    public Rectangle intersection(Rectangle rectangle) {
        int i10 = this.x;
        int i11 = this.f2535y;
        int i12 = rectangle.x;
        int i13 = rectangle.f2535y;
        long j10 = ((long) i10) + ((long) this.width);
        long j11 = ((long) i11) + ((long) this.height);
        long j12 = ((long) i12) + ((long) rectangle.width);
        long j13 = ((long) i13) + ((long) rectangle.height);
        if (i10 < i12) {
            i10 = i12;
        }
        if (i11 < i13) {
            i11 = i13;
        }
        if (j10 > j12) {
            j10 = j12;
        }
        if (j11 > j13) {
            j11 = j13;
        }
        long j14 = j10 - ((long) i10);
        long j15 = j11 - ((long) i11);
        if (j14 < -2147483648L) {
            j14 = -2147483648L;
        }
        if (j15 < -2147483648L) {
            j15 = -2147483648L;
        }
        return new Rectangle(i10, i11, (int) j14, (int) j15);
    }

    public boolean intersects(Rectangle rectangle) {
        int i10 = this.width;
        int i11 = this.height;
        int i12 = rectangle.width;
        int i13 = rectangle.height;
        if (i12 <= 0 || i13 <= 0 || i10 <= 0 || i11 <= 0) {
            return false;
        }
        int i14 = this.x;
        int i15 = this.f2535y;
        int i16 = rectangle.x;
        int i17 = rectangle.f2535y;
        int i18 = i12 + i16;
        int i19 = i13 + i17;
        int i20 = i10 + i14;
        int i21 = i11 + i15;
        if (i18 >= i16 && i18 <= i14) {
            return false;
        }
        if (i19 >= i17 && i19 <= i15) {
            return false;
        }
        if (i20 < i14 || i20 > i16) {
            return i21 < i15 || i21 > i17;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public boolean isEmpty() {
        return this.width <= 0 || this.height <= 0;
    }

    @Deprecated
    public void move(int i10, int i11) {
        this.x = i10;
        this.f2535y = i11;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
    public int outcode(double d, double d10) {
        int i10;
        int i11 = this.width;
        if (i11 <= 0) {
            i10 = 5;
        } else {
            int i12 = this.x;
            if (d < i12) {
                i10 = 1;
            } else {
                i10 = d > ((double) i12) + ((double) i11) ? 4 : 0;
            }
        }
        int i13 = this.height;
        if (i13 <= 0) {
            return i10 | 10;
        }
        int i14 = this.f2535y;
        if (d10 < i14) {
            return i10 | 2;
        }
        return d10 > ((double) i14) + ((double) i13) ? i10 | 8 : i10;
    }

    @Deprecated
    public void reshape(int i10, int i11, int i12, int i13) {
        this.x = i10;
        this.f2535y = i11;
        this.width = i12;
        this.height = i13;
    }

    @Deprecated
    public void resize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        reshape(i10, i11, i12, i13);
    }

    public void setBounds(Rectangle rectangle) {
        setBounds(rectangle.x, rectangle.f2535y, rectangle.width, rectangle.height);
    }

    public void setLocation(int i10, int i11) {
        move(i10, i11);
    }

    public void setLocation(Point point) {
        setLocation(point.x, point.y);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
    public void setRect(double d, double d10, double d11, double d12) {
        int iA;
        int iA2;
        int iA3 = -1;
        int iA4 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        if (d > 4.294967294E9d) {
            iA2 = -1;
            iA = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        } else {
            iA = a(d, false);
            double d13 = d11 >= 0.0d ? (d - ((double) iA)) + d11 : d11;
            iA2 = a(d13, d13 >= 0.0d);
        }
        if (d10 <= 4.294967294E9d) {
            iA4 = a(d10, false);
            double d14 = d12 >= 0.0d ? (d10 - ((double) iA4)) + d12 : d12;
            iA3 = a(d14, d14 >= 0.0d);
        }
        reshape(iA, iA4, iA2, iA3);
    }

    public void setSize(int i10, int i11) {
        resize(i10, i11);
    }

    public void setSize(Dimension dimension) {
        setSize(dimension.width, dimension.height);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append("[x=");
        sb2.append(this.x);
        sb2.append(",y=");
        sb2.append(this.f2535y);
        sb2.append(",width=");
        sb2.append(this.width);
        sb2.append(",height=");
        return j.j(sb2, this.height, "]");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    public void translate(int i10, int i11) {
        int i12 = this.x;
        int i13 = i12 + i10;
        int i14 = Integer.MIN_VALUE;
        if (i10 < 0) {
            if (i13 > i12) {
                int i15 = this.width;
                if (i15 >= 0) {
                    this.width = (i13 - Integer.MIN_VALUE) + i15;
                }
                i13 = Integer.MIN_VALUE;
            }
        } else if (i13 < i12) {
            int i16 = this.width;
            if (i16 >= 0) {
                int i17 = (i13 - com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) + i16;
                this.width = i17;
                if (i17 < 0) {
                    this.width = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                }
            }
            i13 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        this.x = i13;
        int i18 = this.f2535y;
        int i19 = i18 + i11;
        if (i11 < 0) {
            if (i19 > i18) {
                int i20 = this.height;
                if (i20 >= 0) {
                    this.height = (i19 - Integer.MIN_VALUE) + i20;
                }
            } else {
                i14 = i19;
            }
        } else if (i19 < i18) {
            int i21 = this.height;
            if (i21 >= 0) {
                int i22 = (i19 - com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) + i21;
                this.height = i22;
                if (i22 < 0) {
                    this.height = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                }
            }
            i14 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        } else {
            i14 = i19;
        }
        this.f2535y = i14;
    }

    public Rectangle union(Rectangle rectangle) {
        long j10 = this.width;
        long j11 = this.height;
        if ((j10 | j11) < 0) {
            return new Rectangle(rectangle);
        }
        long j12 = rectangle.width;
        long j13 = rectangle.height;
        if ((j12 | j13) < 0) {
            return new Rectangle(this);
        }
        int i10 = this.x;
        int i11 = this.f2535y;
        long j14 = j10 + ((long) i10);
        long j15 = j11 + ((long) i11);
        int i12 = rectangle.x;
        int i13 = rectangle.f2535y;
        long j16 = j12 + ((long) i12);
        long j17 = j13 + ((long) i13);
        if (i10 > i12) {
            i10 = i12;
        }
        if (i11 > i13) {
            i11 = i13;
        }
        if (j14 < j16) {
            j14 = j16;
        }
        if (j15 < j17) {
            j15 = j17;
        }
        long j18 = j14 - ((long) i10);
        long j19 = j15 - ((long) i11);
        if (j18 > 2147483647L) {
            j18 = 2147483647L;
        }
        if (j19 > 2147483647L) {
            j19 = 2147483647L;
        }
        return new Rectangle(i10, i11, (int) j18, (int) j19);
    }
}
