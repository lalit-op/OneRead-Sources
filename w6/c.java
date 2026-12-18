package w6;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.StarCheckView;
import b0.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g {
    public final p d(Context context, ah.a aVar, ch.a aVar2, q6.b bVar) {
        View viewInflate;
        p pVar = new p(context, 0);
        if (!aVar.f274a || aVar.f275b) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.lib_rate_dialog, (ViewGroup) null);
            if (aVar.f274a) {
                ((ImageView) viewInflate.findViewById(R.id.rate_hand)).setScaleX(-1.0f);
                viewInflate.findViewById(R.id.lib_rate_shining_view).setScaleX(-1.0f);
            }
        } else {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.lib_rate_dialog_rtl, (ViewGroup) null);
        }
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.main_layout);
        if (aVar.f280h) {
            pVar.setCanceledOnTouchOutside(true);
            viewInflate.setOnClickListener(new a(pVar));
            relativeLayout.setClickable(true);
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.emoji_layout);
        this.f17538i = (ImageView) viewInflate.findViewById(R.id.rate_emoji);
        this.f17535f = (TextView) viewInflate.findViewById(R.id.rate_tip);
        this.f17540k = (LinearLayout) viewInflate.findViewById(R.id.lib_rate_button_bg);
        this.f17539j = (TextView) viewInflate.findViewById(R.id.lib_rate_button);
        this.f17536g = (TextView) viewInflate.findViewById(R.id.rate_result_title);
        this.f17537h = (TextView) viewInflate.findViewById(R.id.rate_result_tip);
        if (aVar.f276c) {
            relativeLayout.setBackgroundResource(aVar.f274a ? R.drawable.lib_rate_dialog_rtl_bg_dark : R.drawable.lib_rate_dialog_bg_dark);
            viewGroup.setBackgroundResource(R.drawable.lib_rate_bg_emoji_dark);
            this.f17535f.setTextColor(androidx.core.content.a.b(context, R.color.lib_rate_dialog_message_text_color_dark));
            this.f17536g.setTextColor(androidx.core.content.a.b(context, R.color.lib_rate_dialog_message_text_color_dark));
            this.f17537h.setTextColor(androidx.core.content.a.b(context, R.color.lib_rate_dialog_message_text_color_dark));
        } else {
            relativeLayout.setBackgroundResource(aVar.f274a ? R.drawable.lib_rate_dialog_rtl_bg : R.drawable.lib_rate_dialog_bg);
        }
        this.f17538i.setImageResource(R.drawable.lib_rate_emoji_star_0);
        this.f17535f.setText(aVar.d);
        this.f17535f.setVisibility(0);
        this.f17536g.setVisibility(4);
        this.f17537h.setVisibility(4);
        this.f17539j.setEnabled(false);
        this.f17539j.setAlpha(0.5f);
        this.f17540k.setAlpha(0.5f);
        this.f17539j.setText(context.getString(R.string.lib_rate_btn_rate).toUpperCase());
        this.f17531a = (StarCheckView) viewInflate.findViewById(R.id.rate_star_1);
        this.f17532b = (StarCheckView) viewInflate.findViewById(R.id.rate_star_2);
        this.f17533c = (StarCheckView) viewInflate.findViewById(R.id.rate_star_3);
        this.d = (StarCheckView) viewInflate.findViewById(R.id.rate_star_4);
        this.f17534e = (StarCheckView) viewInflate.findViewById(R.id.rate_star_5);
        g.b bVar2 = new g.b(aVar, bVar);
        this.f17531a.setOnClickListener(bVar2);
        this.f17532b.setOnClickListener(bVar2);
        this.f17533c.setOnClickListener(bVar2);
        this.d.setOnClickListener(bVar2);
        this.f17534e.setOnClickListener(bVar2);
        pVar.c().v(1);
        pVar.getWindow().requestFeature(1);
        pVar.setContentView(viewInflate);
        pVar.show();
        pVar.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        pVar.getWindow().setNavigationBarColor(androidx.core.content.a.b(context, Build.VERSION.SDK_INT < 27 ? R.color.lib_rate_dialog_nav_bar_color : R.color.lib_rate_dialog_nav_bar_two_seven_color));
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        layoutParams.width = context.getResources().getDisplayMetrics().widthPixels;
        layoutParams.height = context.getResources().getDisplayMetrics().heightPixels;
        viewInflate.setLayoutParams(layoutParams);
        viewInflate.postDelayed(new b(aVar2), 200L);
        return pVar;
    }
}
