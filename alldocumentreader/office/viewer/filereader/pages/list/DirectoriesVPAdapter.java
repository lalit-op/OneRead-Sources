package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DirectoriesVPAdapter extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DirectoriesAdapter.b f765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<e0.d> f767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseArray<a> f769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f770n;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f771c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RecyclerView f772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f773f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("D3Q8bT9pJHc=", "9DfYiALE");
            this.f771c = true;
            View viewFindViewById = view.findViewById(R.id.rcv_list);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("GHQWbRFpJnceZiNuN1ZYZS1CDkkUKGQuL2RFciV2J2wYcwcp", "seqsGC7G"));
            this.f772e = (RecyclerView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.cl_empty);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uXGRYYzlfPG0CdBcp", "5vUYEa7V"));
            this.f773f = viewFindViewById2;
        }
    }

    public static final class b extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ DirectoriesVPAdapter f775b;

        public b(a aVar, DirectoriesVPAdapter directoriesVPAdapter) {
            this.f774a = aVar;
            this.f775b = directoriesVPAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("JGVUeRJsE3JmaS93", "sNV7qvZx"));
            super.onScrollStateChanged(recyclerView, i10);
            boolean z10 = i10 == 0;
            a aVar = this.f774a;
            aVar.f771c = z10;
            if (i10 == 0 && aVar.d) {
                aVar.d = false;
                if (this.f775b.f768l) {
                    RecyclerView.g adapter = aVar.f772e.getAdapter();
                    DirectoriesAdapter directoriesAdapter = adapter instanceof DirectoriesAdapter ? (DirectoriesAdapter) adapter : null;
                    if (directoriesAdapter != null) {
                        directoriesAdapter.b();
                    }
                }
            }
        }
    }

    public DirectoriesVPAdapter(Context context, Handler handler, DirectoriesAdapter.b bVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "Mrv93R5l"));
        kotlin.jvm.internal.f.f(handler, fd.b.t("LmFbbithH2RcZXI=", "r2C2cqP7"));
        kotlin.jvm.internal.f.f(bVar, fd.b.t("CGk+dAFuKHI=", "JBbdsgNv"));
        this.f763g = context;
        this.f764h = handler;
        this.f765i = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("IHIMbWBjKm5EZTJ0KQ==", "UqFcHE24"));
        this.f766j = layoutInflaterFrom;
        this.f767k = new ArrayList<>();
        this.f768l = true;
        this.f769m = new SparseArray<>(2);
    }

    public final void a(int i10) {
        int i11;
        final a aVar = this.f769m.get(i10);
        if (aVar == null && (i11 = this.f770n) < 5) {
            this.f770n = i11 + 1;
            this.f764h.postDelayed(new c(i10, 0, this), 200L);
            return;
        }
        int i12 = i10 != 0 ? 2 : 1;
        if (this.f767k.isEmpty()) {
            aVar.f772e.setVisibility(8);
            aVar.f773f.setVisibility(0);
            return;
        }
        aVar.f772e.setVisibility(0);
        aVar.f773f.setVisibility(8);
        RecyclerView recyclerView = aVar.f772e;
        if (recyclerView.getAdapter() == null) {
            final DirectoriesAdapter directoriesAdapter = new DirectoriesAdapter(this.f763g, this.f765i);
            new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.list.DirectoriesVPAdapter$notifyDataUpdate$adapter$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                    invoke(num.intValue());
                    return eh.d.f10775a;
                }

                public final void invoke(int i13) {
                    if (!this.this$0.f768l || i13 < 0 || i13 >= directoriesAdapter.f755n.size()) {
                        return;
                    }
                    DirectoriesVPAdapter.a aVar2 = aVar;
                    DirectoriesAdapter directoriesAdapter2 = directoriesAdapter;
                    if (aVar2.f771c) {
                        directoriesAdapter2.notifyItemChanged(i13);
                    } else {
                        aVar2.d = true;
                    }
                }
            };
            recyclerView.setAdapter(directoriesAdapter);
            directoriesAdapter.d(recyclerView);
            alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView);
        }
        RecyclerView.g adapter = recyclerView.getAdapter();
        DirectoriesAdapter directoriesAdapter2 = adapter instanceof DirectoriesAdapter ? (DirectoriesAdapter) adapter : null;
        if (directoriesAdapter2 != null) {
            ArrayList<e0.d> arrayList = this.f767k;
            kotlin.jvm.internal.f.f(arrayList, fd.b.t("FmEaYSlpKXQ=", "mUcfcaZ4"));
            directoriesAdapter2.f756o = i12;
            directoriesAdapter2.f755n = arrayList;
            directoriesAdapter2.b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Om8fZDFy", "qWRsT8iP"));
        if (d0Var instanceof a) {
            this.f769m.put(i10, d0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("CWEWZV90", "HUyd1AZV"));
        View viewInflate = this.f766j.inflate(R.layout.item_vp_directories, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("HmEXbxB0E242bBl0NnJGaV1mXmE3ZWVSpIDXclNjPm8AaQtzSSAqYSJlFnR/IA5hX3NXKQ==", "Fq6JLSJo"));
        a aVar = new a(viewInflate);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f763g, 1, false);
        RecyclerView recyclerView = aVar.f772e;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addOnScrollListener(new b(aVar, this));
        return aVar;
    }
}
