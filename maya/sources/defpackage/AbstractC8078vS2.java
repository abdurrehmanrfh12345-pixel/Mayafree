package defpackage;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.view.View;
import com.getmaya.android.R;

/* renamed from: vS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8078vS2 {
    public static final InterfaceC0713Gv2 a(View view) {
        return (InterfaceC0713Gv2) XT1.g(XT1.j(XT1.h(view, C7686tt2.Z), C7686tt2.a0));
    }

    public static final void b(View view, InterfaceC0713Gv2 interfaceC0713Gv2) {
        view.setTag(R.id.view_tree_view_model_store_owner, interfaceC0713Gv2);
    }

    public static final BlendMode c(int i) {
        BlendMode blendMode;
        BlendMode blendMode2;
        BlendMode blendMode3;
        BlendMode blendMode4;
        BlendMode blendMode5;
        BlendMode blendMode6;
        BlendMode blendMode7;
        BlendMode blendMode8;
        BlendMode blendMode9;
        BlendMode blendMode10;
        BlendMode blendMode11;
        BlendMode blendMode12;
        BlendMode blendMode13;
        BlendMode blendMode14;
        BlendMode blendMode15;
        BlendMode blendMode16;
        BlendMode blendMode17;
        BlendMode blendMode18;
        BlendMode blendMode19;
        BlendMode blendMode20;
        BlendMode blendMode21;
        BlendMode blendMode22;
        BlendMode blendMode23;
        BlendMode blendMode24;
        BlendMode blendMode25;
        BlendMode blendMode26;
        BlendMode blendMode27;
        BlendMode blendMode28;
        BlendMode blendMode29;
        BlendMode blendMode30;
        if (AbstractC7348sX2.a(i, 0)) {
            blendMode30 = BlendMode.CLEAR;
            return blendMode30;
        }
        if (AbstractC7348sX2.a(i, 1)) {
            blendMode29 = BlendMode.SRC;
            return blendMode29;
        }
        if (AbstractC7348sX2.a(i, 2)) {
            blendMode28 = BlendMode.DST;
            return blendMode28;
        }
        if (AbstractC7348sX2.a(i, 3)) {
            blendMode27 = BlendMode.SRC_OVER;
            return blendMode27;
        }
        if (AbstractC7348sX2.a(i, 4)) {
            blendMode26 = BlendMode.DST_OVER;
            return blendMode26;
        }
        if (AbstractC7348sX2.a(i, 5)) {
            blendMode25 = BlendMode.SRC_IN;
            return blendMode25;
        }
        if (AbstractC7348sX2.a(i, 6)) {
            blendMode24 = BlendMode.DST_IN;
            return blendMode24;
        }
        if (AbstractC7348sX2.a(i, 7)) {
            blendMode23 = BlendMode.SRC_OUT;
            return blendMode23;
        }
        if (AbstractC7348sX2.a(i, 8)) {
            blendMode22 = BlendMode.DST_OUT;
            return blendMode22;
        }
        if (AbstractC7348sX2.a(i, 9)) {
            blendMode21 = BlendMode.SRC_ATOP;
            return blendMode21;
        }
        if (AbstractC7348sX2.a(i, 10)) {
            blendMode20 = BlendMode.DST_ATOP;
            return blendMode20;
        }
        if (AbstractC7348sX2.a(i, 11)) {
            blendMode19 = BlendMode.XOR;
            return blendMode19;
        }
        if (AbstractC7348sX2.a(i, 12)) {
            blendMode18 = BlendMode.PLUS;
            return blendMode18;
        }
        if (AbstractC7348sX2.a(i, 13)) {
            blendMode17 = BlendMode.MODULATE;
            return blendMode17;
        }
        if (AbstractC7348sX2.a(i, 14)) {
            blendMode16 = BlendMode.SCREEN;
            return blendMode16;
        }
        if (AbstractC7348sX2.a(i, 15)) {
            blendMode15 = BlendMode.OVERLAY;
            return blendMode15;
        }
        if (AbstractC7348sX2.a(i, 16)) {
            blendMode14 = BlendMode.DARKEN;
            return blendMode14;
        }
        if (AbstractC7348sX2.a(i, 17)) {
            blendMode13 = BlendMode.LIGHTEN;
            return blendMode13;
        }
        if (AbstractC7348sX2.a(i, 18)) {
            blendMode12 = BlendMode.COLOR_DODGE;
            return blendMode12;
        }
        if (AbstractC7348sX2.a(i, 19)) {
            blendMode11 = BlendMode.COLOR_BURN;
            return blendMode11;
        }
        if (AbstractC7348sX2.a(i, 20)) {
            blendMode10 = BlendMode.HARD_LIGHT;
            return blendMode10;
        }
        if (AbstractC7348sX2.a(i, 21)) {
            blendMode9 = BlendMode.SOFT_LIGHT;
            return blendMode9;
        }
        if (AbstractC7348sX2.a(i, 22)) {
            blendMode8 = BlendMode.DIFFERENCE;
            return blendMode8;
        }
        if (AbstractC7348sX2.a(i, 23)) {
            blendMode7 = BlendMode.EXCLUSION;
            return blendMode7;
        }
        if (AbstractC7348sX2.a(i, 24)) {
            blendMode6 = BlendMode.MULTIPLY;
            return blendMode6;
        }
        if (AbstractC7348sX2.a(i, 25)) {
            blendMode5 = BlendMode.HUE;
            return blendMode5;
        }
        if (AbstractC7348sX2.a(i, 26)) {
            blendMode4 = BlendMode.SATURATION;
            return blendMode4;
        }
        if (AbstractC7348sX2.a(i, 27)) {
            blendMode3 = BlendMode.COLOR;
            return blendMode3;
        }
        if (AbstractC7348sX2.a(i, 28)) {
            blendMode2 = BlendMode.LUMINOSITY;
            return blendMode2;
        }
        blendMode = BlendMode.SRC_OVER;
        return blendMode;
    }

    public static final PorterDuff.Mode d(int i) {
        return AbstractC7348sX2.a(i, 0) ? PorterDuff.Mode.CLEAR : AbstractC7348sX2.a(i, 1) ? PorterDuff.Mode.SRC : AbstractC7348sX2.a(i, 2) ? PorterDuff.Mode.DST : AbstractC7348sX2.a(i, 3) ? PorterDuff.Mode.SRC_OVER : AbstractC7348sX2.a(i, 4) ? PorterDuff.Mode.DST_OVER : AbstractC7348sX2.a(i, 5) ? PorterDuff.Mode.SRC_IN : AbstractC7348sX2.a(i, 6) ? PorterDuff.Mode.DST_IN : AbstractC7348sX2.a(i, 7) ? PorterDuff.Mode.SRC_OUT : AbstractC7348sX2.a(i, 8) ? PorterDuff.Mode.DST_OUT : AbstractC7348sX2.a(i, 9) ? PorterDuff.Mode.SRC_ATOP : AbstractC7348sX2.a(i, 10) ? PorterDuff.Mode.DST_ATOP : AbstractC7348sX2.a(i, 11) ? PorterDuff.Mode.XOR : AbstractC7348sX2.a(i, 12) ? PorterDuff.Mode.ADD : AbstractC7348sX2.a(i, 14) ? PorterDuff.Mode.SCREEN : AbstractC7348sX2.a(i, 15) ? PorterDuff.Mode.OVERLAY : AbstractC7348sX2.a(i, 16) ? PorterDuff.Mode.DARKEN : AbstractC7348sX2.a(i, 17) ? PorterDuff.Mode.LIGHTEN : AbstractC7348sX2.a(i, 13) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static final String e(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f2 = f * pow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / pow;
        return max > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }
}
