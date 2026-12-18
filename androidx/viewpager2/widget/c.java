package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager2.g f4348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f4349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f4350c;
    public final LinearLayoutManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4359m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4362c;
    }

    public c(ViewPager2 viewPager2) {
        this.f4349b = viewPager2;
        ViewPager2.k kVar = viewPager2.f4321j;
        this.f4350c = kVar;
        this.d = (LinearLayoutManager) kVar.getLayoutManager();
        this.f4353g = new a();
        c();
    }

    public final void a(int i10) {
        ViewPager2.g gVar = this.f4348a;
        if (gVar != null) {
            gVar.c(i10);
        }
    }

    public final void b(int i10) {
        if ((this.f4351e == 3 && this.f4352f == 0) || this.f4352f == i10) {
            return;
        }
        this.f4352f = i10;
        ViewPager2.g gVar = this.f4348a;
        if (gVar != null) {
            gVar.a(i10);
        }
    }

    public final void c() {
        this.f4351e = 0;
        this.f4352f = 0;
        a aVar = this.f4353g;
        aVar.f4360a = -1;
        aVar.f4361b = 0.0f;
        aVar.f4362c = 0;
        this.f4354h = -1;
        this.f4355i = -1;
        this.f4356j = false;
        this.f4357k = false;
        this.f4359m = false;
        this.f4358l = false;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b  */
    public final void d() {
        int top;
        boolean z10;
        boolean z11;
        boolean z12;
        int top2;
        int i10;
        int bottom;
        int i11;
        LinearLayoutManager linearLayoutManager = this.d;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        a aVar = this.f4353g;
        aVar.f4360a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.f4360a = -1;
            aVar.f4361b = 0.0f;
            aVar.f4362c = 0;
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.f4360a = -1;
            aVar.f4361b = 0.0f;
            aVar.f4362c = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        boolean z13 = linearLayoutManager.getOrientation() == 0;
        RecyclerView recyclerView = this.f4350c;
        if (z13) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - recyclerView.getPaddingLeft();
            if (this.f4349b.f4318g.getLayoutDirection() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - recyclerView.getPaddingTop();
        }
        int i12 = -top;
        aVar.f4362c = i12;
        if (i12 >= 0) {
            aVar.f4361b = height != 0 ? i12 / height : 0.0f;
            return;
        }
        int childCount = linearLayoutManager.getChildCount();
        if (childCount != 0) {
            boolean z14 = linearLayoutManager.getOrientation() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = linearLayoutManager.getChildAt(i13);
                if (childAt == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : o5.b.f14989a;
                int[] iArr2 = iArr[i13];
                if (z14) {
                    top2 = childAt.getLeft();
                    i10 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = childAt.getTop();
                    i10 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i10;
                int[] iArr3 = iArr[i13];
                if (z14) {
                    bottom = childAt.getRight();
                    i11 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = childAt.getBottom();
                    i11 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i11;
            }
            Arrays.sort(iArr, new o5.a());
            int i14 = 1;
            while (true) {
                if (i14 >= childCount) {
                    int[] iArr4 = iArr[0];
                    int i15 = iArr4[1];
                    int i16 = iArr4[0];
                    int i17 = i15 - i16;
                    if (i16 <= 0 && iArr[childCount - 1][1] >= i17) {
                        z10 = true;
                    }
                } else if (iArr[i14 - 1][1] == iArr[i14][0]) {
                    i14++;
                }
                z10 = false;
            }
        } else {
            z10 = true;
        }
        if (!z10 || linearLayoutManager.getChildCount() <= 1) {
            int childCount2 = linearLayoutManager.getChildCount();
            int i18 = 0;
            while (true) {
                if (i18 >= childCount2) {
                    z11 = false;
                    break;
                } else {
                    if (o5.b.a(linearLayoutManager.getChildAt(i18))) {
                        z11 = true;
                        break;
                    }
                    i18++;
                }
            }
            if (z11) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (!z12) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f4362c)));
        }
        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        ViewPager2.g gVar;
        int i11 = this.f4351e;
        boolean z10 = true;
        if (!(i11 == 1 && this.f4352f == 1) && i10 == 1) {
            this.f4359m = false;
            this.f4351e = 1;
            int i12 = this.f4355i;
            if (i12 != -1) {
                this.f4354h = i12;
                this.f4355i = -1;
            } else if (this.f4354h == -1) {
                this.f4354h = this.d.findFirstVisibleItemPosition();
            }
            b(1);
            return;
        }
        if ((i11 == 1 || i11 == 4) && i10 == 2) {
            if (this.f4357k) {
                b(2);
                this.f4356j = true;
                return;
            }
            return;
        }
        boolean z11 = i11 == 1 || i11 == 4;
        a aVar = this.f4353g;
        if (z11 && i10 == 0) {
            d();
            if (!this.f4357k) {
                int i13 = aVar.f4360a;
                if (i13 != -1 && (gVar = this.f4348a) != null) {
                    gVar.b(i13, 0.0f, 0);
                }
            } else if (aVar.f4362c == 0) {
                int i14 = this.f4354h;
                int i15 = aVar.f4360a;
                if (i14 != i15) {
                    a(i15);
                }
            } else {
                z10 = false;
            }
            if (z10) {
                b(0);
                c();
            }
        }
        if (this.f4351e == 2 && i10 == 0 && this.f4358l) {
            d();
            if (aVar.f4362c == 0) {
                int i16 = this.f4355i;
                int i17 = aVar.f4360a;
                if (i16 != i17) {
                    if (i17 == -1) {
                        i17 = 0;
                    }
                    a(i17);
                }
                b(0);
                c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        int i12;
        boolean z10;
        this.f4357k = true;
        d();
        boolean z11 = this.f4356j;
        a aVar = this.f4353g;
        if (z11) {
            this.f4356j = false;
            if (i11 <= 0) {
                if (i11 == 0) {
                    z10 = (i10 < 0) == (this.f4349b.f4318g.getLayoutDirection() == 1);
                }
            }
            i12 = (!z10 || aVar.f4362c == 0) ? aVar.f4360a : aVar.f4360a + 1;
            this.f4355i = i12;
            if (this.f4354h != i12) {
                a(i12);
            }
        } else if (this.f4351e == 0) {
            i12 = aVar.f4360a;
            if (i12 == -1) {
                i12 = 0;
            }
            a(i12);
        }
        int i13 = aVar.f4360a;
        if (i13 == -1) {
            i13 = 0;
        }
        float f10 = aVar.f4361b;
        int i14 = aVar.f4362c;
        ViewPager2.g gVar = this.f4348a;
        if (gVar != null) {
            gVar.b(i13, f10, i14);
        }
        int i15 = aVar.f4360a;
        int i16 = this.f4355i;
        if ((i15 == i16 || i16 == -1) && aVar.f4362c == 0 && this.f4352f != 1) {
            b(0);
            c();
        }
    }
}
