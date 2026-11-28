package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Y51 {
    public static final C3180bt0 Q;
    public static final Y51 R;
    public static final Y51 S;
    public static final Y51 T;
    public static final Y51 U;
    public static final /* synthetic */ Y51[] V;
    public static final /* synthetic */ C2980b50 W;
    public final String N;
    public final int O;
    public final int P;

    static {
        Y51 y51 = new Y51(0, R.string.shell_theme_surface_flat, R.string.shell_theme_surface_flat_blurb, "FLAT", "flat");
        S = y51;
        Y51 y512 = new Y51(1, R.string.shell_theme_surface_glass, R.string.shell_theme_surface_glass_blurb, "GLASS", "glass");
        Y51 y513 = new Y51(2, R.string.shell_theme_surface_soft, R.string.shell_theme_surface_soft_blurb, "SOFT", "soft");
        T = y513;
        Y51 y514 = new Y51(3, R.string.shell_theme_surface_clay, R.string.shell_theme_surface_clay_blurb, "CLAY", "clay");
        U = y514;
        Y51[] y51Arr = {y51, y512, y513, y514};
        V = y51Arr;
        W = new C2980b50(y51Arr);
        Q = new C3180bt0(4);
        R = y514;
    }

    public Y51(int i, int i2, int i3, String str, String str2) {
        this.N = str2;
        this.O = i2;
        this.P = i3;
    }

    public static Y51 valueOf(String str) {
        return (Y51) Enum.valueOf(Y51.class, str);
    }

    public static Y51[] values() {
        return (Y51[]) V.clone();
    }
}
