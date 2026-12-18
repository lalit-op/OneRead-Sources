package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class FileSearchVPAdapter extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<e0.d> f777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m.b f778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LayoutInflater f780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<Integer> f781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public m f783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SparseArray<m> f785p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f786q;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f787c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RecyclerView f788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f789f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "V80mtcKX");
            this.f787c = true;
            View viewFindViewById = view.findViewById(R.id.rcv_list);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("EXRXbRBpPXceZiNuN1ZYZS1CDkkUKGQuL2RFciV2J2wRc0Yp", "fox2FXqh"));
            this.f788e = (RecyclerView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.cl_empty);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("PHQnbR5pM3ceZiNuN1ZYZS1CDkkUKGQuL2RFYypfHW0ldDsp", "FlUBHVXg"));
            this.f789f = viewFindViewById2;
        }
    }

    public interface b {
        void o();
    }

    public static final class c extends RecyclerView.t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.d0 f791b;

        public c(RecyclerView.d0 d0Var) {
            this.f791b = d0Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            RecyclerView.g adapter;
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("AGUNeQZsP3IGaR13", "S2XXqsWN"));
            super.onScrollStateChanged(recyclerView, i10);
            FileSearchVPAdapter fileSearchVPAdapter = FileSearchVPAdapter.this;
            if (i10 == 1) {
                fileSearchVPAdapter.f779j.o();
            }
            RecyclerView.d0 d0Var = this.f791b;
            ((a) d0Var).f787c = i10 == 0;
            if (i10 == 0 && ((a) d0Var).d) {
                ((a) d0Var).d = false;
                if (!fileSearchVPAdapter.f786q || (adapter = ((a) d0Var).f788e.getAdapter()) == null) {
                    return;
                }
                adapter.notifyDataSetChanged();
            }
        }
    }

    public FileSearchVPAdapter(Context context, ArrayList<e0.d> arrayList, m.b bVar, b bVar2) {
        kotlin.jvm.internal.f.f(context, fd.b.t("B28jdAF4dA==", "PCg3fPFG"));
        fd.b.t("AmkhZSlvKWVcTCRzdA==", "jOLIv4Lm");
        kotlin.jvm.internal.f.f(bVar, fd.b.t("OmkYdChuC3I=", "H4VkMnnW"));
        kotlin.jvm.internal.f.f(bVar2, fd.b.t("F2M/bwhsAWlDdChuMXI=", "Er4cD43r"));
        this.f776g = context;
        this.f777h = arrayList;
        this.f778i = bVar;
        this.f779j = bVar2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("C3InbWdjN25EZTJ0KQ==", "9KmHOXA6"));
        this.f780k = layoutInflaterFrom;
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        this.f781l = arrayList2;
        this.f782m = "";
        this.f785p = new SparseArray<>();
        this.f786q = true;
        arrayList2.add(0);
        arrayList2.add(1);
        arrayList2.add(2);
        arrayList2.add(3);
        arrayList2.add(4);
        arrayList2.add(5);
    }

    public final void b(List<e0.d> list) {
        boolean z10;
        kotlin.jvm.internal.f.f(list, fd.b.t("CmUoZCBlIUZZbChNO2QvbCppJXQ=", "1PIJltGw"));
        try {
            ArrayList arrayList = new ArrayList();
            int size = this.f777h.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 < this.f777h.size()) {
                    e0.d dVar = this.f777h.get(i10);
                    Iterator<e0.d> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        if (kotlin.jvm.internal.f.a(dVar.f10476g, it.next().f10476g)) {
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        arrayList.add(dVar);
                    }
                }
            }
            this.f777h.clear();
            this.f777h.addAll(arrayList);
            notifyDataSetChanged();
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FHMYcARyPmZs", "1WtaVGkA"), th2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f781l.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(final RecyclerView.d0 d0Var, int i10) {
        int i11;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("KW8EZCRy", "lmAhAjHs"));
        if (d0Var instanceof a) {
            Integer num = this.f781l.get(i10);
            kotlin.jvm.internal.f.e(num, fd.b.t("LGEkYSZpO3RrcCVzOnRYbzRd", "XtHPjHDo"));
            int iIntValue = num.intValue();
            String str = this.f782m;
            ArrayList<e0.d> arrayList = this.f777h;
            ArrayList<e0.d> arrayList2 = new ArrayList<>();
            Iterator<e0.d> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e0.d next = it.next();
                if (iIntValue == 0 || ((iIntValue == 2 && ((i11 = next.f10471a) == 2 || i11 == 7)) || iIntValue == next.f10471a)) {
                    if (!(str.length() == 0)) {
                        String str2 = next.f10475f;
                        Locale ROOT = Locale.ROOT;
                        kotlin.jvm.internal.f.e(ROOT, "ROOT");
                        String lowerCase = str2.toLowerCase(ROOT);
                        kotlin.jvm.internal.f.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String lowerCase2 = str.toLowerCase(ROOT);
                        kotlin.jvm.internal.f.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                        if (kotlin.text.j.c0(lowerCase, lowerCase2)) {
                        }
                    }
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                a aVar = (a) d0Var;
                aVar.f788e.setVisibility(8);
                aVar.f789f.setVisibility(0);
                this.f783n = null;
                return;
            }
            a aVar2 = (a) d0Var;
            RecyclerView recyclerView = aVar2.f788e;
            recyclerView.setVisibility(0);
            aVar2.f789f.setVisibility(8);
            Context context = this.f776g;
            final m mVar = new m(context, this.f778i);
            new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.list.FileSearchVPAdapter$onBindViewHolder$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(Integer num2) {
                    invoke(num2.intValue());
                    return eh.d.f10775a;
                }

                public final void invoke(int i12) {
                    if (!this.this$0.f786q || i12 < 0 || i12 >= mVar.f862o.size()) {
                        return;
                    }
                    RecyclerView.d0 d0Var2 = d0Var;
                    m mVar2 = mVar;
                    FileSearchVPAdapter.a aVar3 = (FileSearchVPAdapter.a) d0Var2;
                    if (aVar3.f787c) {
                        mVar2.notifyItemChanged(i12);
                    } else {
                        aVar3.d = true;
                    }
                }
            };
            this.f783n = mVar;
            this.f785p.put(i10, mVar);
            RecyclerView.g adapter = recyclerView.getAdapter();
            m mVar2 = adapter instanceof m ? (m) adapter : null;
            if (mVar2 != null) {
                RecyclerView recyclerView2 = mVar2.f794i;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnScrollListener(mVar2.f795j);
                }
                mVar2.f792g = true;
            }
            recyclerView.setAdapter(this.f783n);
            m mVar3 = this.f783n;
            if (mVar3 != null) {
                mVar3.d(recyclerView);
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
            m mVar4 = this.f783n;
            if (mVar4 != null) {
                String str3 = this.f782m;
                kotlin.jvm.internal.f.f(str3, fd.b.t("N2VYcjRoPmVIdA==", "vVD9WjEZ"));
                fd.b.t("AGE5YShpPnQ=", "XczQuhId");
                mVar4.f861n = str3;
                mVar4.f862o = arrayList2;
                mVar4.b();
            }
            recyclerView.addOnScrollListener(new c(d0Var));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "u4wv4Qyx"));
        View viewInflate = this.f780k.inflate(R.layout.item_vp_search_file_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("XWExbzt0O25WbCt0NnIfaTRmG2EEZR5SpIDNZi9sHV9daTt0YiACYUJlJHR/IFdhNnMSKQ==", "Ys1HNrbc"));
        return new a(viewInflate);
    }
}
