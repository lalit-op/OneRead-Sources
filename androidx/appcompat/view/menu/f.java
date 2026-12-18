package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AlertController;
import com.google.android.exoplayer2.PlaybackException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f1799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f1800c;
    public ExpandedMenuView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m.a f1801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f1802f;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1803a = -1;

        public a() {
            b();
        }

        public final void b() {
            g gVar = f.this.f1800c;
            i iVar = gVar.f1825v;
            if (iVar != null) {
                gVar.i();
                ArrayList<i> arrayList = gVar.f1814j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == iVar) {
                        this.f1803a = i10;
                        return;
                    }
                }
            }
            this.f1803a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final i getItem(int i10) {
            f fVar = f.this;
            g gVar = fVar.f1800c;
            gVar.i();
            ArrayList<i> arrayList = gVar.f1814j;
            fVar.getClass();
            int i11 = i10 + 0;
            int i12 = this.f1803a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayList.get(i11);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            f fVar = f.this;
            g gVar = fVar.f1800c;
            gVar.i();
            int size = gVar.f1814j.size();
            fVar.getClass();
            int i10 = size + 0;
            return this.f1803a < 0 ? i10 : i10 - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = f.this.f1799b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((n.a) view).d(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            b();
            super.notifyDataSetChanged();
        }
    }

    public f(Context context) {
        this.f1798a = context;
        this.f1799b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(g gVar, boolean z10) {
        m.a aVar = this.f1801e;
        if (aVar != null) {
            aVar.b(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        a aVar = this.f1802f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void e(m.a aVar) {
        this.f1801e = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean f(i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void g(Context context, g gVar) {
        if (this.f1798a != null) {
            this.f1798a = context;
            if (this.f1799b == null) {
                this.f1799b = LayoutInflater.from(context);
            }
        }
        this.f1800c = gVar;
        a aVar = this.f1802f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean j(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        h hVar = new h(rVar);
        Context context = rVar.f1806a;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(context);
        AlertController.b bVar = aVar.f1652a;
        f fVar = new f(bVar.f1633a);
        hVar.f1829c = fVar;
        fVar.f1801e = hVar;
        rVar.b(fVar, context);
        f fVar2 = hVar.f1829c;
        if (fVar2.f1802f == null) {
            fVar2.f1802f = fVar2.new a();
        }
        bVar.f1644m = fVar2.f1802f;
        bVar.f1645n = hVar;
        View view = rVar.f1819o;
        if (view != null) {
            bVar.f1636e = view;
        } else {
            bVar.f1635c = rVar.f1818n;
            bVar.d = rVar.f1817m;
        }
        bVar.f1643l = hVar;
        androidx.appcompat.app.b bVarA = aVar.a();
        hVar.f1828b = bVarA;
        bVarA.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.f1828b.getWindow().getAttributes();
        attributes.type = PlaybackException.ERROR_CODE_TIMEOUT;
        attributes.flags |= 131072;
        hVar.f1828b.show();
        m.a aVar2 = this.f1801e;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        if (this.d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean l(i iVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f1800c.q(this.f1802f.getItem(i10), this, 0);
    }
}
