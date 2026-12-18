package androidx.appcompat.app;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.core.widget.NestedScrollView;
import b0.c;
import b0.d;
import b0.e;
import b0.f;
import b0.p;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes.dex */
public class b extends p implements DialogInterface {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AlertController f1651c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f1652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1653b;

        public a(Context context) {
            this(context, b.e(context, 0));
        }

        public a(Context context, int i10) {
            this.f1652a = new AlertController.b(new ContextThemeWrapper(context, b.e(context, i10)));
            this.f1653b = i10;
        }

        public final b a() {
            AlertController.b bVar = this.f1652a;
            b bVar2 = new b(bVar.f1633a, this.f1653b);
            View view = bVar.f1636e;
            AlertController alertController = bVar2.f1651c;
            if (view != null) {
                alertController.C = view;
            } else {
                CharSequence charSequence = bVar.d;
                if (charSequence != null) {
                    alertController.f1610e = charSequence;
                    TextView textView = alertController.A;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f1635c;
                if (drawable != null) {
                    alertController.f1628y = drawable;
                    alertController.x = 0;
                    ImageView imageView = alertController.f1629z;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f1629z.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f1637f;
            if (charSequence2 != null) {
                alertController.f1611f = charSequence2;
                TextView textView2 = alertController.B;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f1638g;
            if (charSequence3 != null) {
                alertController.d(-1, charSequence3, bVar.f1639h);
            }
            CharSequence charSequence4 = bVar.f1640i;
            if (charSequence4 != null) {
                alertController.d(-2, charSequence4, bVar.f1641j);
            }
            if (bVar.f1644m != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f1634b.inflate(alertController.G, (ViewGroup) null);
                int i10 = bVar.f1646o ? alertController.H : alertController.I;
                ListAdapter dVar = bVar.f1644m;
                if (dVar == null) {
                    dVar = new AlertController.d(bVar.f1633a, i10);
                }
                alertController.D = dVar;
                alertController.E = bVar.f1647p;
                if (bVar.f1645n != null) {
                    recycleListView.setOnItemClickListener(new androidx.appcompat.app.a(bVar, alertController));
                }
                if (bVar.f1646o) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f1612g = recycleListView;
            }
            bVar2.setCancelable(bVar.f1642k);
            if (bVar.f1642k) {
                bVar2.setCanceledOnTouchOutside(true);
            }
            bVar2.setOnCancelListener(null);
            bVar2.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = bVar.f1643l;
            if (onKeyListener != null) {
                bVar2.setOnKeyListener(onKeyListener);
            }
            return bVar2;
        }
    }

    public b(Context context, int i10) {
        super(context, e(context, i10));
        this.f1651c = new AlertController(getContext(), this, getWindow());
    }

    public static int e(Context context, int i10) {
        if (((i10 >>> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028d  */
    /* JADX WARN: Code duplicated, block: B:101:0x028f  */
    /* JADX WARN: Code duplicated, block: B:106:0x029a  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02da A[PHI: r4
  0x02da: PHI (r4v5 android.view.View) = (r4v4 android.view.View), (r4v12 android.view.View) binds: [B:129:0x02d8, B:126:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:143:0x0302  */
    /* JADX WARN: Code duplicated, block: B:146:0x0309  */
    /* JADX WARN: Code duplicated, block: B:149:0x030e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0314  */
    /* JADX WARN: Code duplicated, block: B:155:0x032a  */
    /* JADX WARN: Code duplicated, block: B:157:0x032e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0334  */
    /* JADX WARN: Code duplicated, block: B:162:0x033a  */
    /* JADX WARN: Code duplicated, block: B:170:0x034e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0353  */
    /* JADX WARN: Code duplicated, block: B:175:0x0357  */
    /* JADX WARN: Code duplicated, block: B:176:0x0369  */
    /* JADX WARN: Code duplicated, block: B:178:0x036d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0380 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0382  */
    /* JADX WARN: Code duplicated, block: B:183:0x0387  */
    /* JADX WARN: Code duplicated, block: B:184:0x0388 A[PHI: r2
  0x0388: PHI (r2v11 android.view.View) = (r2v6 android.view.View), (r2v3 android.view.View) binds: [B:183:0x0387, B:160:0x0337] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b0.p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i10;
        View view;
        View viewFindViewById;
        boolean z10;
        int i11;
        boolean z11;
        View viewFindViewById2;
        AlertController.RecycleListView recycleListView;
        AlertController.RecycleListView recycleListView2;
        ListAdapter listAdapter;
        View view2;
        int i12;
        View viewFindViewById3;
        View viewFindViewById4;
        int i13;
        View view3;
        AlertController.RecycleListView recycleListView3;
        View view4;
        Runnable fVar;
        int paddingTop;
        int paddingBottom;
        NestedScrollView nestedScrollView;
        View viewFindViewById5;
        Button button;
        super.onCreate(bundle);
        AlertController alertController = this.f1651c;
        alertController.f1608b.setContentView(alertController.F);
        Window window = alertController.f1609c;
        View viewFindViewById6 = window.findViewById(R.id.parentPanel);
        View viewFindViewById7 = viewFindViewById6.findViewById(R.id.topPanel);
        View viewFindViewById8 = viewFindViewById6.findViewById(R.id.contentPanel);
        View viewFindViewById9 = viewFindViewById6.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById6.findViewById(R.id.customPanel);
        View viewInflate = alertController.f1613h;
        Context context = alertController.f1607a;
        if (viewInflate == null) {
            viewInflate = alertController.f1614i != 0 ? LayoutInflater.from(context).inflate(alertController.f1614i, viewGroup, false) : null;
        }
        boolean z12 = viewInflate != null;
        if (!z12 || !AlertController.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z12) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f1615j) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (alertController.f1612g != null) {
                ((LinearLayoutCompat.a) viewGroup.getLayoutParams()).f2046a = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById10 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById11 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById12 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupC = AlertController.c(viewFindViewById10, viewFindViewById7);
        ViewGroup viewGroupC2 = AlertController.c(viewFindViewById11, viewFindViewById8);
        ViewGroup viewGroupC3 = AlertController.c(viewFindViewById12, viewFindViewById9);
        NestedScrollView nestedScrollView2 = (NestedScrollView) window.findViewById(R.id.scrollView);
        alertController.f1627w = nestedScrollView2;
        nestedScrollView2.setFocusable(false);
        alertController.f1627w.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(android.R.id.message);
        alertController.B = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f1611f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f1627w.removeView(alertController.B);
                if (alertController.f1612g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f1627w.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.f1627w);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f1612g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupC2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupC3.findViewById(android.R.id.button1);
        alertController.f1616k = button2;
        AlertController.a aVar = alertController.L;
        button2.setOnClickListener(aVar);
        boolean zIsEmpty = TextUtils.isEmpty(alertController.f1617l);
        int i14 = alertController.d;
        if (zIsEmpty && alertController.f1619n == null) {
            alertController.f1616k.setVisibility(8);
            i10 = 0;
        } else {
            alertController.f1616k.setText(alertController.f1617l);
            Drawable drawable = alertController.f1619n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i14, i14);
                alertController.f1616k.setCompoundDrawables(alertController.f1619n, null, null, null);
            }
            alertController.f1616k.setVisibility(0);
            i10 = 1;
        }
        Button button3 = (Button) viewGroupC3.findViewById(android.R.id.button2);
        alertController.f1620o = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f1621p) && alertController.f1623r == null) {
            alertController.f1620o.setVisibility(8);
        } else {
            alertController.f1620o.setText(alertController.f1621p);
            Drawable drawable2 = alertController.f1623r;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i14, i14);
                alertController.f1620o.setCompoundDrawables(alertController.f1623r, null, null, null);
            }
            alertController.f1620o.setVisibility(0);
            i10 |= 2;
        }
        Button button4 = (Button) viewGroupC3.findViewById(android.R.id.button3);
        alertController.f1624s = button4;
        button4.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.t) && alertController.f1626v == null) {
            alertController.f1624s.setVisibility(8);
            view = null;
        } else {
            alertController.f1624s.setText(alertController.t);
            Drawable drawable3 = alertController.f1626v;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i14, i14);
                view = null;
                alertController.f1624s.setCompoundDrawables(alertController.f1626v, null, null, null);
            } else {
                view = null;
            }
            alertController.f1624s.setVisibility(0);
            i10 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i10 == 1) {
                button = alertController.f1616k;
            } else if (i10 == 2) {
                button = alertController.f1620o;
            } else if (i10 == 4) {
                button = alertController.f1624s;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button.setLayoutParams(layoutParams);
        }
        if (!(i10 != 0)) {
            viewGroupC3.setVisibility(8);
        }
        if (alertController.C == null) {
            alertController.f1629z = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f1610e)) && alertController.J) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                alertController.A = textView2;
                textView2.setText(alertController.f1610e);
                int i15 = alertController.x;
                if (i15 != 0) {
                    alertController.f1629z.setImageResource(i15);
                } else {
                    Drawable drawable4 = alertController.f1628y;
                    if (drawable4 != null) {
                        alertController.f1629z.setImageDrawable(drawable4);
                    } else {
                        alertController.A.setPadding(alertController.f1629z.getPaddingLeft(), alertController.f1629z.getPaddingTop(), alertController.f1629z.getPaddingRight(), alertController.f1629z.getPaddingBottom());
                        alertController.f1629z.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                alertController.f1629z.setVisibility(8);
                viewFindViewById = viewGroupC;
            }
            if (viewGroup.getVisibility() != 8) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (viewGroupC != null || viewGroupC.getVisibility() == 8) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            if (viewGroupC3.getVisibility() != 8) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11 && (viewFindViewById5 = viewGroupC2.findViewById(R.id.textSpacerNoButtons)) != null) {
                viewFindViewById5.setVisibility(0);
            }
            if (i11 != 0) {
                nestedScrollView = alertController.f1627w;
                if (nestedScrollView != null) {
                    nestedScrollView.setClipToPadding(true);
                }
                if (alertController.f1611f == null || alertController.f1612g != null) {
                    viewFindViewById2 = viewGroupC.findViewById(R.id.titleDividerNoCustom);
                } else {
                    viewFindViewById2 = view;
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            } else {
                viewFindViewById2 = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            }
            recycleListView = alertController.f1612g;
            if (recycleListView instanceof AlertController.RecycleListView) {
                recycleListView.getClass();
                if (z11 || i11 == 0) {
                    int paddingLeft = recycleListView.getPaddingLeft();
                    if (i11 != 0) {
                        paddingTop = recycleListView.getPaddingTop();
                    } else {
                        paddingTop = recycleListView.f1630a;
                    }
                    int paddingRight = recycleListView.getPaddingRight();
                    if (z11) {
                        paddingBottom = recycleListView.getPaddingBottom();
                    } else {
                        paddingBottom = recycleListView.f1631b;
                    }
                    recycleListView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                }
            }
            if (!z10) {
                view2 = alertController.f1612g;
                if (view2 == null) {
                    view2 = alertController.f1627w;
                }
                if (view2 != null) {
                    i12 = i11 | (z11 ? 2 : 0);
                    viewFindViewById3 = window.findViewById(R.id.scrollIndicatorUp);
                    viewFindViewById4 = window.findViewById(R.id.scrollIndicatorDown);
                    i13 = Build.VERSION.SDK_INT;
                    if (i13 >= 23) {
                        WeakHashMap<View, s> weakHashMap = n.f14736a;
                        if (i13 >= 23) {
                            n.i.d(view2, i12, 3);
                        }
                        if (viewFindViewById3 != null) {
                            viewGroupC2.removeView(viewFindViewById3);
                        }
                        if (viewFindViewById4 != null) {
                            viewGroupC2.removeView(viewFindViewById4);
                        }
                    } else {
                        if (viewFindViewById3 != null && (i12 & 1) == 0) {
                            viewGroupC2.removeView(viewFindViewById3);
                            viewFindViewById3 = view;
                        }
                        if (viewFindViewById4 == null && (i12 & 2) == 0) {
                            viewGroupC2.removeView(viewFindViewById4);
                            view3 = view;
                        } else {
                            view3 = viewFindViewById4;
                        }
                        if (viewFindViewById3 == null || view3 != null) {
                            if (alertController.f1611f != null) {
                                alertController.f1627w.setOnScrollChangeListener(new c(viewFindViewById3, view3));
                                view4 = alertController.f1627w;
                                fVar = new d(alertController, viewFindViewById3, view3);
                            } else {
                                recycleListView3 = alertController.f1612g;
                                if (recycleListView3 != null) {
                                    recycleListView3.setOnScrollListener(new e(viewFindViewById3, view3));
                                    view4 = alertController.f1612g;
                                    fVar = new f(alertController, viewFindViewById3, view3);
                                } else {
                                    if (viewFindViewById3 != null) {
                                        viewGroupC2.removeView(viewFindViewById3);
                                    }
                                    if (view3 != null) {
                                        viewFindViewById4 = view3;
                                        viewGroupC2.removeView(viewFindViewById4);
                                    }
                                }
                            }
                            view4.post(fVar);
                        }
                    }
                }
            }
            recycleListView2 = alertController.f1612g;
            if (recycleListView2 != null || (listAdapter = alertController.D) == null) {
            }
            recycleListView2.setAdapter(listAdapter);
            int i16 = alertController.E;
            if (i16 > -1) {
                recycleListView2.setItemChecked(i16, true);
                recycleListView2.setSelection(i16);
                return;
            }
            return;
        }
        viewGroupC.addView(alertController.C, 0, new ViewGroup.LayoutParams(-1, -2));
        viewFindViewById = window.findViewById(R.id.title_template);
        viewFindViewById.setVisibility(8);
        if (viewGroup.getVisibility() != 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (viewGroupC != null) {
            i11 = 0;
        } else {
            i11 = 0;
        }
        if (viewGroupC3.getVisibility() != 8) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            viewFindViewById5.setVisibility(0);
        }
        if (i11 != 0) {
            nestedScrollView = alertController.f1627w;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            if (alertController.f1611f == null) {
                viewFindViewById2 = viewGroupC.findViewById(R.id.titleDividerNoCustom);
            } else {
                viewFindViewById2 = viewGroupC.findViewById(R.id.titleDividerNoCustom);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
        } else {
            viewFindViewById2 = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
        }
        recycleListView = alertController.f1612g;
        if (recycleListView instanceof AlertController.RecycleListView) {
            recycleListView.getClass();
            if (z11) {
                int paddingLeft2 = recycleListView.getPaddingLeft();
                if (i11 != 0) {
                    paddingTop = recycleListView.getPaddingTop();
                } else {
                    paddingTop = recycleListView.f1630a;
                }
                int paddingRight2 = recycleListView.getPaddingRight();
                if (z11) {
                    paddingBottom = recycleListView.getPaddingBottom();
                } else {
                    paddingBottom = recycleListView.f1631b;
                }
                recycleListView.setPadding(paddingLeft2, paddingTop, paddingRight2, paddingBottom);
            } else {
                int paddingLeft3 = recycleListView.getPaddingLeft();
                if (i11 != 0) {
                    paddingTop = recycleListView.getPaddingTop();
                } else {
                    paddingTop = recycleListView.f1630a;
                }
                int paddingRight3 = recycleListView.getPaddingRight();
                if (z11) {
                    paddingBottom = recycleListView.getPaddingBottom();
                } else {
                    paddingBottom = recycleListView.f1631b;
                }
                recycleListView.setPadding(paddingLeft3, paddingTop, paddingRight3, paddingBottom);
            }
        }
        if (!z10) {
            view2 = alertController.f1612g;
            if (view2 == null) {
                view2 = alertController.f1627w;
            }
            if (view2 != null) {
                i12 = i11 | (z11 ? 2 : 0);
                viewFindViewById3 = window.findViewById(R.id.scrollIndicatorUp);
                viewFindViewById4 = window.findViewById(R.id.scrollIndicatorDown);
                i13 = Build.VERSION.SDK_INT;
                if (i13 >= 23) {
                    WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                    if (i13 >= 23) {
                        n.i.d(view2, i12, 3);
                    }
                    if (viewFindViewById3 != null) {
                        viewGroupC2.removeView(viewFindViewById3);
                    }
                    if (viewFindViewById4 != null) {
                        viewGroupC2.removeView(viewFindViewById4);
                    }
                } else {
                    if (viewFindViewById3 != null) {
                        viewGroupC2.removeView(viewFindViewById3);
                        viewFindViewById3 = view;
                    }
                    if (viewFindViewById4 == null) {
                        view3 = viewFindViewById4;
                    } else {
                        view3 = viewFindViewById4;
                    }
                    if (viewFindViewById3 == null) {
                        if (alertController.f1611f != null) {
                            alertController.f1627w.setOnScrollChangeListener(new c(viewFindViewById3, view3));
                            view4 = alertController.f1627w;
                            fVar = new d(alertController, viewFindViewById3, view3);
                        } else {
                            recycleListView3 = alertController.f1612g;
                            if (recycleListView3 != null) {
                                recycleListView3.setOnScrollListener(new e(viewFindViewById3, view3));
                                view4 = alertController.f1612g;
                                fVar = new f(alertController, viewFindViewById3, view3);
                            } else {
                                if (viewFindViewById3 != null) {
                                    viewGroupC2.removeView(viewFindViewById3);
                                }
                                if (view3 != null) {
                                    viewFindViewById4 = view3;
                                    viewGroupC2.removeView(viewFindViewById4);
                                }
                            }
                        }
                        view4.post(fVar);
                    } else {
                        if (alertController.f1611f != null) {
                            alertController.f1627w.setOnScrollChangeListener(new c(viewFindViewById3, view3));
                            view4 = alertController.f1627w;
                            fVar = new d(alertController, viewFindViewById3, view3);
                        } else {
                            recycleListView3 = alertController.f1612g;
                            if (recycleListView3 != null) {
                                recycleListView3.setOnScrollListener(new e(viewFindViewById3, view3));
                                view4 = alertController.f1612g;
                                fVar = new f(alertController, viewFindViewById3, view3);
                            } else {
                                if (viewFindViewById3 != null) {
                                    viewGroupC2.removeView(viewFindViewById3);
                                }
                                if (view3 != null) {
                                    viewFindViewById4 = view3;
                                    viewGroupC2.removeView(viewFindViewById4);
                                }
                            }
                        }
                        view4.post(fVar);
                    }
                }
            }
        }
        recycleListView2 = alertController.f1612g;
        if (recycleListView2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1651c.f1627w;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1651c.f1627w;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // b0.p, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f1651c;
        alertController.f1610e = charSequence;
        TextView textView = alertController.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
