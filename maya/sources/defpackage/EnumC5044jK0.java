package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5044jK0 {
    public static final C6534pH1 N;
    public static final EnumC5044jK0 O;
    public static final EnumC5044jK0 P;
    public static final EnumC5044jK0 Q;
    public static final EnumC5044jK0 R;
    public static final EnumC5044jK0 S;
    public static final EnumC5044jK0 T;
    public static final EnumC5044jK0 U;
    public static final EnumC5044jK0 V;
    public static final EnumC5044jK0 W;
    public static final EnumC5044jK0 X;
    public static final EnumC5044jK0 Y;
    public static final EnumC5044jK0 Z;
    public static final EnumC5044jK0 a0;
    public static final EnumC5044jK0 b0;
    public static final EnumC5044jK0 c0;
    public static final EnumC5044jK0 d0;
    public static final EnumC5044jK0 e0;
    public static final /* synthetic */ EnumC5044jK0[] f0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, jK0] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, jK0] */
    static {
        ?? r0 = new Enum("AUTH", 0);
        O = r0;
        ?? r1 = new Enum("CREDITS", 1);
        P = r1;
        ?? r2 = new Enum("MODEL", 2);
        Q = r2;
        ?? r3 = new Enum("NO_TOOLS", 3);
        R = r3;
        ?? r4 = new Enum("RATE", 4);
        S = r4;
        ?? r5 = new Enum("FREE_LIMIT", 5);
        T = r5;
        ?? r6 = new Enum("DAY_QUOTA", 6);
        U = r6;
        ?? r7 = new Enum("NO_FREE", 7);
        V = r7;
        ?? r8 = new Enum("TRANSIENT", 8);
        W = r8;
        ?? r9 = new Enum("SLOW", 9);
        X = r9;
        ?? r10 = new Enum("EMPTY", 10);
        Y = r10;
        ?? r11 = new Enum("BAD_REQUEST", 11);
        Z = r11;
        ?? r12 = new Enum("PLAN_LIMIT", 12);
        a0 = r12;
        ?? r13 = new Enum("PLAN_TASK", 13);
        b0 = r13;
        ?? r14 = new Enum("PLAN_ENDED", 14);
        c0 = r14;
        ?? r15 = new Enum("PLAN_CLOSED", 15);
        d0 = r15;
        ?? r142 = new Enum("PLAN_BUSY", 16);
        e0 = r142;
        f0 = new EnumC5044jK0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r142};
        N = new C6534pH1("retry in \\d+h");
    }

    public static EnumC5044jK0 valueOf(String str) {
        return (EnumC5044jK0) Enum.valueOf(EnumC5044jK0.class, str);
    }

    public static EnumC5044jK0[] values() {
        return (EnumC5044jK0[]) f0.clone();
    }

    public final String a() {
        switch (ordinal()) {
            case 0:
                return "Agentic mode ke LLM ki API key reject ho gayi. Settings me Voice engine kholo aur key dobara daalo.";
            case 1:
                return "LLM account me credit khatam ho gaya hai. Wahan balance daalo, ya Settings me Voice engine se doosra model chuno.";
            case 2:
                return "Jo LLM model chuna hai wo is provider pe mila nahi. Settings me Voice engine kholo aur list se model chuno.";
            case 3:
                return "Ye LLM model tool nahi chala sakta, isliye agentic mode me kaam nahi karega. Settings me Voice engine se aisa model chuno jo tool calling karta ho.";
            case 4:
                return "LLM ne abhi rate limit laga di hai. Thodi der me phir bolo.";
            case 5:
                return "Free model ki aaj ki limit khatam ho gayi. Kal phir chalega, ya OpenRouter me das credit daal do to din ki limit hazaar ho jaati hai.";
            case 6:
                return "Is API key ka is model pe aaj ka quota khatam ho gaya hai. Kal phir chalega, ya Settings me Voice engine se doosra model chuno.";
            case 7:
                return "Abhi koi free model kaam nahi kar raha. Thodi der me phir try karo, ya Settings me Voice engine se apna model chuno.";
            case 8:
                return "LLM server abhi jawab nahi de raha. Ek baar phir bolo.";
            case 9:
                return "Ye LLM model abhi bahut der laga raha hai. Ek baar phir bolo, ya Settings me Voice engine se tez model chuno.";
            case 10:
                return "Model se khaali jawab aaya. Ek baar phir bol do.";
            case 11:
                return "LLM ne request thukra di. Settings me Voice engine ka model aur URL check karo.";
            case 12:
                return "Agentic plan ki limit poori ho gayi. Tab tak normal mode chalega.";
            case TYPE_UINT32_VALUE:
                return "Is kaam ki apni limit poori ho gayi, isliye ye kaam yahin ruk gaya. Baaki baat chalti rahegi.";
            case TYPE_ENUM_VALUE:
                return "Agentic plan active nahi hai. Hamari website ke dashboard pe renew karo - tab tak normal mode chalega.";
            case 15:
                return "Agentic plan abhi is phone pe nahi chal sakta. Tab tak normal mode chalega.";
            case 16:
                return "Agentic plan ka server abhi busy hai. Thodi der me phir bolo.";
            default:
                throw new RuntimeException();
        }
    }

    public final boolean b() {
        return this == a0 || this == c0 || this == d0;
    }

    public final boolean c() {
        return this == O || this == P || this == Q || this == R;
    }
}
