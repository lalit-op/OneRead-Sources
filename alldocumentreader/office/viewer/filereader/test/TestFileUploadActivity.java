package alldocumentreader.office.viewer.filereader.test;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.l;
import alldocumentreader.office.viewer.filereader.test.TestFileUploadActivity;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import b0.g;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class TestFileUploadActivity extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f955b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f956a = new LinkedHashMap();

    public final View I(int i10) {
        LinkedHashMap linkedHashMap = this.f956a;
        View view = (View) linkedHashMap.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById == null) {
            return null;
        }
        linkedHashMap.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test_file_upload);
        ((LinearLayout) I(R.id.ll_file_update)).setOnClickListener(new a.g(this, 13));
        ((AppCompatTextView) I(R.id.tv_compress)).setOnClickListener(new View.OnClickListener() { // from class: m.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = TestFileUploadActivity.f955b;
            }
        });
        ((AppCompatTextView) I(R.id.tv_uncompress)).setOnClickListener(new l(this, 9));
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onResume() {
        super.onResume();
    }
}
