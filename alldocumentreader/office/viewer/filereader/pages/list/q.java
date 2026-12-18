package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutInflater f894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<String> f895i;

    public static final class a extends RecyclerView.d0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "0ogPmaVg");
        }
    }

    public static final class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatTextView f896c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            fd.b.t("DXQobTJpKHc=", "NzE8Flnx");
            View viewFindViewById = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("G3QDbRRpN3ceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfFmEfZSk=", "PlrfBRqV"));
            this.f896c = (AppCompatTextView) viewFindViewById;
        }
    }

    public interface c {
        void d(String str);
    }

    public q(Context context, c cVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("Nm88dD94dA==", "1hURZUqf"));
        kotlin.jvm.internal.f.f(cVar, fd.b.t("HmkddABuP3I=", "5mgPgztO"));
        this.f893g = cVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "6MSUvaz3"));
        this.f894h = layoutInflaterFrom;
        this.f895i = new ArrayList<>();
    }

    public final void a(ArrayList arrayList) {
        Object obj;
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("FmEaYSlpKXQ=", "5kIpVudR"));
        ArrayList<String> arrayList2 = this.f895i;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 < arrayList.size() - 1) {
                arrayList2.add((String) arrayList.get(i10));
                obj = null;
            } else {
                obj = arrayList.get(i10);
            }
            arrayList2.add((String) obj);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f895i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemViewType(int i10) {
        return this.f895i.get(i10) == null ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "e5P2SFe4"));
        String str = this.f895i.get(i10);
        if (d0Var instanceof b) {
            if (str == null || str.length() == 0) {
                return;
            }
            ((b) d0Var).f896c.setText(new File(str).getName());
            d0Var.itemView.setOnClickListener(new h.n(2, this, str));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("N2E1ZVl0", "OAGG7rLB"));
        LayoutInflater layoutInflater = this.f894h;
        if (i10 == 1) {
            View viewInflate = layoutInflater.inflate(R.layout.item_rcv_storage_dir_file, viewGroup, false);
            kotlin.jvm.internal.f.e(viewInflate, fd.b.t("HmEXbxB0E242bBl0NnJGaV1mXmE3ZWVSqID+X1RpRV8UaQJlSSAqYSJlFnR/IA5hX3NXKQ==", "JX07ccl6"));
            return new b(viewInflate);
        }
        View viewInflate2 = layoutInflater.inflate(R.layout.item_rcv_storage_dir_gap, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate2, fd.b.t("PmFAby10Km5WbCt0NnIfaTRmG2EEZR5SpIDNZRlkEXINZ1hwdCATYUJlJHR/IFdhNnMSKQ==", "TQR9XcKp"));
        return new a(viewInflate2);
    }
}
