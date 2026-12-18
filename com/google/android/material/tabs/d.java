package com.google.android.material.tabs;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TabLayout f8028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8030c;
    public RecyclerView.g<?> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8031e;

    public class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void a() {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b() {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i10, int i11, Object obj) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i10, int i11) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i10, int i11) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void f(int i10, int i11) {
            d.this.b();
        }
    }

    public interface b {
    }

    public static class c extends ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f8033a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8035c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8034b = 0;

        public c(TabLayout tabLayout) {
            this.f8033a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int i10) {
            this.f8034b = this.f8035c;
            this.f8035c = i10;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void b(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f8033a.get();
            if (tabLayout != null) {
                int i12 = this.f8035c;
                tabLayout.n(i10, f10, i12 != 2 || this.f8034b == 1, (i12 == 2 && this.f8034b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            TabLayout tabLayout = this.f8033a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f8035c;
            tabLayout.l(tabLayout.h(i10), i11 == 0 || (i11 == 2 && this.f8034b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.d$d, reason: collision with other inner class name */
    public static class C0081d implements TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager2 f8036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f8037b;

        public C0081d(ViewPager2 viewPager2, boolean z10) {
            this.f8036a = viewPager2;
            this.f8037b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(TabLayout.g gVar) {
            this.f8036a.c(gVar.d, this.f8037b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c() {
        }
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, alldocumentreader.office.viewer.filereader.pages.d dVar) {
        this.f8028a = tabLayout;
        this.f8029b = viewPager2;
        this.f8030c = dVar;
    }

    public final void a() {
        if (this.f8031e) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager2 = this.f8029b;
        RecyclerView.g<?> adapter = viewPager2.getAdapter();
        this.d = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f8031e = true;
        TabLayout tabLayout = this.f8028a;
        viewPager2.f4315c.f4347a.add(new c(tabLayout));
        tabLayout.a(new C0081d(viewPager2, true));
        this.d.registerAdapterDataObserver(new a());
        b();
        tabLayout.n(viewPager2.getCurrentItem(), 0.0f, true, true);
    }

    public final void b() {
        int i10;
        TabLayout tabLayout = this.f8028a;
        tabLayout.k();
        RecyclerView.g<?> gVar = this.d;
        if (gVar != null) {
            int itemCount = gVar.getItemCount();
            int i11 = 0;
            while (i11 < itemCount) {
                TabLayout.g gVarI = tabLayout.i();
                alldocumentreader.office.viewer.filereader.pages.d dVar = (alldocumentreader.office.viewer.filereader.pages.d) this.f8030c;
                int i12 = dVar.f633a;
                Object obj = dVar.f634b;
                switch (i12) {
                    case 0:
                        DirectoriesActivity directoriesActivity = (DirectoriesActivity) obj;
                        DirectoriesActivity.a aVar = DirectoriesActivity.f508p;
                        f.f(directoriesActivity, fd.b.t("BmgHc0Ew", "iu0M0ruw"));
                        fd.b.t("BmFi", "RmalFWB5");
                        gVarI.a(directoriesActivity.getString(i11 == 0 ? R.string.storage_btn : R.string.all_documents));
                        break;
                    default:
                        FileSearchActivity fileSearchActivity = (FileSearchActivity) obj;
                        FileSearchActivity.a aVar2 = FileSearchActivity.f563w;
                        f.f(fileSearchActivity, fd.b.t("BWgdc0Yw", "HIqtb7m4"));
                        fd.b.t("BmFi", "0YDoUnly");
                        if (i11 == 1) {
                            i10 = R.string.file_type_pdf;
                        } else if (i11 == 2) {
                            i10 = R.string.file_type_word;
                        } else if (i11 == 3) {
                            i10 = R.string.file_type_excel;
                        } else if (i11 != 4) {
                            i10 = i11 != 5 ? R.string.exe_all : R.string.file_type_text;
                        } else {
                            i10 = R.string.file_type_ppt;
                        }
                        gVarI.a(fileSearchActivity.getString(i10));
                        break;
                }
                tabLayout.b(gVarI, false);
                i11++;
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f8029b.getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.l(tabLayout.h(iMin), true);
                }
            }
        }
    }
}
