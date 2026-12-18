package g0;

import a.f;
import a.g;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.d;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends f8.a implements h0.a.InterfaceC0126a {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0.a f11391c;
    public final ArrayList<i0.b> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EditText f11392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f11393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f11394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f11395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f11396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f11397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h0.c f11398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Parcelable f11399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f11400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RecyclerView f11401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h0.a f11402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Parcelable f11403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<String> f11404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Uri f11405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11406s;

    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            b.this.R();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: g0.b$b, reason: collision with other inner class name */
    public static final class C0117b implements j0.a {
        public C0117b() {
        }

        @Override // j0.a
        public final void a() {
            b.this.N();
        }

        @Override // j0.a
        public final void b() {
            b bVar = b.this;
            bVar.getClass();
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType("image/*");
                bVar.startActivityForResult(intent, 1002);
            } catch (Exception e4) {
                m.j0(e4);
            }
        }
    }

    public b() {
        new LinkedHashMap();
        this.f11391c = new i0.a();
        this.d = new ArrayList<>();
        this.f11400m = new ArrayList<>();
        this.f11404q = new ArrayList<>();
    }

    @Override // f8.a
    public int I() {
        return R.layout.fb_activity_feedback;
    }

    @Override // f8.a
    public final void J() {
        f8.a.L(this, getResources().getColor(R.color.fb_activity_bg));
    }

    @Override // f8.a
    public void K() {
        this.f11393f = (TextView) findViewById(R.id.tv_submit);
        this.f11392e = (EditText) findViewById(R.id.et_input);
        this.f11396i = (TextView) findViewById(R.id.tv_reason);
        this.f11397j = (RecyclerView) findViewById(R.id.rv_reason);
        this.f11401n = (RecyclerView) findViewById(R.id.rv_photo);
        this.f11394g = (TextView) findViewById(R.id.tv_warning);
        this.f11395h = (ImageView) findViewById(R.id.iv_warning);
        findViewById(R.id.ll_toolbar).setOnClickListener(new f(this, 22));
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        flexboxLayoutManager.w(0);
        if (flexboxLayoutManager.f6967j != 0) {
            flexboxLayoutManager.f6967j = 0;
            flexboxLayoutManager.requestLayout();
        }
        RecyclerView recyclerView = this.f11397j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        ArrayList<i0.b> arrayList = this.d;
        if (arrayList.size() < 1) {
            TextView textView = this.f11396i;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.f11397j;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
        } else {
            this.f11398k = new h0.c(arrayList, new g0.a(this));
        }
        RecyclerView recyclerView3 = this.f11397j;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f11398k);
        }
        RecyclerView recyclerView4 = this.f11401n;
        if (recyclerView4 != null) {
            recyclerView4.setVisibility(P().f12258a != -1 ? 0 : 8);
        }
        RecyclerView recyclerView5 = this.f11401n;
        if (recyclerView5 != null) {
            recyclerView5.setLayoutManager(new LinearLayoutManager(this, 0, false));
        }
        h0.a aVar = new h0.a(this.f11404q, this);
        this.f11402o = aVar;
        RecyclerView recyclerView6 = this.f11401n;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(aVar);
        }
        EditText editText = this.f11392e;
        if (editText != null) {
            editText.setHint(getString(R.string.fb_please_tell_more, "6"));
        }
        EditText editText2 = this.f11392e;
        if (editText2 != null) {
            editText2.addTextChangedListener(new a());
        }
        TextView textView2 = this.f11393f;
        if (textView2 != null) {
            textView2.setOnClickListener(new g(this, 23));
        }
        R();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void M(Uri uri) {
        RecyclerView.g adapter;
        String path = Uri.parse(l0.a.b(this, uri)).getPath();
        if (path == null) {
            return;
        }
        this.f11404q.add(path);
        RecyclerView recyclerView = this.f11401n;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        R();
    }

    public abstract void N();

    public abstract String O();

    public i0.a P() {
        return this.f11391c;
    }

    public abstract void Q(String str, ArrayList arrayList, ArrayList arrayList2);

    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    public final void R() {
        boolean z10;
        Editable text;
        int i10 = P().f12258a;
        ArrayList<String> arrayList = this.f11404q;
        if (i10 == -1) {
            h0.a aVar = this.f11402o;
            if (aVar != null) {
                aVar.f11721i = false;
            }
        } else if (i10 != 0) {
            h0.a aVar2 = this.f11402o;
            if (aVar2 != null) {
                aVar2.f11721i = arrayList.size() < P().f12258a;
            }
        } else {
            h0.a aVar3 = this.f11402o;
            if (aVar3 != null) {
                aVar3.f11721i = true;
            }
        }
        TextView textView = this.f11393f;
        if (textView != null) {
            EditText editText = this.f11392e;
            if (editText == null) {
                z10 = false;
            } else {
                if (!arrayList.isEmpty()) {
                    Editable text2 = editText.getText();
                    kotlin.jvm.internal.f.e(text2, "it.text");
                    if (j.p0(text2).length() < 6) {
                        text = editText.getText();
                        kotlin.jvm.internal.f.e(text, "it.text");
                        if (j.p0(text).length() >= 6) {
                            z10 = false;
                        }
                    }
                } else {
                    text = editText.getText();
                    kotlin.jvm.internal.f.e(text, "it.text");
                    if (j.p0(text).length() >= 6) {
                        z10 = false;
                    }
                }
                z10 = true;
            }
            if (!z10) {
                textView.setEnabled(false);
                textView.setAlpha(0.5f);
                textView.setVisibility(P().f12259b ? 4 : 0);
                return;
            }
            textView.setVisibility(0);
            textView.setAlpha(0.5f);
            textView.setEnabled(true);
            h0.c cVar = this.f11398k;
            if (cVar != null) {
                if (cVar.b().size() >= 1) {
                    textView.setAlpha(1.0f);
                } else {
                    textView.setAlpha(0.5f);
                }
            }
        }
    }

    @Override // h0.a.InterfaceC0126a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void l(int i10) {
        RecyclerView.g adapter;
        this.f11404q.remove(i10);
        RecyclerView recyclerView = this.f11401n;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        R();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) throws Throwable {
        Uri data;
        if (i11 != -1) {
            return;
        }
        if (i10 == 1001) {
            Uri uri = this.f11405r;
            if (uri != null) {
                M(uri);
            }
        } else if (i10 == 1002) {
            if (intent != null) {
                try {
                    data = intent.getData();
                } catch (Exception e4) {
                    m.j0(e4);
                }
            } else {
                data = null;
            }
            String strB = l0.a.b(this, data);
            if (strB != null) {
                Uri uri2 = FileProvider.getUriForFile(this, O(), new File(strB));
                kotlin.jvm.internal.f.e(uri2, "uri");
                M(uri2);
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        RecyclerView.g adapter;
        EditText editText;
        kotlin.jvm.internal.f.f(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        try {
            String string = savedInstanceState.getString("extra_feedback_content");
            if (string != null) {
                if ((string.length() > 0) && (editText = this.f11392e) != null) {
                    editText.setText(string);
                }
            }
            this.f11399l = savedInstanceState.getParcelable("extra_feedback_type");
            this.f11403p = savedInstanceState.getParcelable("extra_feedback_image");
            ArrayList<String> stringArrayList = savedInstanceState.getStringArrayList("extra_feedback_photo_list");
            if (stringArrayList != null) {
                ArrayList<String> arrayList = this.f11404q;
                arrayList.clear();
                arrayList.addAll(stringArrayList);
                RecyclerView recyclerView = this.f11401n;
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                R();
            }
            ArrayList<String> stringArrayList2 = savedInstanceState.getStringArrayList("extra_feedback_reason_list");
            if (stringArrayList2 != null) {
                for (i0.b bVar : this.d) {
                    bVar.f12262b = stringArrayList2.contains(bVar.f12261a);
                    h0.c cVar = this.f11398k;
                    if (cVar != null) {
                        cVar.notifyDataSetChanged();
                    }
                }
            }
            String string2 = savedInstanceState.getString("extra_feedback_camera");
            if (string2 != null) {
                this.f11405r = Uri.parse(string2);
            }
        } catch (Exception e4) {
            m.j0(e4);
        }
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onResume() {
        RecyclerView recyclerView;
        RecyclerView.o layoutManager;
        RecyclerView recyclerView2;
        RecyclerView.o layoutManager2;
        super.onResume();
        Parcelable parcelable = this.f11399l;
        if (parcelable != null && (recyclerView2 = this.f11397j) != null && (layoutManager2 = recyclerView2.getLayoutManager()) != null) {
            layoutManager2.onRestoreInstanceState(parcelable);
        }
        Parcelable parcelable2 = this.f11403p;
        if (parcelable2 == null || (recyclerView = this.f11401n) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.onRestoreInstanceState(parcelable2);
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        RecyclerView.o layoutManager;
        RecyclerView.o layoutManager2;
        kotlin.jvm.internal.f.f(outState, "outState");
        super.onSaveInstanceState(outState);
        try {
            EditText editText = this.f11392e;
            if (editText != null) {
                outState.putString("extra_feedback_content", editText.getText().toString());
            }
            RecyclerView recyclerView = this.f11397j;
            Parcelable parcelableOnSaveInstanceState = null;
            Parcelable parcelableOnSaveInstanceState2 = (recyclerView == null || (layoutManager2 = recyclerView.getLayoutManager()) == null) ? null : layoutManager2.onSaveInstanceState();
            this.f11399l = parcelableOnSaveInstanceState2;
            outState.putParcelable("extra_feedback_type", parcelableOnSaveInstanceState2);
            RecyclerView recyclerView2 = this.f11401n;
            if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState();
            }
            this.f11403p = parcelableOnSaveInstanceState;
            outState.putParcelable("extra_feedback_image", parcelableOnSaveInstanceState);
            outState.putString("extra_feedback_camera", String.valueOf(this.f11405r));
            outState.putStringArrayList("extra_feedback_photo_list", this.f11404q);
            ArrayList<String> arrayList = this.f11400m;
            arrayList.clear();
            for (i0.b bVar : this.d) {
                if (bVar.f12262b) {
                    arrayList.add(bVar.f12261a);
                }
            }
            outState.putStringArrayList("extra_feedback_reason_list", arrayList);
        } catch (Exception e4) {
            m.j0(e4);
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onStart() {
        super.onStart();
        c.a aVar = c.f11409b;
        c cVar = c.f11410c;
        if (cVar == null) {
            synchronized (aVar) {
                cVar = c.f11410c;
                if (cVar == null) {
                    cVar = new c();
                    c.f11410c = cVar;
                }
            }
        }
        k0.a aVar2 = cVar.f11411a;
        if (aVar2 != null) {
            aVar2.a(7);
        }
    }

    @Override // h0.a.InterfaceC0126a
    public final void q() {
        if (P().f12258a != -1) {
            if (this.f11404q.size() < P().f12258a || P().f12258a == 0) {
                C0117b c0117b = new C0117b();
                try {
                    com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(this, R.style.Theme_Design_BottomSheetDialog);
                    View viewInflate = LayoutInflater.from(this).inflate(R.layout.fb_dialog_choose_photo, (ViewGroup) null);
                    aVar.setContentView(viewInflate);
                    Object parent = viewInflate.getParent();
                    if (parent == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                    ((View) parent).setBackgroundResource(android.R.color.transparent);
                    viewInflate.findViewById(R.id.tv_capture).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.m(3, c0117b, aVar));
                    viewInflate.findViewById(R.id.tv_gallery).setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.list.b(2, c0117b, aVar));
                    viewInflate.findViewById(R.id.tv_cancel).setOnClickListener(new d(aVar, 21));
                    aVar.show();
                } catch (Exception e4) {
                    m.j0(e4);
                }
            }
        }
    }
}
