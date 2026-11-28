package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3257cC {
    public static final List N;
    public static final EnumC3257cC O;
    public static final EnumC3257cC P;
    public static final EnumC3257cC Q;
    public static final EnumC3257cC R;
    public static final EnumC3257cC S;
    public static final EnumC3257cC T;
    public static final EnumC3257cC U;
    public static final EnumC3257cC V;
    public static final EnumC3257cC W;
    public static final EnumC3257cC X;
    public static final EnumC3257cC Y;
    public static final EnumC3257cC Z;
    public static final EnumC3257cC a0;
    public static final /* synthetic */ EnumC3257cC[] b0;

    /* JADX WARN: Type inference failed for: r0v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r10v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r11v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r12v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r13v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r15v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v0, types: [cC, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r8v0, types: [cC, java.lang.Enum] */
    static {
        ?? r0 = new Enum("DAY_QUOTA", 0);
        O = r0;
        ?? r1 = new Enum("MINUTE_QUOTA", 1);
        P = r1;
        ?? r2 = new Enum("TOKEN_QUOTA", 2);
        Q = r2;
        ?? r3 = new Enum("UNKNOWN_QUOTA", 3);
        R = r3;
        ?? r13 = new Enum("OVERLOAD", 4);
        S = r13;
        ?? r14 = new Enum("SLOW", 5);
        T = r14;
        ?? r6 = new Enum("KEY_REFUSED", 6);
        U = r6;
        ?? r7 = new Enum("NO_PROVIDER", 7);
        V = r7;
        ?? r8 = new Enum("MODEL_GONE", 8);
        W = r8;
        ?? r15 = new Enum("SAFETY", 9);
        X = r15;
        ?? r12 = new Enum("NETWORK", 10);
        Y = r12;
        ?? r11 = new Enum("RELAY_REFUSED", 11);
        Z = r11;
        ?? r10 = new Enum("OTHER", 12);
        a0 = r10;
        b0 = new EnumC3257cC[]{r0, r1, r2, r3, r13, r14, r6, r7, r8, r15, r12, r11, r10};
        N = TK.m(r15, r11, r13, r14, r12, r10);
    }

    public static EnumC3257cC valueOf(String str) {
        return (EnumC3257cC) Enum.valueOf(EnumC3257cC.class, str);
    }

    public static EnumC3257cC[] values() {
        return (EnumC3257cC[]) b0.clone();
    }

    public final boolean a() {
        return this == O || this == P || this == Q || this == R;
    }

    public final boolean b() {
        return a() && this != O;
    }
}
