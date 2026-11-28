package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7155rm {
    public static final EnumC7155rm A0;
    public static final EnumC7155rm B0;
    public static final EnumC7155rm C0;
    public static final EnumC7155rm D0;
    public static final EnumC7155rm E0;
    public static final EnumC7155rm F0;
    public static final EnumC7155rm G0;
    public static final EnumC7155rm H0;
    public static final /* synthetic */ EnumC7155rm[] I0;
    public static final /* synthetic */ C2980b50 J0;
    public static final C0767Hj0 R;
    public static final List S;
    public static final List T;
    public static final List U;
    public static final List V;
    public static final List W;
    public static final List X;
    public static final Set Y;
    public static final EnumC7155rm Z;
    public static final EnumC7155rm a0;
    public static final EnumC7155rm b0;
    public static final EnumC7155rm c0;
    public static final EnumC7155rm d0;
    public static final EnumC7155rm e0;
    public static final EnumC7155rm f0;
    public static final EnumC7155rm g0;
    public static final EnumC7155rm h0;
    public static final EnumC7155rm i0;
    public static final EnumC7155rm j0;
    public static final EnumC7155rm k0;
    public static final EnumC7155rm l0;
    public static final EnumC7155rm m0;
    public static final EnumC7155rm n0;
    public static final EnumC7155rm o0;
    public static final EnumC7155rm p0;
    public static final EnumC7155rm q0;
    public static final EnumC7155rm r0;
    public static final EnumC7155rm s0;
    public static final EnumC7155rm t0;
    public static final EnumC7155rm u0;
    public static final EnumC7155rm v0;
    public static final EnumC7155rm w0;
    public static final EnumC7155rm x0;
    public static final EnumC7155rm y0;
    public static final EnumC7155rm z0;
    public final String N;
    public final boolean O;
    public final String P;
    public final long Q;

    static {
        String str = "IDLE";
        String str2 = "idle";
        EnumC7155rm enumC7155rm = new EnumC7155rm(str, str2, null, 0, true);
        Z = enumC7155rm;
        boolean z = true;
        EnumC7155rm enumC7155rm2 = new EnumC7155rm("SLEEP", "sleep", "idle", 1, z);
        a0 = enumC7155rm2;
        boolean z2 = true;
        EnumC7155rm enumC7155rm3 = new EnumC7155rm("POUT", "pout", "idle", 2, z2);
        b0 = enumC7155rm3;
        EnumC7155rm enumC7155rm4 = new EnumC7155rm("LISTENING", "listening", "idle", 3, z);
        c0 = enumC7155rm4;
        EnumC7155rm enumC7155rm5 = new EnumC7155rm("THINKING", "thinking", "listening", 4, z2);
        d0 = enumC7155rm5;
        EnumC7155rm enumC7155rm6 = new EnumC7155rm("TALKING_CALM", "talking_calm", "idle", 5, z);
        EnumC7155rm enumC7155rm7 = new EnumC7155rm("TALKING_EXCITED", "talking_excited", "talking_calm", 6, z2);
        e0 = enumC7155rm7;
        String str3 = "TALKING_SOFT";
        String str4 = "talking_soft";
        EnumC7155rm enumC7155rm8 = new EnumC7155rm(str3, str4, "talking_calm", 7, true);
        f0 = enumC7155rm8;
        String str5 = "TALKING_SULKY";
        String str6 = "talking_sulky";
        EnumC7155rm enumC7155rm9 = new EnumC7155rm(str5, str6, "talking_soft", 8, true);
        g0 = enumC7155rm9;
        String str7 = "TALKING_ANNOYED";
        String str8 = "talking_annoyed";
        EnumC7155rm enumC7155rm10 = new EnumC7155rm(str7, str8, "talking_calm", 9, true);
        h0 = enumC7155rm10;
        EnumC7155rm enumC7155rm11 = new EnumC7155rm(10, 3458L, "GREET_WAVE", "greet_wave", "idle", false);
        i0 = enumC7155rm11;
        EnumC7155rm enumC7155rm12 = new EnumC7155rm(11, 2875L, "LAUGH", "laugh", "idle", false);
        j0 = enumC7155rm12;
        String str9 = "IDLE_BREAK";
        String str10 = "idle_break";
        EnumC7155rm enumC7155rm13 = new EnumC7155rm(str9, str10, "idle", 12, false);
        EnumC7155rm enumC7155rm14 = new EnumC7155rm(13, 2083L, "SHY", "shy", "idle_break", false);
        k0 = enumC7155rm14;
        EnumC7155rm enumC7155rm15 = new EnumC7155rm(14, 3417L, "WINK", "wink", "idle_break", false);
        l0 = enumC7155rm15;
        EnumC7155rm enumC7155rm16 = new EnumC7155rm(15, 2458L, "SURPRISED", "surprised", "idle_break", false);
        m0 = enumC7155rm16;
        EnumC7155rm enumC7155rm17 = new EnumC7155rm(16, 2750L, "BLOW_KISS", "blow_kiss", "laugh", false);
        n0 = enumC7155rm17;
        EnumC7155rm enumC7155rm18 = new EnumC7155rm(17, 1875L, "HEART_HANDS", "heart_hands", "blow_kiss", false);
        o0 = enumC7155rm18;
        EnumC7155rm enumC7155rm19 = new EnumC7155rm(18, 2625L, "NOD_YES", "nod_yes", "listening", false);
        p0 = enumC7155rm19;
        EnumC7155rm enumC7155rm20 = new EnumC7155rm(19, 2625L, "SHAKE_NO", "shake_no", "listening", false);
        q0 = enumC7155rm20;
        EnumC7155rm enumC7155rm21 = new EnumC7155rm(20, 3208L, "YAWN", "yawn", "sleep", false);
        r0 = enumC7155rm21;
        EnumC7155rm enumC7155rm22 = new EnumC7155rm(21, 2292L, "NAMASTE", "namaste", "greet_wave", false);
        s0 = enumC7155rm22;
        EnumC7155rm enumC7155rm23 = new EnumC7155rm(22, 2792L, "HEAD_TILT", "head_tilt", "idle_break", false);
        EnumC7155rm enumC7155rm24 = new EnumC7155rm(23, 2500L, "BLUSH", "blush", "shy", false);
        t0 = enumC7155rm24;
        EnumC7155rm enumC7155rm25 = new EnumC7155rm(24, 2708L, "GIGGLE", "giggle", "laugh", false);
        u0 = enumC7155rm25;
        EnumC7155rm enumC7155rm26 = new EnumC7155rm(25, 1583L, "CHEEKS", "cheeks", "shy", false);
        v0 = enumC7155rm26;
        EnumC7155rm enumC7155rm27 = new EnumC7155rm(26, 2500L, "FINGER_HEART", "finger_heart", "heart_hands", false);
        w0 = enumC7155rm27;
        EnumC7155rm enumC7155rm28 = new EnumC7155rm(27, 1083L, "CLAP", "clap", "laugh", false);
        x0 = enumC7155rm28;
        EnumC7155rm enumC7155rm29 = new EnumC7155rm(28, 3667L, "EXCITED_BOUNCE", "excited_bounce", "laugh", false);
        y0 = enumC7155rm29;
        EnumC7155rm enumC7155rm30 = new EnumC7155rm(29, 2417L, "PEACE_SIGN", "peace_sign", "greet_wave", false);
        z0 = enumC7155rm30;
        EnumC7155rm enumC7155rm31 = new EnumC7155rm(30, 2542L, "THUMBS_UP", "thumbs_up", "nod_yes", false);
        A0 = enumC7155rm31;
        EnumC7155rm enumC7155rm32 = new EnumC7155rm(31, 2292L, "POINT_AT_YOU", "point_at_you", "greet_wave", false);
        EnumC7155rm enumC7155rm33 = new EnumC7155rm(32, 2917L, "PLEADING", "pleading", "shy", false);
        B0 = enumC7155rm33;
        boolean z3 = false;
        EnumC7155rm enumC7155rm34 = new EnumC7155rm("HIGH_FIVE", "high_five", "thumbs_up", 33, z3);
        C0 = enumC7155rm34;
        boolean z4 = false;
        EnumC7155rm enumC7155rm35 = new EnumC7155rm("HUG", "hug", "heart_hands", 34, z4);
        D0 = enumC7155rm35;
        EnumC7155rm enumC7155rm36 = new EnumC7155rm("SHRUG", "shrug", "head_tilt", 35, z3);
        E0 = enumC7155rm36;
        EnumC7155rm enumC7155rm37 = new EnumC7155rm("FACEPALM", "facepalm", "shake_no", 36, z4);
        F0 = enumC7155rm37;
        EnumC7155rm enumC7155rm38 = new EnumC7155rm("EAR_HOLD", "ear_hold", "pleading", 37, z3);
        G0 = enumC7155rm38;
        EnumC7155rm enumC7155rm39 = new EnumC7155rm("DANCE", "dance", "excited_bounce", 38, z4);
        H0 = enumC7155rm39;
        EnumC7155rm[] enumC7155rmArr = {enumC7155rm, enumC7155rm2, enumC7155rm3, enumC7155rm4, enumC7155rm5, enumC7155rm6, enumC7155rm7, enumC7155rm8, enumC7155rm9, enumC7155rm10, enumC7155rm11, enumC7155rm12, enumC7155rm13, enumC7155rm14, enumC7155rm15, enumC7155rm16, enumC7155rm17, enumC7155rm18, enumC7155rm19, enumC7155rm20, enumC7155rm21, enumC7155rm22, enumC7155rm23, enumC7155rm24, enumC7155rm25, enumC7155rm26, enumC7155rm27, enumC7155rm28, enumC7155rm29, enumC7155rm30, enumC7155rm31, enumC7155rm32, enumC7155rm33, enumC7155rm34, enumC7155rm35, enumC7155rm36, enumC7155rm37, enumC7155rm38, enumC7155rm39};
        I0 = enumC7155rmArr;
        J0 = new C2980b50(enumC7155rmArr);
        R = new C0767Hj0(20);
        S = TK.m(enumC7155rm13, enumC7155rm14, enumC7155rm15, enumC7155rm16, enumC7155rm23, enumC7155rm24, enumC7155rm25, enumC7155rm26);
        T = TK.m(enumC7155rm11, enumC7155rm22);
        U = TK.m(enumC7155rm17, enumC7155rm18, enumC7155rm27);
        V = TK.m(enumC7155rm12, enumC7155rm25, enumC7155rm28, enumC7155rm29);
        W = TK.m(enumC7155rm30, enumC7155rm15, enumC7155rm31, enumC7155rm32, enumC7155rm25, enumC7155rm18, enumC7155rm26, enumC7155rm33, enumC7155rm19, enumC7155rm20);
        X = Collections.singletonList(enumC7155rm21);
        Y = AbstractC7835uU1.h(enumC7155rm12, enumC7155rm25, enumC7155rm24, enumC7155rm14, enumC7155rm16, enumC7155rm19, enumC7155rm20, enumC7155rm15, enumC7155rm17, enumC7155rm34, enumC7155rm38, enumC7155rm36, enumC7155rm37);
    }

    public EnumC7155rm(int i, long j, String str, String str2, String str3, boolean z) {
        this.N = str2;
        this.O = z;
        this.P = str3;
        this.Q = j;
    }

    public static EnumC7155rm valueOf(String str) {
        return (EnumC7155rm) Enum.valueOf(EnumC7155rm.class, str);
    }

    public static EnumC7155rm[] values() {
        return (EnumC7155rm[]) I0.clone();
    }

    public /* synthetic */ EnumC7155rm(String str, String str2, String str3, int i, boolean z) {
        this(i, 2500L, str, str2, str3, z);
    }
}
