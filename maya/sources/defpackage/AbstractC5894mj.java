package defpackage;

import java.util.List;

/* renamed from: mj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5894mj {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "offline";
            case 2:
                return "no_model";
            case 3:
                return "timeout";
            case 4:
                return "failed";
            case 5:
                return "empty";
            case 6:
                return "refused";
            case 7:
                return "unsafe";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "backchannel";
        }
        if (i == 2) {
            return "stop";
        }
        if (i == 3) {
            return "question";
        }
        if (i == 4) {
            return "other";
        }
        if (i == 5) {
            return "empty";
        }
        throw null;
    }

    public static int c(String str, int i, StringBuilder sb, int i2, int i3) {
        sb.append(str.charAt(i));
        return i2 + i3;
    }

    public static C0622Fz d(float f, float f2, float f3, float f4) {
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(f, f2);
        c0622Fz.j(f3, f4);
        return c0622Fz;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [TL, java.lang.RuntimeException] */
    public static TL e(int i, TO to, boolean z) {
        to.b0(i);
        to.r(z);
        return new RuntimeException();
    }

    public static C6986r52 f(TO to) {
        C6986r52 c6986r52 = new C6986r52();
        to.l0(c6986r52);
        return c6986r52;
    }

    public static String g(long j, String str) {
        return j + str;
    }

    public static String h(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String i(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String j(String str, String str2) {
        return str + str2;
    }

    public static String k(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String l(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String o(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder p(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder q(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static void r(C4526hF2 c4526hF2, long j) {
        c4526hF2.t().k();
        c4526hF2.U(j);
    }

    public static String s(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i == 2) {
            return "PAUSE";
        }
        if (i == 3) {
            return "COMMIT";
        }
        if (i == 4) {
            return "RESUME";
        }
        throw null;
    }

    public static /* synthetic */ String u(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String v(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "NO_SPACE" : "TOO_SOON" : "OFFLINE" : "DATA_SAVER" : "DISABLED";
    }

    public static /* synthetic */ String w(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND";
    }

    public static /* synthetic */ String x(int i) {
        switch (i) {
            case 1:
                return "INITIALIZED";
            case 2:
                return "PENDING_OPEN";
            case 3:
                return "OPENING";
            case 4:
                return "OPENED";
            case 5:
                return "CONFIGURED";
            case 6:
                return "CLOSING";
            case 7:
                return "REOPENING";
            case 8:
                return "RELEASING";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }
}
