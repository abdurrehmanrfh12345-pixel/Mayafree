package defpackage;

import android.graphics.Typeface;
import com.getmaya.android.R;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SV0 {
    public static final C0779Hm0 Q;
    public static final SV0 R;
    public static final SV0 S;
    public static final SV0 T;
    public static final SV0 U;
    public static final SV0 V;
    public static final SV0 W;
    public static final SV0 X;
    public static final /* synthetic */ SV0[] Y;
    public static final /* synthetic */ C2980b50 Z;
    public final String N;
    public final int O;
    public final int P;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, Hm0] */
    static {
        SV0 sv0 = new SV0(0, R.string.shell_theme_font_nunito, R.string.shell_theme_font_nunito_blurb, "NUNITO", "nunito");
        S = sv0;
        SV0 sv02 = new SV0(1, R.string.shell_theme_font_inter, R.string.shell_theme_font_inter_blurb, "INTER", "inter");
        T = sv02;
        SV0 sv03 = new SV0(2, R.string.shell_theme_font_system, R.string.shell_theme_font_system_blurb, "SYSTEM", "system");
        U = sv03;
        SV0 sv04 = new SV0(3, R.string.shell_theme_font_serif, R.string.shell_theme_font_serif_blurb, "SERIF", "serif");
        V = sv04;
        SV0 sv05 = new SV0(4, R.string.shell_theme_font_mono, R.string.shell_theme_font_mono_blurb, "MONO", "mono");
        W = sv05;
        SV0 sv06 = new SV0(5, R.string.shell_theme_font_cursive, R.string.shell_theme_font_cursive_blurb, "CURSIVE", "cursive");
        X = sv06;
        SV0[] sv0Arr = {sv0, sv02, sv03, sv04, sv05, sv06};
        Y = sv0Arr;
        Z = new C2980b50(sv0Arr);
        Q = new Object();
        R = sv0;
    }

    public SV0(int i, int i2, int i3, String str, String str2) {
        this.N = str2;
        this.O = i2;
        this.P = i3;
    }

    public static SV0 valueOf(String str) {
        return (SV0) Enum.valueOf(SV0.class, str);
    }

    public static SV0[] values() {
        return (SV0[]) Y.clone();
    }

    public final AbstractC0223Cd0 a() {
        AbstractC0223Cd0 abstractC0223Cd0;
        synchronized (C1574Pd0.a) {
            try {
                HashMap hashMap = C1574Pd0.c;
                Object obj = hashMap.get(this);
                if (obj == null) {
                    int ordinal = ordinal();
                    if (ordinal == 0) {
                        obj = AbstractC2734a61.a;
                    } else if (ordinal == 1) {
                        obj = AbstractC2734a61.b;
                    } else if (ordinal != 2) {
                        Typeface a = C1574Pd0.a(this);
                        if (a != null) {
                            obj = new CK0(new CP(a, 7));
                        } else {
                            obj = (AbstractC0223Cd0) C1574Pd0.b.get(this);
                            if (obj == null) {
                                obj = AbstractC0223Cd0.N;
                            }
                        }
                    } else {
                        obj = AbstractC0223Cd0.N;
                    }
                    hashMap.put(this, obj);
                }
                abstractC0223Cd0 = (AbstractC0223Cd0) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC0223Cd0;
    }
}
