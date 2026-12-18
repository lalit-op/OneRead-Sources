package qc;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.r;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationMenuView f15539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f15540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.g f15541c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0182c f15542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LayoutInflater f15543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f15546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f15547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f15548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f15552o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f15556s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15553p = true;
    public int t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f15557u = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            c cVar = c.this;
            C0182c c0182c = cVar.f15542e;
            boolean z10 = true;
            if (c0182c != null) {
                c0182c.f15561i = true;
            }
            androidx.appcompat.view.menu.i itemData = navigationMenuItemView.getItemData();
            boolean zQ = cVar.f15541c.q(itemData, cVar, 0);
            if (itemData != null && itemData.isCheckable() && zQ) {
                cVar.f15542e.c(itemData);
            } else {
                z10 = false;
            }
            C0182c c0182c2 = cVar.f15542e;
            if (c0182c2 != null) {
                c0182c2.f15561i = false;
            }
            if (z10) {
                cVar.c(false);
            }
        }
    }

    public static class b extends l {
        public b(LinearLayout linearLayout) {
            super(linearLayout);
        }
    }

    /* JADX INFO: renamed from: qc.c$c, reason: collision with other inner class name */
    public class C0182c extends RecyclerView.g<l> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList<e> f15559g = new ArrayList<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.i f15560h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f15561i;

        public C0182c() {
            b();
        }

        public final void b() {
            if (this.f15561i) {
                return;
            }
            this.f15561i = true;
            ArrayList<e> arrayList = this.f15559g;
            arrayList.clear();
            arrayList.add(new d());
            c cVar = c.this;
            int size = cVar.f15541c.l().size();
            boolean z10 = false;
            int i10 = -1;
            int i11 = 0;
            boolean z11 = false;
            int size2 = 0;
            while (i11 < size) {
                androidx.appcompat.view.menu.i iVar = cVar.f15541c.l().get(i11);
                if (iVar.isChecked()) {
                    c(iVar);
                }
                if (iVar.isCheckable()) {
                    iVar.f(z10);
                }
                if (iVar.hasSubMenu()) {
                    r rVar = iVar.f1843o;
                    if (rVar.hasVisibleItems()) {
                        if (i11 != 0) {
                            arrayList.add(new f(cVar.f15556s, z10 ? 1 : 0));
                        }
                        arrayList.add(new g(iVar));
                        int size3 = rVar.size();
                        int i12 = 0;
                        boolean z12 = false;
                        while (i12 < size3) {
                            androidx.appcompat.view.menu.i iVar2 = (androidx.appcompat.view.menu.i) rVar.getItem(i12);
                            if (iVar2.isVisible()) {
                                if (!z12 && iVar2.getIcon() != null) {
                                    z12 = true;
                                }
                                if (iVar2.isCheckable()) {
                                    iVar2.f(z10);
                                }
                                if (iVar.isChecked()) {
                                    c(iVar);
                                }
                                arrayList.add(new g(iVar2));
                            }
                            i12++;
                            z10 = false;
                        }
                        if (z12) {
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                ((g) arrayList.get(size5)).f15566b = true;
                            }
                        }
                    }
                } else {
                    int i13 = iVar.f1831b;
                    if (i13 != i10) {
                        size2 = arrayList.size();
                        z11 = iVar.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            int i14 = cVar.f15556s;
                            arrayList.add(new f(i14, i14));
                        }
                    } else {
                        if (!z11 && iVar.getIcon() != null) {
                            int size6 = arrayList.size();
                            for (int i15 = size2; i15 < size6; i15++) {
                                ((g) arrayList.get(i15)).f15566b = true;
                            }
                            z11 = true;
                        }
                        g gVar = new g(iVar);
                        gVar.f15566b = z11;
                        arrayList.add(gVar);
                        i10 = i13;
                    }
                    g gVar2 = new g(iVar);
                    gVar2.f15566b = z11;
                    arrayList.add(gVar2);
                    i10 = i13;
                }
                i11++;
                z10 = false;
            }
            this.f15561i = false;
        }

        public final void c(androidx.appcompat.view.menu.i iVar) {
            if (this.f15560h == iVar || !iVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.i iVar2 = this.f15560h;
            if (iVar2 != null) {
                iVar2.setChecked(false);
            }
            this.f15560h = iVar;
            iVar.setChecked(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final int getItemCount() {
            return this.f15559g.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final int getItemViewType(int i10) {
            e eVar = this.f15559g.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).f15565a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
            l lVar = (l) d0Var;
            int itemViewType = getItemViewType(i10);
            ArrayList<e> arrayList = this.f15559g;
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) lVar.itemView).setText(((g) arrayList.get(i10)).f15565a.f1833e);
                    return;
                } else {
                    if (itemViewType != 2) {
                        return;
                    }
                    f fVar = (f) arrayList.get(i10);
                    lVar.itemView.setPadding(0, fVar.f15563a, 0, fVar.f15564b);
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
            c cVar = c.this;
            navigationMenuItemView.setIconTintList(cVar.f15547j);
            if (cVar.f15545h) {
                navigationMenuItemView.setTextAppearance(cVar.f15544g);
            }
            ColorStateList colorStateList = cVar.f15546i;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = cVar.f15548k;
            Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.q(navigationMenuItemView, drawableNewDrawable);
            g gVar = (g) arrayList.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f15566b);
            navigationMenuItemView.setHorizontalPadding(cVar.f15549l);
            navigationMenuItemView.setIconPadding(cVar.f15550m);
            if (cVar.f15552o) {
                navigationMenuItemView.setIconSize(cVar.f15551n);
            }
            navigationMenuItemView.setMaxLines(cVar.f15554q);
            navigationMenuItemView.d(gVar.f15565a);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
            RecyclerView.d0 iVar;
            c cVar = c.this;
            if (i10 == 0) {
                iVar = new i(cVar.f15543f, viewGroup, cVar.f15557u);
            } else if (i10 == 1) {
                iVar = new k(cVar.f15543f, viewGroup);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return new b(cVar.f15540b);
                }
                iVar = new j(cVar.f15543f, viewGroup);
            }
            return iVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void onViewRecycled(RecyclerView.d0 d0Var) {
            l lVar = (l) d0Var;
            if (lVar instanceof i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
                FrameLayout frameLayout = navigationMenuItemView.f7857z;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.f7856y.setCompoundDrawables(null, null, null, null);
            }
        }
    }

    public static class d implements e {
    }

    public interface e {
    }

    public static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15564b;

        public f(int i10, int i11) {
            this.f15563a = i10;
            this.f15564b = i11;
        }
    }

    public static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.view.menu.i f15565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15566b;

        public g(androidx.appcompat.view.menu.i iVar) {
            this.f15565a = iVar;
        }
    }

    public class h extends v {
        public h(NavigationMenuView navigationMenuView) {
            super(navigationMenuView);
        }

        @Override // androidx.recyclerview.widget.v, n4.a
        public final void d(View view, o4.b bVar) {
            super.d(view, bVar);
            c cVar = c.this;
            int i10 = cVar.f15540b.getChildCount() == 0 ? 0 : 1;
            for (int i11 = 0; i11 < cVar.f15542e.getItemCount(); i11++) {
                if (cVar.f15542e.getItemViewType(i11) == 0) {
                    i10++;
                }
            }
            bVar.f14968a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i10, 0, false));
        }
    }

    public static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, a aVar) {
            super(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(aVar);
        }
    }

    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    public static abstract class l extends RecyclerView.d0 {
        public l(View view) {
            super(view);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        C0182c c0182c = this.f15542e;
        if (c0182c != null) {
            c0182c.b();
            c0182c.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean f(androidx.appcompat.view.menu.i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void g(Context context, androidx.appcompat.view.menu.g gVar) {
        this.f15543f = LayoutInflater.from(context);
        this.f15541c = gVar;
        this.f15556s = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.m
    public final int getId() {
        return this.d;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
        androidx.appcompat.view.menu.i iVar;
        View actionView;
        qc.e eVar;
        androidx.appcompat.view.menu.i iVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f15539a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                C0182c c0182c = this.f15542e;
                c0182c.getClass();
                int i10 = bundle2.getInt("android:menu:checked", 0);
                ArrayList<e> arrayList = c0182c.f15559g;
                if (i10 != 0) {
                    c0182c.f15561i = true;
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        e eVar2 = arrayList.get(i11);
                        if ((eVar2 instanceof g) && (iVar2 = ((g) eVar2).f15565a) != null && iVar2.f1830a == i10) {
                            c0182c.c(iVar2);
                            break;
                        }
                    }
                    c0182c.f15561i = false;
                    c0182c.b();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        e eVar3 = arrayList.get(i12);
                        if ((eVar3 instanceof g) && (iVar = ((g) eVar3).f15565a) != null && (actionView = iVar.getActionView()) != null && (eVar = (qc.e) sparseParcelableArray2.get(iVar.f1830a)) != null) {
                            actionView.restoreHierarchyState(eVar);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f15540b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean j(r rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        Bundle bundle = new Bundle();
        if (this.f15539a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f15539a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C0182c c0182c = this.f15542e;
        if (c0182c != null) {
            c0182c.getClass();
            Bundle bundle2 = new Bundle();
            androidx.appcompat.view.menu.i iVar = c0182c.f15560h;
            if (iVar != null) {
                bundle2.putInt("android:menu:checked", iVar.f1830a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList<e> arrayList = c0182c.f15559g;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.i iVar2 = ((g) eVar).f15565a;
                    View actionView = iVar2 != null ? iVar2.getActionView() : null;
                    if (actionView != null) {
                        qc.e eVar2 = new qc.e();
                        actionView.saveHierarchyState(eVar2);
                        sparseArray2.put(iVar2.f1830a, eVar2);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f15540b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f15540b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean l(androidx.appcompat.view.menu.i iVar) {
        return false;
    }
}
