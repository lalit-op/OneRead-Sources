package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.o;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class GoToPageView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1082a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoToPageView(Context context) {
        this(context, null, 6, 0);
        f.f(context, b.t("B28jdAF4dA==", "uXYpokWX"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoToPageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        f.f(context, b.t("EW8AdAB4dA==", "V5Tp5NzS"));
    }

    public GoToPageView(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, b.t("EW8AdAB4dA==", "TpOfP5cM"));
        new LinkedHashMap();
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.layout_go_to_page, (ViewGroup) this, true);
        setBackgroundResource(R.drawable.bg_go_to_page);
        setPadding(o.e(context, 17), o.e(context, 17), o.e(context, 17), o.e(context, 14));
        setOrientation(1);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.pageTv);
        f.e(viewFindViewById, b.t("AmkjZDJpKHdyeQRkfFJkaQIuJmElZSd2KQ==", "cMinlcwI"));
        this.f1082a = (TextView) viewFindViewById;
    }

    public /* synthetic */ GoToPageView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }
}
