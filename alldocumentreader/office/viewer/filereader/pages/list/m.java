package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends alldocumentreader.office.viewer.filereader.pages.list.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LayoutInflater f860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<e0.d> f862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f863p;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f864c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LottieAnimationView f866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinearLayout f867g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AppCompatImageView f868h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AppCompatImageView f869i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final View f870j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final View f871k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "L0zcPO5O");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuGWR3aQ9fJ2MLbik=", "zRmopYyN"));
            this.f864c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("UXQtbQNpHXceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfFmFVZSk=", "xe8HUxhF"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uX2QedDNfDmkcdCk=", "60Efc39s"));
            this.f865e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.lt_favorite);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("OXQRbW9pJnceZiNuN1ZYZS1CDkkUKGQuL2RFbDJfHmEmbwZpTWUp", "18Pt9CwX"));
            this.f866f = (LottieAnimationView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.ll_favorite);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uOGR9bDhfE2EEbxxpEWUp", "QSTuWxfu"));
            this.f867g = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.iv_more);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uJmQYaQFfXW8AZSk=", "O6w0cjXr"));
            this.f868h = (AppCompatImageView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.iv_lock);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uLmRUaQ9fHW8Rayk=", "GzyqSEJw"));
            this.f869i = (AppCompatImageView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.lock_line);
            kotlin.jvm.internal.f.e(viewFindViewById8, fd.b.t("AHRSbSBpCXceZiNuN1ZYZS1CDkkUKGQuL2RFbCljE18FaVllKQ==", "wqi7vlhF"));
            this.f870j = viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.divider_line);
            kotlin.jvm.internal.f.e(viewFindViewById9, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uD2RtZBh2HGQXcjFsDG4/KQ==", "fCqu0MTp"));
            this.f871k = viewFindViewById9;
        }
    }

    public interface b {
        void a(e0.d dVar);

        void b(e0.d dVar);

        void c(e0.d dVar);
    }

    public m(Context context, b bVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("OW8ddBJ4dA==", "AtZswv7T"));
        kotlin.jvm.internal.f.f(bVar, fd.b.t("HmkddABuP3I=", "9yGrZPSE"));
        this.f858k = context;
        this.f859l = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "cQKe567G"));
        this.f860m = layoutInflaterFrom;
        this.f861n = "";
        this.f862o = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f862o.size();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(final RecyclerView.d0 d0Var, @SuppressLint({"RecyclerView"}) final int i10) {
        int i11;
        CharSequence spannedString;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "aE7Yi0Cc"));
        if (d0Var instanceof a) {
            e0.d dVar = this.f862o.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("AGE5YShpPnRrcCJzPXQjbwhd", "1tokQfZR"));
            final e0.d dVar2 = dVar;
            a aVar = (a) d0Var;
            switch (dVar2.f10471a) {
                case 1:
                    i11 = R.drawable.ic_cover_pdf;
                    break;
                case 2:
                    i11 = R.drawable.ic_cover_doc;
                    break;
                case 3:
                    i11 = R.drawable.ic_cover_xlx;
                    break;
                case 4:
                    i11 = R.drawable.ic_cover_ppt;
                    break;
                case 5:
                    i11 = R.drawable.ic_cover_txt;
                    break;
                case 6:
                    i11 = R.drawable.ic_cover_pic;
                    break;
                case 7:
                    i11 = R.drawable.ic_cover_rtf;
                    break;
                default:
                    i11 = R.drawable.ic_cover_notsupport;
                    break;
            }
            aVar.f864c.setImageResource(i11);
            StringBuilder sb2 = new StringBuilder();
            long j10 = dVar2.f10474e;
            Context context = this.f858k;
            sb2.append(rb.a.D(context, j10));
            sb2.append(' ');
            sb2.append(a.m.U(context, dVar2.f10477h));
            aVar.f865e.setText(sb2.toString());
            String rawString = dVar2.f10475f;
            String searchText = this.f861n;
            kotlin.jvm.internal.f.f(rawString, "rawString");
            kotlin.jvm.internal.f.f(searchText, "searchText");
            int iE0 = kotlin.text.j.e0(0, rawString, searchText, true);
            if ((searchText.length() == 0) || iE0 < 0) {
                spannedString = new SpannedString(rawString);
            } else {
                SpannableString spannableString = new SpannableString(rawString);
                spannedString = spannableString;
                if (iE0 >= 0) {
                    spannableString.setSpan(new BackgroundColorSpan(context.getResources().getColor(R.color.search_select_color)), iE0, searchText.length() + iE0, 0);
                    spannedString = spannableString;
                }
            }
            aVar.d.setText(spannedString);
            aVar.f869i.setVisibility(dVar2.d() ? 0 : 8);
            aVar.f870j.setVisibility(dVar2.d() ? 0 : 8);
            aVar.f871k.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
            if (dVar2.f10471a == 1 && dVar2.f()) {
                f8.a aVar2 = context instanceof f8.a ? (f8.a) context : null;
                if (aVar2 != null) {
                    fd.b.L(aVar2, null, new FileSearchAdapter$checkPwdUnSync$1(this, i10, dVar2, null), 3);
                }
            }
            aVar.f866f.setImageResource(dVar2.e() ? R.drawable.ic_list_favorite_sel : R.drawable.ic_list_favorite);
            aVar.f867g.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String strT = fd.b.t("QGQsdGE=", "Nv3cx3Ln");
                    e0.d dVar3 = dVar2;
                    kotlin.jvm.internal.f.f(dVar3, strT);
                    String strT2 = fd.b.t("EGgkc0Aw", "twiQZfCu");
                    m mVar = this;
                    kotlin.jvm.internal.f.f(mVar, strT2);
                    String strT3 = fd.b.t("HGgbbCZlcg==", "JK8tBpC9");
                    RecyclerView.d0 d0Var2 = d0Var;
                    kotlin.jvm.internal.f.f(d0Var2, strT3);
                    if (dVar3.e()) {
                        e0.d.g(dVar3, false);
                        LottieAnimationView lottieAnimationView = ((m.a) d0Var2).f866f;
                        try {
                            lottieAnimationView.setAnimation(fd.b.t("EW4rYRJvP2lEZWNqJ29u", "EOZXlE8t"));
                            lottieAnimationView.f();
                        } catch (Throwable unused) {
                            lottieAnimationView.setImageResource(R.drawable.ic_list_favorite);
                        }
                    } else {
                        e0.d.g(dVar3, true);
                        LottieAnimationView lottieAnimationView2 = ((m.a) d0Var2).f866f;
                        try {
                            lottieAnimationView2.setAnimation(fd.b.t("AmE7bxZpOWUeaj5vbg==", "EdLZDMGT"));
                            lottieAnimationView2.f();
                        } catch (Throwable unused2) {
                            lottieAnimationView2.setImageResource(R.drawable.ic_list_favorite_sel);
                        }
                    }
                    mVar.f859l.b(dVar3);
                }
            });
            aVar.f868h.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String strT = fd.b.t("Qmhec3Yw", "Ck67RUUi");
                    m mVar = this.f852a;
                    kotlin.jvm.internal.f.f(mVar, strT);
                    String strT2 = fd.b.t("T2QQdGE=", "rmkqguhY");
                    e0.d dVar3 = dVar2;
                    kotlin.jvm.internal.f.f(dVar3, strT2);
                    mVar.f863p = i10;
                    mVar.f859l.c(dVar3);
                }
            });
            d0Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String strT = fd.b.t("PGgZc1Uw", "t4HpqHTg");
                    m mVar = this.f855a;
                    kotlin.jvm.internal.f.f(mVar, strT);
                    String strT2 = fd.b.t("QGQsdGE=", "kEBFfswm");
                    e0.d dVar3 = dVar2;
                    kotlin.jvm.internal.f.f(dVar3, strT2);
                    mVar.f863p = i10;
                    mVar.f859l.a(dVar3);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("IG89ZBJy", "sNHQwXN1"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FGE0bAthKXM=", "g8Mk8VzL"));
        if (list.isEmpty()) {
            super.onBindViewHolder(d0Var, i10, list);
            return;
        }
        if (d0Var instanceof a) {
            e0.d dVar = this.f862o.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("FmEaYSlpKXQLcBdzOnQBb11d", "xa28ZMXP"));
            e0.d dVar2 = dVar;
            a aVar = (a) d0Var;
            aVar.f869i.setVisibility(dVar2.d() ? 0 : 8);
            aVar.f870j.setVisibility(dVar2.d() ? 0 : 8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "v2gcUrwU"));
        View viewInflate = this.f860m.inflate(R.layout.item_rcv_search_file_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("HmEXbxB0E242bBl0NnJGaV1mXmE3ZWVS14CeZiBsVV8eaR10SSAqYSJlFnR/IA5hX3NXKQ==", "58I09vFQ"));
        return new a(viewInflate);
    }
}
