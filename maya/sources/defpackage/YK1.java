package defpackage;

/* loaded from: classes.dex */
public abstract /* synthetic */ class YK1 {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "fastest";
        }
        if (i == 2) {
            return "default";
        }
        throw null;
    }

    public static int b(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static String c(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static void d(String str, String str2) {
        W5.c(str + str2);
    }

    public static void e(String str, String str2, String str3, InterfaceC0543Ff0 interfaceC0543Ff0) {
        interfaceC0543Ff0.l(str + str2 + str3);
    }

    public static void f(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static /* synthetic */ String g(int i) {
        if (i == 1) {
            return "LIVE";
        }
        if (i == 2) {
            return "DIRECT";
        }
        if (i == 3) {
            return "FRONT";
        }
        if (i == 4) {
            return "DEFER";
        }
        throw null;
    }

    public static /* synthetic */ String h(int i) {
        if (i == 1) {
            return "EMPTY";
        }
        if (i == 2) {
            return "ONLY_CHOSEN";
        }
        if (i == 3) {
            return "OTHERS";
        }
        throw null;
    }

    public static /* synthetic */ String i(int i) {
        switch (i) {
            case 1:
                return "NO_ROOM";
            case 2:
                return "NOT_IN_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "NOT_YOUR_TURN";
            case 5:
                return "BAD_SEATS";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            case 8:
                return "BAD_ROLL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String j(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "CANCELLED" : "FAILED" : "TIMEOUT" : "SHOT";
    }

    public static /* synthetic */ String k(int i) {
        switch (i) {
            case 1:
                return "NO_ROOM";
            case 2:
                return "NOT_IN_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "NOT_YOUR_TURN";
            case 5:
                return "BAD_SEATS";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            case 8:
                return "BAD_ROLL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String l(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "LOBBY_STARTED" : "MATCHED" : "INVITE_ACCEPTED";
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "OTHER_ROOM";
            case 2:
                return "NO_ROOM";
            case 3:
                return "NOT_PLAYING";
            case 4:
                return "OUT_OF_ORDER";
            case 5:
                return "WRONG_SEAT";
            case 6:
                return "ILLEGAL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String n(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "INTERRUPTED" : "MISSED" : "NONE";
    }
}
