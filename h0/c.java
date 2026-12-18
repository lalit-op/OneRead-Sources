package h0;

import alldocumentreader.office.viewer.filereader.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class c extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<i0.b> f11729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f11730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11731i;

    public interface a {
        void a();
    }

    public final class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f11732c;

        public b(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.tv_type);
            f.e(viewFindViewById, "view.findViewById(R.id.tv_type)");
            this.f11732c = (TextView) viewFindViewById;
        }
    }

    public c(ArrayList data, g0.a aVar) {
        f.f(data, "data");
        this.f11729g = data;
        this.f11730h = aVar;
        this.f11731i = R.layout.fb_item_rcv_reason_type;
    }

    public final ArrayList<i0.b> b() {
        ArrayList<i0.b> arrayList = new ArrayList<>();
        for (i0.b bVar : this.f11729g) {
            if (bVar.f12262b) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f11729g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        final b holder = (b) d0Var;
        f.f(holder, "holder");
        i0.b bVar = this.f11729g.get(i10);
        f.e(bVar, "data[position]");
        final i0.b bVar2 = bVar;
        TextView textView = holder.f11732c;
        textView.setText(bVar2.f12261a);
        textView.setSelected(bVar2.f12262b);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: h0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.b item = bVar2;
                f.f(item, "$item");
                c this$0 = this;
                f.f(this$0, "this$0");
                c.b holder2 = holder;
                f.f(holder2, "$holder");
                boolean z10 = !item.f12262b;
                item.f12262b = z10;
                holder2.f11732c.setSelected(z10);
                c.a aVar = this$0.f11730h;
                if (aVar != null) {
                    aVar.a();
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup parent, int i10) {
        f.f(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.f11731i, parent, false);
        f.e(viewInflate, "from(parent.context).inf…ayoutId(), parent, false)");
        return new b(viewInflate);
    }
}
