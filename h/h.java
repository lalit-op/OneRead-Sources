package h;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f11678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutInflater f11679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<LanCode> f11680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LanCode f11681j;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatTextView f11682c;
        public final AppCompatImageView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "tjL0Pxv2");
            View viewFindViewById = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("GHRWbTNpD3ceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfFmEcZSk=", "yFq3ejNc"));
            this.f11682c = (AppCompatTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iv_selected_state);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uPmQdaTpfIGUeZQ10AGQFcyRhDGUp", "W3LSyIri"));
            this.d = (AppCompatImageView) viewFindViewById2;
        }
    }

    public h(androidx.fragment.app.e eVar) {
        fd.b.t("B28jdAF4dA==", "lB8fAVzz");
        this.f11678g = eVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(eVar);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("AnIibUxjIm5EZTV0KQ==", "p3ewXO3m"));
        this.f11679h = layoutInflaterFrom;
        ArrayList<LanCode> arrayList = new ArrayList<>();
        this.f11680i = arrayList;
        arrayList.add(null);
        arrayList.add(LanCode.EN);
        arrayList.add(LanCode.AR);
        arrayList.add(LanCode.DE);
        arrayList.add(LanCode.ES);
        arrayList.add(LanCode.FA);
        arrayList.add(LanCode.FR);
        arrayList.add(LanCode.IN);
        arrayList.add(LanCode.IT);
        arrayList.add(LanCode.JA);
        arrayList.add(LanCode.KO);
        arrayList.add(LanCode.MS);
        arrayList.add(LanCode.PT_BR);
        arrayList.add(LanCode.RU);
        arrayList.add(LanCode.TR);
        arrayList.add(LanCode.UK);
        arrayList.add(LanCode.ZH_TW);
        arrayList.add(LanCode.ZH_CN);
        this.f11681j = com.drojian.pdfscanner.baselib.utils.d.f5680b.a(eVar).d("ps_lc_code", "").length() > 0 ? a0.b.l(eVar) : null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f11680i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(final RecyclerView.d0 d0Var, int i10) {
        CharSequence text;
        Resources resources;
        int i11;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("DG8hZAFy", "kkpf3pN8"));
        if (d0Var instanceof a) {
            final LanCode lanCode = this.f11680i.get(i10);
            a aVar = (a) d0Var;
            Context context = this.f11678g;
            if (lanCode == null || (text = lanCode.getLocalName()) == null) {
                text = context.getText(R.string.default_text);
            }
            AppCompatTextView appCompatTextView = aVar.f11682c;
            appCompatTextView.setText(text);
            aVar.d.setVisibility(lanCode != this.f11681j ? 4 : 0);
            if (lanCode == this.f11681j) {
                resources = context.getResources();
                i11 = R.color.colorAccent;
            } else {
                resources = context.getResources();
                i11 = R.color.text_main_color;
            }
            appCompatTextView.setTextColor(resources.getColor(i11));
            d0Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: h.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String strT = fd.b.t("E2hec2Aw", "g7g7DqQo");
                    h hVar = this.f11675a;
                    kotlin.jvm.internal.f.f(hVar, strT);
                    String strT2 = fd.b.t("VmgBbAFlcg==", "XITxc5md");
                    RecyclerView.d0 d0Var2 = d0Var;
                    kotlin.jvm.internal.f.f(d0Var2, strT2);
                    LanCode lanCode2 = hVar.f11681j;
                    hVar.f11681j = lanCode;
                    ArrayList<LanCode> arrayList = hVar.f11680i;
                    int size = arrayList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        if (arrayList.get(i12) == lanCode2) {
                            hVar.notifyItemChanged(i12);
                            break;
                        }
                    }
                    h.a aVar2 = (h.a) d0Var2;
                    aVar2.d.setVisibility(0);
                    aVar2.f11682c.setTextColor(hVar.f11678g.getResources().getColor(R.color.colorAccent));
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "RmIsQkBN"));
        View viewInflate = this.f11679h.inflate(R.layout.item_rcv_select_language_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("HmEXbxB0E242bBl0NnJGaV1mXmE3ZWVSg4CfdVJnUl8eaR10SSAqYSJlFnR/IA5hX3NXKQ==", "a937qn11"));
        return new a(viewInflate);
    }
}
