package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Z51 {
    public static final C5435kt0 R;
    public static final Z51 S;
    public static final /* synthetic */ Z51[] T;
    public static final /* synthetic */ C2980b50 U;
    public final String N;
    public final String O;
    public final float P;
    public final int Q;

    static {
        Z51 z51 = new Z51("COMPACT", 0, "compact", "Compact", 0.92f, R.string.shell_theme_scale_compact);
        Z51 z512 = new Z51("NORMAL", 1, "normal", "Default", 1.0f, R.string.shell_theme_scale_normal);
        Z51[] z51Arr = {z51, z512, new Z51("LARGE", 2, "large", "Large", 1.1f, R.string.shell_theme_scale_large), new Z51("LARGER", 3, "larger", "Larger", 1.22f, R.string.shell_theme_scale_larger)};
        T = z51Arr;
        U = new C2980b50(z51Arr);
        R = new C5435kt0(4);
        S = z512;
    }

    public Z51(String str, int i, String str2, String str3, float f, int i2) {
        this.N = str2;
        this.O = str3;
        this.P = f;
        this.Q = i2;
    }

    public static Z51 valueOf(String str) {
        return (Z51) Enum.valueOf(Z51.class, str);
    }

    public static Z51[] values() {
        return (Z51[]) T.clone();
    }
}
