package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: eU */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3830eU {
    public static final boolean a(int i) {
        return i == 3 || i == 4 || i == 5 || i == 6;
    }

    public static final boolean b(int i) {
        return i != 1;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "tag";
        }
        if (i == 2) {
            return "word";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "ok";
        }
        if (i == 2) {
            return "not_arm64";
        }
        if (i == 3) {
            return "low_ram";
        }
        if (i == 4) {
            return "low_ram_device";
        }
        if (i == 5) {
            return "slow";
        }
        throw null;
    }

    public static /* synthetic */ String e(int i) {
        switch (i) {
            case 1:
                return "ongoing";
            case 2:
                return "checkmate";
            case 3:
                return "stalemate";
            case 4:
                return "fifty";
            case 5:
                return "repetition";
            case 6:
                return "material";
            case 7:
                return "resigned";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String f(int i) {
        if (i == 1) {
            return "story";
        }
        if (i == 2) {
            return "post";
        }
        if (i == 3) {
            return "reel";
        }
        throw null;
    }

    public static int g(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static C0622Fz h(float f, float f2, float f3, float f4) {
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(f, f2);
        c0622Fz.k(f3, f4);
        return c0622Fz;
    }

    public static String i(long j, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat.format(new Date(j));
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String l(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static void m(int i, C5802mM c5802mM, TO to, boolean z) {
        c5802mM.j(to, Integer.valueOf(i));
        to.r(z);
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "OWN";
        }
        if (i == 2) {
            return "BORROWED";
        }
        if (i == 3) {
            return "NONE";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "PHONE_OFFLINE";
            case 2:
                return "OUR_SERVER";
            case 3:
                return "UNREACHED";
            case 4:
                return "MAYBE_VPN";
            case 5:
                return "APP_BLOCKED";
            case 6:
                return "BUSY";
            case 7:
                return "REFUSED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String p(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "HISTORY" : "MEMORY" : "SAVED";
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "ONGOING";
            case 2:
                return "CHECKMATE";
            case 3:
                return "STALEMATE";
            case 4:
                return "DRAW_FIFTY";
            case 5:
                return "DRAW_REPETITION";
            case 6:
                return "DRAW_MATERIAL";
            case 7:
                return "RESIGNED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "OFFLINE";
            case 2:
                return "EXPIRED";
            case 3:
                return "CORRUPT";
            case 4:
                return "NOT_OURS";
            case 5:
                return "UNVERIFIED";
            case 6:
                return "NO_SPACE";
            case 7:
                return "CANCELLED";
            case 8:
                return "INSTALLER";
            case 9:
                return "UNKNOWN";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "CONFIGURED";
            case 2:
                return "STARTED";
            case 3:
                return "PAUSED";
            case 4:
                return "STOPPING";
            case 5:
                return "PENDING_START";
            case 6:
                return "PENDING_START_PAUSED";
            case 7:
                return "PENDING_RELEASE";
            case 8:
                return "ERROR";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NO_FACE";
            case 2:
                return "MANY_FACES";
            case 3:
                return "TOO_FAR";
            case 4:
                return "TOO_CLOSE";
            case 5:
                return "OFF_CENTRE";
            case 6:
                return "HOLD_POSE";
            case 7:
                return "HOLD_STILL";
            case 8:
                return "WAIT";
            default:
                return "null";
        }
    }
}
