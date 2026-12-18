package com.google.android.flexbox;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import na.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final na.a f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f7010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f7011c;
    public long[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f7012e;

    /* JADX INFO: renamed from: com.google.android.flexbox.a$a, reason: collision with other inner class name */
    public static class C0068a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<c> f7013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7014b;
    }

    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7016b;

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int i10 = this.f7016b;
            int i11 = bVar2.f7016b;
            return i10 != i11 ? i10 - i11 : this.f7015a - bVar2.f7015a;
        }

        public final String toString() {
            return "Order{order=" + this.f7016b + ", index=" + this.f7015a + '}';
        }
    }

    public a(na.a aVar) {
        this.f7009a = aVar;
    }

    public static ArrayList e(List list, int i10, int i11) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        cVar.f14860g = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add((c) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i10, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i12 = bVar.f7015a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, bVar.f7016b);
            i11++;
        }
        return iArr;
    }

    public final void a(List<c> list, c cVar, int i10, int i11) {
        cVar.f14866m = i11;
        this.f7009a.i(cVar);
        cVar.f14869p = i10;
        list.add(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ad A[PHI: r33
  0x00ad: PHI (r33v2 boolean) = (r33v1 boolean), (r33v6 boolean) binds: [B:43:0x00ab, B:33:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5  */
    public final void b(C0068a c0068a, int i10, int i11, int i12, int i13, int i14, List<c> list) {
        int i15;
        boolean z10;
        int iG;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        int i20;
        int i21;
        boolean z12;
        int i22;
        int marginBottom;
        int minimumHeight;
        int i23;
        boolean z13;
        na.a aVar = this.f7009a;
        boolean zH = aVar.h();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        List<c> arrayList = list == null ? new ArrayList<>() : list;
        c0068a.f7013a = arrayList;
        boolean z14 = i14 == -1;
        int paddingStart = zH ? aVar.getPaddingStart() : aVar.getPaddingTop();
        int paddingEnd = zH ? aVar.getPaddingEnd() : aVar.getPaddingBottom();
        int paddingTop = zH ? aVar.getPaddingTop() : aVar.getPaddingStart();
        int paddingBottom = zH ? aVar.getPaddingBottom() : aVar.getPaddingEnd();
        c cVar = new c();
        int i24 = i13;
        cVar.f14868o = i24;
        int i25 = paddingStart + paddingEnd;
        cVar.f14858e = i25;
        int flexItemCount = aVar.getFlexItemCount();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        int i27 = 0;
        int i28 = Integer.MIN_VALUE;
        while (i24 < flexItemCount) {
            View viewB = aVar.b(i24);
            if (viewB == null) {
                if (i24 == flexItemCount - 1) {
                    z10 = z14;
                    z13 = cVar.f14861h - cVar.f14862i != 0;
                    if (z13) {
                        a(arrayList, cVar, i24, i26);
                    }
                    z14 = z10;
                    i21 = i14;
                    i16 = mode;
                    arrayList = arrayList;
                    flexItemCount = flexItemCount;
                } else {
                    z10 = z14;
                }
                if (z13) {
                    a(arrayList, cVar, i24, i26);
                }
                z14 = z10;
                i21 = i14;
                i16 = mode;
                arrayList = arrayList;
                flexItemCount = flexItemCount;
            } else {
                z10 = z14;
                if (viewB.getVisibility() == 8) {
                    int i29 = cVar.f14862i + 1;
                    cVar.f14862i = i29;
                    int i30 = cVar.f14861h + 1;
                    cVar.f14861h = i30;
                    if (i24 == flexItemCount + (-1) && i30 - i29 != 0) {
                        a(arrayList, cVar, i24, i26);
                    }
                    z14 = z10;
                    i21 = i14;
                    i16 = mode;
                    arrayList = arrayList;
                    flexItemCount = flexItemCount;
                } else {
                    if (viewB instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewB;
                        na.b bVar = (na.b) compoundButton.getLayoutParams();
                        int iG2 = bVar.g();
                        int iN = bVar.n();
                        Drawable drawableA = p4.c.a(compoundButton);
                        int minimumWidth = drawableA == null ? 0 : drawableA.getMinimumWidth();
                        if (drawableA == null) {
                            i23 = -1;
                            minimumHeight = 0;
                        } else {
                            minimumHeight = drawableA.getMinimumHeight();
                            i23 = -1;
                        }
                        if (iG2 == i23) {
                            iG2 = minimumWidth;
                        }
                        bVar.setMinWidth(iG2);
                        if (iN == i23) {
                            iN = minimumHeight;
                        }
                        bVar.h(iN);
                    }
                    na.b bVar2 = (na.b) viewB.getLayoutParams();
                    if (bVar2.d() == 4) {
                        cVar.f14867n.add(Integer.valueOf(i24));
                    }
                    int width = zH ? bVar2.getWidth() : bVar2.getHeight();
                    if (bVar2.j() != -1.0f && mode == 1073741824) {
                        width = Math.round(bVar2.j() * size);
                    }
                    if (zH) {
                        iG = aVar.c(i10, bVar2.getMarginRight() + bVar2.getMarginLeft() + i25, width);
                        int iG3 = aVar.g(i11, bVar2.getMarginBottom() + bVar2.getMarginTop() + paddingTop + paddingBottom + i26, bVar2.getHeight());
                        viewB.measure(iG, iG3);
                        v(viewB, i24, iG, iG3);
                    } else {
                        int iC = aVar.c(i11, bVar2.getMarginRight() + bVar2.getMarginLeft() + paddingTop + paddingBottom + i26, bVar2.getWidth());
                        iG = aVar.g(i10, bVar2.getMarginBottom() + bVar2.getMarginTop() + i25, width);
                        viewB.measure(iC, iG);
                        v(viewB, i24, iC, iG);
                    }
                    aVar.d(i24, viewB);
                    c(i24, viewB);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewB.getMeasuredState());
                    int i31 = cVar.f14858e;
                    int marginRight = (zH ? bVar2.getMarginRight() : bVar2.getMarginBottom()) + (zH ? bVar2.getMarginLeft() : bVar2.getMarginTop()) + (zH ? viewB.getMeasuredWidth() : viewB.getMeasuredHeight());
                    int size2 = arrayList.size();
                    if (aVar.getFlexWrap() != 0) {
                        if (bVar2.o()) {
                            i16 = mode;
                            i17 = i25;
                            i18 = i27;
                        } else {
                            if (mode == 0) {
                                i16 = mode;
                                i17 = i25;
                            } else {
                                int maxLine = aVar.getMaxLine();
                                i16 = mode;
                                i17 = i25;
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    i18 = i27;
                                    int iF = aVar.f(viewB, i24, i18);
                                    if (iF > 0) {
                                        marginRight += iF;
                                    }
                                    if (size < i31 + marginRight) {
                                    }
                                }
                                z11 = false;
                            }
                            i18 = i27;
                            z11 = false;
                        }
                        z11 = true;
                    } else {
                        i16 = mode;
                        i17 = i25;
                        i18 = i27;
                        z11 = false;
                    }
                    if (z11) {
                        if (cVar.f14861h - cVar.f14862i > 0) {
                            a(arrayList, cVar, i24 > 0 ? i24 - 1 : 0, i26);
                            i26 += cVar.f14860g;
                        } else {
                            arrayList = arrayList;
                        }
                        if (zH) {
                            if (bVar2.getHeight() == -1) {
                                viewB.measure(iG, aVar.g(i11, bVar2.getMarginBottom() + bVar2.getMarginTop() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i26, bVar2.getHeight()));
                                c(i24, viewB);
                            }
                        } else if (bVar2.getWidth() == -1) {
                            viewB.measure(aVar.c(i11, bVar2.getMarginRight() + bVar2.getMarginLeft() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i26, bVar2.getWidth()), iG);
                            c(i24, viewB);
                        }
                        cVar = new c();
                        cVar.f14861h = 1;
                        i25 = i17;
                        cVar.f14858e = i25;
                        cVar.f14868o = i24;
                        i19 = 0;
                        i20 = Integer.MIN_VALUE;
                    } else {
                        arrayList = arrayList;
                        i25 = i17;
                        cVar.f14861h++;
                        i19 = i18 + 1;
                        i20 = i28;
                    }
                    cVar.f14870q |= bVar2.i() != 0.0f;
                    cVar.f14871r |= bVar2.e() != 0.0f;
                    int[] iArr = this.f7011c;
                    if (iArr != null) {
                        iArr[i24] = arrayList.size();
                    }
                    cVar.f14858e = (zH ? bVar2.getMarginRight() : bVar2.getMarginBottom()) + (zH ? bVar2.getMarginLeft() : bVar2.getMarginTop()) + (zH ? viewB.getMeasuredWidth() : viewB.getMeasuredHeight()) + cVar.f14858e;
                    cVar.f14863j = bVar2.i() + cVar.f14863j;
                    cVar.f14864k = bVar2.e() + cVar.f14864k;
                    aVar.a(viewB, i24, i19, cVar);
                    int iMax = Math.max(i20, aVar.j(viewB) + (zH ? bVar2.getMarginBottom() : bVar2.getMarginRight()) + (zH ? bVar2.getMarginTop() : bVar2.getMarginLeft()) + (zH ? viewB.getMeasuredHeight() : viewB.getMeasuredWidth()));
                    cVar.f14860g = Math.max(cVar.f14860g, iMax);
                    if (zH) {
                        if (aVar.getFlexWrap() != 2) {
                            i22 = cVar.f14865l;
                            marginBottom = bVar2.getMarginTop() + viewB.getBaseline();
                        } else {
                            i22 = cVar.f14865l;
                            marginBottom = bVar2.getMarginBottom() + (viewB.getMeasuredHeight() - viewB.getBaseline());
                        }
                        cVar.f14865l = Math.max(i22, marginBottom);
                    }
                    if (i24 == flexItemCount + (-1) && cVar.f14861h - cVar.f14862i != 0) {
                        a(arrayList, cVar, i24, i26);
                        i26 += cVar.f14860g;
                    }
                    i21 = i14;
                    if (i21 == -1 || arrayList.size() <= 0 || arrayList.get(arrayList.size() - 1).f14869p < i21 || i24 < i21 || z10) {
                        z12 = z10;
                    } else {
                        i26 = -cVar.f14860g;
                        z12 = true;
                    }
                    if (i26 > i12 && z12) {
                        i15 = iCombineMeasuredStates;
                        c0068a.f7014b = i15;
                    } else {
                        i27 = i19;
                        i28 = iMax;
                        z14 = z12;
                    }
                }
            }
            i24++;
            arrayList = arrayList;
            flexItemCount = flexItemCount;
            mode = i16;
        }
        i15 = iCombineMeasuredStates;
        c0068a.f7014b = i15;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(int i10, View view) {
        boolean z10;
        na.b bVar = (na.b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth >= bVar.g()) {
            if (measuredWidth > bVar.r()) {
                measuredWidth = bVar.r();
            } else {
                z10 = false;
            }
            if (measuredHeight < bVar.n()) {
                measuredHeight = bVar.n();
            } else if (measuredHeight > bVar.p()) {
                measuredHeight = bVar.p();
            } else {
                z11 = z10;
            }
            if (z11) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(view, i10, iMakeMeasureSpec, iMakeMeasureSpec2);
                this.f7009a.d(i10, view);
            }
        }
        measuredWidth = bVar.g();
        z10 = true;
        if (measuredHeight < bVar.n()) {
            measuredHeight = bVar.n();
        } else if (measuredHeight > bVar.p()) {
            measuredHeight = bVar.p();
        } else {
            z11 = z10;
        }
        if (z11) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(view, i10, iMakeMeasureSpec3, iMakeMeasureSpec4);
            this.f7009a.d(i10, view);
        }
    }

    public final void d(int i10, List list) {
        int i11 = this.f7011c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        for (int size = list.size() - 1; size >= i11; size--) {
            list.remove(size);
        }
        int[] iArr = this.f7011c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    public final ArrayList f(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            na.b bVar = (na.b) this.f7009a.e(i11).getLayoutParams();
            b bVar2 = new b();
            bVar2.f7016b = bVar.getOrder();
            bVar2.f7015a = i11;
            arrayList.add(bVar2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    public final void g(int i10, int i11, int i12) {
        int mode;
        int size;
        ArrayList arrayListE;
        na.a aVar = this.f7009a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(d.b("Invalid flex direction: ", flexDirection));
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        }
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f14860g = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    int i14 = size - sumOfCrossSize;
                    c cVar = new c();
                    cVar.f14860g = i14;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    arrayListE = e(flexLinesInternal, size, sumOfCrossSize);
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < size) {
                            float size3 = (size - sumOfCrossSize) / flexLinesInternal.size();
                            int size4 = flexLinesInternal.size();
                            float f10 = 0.0f;
                            while (i13 < size4) {
                                c cVar2 = flexLinesInternal.get(i13);
                                float f11 = cVar2.f14860g + size3;
                                if (i13 == flexLinesInternal.size() - 1) {
                                    f11 += f10;
                                    f10 = 0.0f;
                                }
                                int iRound = Math.round(f11);
                                float f12 = (f11 - iRound) + f10;
                                if (f12 > 1.0f) {
                                    iRound++;
                                    f12 -= 1.0f;
                                } else if (f12 < -1.0f) {
                                    iRound--;
                                    f12 += 1.0f;
                                }
                                f10 = f12;
                                cVar2.f14860g = iRound;
                                i13++;
                            }
                            return;
                        }
                        return;
                    }
                    if (sumOfCrossSize >= size) {
                        arrayListE = e(flexLinesInternal, size, sumOfCrossSize);
                    } else {
                        int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        arrayListE = new ArrayList();
                        c cVar3 = new c();
                        cVar3.f14860g = size5;
                        for (c cVar4 : flexLinesInternal) {
                            arrayListE.add(cVar3);
                            arrayListE.add(cVar4);
                            arrayListE.add(cVar3);
                        }
                    }
                } else {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size6 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    arrayListE = new ArrayList();
                    int size7 = flexLinesInternal.size();
                    float f13 = 0.0f;
                    while (i13 < size7) {
                        arrayListE.add(flexLinesInternal.get(i13));
                        if (i13 != flexLinesInternal.size() - 1) {
                            c cVar5 = new c();
                            if (i13 == flexLinesInternal.size() - 2) {
                                cVar5.f14860g = Math.round(f13 + size6);
                                f13 = 0.0f;
                            } else {
                                cVar5.f14860g = Math.round(size6);
                            }
                            int i15 = cVar5.f14860g;
                            float f14 = (size6 - i15) + f13;
                            if (f14 > 1.0f) {
                                cVar5.f14860g = i15 + 1;
                                f14 -= 1.0f;
                            } else if (f14 < -1.0f) {
                                cVar5.f14860g = i15 - 1;
                                f14 += 1.0f;
                            }
                            arrayListE.add(cVar5);
                            f13 = f14;
                        }
                        i13++;
                    }
                }
                aVar.setFlexLines(arrayListE);
            }
        }
    }

    public final void h(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        na.a aVar = this.f7009a;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = this.f7010b;
        if (zArr == null) {
            if (flexItemCount < 10) {
                flexItemCount = 10;
            }
            this.f7010b = new boolean[flexItemCount];
        } else if (zArr.length < flexItemCount) {
            int length = zArr.length * 2;
            if (length >= flexItemCount) {
                flexItemCount = length;
            }
            this.f7010b = new boolean[flexItemCount];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i12 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = aVar.getLargestMainSize();
            if (mode != 1073741824 && largestMainSize <= size) {
                size = largestMainSize;
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(d.b("Invalid flex direction: ", flexDirection));
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        }
        int i13 = paddingRight + paddingLeft;
        int[] iArr = this.f7011c;
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i14 = iArr != null ? iArr[i12] : 0; i14 < size2; i14++) {
            c cVar = flexLinesInternal.get(i14);
            int i15 = cVar.f14858e;
            if (i15 < size && cVar.f14870q) {
                l(i10, i11, cVar, size, i13, false);
            } else if (i15 > size && cVar.f14871r) {
                q(i10, i11, cVar, size, i13, false);
            }
        }
    }

    public final void i(int i10) {
        int[] iArr = this.f7011c;
        if (iArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f7011c = new int[i10];
        } else if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f7011c = Arrays.copyOf(iArr, i10);
        }
    }

    public final void j(int i10) {
        long[] jArr = this.d;
        if (jArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.d = new long[i10];
        } else if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.d = Arrays.copyOf(jArr, i10);
        }
    }

    public final void k(int i10) {
        long[] jArr = this.f7012e;
        if (jArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f7012e = new long[i10];
        } else if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f7012e = Arrays.copyOf(jArr, i10);
        }
    }

    public final void l(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        float f10;
        na.a aVar;
        int iMax;
        double d;
        na.a aVar2;
        View view;
        double d10;
        float f11 = cVar.f14863j;
        if (f11 <= 0.0f || i12 < (i14 = cVar.f14858e)) {
            return;
        }
        float f12 = (i12 - i14) / f11;
        cVar.f14858e = i13 + cVar.f14859f;
        if (!z10) {
            cVar.f14860g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z11 = false;
        int i17 = 0;
        float f13 = 0.0f;
        while (i16 < cVar.f14861h) {
            int i18 = cVar.f14868o + i16;
            na.a aVar3 = this.f7009a;
            View viewB = aVar3.b(i18);
            if (viewB == null || viewB.getVisibility() == 8) {
                i15 = i14;
                f10 = f12;
            } else {
                na.b bVar = (na.b) viewB.getLayoutParams();
                int flexDirection = aVar3.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewB.getMeasuredWidth();
                    long[] jArr = this.f7012e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i18];
                    }
                    int measuredHeight = viewB.getMeasuredHeight();
                    long[] jArr2 = this.f7012e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i18] >> 32);
                    }
                    if (this.f7010b[i18] || bVar.i() <= 0.0f) {
                        i15 = i14;
                        f10 = f12;
                        aVar = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c0: MOVE (r1v7 'aVar' na.a) = (r1v4 na.a) in method: com.google.android.flexbox.a.l(int, int, na.c, int, int, boolean):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v4 na.a
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 544
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.a.l(int, int, na.c, int, int, boolean):void");
                    }

                    public final int m(int i10, na.b bVar, int i11) {
                        int iN;
                        na.a aVar = this.f7009a;
                        int iG = aVar.g(i10, bVar.getMarginBottom() + bVar.getMarginTop() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i11, bVar.getHeight());
                        int size = View.MeasureSpec.getSize(iG);
                        if (size > bVar.p()) {
                            iN = bVar.p();
                        } else {
                            if (size >= bVar.n()) {
                                return iG;
                            }
                            iN = bVar.n();
                        }
                        return View.MeasureSpec.makeMeasureSpec(iN, View.MeasureSpec.getMode(iG));
                    }

                    public final int n(int i10, na.b bVar, int i11) {
                        int iG;
                        na.a aVar = this.f7009a;
                        int iC = aVar.c(i10, bVar.getMarginRight() + bVar.getMarginLeft() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i11, bVar.getWidth());
                        int size = View.MeasureSpec.getSize(iC);
                        if (size > bVar.r()) {
                            iG = bVar.r();
                        } else {
                            if (size >= bVar.g()) {
                                return iC;
                            }
                            iG = bVar.g();
                        }
                        return View.MeasureSpec.makeMeasureSpec(iG, View.MeasureSpec.getMode(iC));
                    }

                    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
                    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
                    public final void o(View view, c cVar, int i10, int i11, int i12, int i13) {
                        int marginBottom;
                        int marginBottom2;
                        int marginTop;
                        int marginTop2;
                        int i14;
                        int measuredHeight;
                        na.b bVar = (na.b) view.getLayoutParams();
                        na.a aVar = this.f7009a;
                        int alignItems = aVar.getAlignItems();
                        if (bVar.d() != -1) {
                            alignItems = bVar.d();
                        }
                        int i15 = cVar.f14860g;
                        if (alignItems != 0) {
                            if (alignItems != 1) {
                                if (alignItems == 2) {
                                    int marginTop3 = ((bVar.getMarginTop() + (i15 - view.getMeasuredHeight())) - bVar.getMarginBottom()) / 2;
                                    int i16 = aVar.getFlexWrap() != 2 ? i11 + marginTop3 : i11 - marginTop3;
                                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                                    return;
                                }
                                if (alignItems != 3) {
                                    if (alignItems != 4) {
                                        return;
                                    }
                                    if (aVar.getFlexWrap() != 2) {
                                        marginTop = bVar.getMarginTop() + i11;
                                        marginTop2 = bVar.getMarginTop() + i13;
                                        view.layout(i10, marginTop, i12, marginTop2);
                                        return;
                                    }
                                    marginBottom = i11 - bVar.getMarginBottom();
                                    marginBottom2 = bVar.getMarginBottom();
                                } else {
                                    int flexWrap = aVar.getFlexWrap();
                                    int i17 = cVar.f14865l;
                                    if (flexWrap != 2) {
                                        measuredHeight = Math.max(i17 - view.getBaseline(), bVar.getMarginTop());
                                        marginBottom = i11 + measuredHeight;
                                    } else {
                                        marginBottom2 = Math.max(view.getBaseline() + (i17 - view.getMeasuredHeight()), bVar.getMarginBottom());
                                        marginBottom = i11 - marginBottom2;
                                    }
                                }
                                i14 = i13 - marginBottom2;
                            } else {
                                if (aVar.getFlexWrap() != 2) {
                                    int i18 = i11 + i15;
                                    marginTop = (i18 - view.getMeasuredHeight()) - bVar.getMarginBottom();
                                    marginTop2 = i18 - bVar.getMarginBottom();
                                    view.layout(i10, marginTop, i12, marginTop2);
                                    return;
                                }
                                marginBottom = bVar.getMarginTop() + view.getMeasuredHeight() + (i11 - i15);
                                measuredHeight = view.getMeasuredHeight() + (i13 - i15);
                                i13 = bVar.getMarginTop();
                            }
                            i14 = i13 + measuredHeight;
                        } else if (aVar.getFlexWrap() != 2) {
                            marginTop = bVar.getMarginTop() + i11;
                            marginTop2 = bVar.getMarginTop() + i13;
                            view.layout(i10, marginTop, i12, marginTop2);
                            return;
                        } else {
                            marginBottom = i11 - bVar.getMarginBottom();
                            marginBottom2 = bVar.getMarginBottom();
                            i14 = i13 - marginBottom2;
                        }
                        view.layout(i10, marginBottom, i12, i14);
                    }

                    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
                    public final void p(View view, c cVar, boolean z10, int i10, int i11, int i12, int i13) {
                        int marginRight;
                        int marginRight2;
                        na.b bVar = (na.b) view.getLayoutParams();
                        int alignItems = this.f7009a.getAlignItems();
                        if (bVar.d() != -1) {
                            alignItems = bVar.d();
                        }
                        int i14 = cVar.f14860g;
                        if (alignItems == 0) {
                            if (!z10) {
                                view.layout(bVar.getMarginLeft() + i10, i11, bVar.getMarginLeft() + i12, i13);
                                return;
                            } else {
                                marginRight = i10 - bVar.getMarginRight();
                                marginRight2 = i12 - bVar.getMarginRight();
                            }
                        } else if (alignItems != 1) {
                            if (alignItems != 2) {
                                if (alignItems != 3 && alignItems != 4) {
                                    return;
                                }
                                if (!z10) {
                                    view.layout(bVar.getMarginLeft() + i10, i11, bVar.getMarginLeft() + i12, i13);
                                    return;
                                } else {
                                    marginRight = i10 - bVar.getMarginRight();
                                    marginRight2 = i12 - bVar.getMarginRight();
                                }
                            } else {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                                int marginStart = ((marginLayoutParams.getMarginStart() + (i14 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                                if (z10) {
                                    marginRight = i10 - marginStart;
                                    marginRight2 = i12 - marginStart;
                                } else {
                                    marginRight = i10 + marginStart;
                                    marginRight2 = i12 + marginStart;
                                }
                            }
                        } else {
                            if (z10) {
                                view.layout(bVar.getMarginLeft() + view.getMeasuredWidth() + (i10 - i14), i11, bVar.getMarginLeft() + view.getMeasuredWidth() + (i12 - i14), i13);
                                return;
                            }
                            marginRight = ((i10 + i14) - view.getMeasuredWidth()) - bVar.getMarginRight();
                            i12 = (i12 + i14) - view.getMeasuredWidth();
                            marginRight2 = i12 - bVar.getMarginRight();
                        }
                        view.layout(marginRight, i11, marginRight2, i13);
                    }

                    public final void q(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
                        int iMax;
                        int iG;
                        na.a aVar;
                        View view;
                        int iN;
                        int i14 = cVar.f14858e;
                        float f10 = cVar.f14864k;
                        if (f10 <= 0.0f || i12 > i14) {
                            return;
                        }
                        float f11 = (i14 - i12) / f10;
                        cVar.f14858e = i13 + cVar.f14859f;
                        if (!z10) {
                            cVar.f14860g = Integer.MIN_VALUE;
                        }
                        int i15 = 0;
                        boolean z11 = false;
                        int i16 = 0;
                        float f12 = 0.0f;
                        while (i15 < cVar.f14861h) {
                            int i17 = cVar.f14868o + i15;
                            na.a aVar2 = this.f7009a;
                            View viewB = aVar2.b(i17);
                            if (viewB == null || viewB.getVisibility() == 8) {
                                f11 = f11;
                                z11 = z11;
                            } else {
                                na.b bVar = (na.b) viewB.getLayoutParams();
                                int flexDirection = aVar2.getFlexDirection();
                                if (flexDirection == 0 || flexDirection == 1) {
                                    int measuredWidth = viewB.getMeasuredWidth();
                                    long[] jArr = this.f7012e;
                                    if (jArr != null) {
                                        measuredWidth = (int) jArr[i17];
                                    }
                                    int measuredHeight = viewB.getMeasuredHeight();
                                    long[] jArr2 = this.f7012e;
                                    if (jArr2 != null) {
                                        measuredHeight = (int) (jArr2[i17] >> 32);
                                    }
                                    if (this.f7010b[i17] || bVar.e() <= 0.0f) {
                                        f11 = f11;
                                        z11 = z11;
                                    } else {
                                        float fE = measuredWidth - (bVar.e() * f11);
                                        boolean z12 = true;
                                        if (i15 == cVar.f14861h - 1) {
                                            fE += f12;
                                            f12 = 0.0f;
                                        }
                                        int iRound = Math.round(fE);
                                        if (iRound < bVar.g()) {
                                            iG = bVar.g();
                                            this.f7010b[i17] = true;
                                            cVar.f14864k -= bVar.e();
                                        } else {
                                            float f13 = (fE - iRound) + f12;
                                            boolean z13 = z11;
                                            double d = f13;
                                            if (d > 1.0d) {
                                                iRound++;
                                                f13 -= 1.0f;
                                            } else if (d < -1.0d) {
                                                iRound--;
                                                f13 += 1.0f;
                                            }
                                            f12 = f13;
                                            iG = iRound;
                                            z12 = z13;
                                        }
                                        int iM = m(i11, bVar, cVar.f14866m);
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iG, 1073741824);
                                        
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01a1: INVOKE (r11v3 android.view.View), (r6v9 'iMakeMeasureSpec' int), (r5v13 'iM' int) VIRTUAL call: android.view.View.measure(int, int):void A[MD:(int, int):void (c)] in method: com.google.android.flexbox.a.q(int, int, na.c, int, int, boolean):void, file: classes.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v3 android.view.View
                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 531
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.a.q(int, int, na.c, int, int, boolean):void");
                                    }

                                    public final void s(View view, int i10, int i11) {
                                        na.b bVar = (na.b) view.getLayoutParams();
                                        int marginLeft = (i10 - bVar.getMarginLeft()) - bVar.getMarginRight();
                                        na.a aVar = this.f7009a;
                                        int iMin = Math.min(Math.max(marginLeft - aVar.j(view), bVar.g()), bVar.r());
                                        long[] jArr = this.f7012e;
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i11] >> 32) : view.getMeasuredHeight(), 1073741824);
                                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
                                        v(view, i11, iMakeMeasureSpec2, iMakeMeasureSpec);
                                        aVar.d(i11, view);
                                    }

                                    public final void t(View view, int i10, int i11) {
                                        na.b bVar = (na.b) view.getLayoutParams();
                                        int marginTop = (i10 - bVar.getMarginTop()) - bVar.getMarginBottom();
                                        na.a aVar = this.f7009a;
                                        int iMin = Math.min(Math.max(marginTop - aVar.j(view), bVar.n()), bVar.p());
                                        long[] jArr = this.f7012e;
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i11] : view.getMeasuredWidth(), 1073741824);
                                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        v(view, i11, iMakeMeasureSpec, iMakeMeasureSpec2);
                                        aVar.d(i11, view);
                                    }

                                    public final void u(int i10) {
                                        View viewB;
                                        na.a aVar = this.f7009a;
                                        if (i10 >= aVar.getFlexItemCount()) {
                                            return;
                                        }
                                        int flexDirection = aVar.getFlexDirection();
                                        if (aVar.getAlignItems() != 4) {
                                            for (c cVar : aVar.getFlexLinesInternal()) {
                                                for (Integer num : cVar.f14867n) {
                                                    View viewB2 = aVar.b(num.intValue());
                                                    if (flexDirection == 0 || flexDirection == 1) {
                                                        t(viewB2, cVar.f14860g, num.intValue());
                                                    } else {
                                                        if (flexDirection != 2 && flexDirection != 3) {
                                                            throw new IllegalArgumentException(d.b("Invalid flex direction: ", flexDirection));
                                                        }
                                                        s(viewB2, cVar.f14860g, num.intValue());
                                                    }
                                                }
                                            }
                                            return;
                                        }
                                        int[] iArr = this.f7011c;
                                        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
                                        int size = flexLinesInternal.size();
                                        for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
                                            c cVar2 = flexLinesInternal.get(i11);
                                            int i12 = cVar2.f14861h;
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                int i14 = cVar2.f14868o + i13;
                                                if (i13 < aVar.getFlexItemCount() && (viewB = aVar.b(i14)) != null && viewB.getVisibility() != 8) {
                                                    na.b bVar = (na.b) viewB.getLayoutParams();
                                                    if (bVar.d() == -1 || bVar.d() == 4) {
                                                        if (flexDirection == 0 || flexDirection == 1) {
                                                            t(viewB, cVar2.f14860g, i14);
                                                        } else {
                                                            if (flexDirection != 2 && flexDirection != 3) {
                                                                throw new IllegalArgumentException(d.b("Invalid flex direction: ", flexDirection));
                                                            }
                                                            s(viewB, cVar2.f14860g, i14);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    public final void v(View view, int i10, int i11, int i12) {
                                        long[] jArr = this.d;
                                        if (jArr != null) {
                                            jArr[i10] = (((long) i11) & 4294967295L) | (((long) i12) << 32);
                                        }
                                        long[] jArr2 = this.f7012e;
                                        if (jArr2 != null) {
                                            jArr2[i10] = (((long) view.getMeasuredWidth()) & 4294967295L) | (((long) view.getMeasuredHeight()) << 32);
                                        }
                                    }
                                }
