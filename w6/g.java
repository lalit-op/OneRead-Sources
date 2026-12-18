package w6;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.StarCheckView;
import b0.p;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StarCheckView f17531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StarCheckView f17532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StarCheckView f17533c;
    public StarCheckView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StarCheckView f17534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f17535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f17536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f17537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f17538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f17539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f17540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f17541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ch.a f17542m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17543n = 0;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f17544a;

        public a(int i10) {
            this.f17544a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            g gVar = g.this;
            super.onAnimationEnd(animator);
            try {
                gVar.f17538i.setImageResource(this.f17544a);
                gVar.f17538i.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(120L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final bh.a f17546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ah.a f17547b;

        public b(ah.a aVar, q6.b bVar) {
            this.f17547b = aVar;
            this.f17546a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10;
            StarCheckView starCheckView;
            int id2 = view.getId();
            ah.a aVar = this.f17547b;
            boolean z10 = aVar.f274a;
            bh.a aVar2 = this.f17546a;
            g gVar = g.this;
            if (!z10 || aVar.f275b) {
                StarCheckView starCheckView2 = gVar.f17534e;
                synchronized (starCheckView2) {
                    starCheckView2.f2144b = starCheckView2.f2145c;
                    starCheckView2.postInvalidate();
                }
                if (id2 != R.id.rate_star_1) {
                    if (id2 == R.id.rate_star_2) {
                        if (gVar.f17543n == 2) {
                            gVar.f17543n = 1;
                            starCheckView = gVar.f17532b;
                            starCheckView.setCheck(false);
                        } else {
                            gVar.f17543n = 2;
                            gVar.f17531a.setCheck(true);
                            gVar.f17532b.setCheck(true);
                        }
                    } else if (id2 == R.id.rate_star_3) {
                        if (gVar.f17543n == 3) {
                            gVar.f17543n = 2;
                            starCheckView = gVar.f17533c;
                        } else {
                            gVar.f17543n = 3;
                            gVar.f17531a.setCheck(true);
                            gVar.f17532b.setCheck(true);
                            gVar.f17533c.setCheck(true);
                            gVar.d.setCheck(false);
                        }
                        starCheckView.setCheck(false);
                    } else if (id2 == R.id.rate_star_4) {
                        if (gVar.f17543n == 4) {
                            gVar.f17543n = 3;
                            starCheckView = gVar.d;
                            starCheckView.setCheck(false);
                        } else {
                            gVar.f17543n = 4;
                            gVar.f17531a.setCheck(true);
                            gVar.f17532b.setCheck(true);
                            gVar.f17533c.setCheck(true);
                            gVar.d.setCheck(true);
                        }
                    } else {
                        if (id2 != R.id.rate_star_5) {
                            return;
                        }
                        i10 = 5;
                        if (gVar.f17543n == 5) {
                            gVar.f17543n = 4;
                        }
                        gVar.f17543n = i10;
                        gVar.f17531a.setCheck(true);
                        gVar.f17532b.setCheck(true);
                        gVar.f17533c.setCheck(true);
                        gVar.d.setCheck(true);
                        gVar.f17534e.setCheck(true);
                    }
                    starCheckView = gVar.f17534e;
                    starCheckView.setCheck(false);
                } else if (gVar.f17543n == 1) {
                    gVar.f17543n = 0;
                    starCheckView = gVar.f17531a;
                    starCheckView.setCheck(false);
                } else {
                    gVar.f17543n = 1;
                    gVar.f17531a.setCheck(true);
                    gVar.f17532b.setCheck(false);
                }
                gVar.f17533c.setCheck(false);
                gVar.d.setCheck(false);
                starCheckView = gVar.f17534e;
                starCheckView.setCheck(false);
            } else {
                gVar.f17531a.d();
                if (id2 != R.id.rate_star_1) {
                    if (id2 == R.id.rate_star_2) {
                        if (gVar.f17543n == 4) {
                            gVar.f17543n = 3;
                            starCheckView = gVar.f17532b;
                            starCheckView.setCheck(false);
                        } else {
                            gVar.f17543n = 4;
                            gVar.f17531a.setCheck(false);
                            gVar.f17532b.setCheck(true);
                        }
                    } else if (id2 == R.id.rate_star_3) {
                        if (gVar.f17543n != 3) {
                            gVar.f17543n = 3;
                            gVar.f17531a.setCheck(false);
                            gVar.f17532b.setCheck(false);
                        }
                        gVar.f17543n = 2;
                        starCheckView = gVar.f17533c;
                        starCheckView.setCheck(false);
                    } else if (id2 == R.id.rate_star_4) {
                        if (gVar.f17543n == 2) {
                            gVar.f17543n = 1;
                            starCheckView = gVar.d;
                            starCheckView.setCheck(false);
                        } else {
                            gVar.f17543n = 2;
                            gVar.f17531a.setCheck(false);
                            gVar.f17532b.setCheck(false);
                            gVar.f17533c.setCheck(false);
                            gVar.d.setCheck(true);
                        }
                    } else {
                        if (id2 != R.id.rate_star_5) {
                            return;
                        }
                        if (gVar.f17543n == 1) {
                            gVar.f17543n = 0;
                            starCheckView = gVar.f17534e;
                            starCheckView.setCheck(false);
                        } else {
                            gVar.f17543n = 1;
                            gVar.f17531a.setCheck(false);
                            gVar.f17532b.setCheck(false);
                            gVar.f17533c.setCheck(false);
                            gVar.d.setCheck(false);
                        }
                    }
                    gVar.f17533c.setCheck(true);
                    gVar.d.setCheck(true);
                } else if (gVar.f17543n == 5) {
                    gVar.f17543n = 4;
                    starCheckView = gVar.f17531a;
                    starCheckView.setCheck(false);
                } else {
                    i10 = 5;
                    gVar.f17543n = i10;
                    gVar.f17531a.setCheck(true);
                    gVar.f17532b.setCheck(true);
                    gVar.f17533c.setCheck(true);
                    gVar.d.setCheck(true);
                }
                gVar.f17534e.setCheck(true);
            }
            gVar.c(view.getContext(), aVar, aVar2);
        }
    }

    public static boolean b(Locale locale) {
        if (locale == null) {
            return false;
        }
        try {
            String country = locale.getCountry();
            String language = locale.getLanguage();
            if (TextUtils.isEmpty(country) || !country.equalsIgnoreCase(fd.b.t("O0Q=", "kwOAZauK"))) {
                return !TextUtils.isEmpty(language) && language.toLowerCase().startsWith(fd.b.t("DW4=", "u2Rm1o4D"));
            }
            return true;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    public final void a(int i10) {
        ImageView imageView = this.f17538i;
        if (imageView != null) {
            imageView.animate().scaleX(0.2f).scaleY(0.2f).alpha(0.2f).setDuration(120L).setListener(new a(i10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Context context, ah.a aVar, bh.a aVar2) {
        int i10 = this.f17543n;
        int i11 = R.drawable.lib_rate_emoji_star_0;
        if (i10 == 0) {
            a(R.drawable.lib_rate_emoji_star_0);
            this.f17535f.setVisibility(0);
            this.f17536g.setVisibility(4);
            this.f17537h.setVisibility(4);
            this.f17539j.setEnabled(false);
            this.f17539j.setAlpha(0.5f);
            this.f17540k.setAlpha(0.5f);
            return;
        }
        int i12 = R.string.lib_rate_leave_feedback;
        int i13 = R.string.lib_rate_oh_no;
        int i14 = R.string.lib_rate_btn_rate;
        if (i10 == 1) {
            this.f17542m.c(0);
            i11 = R.drawable.lib_rate_emoji_star_1;
        } else if (i10 == 2) {
            this.f17542m.c(1);
            i11 = R.drawable.lib_rate_emoji_star_2;
        } else if (i10 != 3) {
            i13 = R.string.lib_rate_like_you;
            i12 = R.string.lib_rate_thanks_feedback;
            if (i10 == 4) {
                this.f17542m.c(3);
                i11 = R.drawable.lib_rate_emoji_star_4;
            } else if (i10 == 5) {
                this.f17542m.c(4);
                i11 = R.drawable.lib_rate_emoji_star_5;
                i14 = R.string.lib_rate_btn_go_market;
            }
        } else {
            this.f17542m.c(2);
            i11 = R.drawable.lib_rate_emoji_star_3;
        }
        a(i11);
        this.f17535f.setVisibility(4);
        this.f17536g.setVisibility(0);
        this.f17537h.setVisibility(0);
        this.f17536g.setText(i13);
        this.f17537h.setText(i12);
        TextView textView = this.f17536g;
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 27) {
            textView.setAutoSizeTextTypeWithDefaults(1);
        } else if (textView instanceof p4.b) {
            ((p4.b) textView).setAutoSizeTextTypeWithDefaults(1);
        }
        TextView textView2 = this.f17537h;
        if (i15 >= 27) {
            textView2.setAutoSizeTextTypeWithDefaults(1);
        } else if (textView2 instanceof p4.b) {
            ((p4.b) textView2).setAutoSizeTextTypeWithDefaults(1);
        }
        this.f17539j.setText(i14);
        this.f17539j.setEnabled(true);
        this.f17539j.setAlpha(1.0f);
        this.f17540k.setAlpha(1.0f);
        if (aVar.f277e && this.f17543n == 5) {
            h.a(context, aVar);
            if (aVar2 != null) {
                aVar2.a(this.f17543n);
                fd.b.t("JXA9UgV0KF9eZXc=", "Gd32ZxbL");
                fd.b.t("PmkFZQ==", "A6Gn0C2q");
                fd.b.t("K2UEaSh3Og==", "ImyrMo87");
                aVar2.c();
            }
            p pVar = this.f17541l;
            if (pVar == null || !pVar.isShowing()) {
                return;
            }
            this.f17541l.dismiss();
        }
    }
}
