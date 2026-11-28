package defpackage;

import com.getmaya.android.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PV0 {
    public static final C0555Fi0 Q;
    public static final PV0 R;
    public static final /* synthetic */ PV0[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;
    public final float O;
    public final int P;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, Fi0] */
    static {
        PV0 pv0 = new PV0(0.25f, 0, R.string.shell_theme_corners_sharp, "SHARP", "sharp");
        PV0 pv02 = new PV0(0.6f, 1, R.string.shell_theme_corners_soft, "SOFT", "soft");
        PV0 pv03 = new PV0(1.0f, 2, R.string.shell_theme_corners_rounded, "ROUNDED", "rounded");
        PV0[] pv0Arr = {pv0, pv02, pv03, new PV0(1.35f, 3, R.string.shell_theme_corners_pillow, "PILLOW", "pillow")};
        S = pv0Arr;
        T = new C2980b50(pv0Arr);
        Q = new Object();
        R = pv03;
    }

    public PV0(float f, int i, int i2, String str, String str2) {
        this.N = str2;
        this.O = f;
        this.P = i2;
    }

    public static PV0 valueOf(String str) {
        return (PV0) Enum.valueOf(PV0.class, str);
    }

    public static PV0[] values() {
        return (PV0[]) S.clone();
    }
}
