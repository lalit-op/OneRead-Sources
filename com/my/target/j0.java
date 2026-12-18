package com.my.target;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j0 extends RecyclerView.g<o0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<x3> f9280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j7 f9281b;

    public j0(List<x3> list, j7 j7Var) {
        this.f9280a = list;
        this.f9281b = j7Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public o0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        l0 l0VarA = this.f9281b.a();
        l0VarA.a().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new o0(l0VarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(o0 o0Var, int i10) {
        o0Var.a(this.f9280a.get(i10), i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean onFailedToRecycleView(o0 o0Var) {
        o0Var.a();
        return super.onFailedToRecycleView(o0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(o0 o0Var) {
        o0Var.a();
        super.onViewRecycled(o0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f9280a.size();
    }
}
