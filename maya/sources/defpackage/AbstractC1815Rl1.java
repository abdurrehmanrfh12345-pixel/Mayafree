package defpackage;

import java.util.regex.Pattern;

/* renamed from: Rl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1815Rl1 {
    public static final int a = 1;

    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "openai/gpt-audio-mini";
        }
        if (i == 2) {
            return "openai/gpt-audio";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "clean";
        }
        if (i == 2) {
            return "aec3_overlap";
        }
        if (i == 3) {
            return "refused";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "brain";
        }
        if (i == 2) {
            return "subagent";
        }
        if (i == 3) {
            return "eyes";
        }
        if (i == 4) {
            return "autoreply";
        }
        if (i == 5) {
            return "code";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "held";
        }
        if (i == 2) {
            return "ended";
        }
        if (i == 3) {
            return "none";
        }
        throw null;
    }

    public static Object e(int i, TO to) {
        to.u();
        to.b0(i);
        return to.Q();
    }

    public static String f(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder h(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder i(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static void j(long j, String str, StringBuilder sb) {
        sb.append((Object) ZK.i(j));
        sb.append(str);
    }

    public static void k(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str + str2 + str3);
    }

    public static String l(String str, String str2, String str3) {
        return Pattern.compile(str).matcher(str2).replaceAll(str3);
    }

    public static /* synthetic */ String m(int i) {
        if (i == 1) {
            return "OK";
        }
        if (i == 2) {
            return "SOFT_DRIFT";
        }
        if (i == 3) {
            return "EXPLICIT";
        }
        if (i == 4) {
            return "MINOR_RISK";
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "CREDITS";
            case 3:
                return "RATE";
            case 4:
                return "MODEL";
            case 5:
                return "SERVER";
            case 6:
                return "TIMEOUT";
            case 7:
                return "NETWORK";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "INITIALIZING";
            case 2:
                return "IDLING";
            case 3:
                return "DISABLED";
            case 4:
                return "ENABLED";
            case 5:
                return "ERROR_ENCODER";
            case 6:
                return "ERROR_SOURCE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "NOT_SEALED";
            case 2:
                return "UNSUPPORTED";
            case 3:
                return "WRONG_FILE";
            case 4:
                return "AUTH";
            case 5:
                return "DAMAGED";
            case 6:
                return "SINK";
            case 7:
                return "IO";
            case 8:
                return "BAD_KEY";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "OFF";
            case 2:
                return "NOT_LICENSED";
            case 3:
                return "SWITCHED_OFF";
            case 4:
                return "NOT_YET";
            case 5:
                return "CONNECTING";
            case 6:
                return "ONLINE";
            case 7:
                return "WAITING";
            case 8:
                return "REPLACED";
            case 9:
                return "REFUSED";
            default:
                return "null";
        }
    }
}
