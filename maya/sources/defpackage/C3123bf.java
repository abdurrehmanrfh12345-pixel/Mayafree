package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.getmaya.android.R;

/* renamed from: bf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3123bf {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static C3123bf c;
    public C7795uK1 a;

    /* JADX WARN: Type inference failed for: r2v1, types: [bf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, in1] */
    public static synchronized void b() {
        synchronized (C3123bf.class) {
            if (c == null) {
                ?? obj = new Object();
                c = obj;
                obj.a = C7795uK1.c();
                C7795uK1 c7795uK1 = c.a;
                ?? obj2 = new Object();
                obj2.a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                obj2.b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                obj2.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                obj2.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                obj2.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                obj2.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                synchronized (c7795uK1) {
                    c7795uK1.e = obj2;
                }
            }
        }
    }

    public static void c(Drawable drawable, C8813yP c8813yP, int[] iArr) {
        PorterDuff.Mode mode = C7795uK1.f;
        int[] state = drawable.getState();
        int[] iArr2 = AbstractC4216g10.a;
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = c8813yP.b;
            if (!z && !c8813yP.a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = z ? (ColorStateList) c8813yP.c : null;
            PorterDuff.Mode mode2 = c8813yP.a ? (PorterDuff.Mode) c8813yP.d : C7795uK1.f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = C7795uK1.g(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
    }

    public final synchronized Drawable a(Context context, int i) {
        return this.a.e(context, i);
    }
}
