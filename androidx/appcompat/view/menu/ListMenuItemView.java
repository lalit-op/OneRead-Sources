package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.a1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f1726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f1727c;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f1728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f1730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f1731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f1732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f1733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f1735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f1737n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1738o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f1739p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1740q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        a1 a1VarM = a1.m(getContext(), attributeSet, a0.b.f106s, i10);
        this.f1733j = a1VarM.e(5);
        this.f1734k = a1VarM.i(1, -1);
        this.f1736m = a1VarM.a(7, false);
        this.f1735l = context;
        this.f1737n = a1VarM.e(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f1738o = typedArrayObtainStyledAttributes.hasValue(0);
        a1VarM.n();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f1739p == null) {
            this.f1739p = LayoutInflater.from(getContext());
        }
        return this.f1739p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f1730g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1731h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1731h.getLayoutParams();
        rect.top = this.f1731h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    @Override // androidx.appcompat.view.menu.n.a
    public final void d(i iVar) {
        boolean z10;
        int i10;
        int i11;
        String string;
        boolean z11;
        this.f1725a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.f1833e);
        setCheckable(iVar.isCheckable());
        g gVar = iVar.f1842n;
        if (gVar.o()) {
            if ((gVar.n() ? iVar.f1838j : iVar.f1836h) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        gVar.n();
        if (z10) {
            i iVar2 = this.f1725a;
            g gVar2 = iVar2.f1842n;
            if (gVar2.o()) {
                if ((gVar2.n() ? iVar2.f1838j : iVar2.f1836h) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            i10 = z11 ? 0 : 8;
        }
        if (i10 == 0) {
            TextView textView = this.f1729f;
            i iVar3 = this.f1725a;
            char c4 = iVar3.f1842n.n() ? iVar3.f1838j : iVar3.f1836h;
            if (c4 == 0) {
                string = "";
            } else {
                g gVar3 = iVar3.f1842n;
                Resources resources = gVar3.f1806a.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(gVar3.f1806a).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i12 = gVar3.n() ? iVar3.f1839k : iVar3.f1837i;
                i.c(sb2, resources.getString(R.string.abc_menu_meta_shortcut_label), i12, 65536);
                i.c(sb2, resources.getString(R.string.abc_menu_ctrl_shortcut_label), i12, 4096);
                i.c(sb2, resources.getString(R.string.abc_menu_alt_shortcut_label), i12, 2);
                i.c(sb2, resources.getString(R.string.abc_menu_shift_shortcut_label), i12, 1);
                i.c(sb2, resources.getString(R.string.abc_menu_sym_shortcut_label), i12, 4);
                i.c(sb2, resources.getString(R.string.abc_menu_function_shortcut_label), i12, 8);
                if (c4 == '\b') {
                    i11 = R.string.abc_menu_delete_shortcut_label;
                } else if (c4 != '\n') {
                    if (c4 != ' ') {
                        sb2.append(c4);
                    } else {
                        i11 = R.string.abc_menu_space_shortcut_label;
                    }
                    string = sb2.toString();
                } else {
                    i11 = R.string.abc_menu_enter_shortcut_label;
                }
                sb2.append(resources.getString(i11));
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f1729f.getVisibility() != i10) {
            this.f1729f.setVisibility(i10);
        }
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.f1845q);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1725a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(this, this.f1733j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.d = textView;
        int i10 = this.f1734k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f1735l, i10);
        }
        this.f1729f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f1730g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1737n);
        }
        this.f1731h = (ImageView) findViewById(R.id.group_divider);
        this.f1732i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f1726b != null && this.f1736m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1726b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f1727c == null && this.f1728e == null) {
            return;
        }
        if ((this.f1725a.x & 4) != 0) {
            if (this.f1727c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1727c = radioButton;
                LinearLayout linearLayout = this.f1732i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1727c;
            view = this.f1728e;
        } else {
            if (this.f1728e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1728e = checkBox;
                LinearLayout linearLayout2 = this.f1732i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1728e;
            view = this.f1727c;
        }
        if (z10) {
            compoundButton.setChecked(this.f1725a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f1728e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f1727c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if ((this.f1725a.x & 4) != 0) {
            if (this.f1727c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1727c = radioButton;
                LinearLayout linearLayout = this.f1732i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1727c;
        } else {
            if (this.f1728e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1728e = checkBox;
                LinearLayout linearLayout2 = this.f1732i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1728e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f1740q = z10;
        this.f1736m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f1731h;
        if (imageView != null) {
            imageView.setVisibility((this.f1738o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1725a.f1842n.getClass();
        boolean z10 = this.f1740q;
        if (z10 || this.f1736m) {
            ImageView imageView = this.f1726b;
            if (imageView == null && drawable == null && !this.f1736m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f1726b = imageView2;
                LinearLayout linearLayout = this.f1732i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f1736m) {
                this.f1726b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f1726b;
            if (!z10) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f1726b.getVisibility() != 0) {
                this.f1726b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i10;
        TextView textView;
        if (charSequence != null) {
            this.d.setText(charSequence);
            if (this.d.getVisibility() == 0) {
                return;
            }
            textView = this.d;
            i10 = 0;
        } else {
            i10 = 8;
            if (this.d.getVisibility() == 8) {
                return;
            } else {
                textView = this.d;
            }
        }
        textView.setVisibility(i10);
    }
}
