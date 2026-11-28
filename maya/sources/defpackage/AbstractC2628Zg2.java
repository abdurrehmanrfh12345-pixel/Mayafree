package defpackage;

/* renamed from: Zg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2628Zg2 {
    public static /* synthetic */ String A(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "SERVER";
            case 3:
                return "FOLLOWER";
            case 4:
                return "LOOP";
            case 5:
                return "NOHUP";
            case 6:
                return "BACKGROUNDED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? "null" : "REALTIME" : "UPTIME";
    }

    public static /* synthetic */ String C(int i) {
        switch (i) {
            case 1:
                return "ALLOWED_UNLOCKED";
            case 2:
                return "ALLOWED_VOICE";
            case 3:
                return "ALLOWED_FACE";
            case 4:
                return "ALLOWED_OPEN";
            case 5:
                return "REFUSED_WRONG_VOICE";
            case 6:
                return "REFUSED_NO_MATCH";
            case 7:
                return "REFUSED_LOCKED";
            case 8:
                return "REFUSED_GOD_MODE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String D(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "UNREACHABLE" : "EXHAUSTED" : "REFUSED" : "DROPPED";
    }

    public static final boolean a(int i) {
        return i == 4 || i == 5;
    }

    public static /* synthetic */ boolean b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            case 5:
                return false;
            case 6:
            case 7:
                return true;
            case 8:
            case 9:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "out";
        }
        if (i == 2) {
            return "in";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        switch (i) {
            case 1:
                return "preparing";
            case 2:
                return "uploading";
            case 3:
                return "offering";
            case 4:
                return "offered";
            case 5:
                return "delivered";
            case 6:
                return "waiting_data_saver";
            case 7:
                return "downloading";
            case 8:
                return "saved";
            case 9:
                return "failed";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String e(int i) {
        if (i == 1) {
            return "NSE/BSE";
        }
        if (i == 2) {
            return "US markets";
        }
        if (i == 3) {
            return "crypto";
        }
        if (i == 4) {
            return "forex";
        }
        throw null;
    }

    public static /* synthetic */ boolean f(int i) {
        switch (i) {
            case 1:
            case 2:
                return true;
            case 3:
            case 4:
            case 5:
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static int g(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int h(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int i(int i, String str, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static C3810eP j(AS as, TO to) {
        C3810eP c3810eP = new C3810eP(as);
        to.l0(c3810eP);
        return c3810eP;
    }

    public static Object k(int i, TO to, boolean z) {
        to.r(z);
        to.b0(i);
        return to.Q();
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static /* synthetic */ String m(int i) {
        if (i == 1) {
            return "RUNNING";
        }
        if (i == 2) {
            return "BACKGROUND";
        }
        if (i == 3) {
            return "DONE";
        }
        if (i == 4) {
            return "STOPPED";
        }
        if (i == 5) {
            return "LOST";
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "OFFLINE";
            case 2:
                return "NO_RELEASE";
            case 3:
                return "DOWNLOAD";
            case 4:
                return "NO_SPACE";
            case 5:
                return "NO_DOWNLOADER";
            case 6:
                return "INSTALLER";
            case 7:
                return "CANCELLED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "NEW";
        }
        if (i == 2) {
            return "SAME";
        }
        if (i == 3) {
            return "TIMEOUT";
        }
        if (i == 4) {
            return "OFF";
        }
        if (i == 5) {
            return "NONE";
        }
        throw null;
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "NOT_LICENSED";
            case 2:
                return "SUSPENDED";
            case 3:
                return "NOT_CONFIGURED";
            case 4:
                return "CLOCK_SKEW";
            case 5:
                return "RULES_UNUSABLE";
            case 6:
                return "REJECTED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String q(int i) {
        switch (i) {
            case 1:
                return "UNREACHABLE";
            case 2:
                return "SERVER";
            case 3:
                return "NO_SPACE";
            case 4:
                return "CORRUPT";
            case 5:
                return "NOT_ALLOWED";
            case 6:
                return "CANCELLED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "QUOTA";
            case 3:
                return "BUSY";
            case 4:
                return "SCRIPT";
            case 5:
                return "REQUEST";
            case 6:
                return "SERVER";
            case 7:
                return "NETWORK";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String s(int i) {
        if (i == 1) {
            return "IDENTIFIED";
        }
        if (i == 2) {
            return "HELD";
        }
        if (i == 3) {
            return "NOT_ENROLLED";
        }
        if (i == 4) {
            return "UNSURE";
        }
        if (i == 5) {
            return "UNAVAILABLE";
        }
        throw null;
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NOT_LICENSED";
            case 2:
                return "SUSPENDED";
            case 3:
                return "NOT_CONFIGURED";
            case 4:
                return "CLOCK_SKEW";
            case 5:
                return "RULES_UNUSABLE";
            case 6:
                return "REJECTED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String u(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "SERVER" : "BUSY" : "OFFLINE";
    }

    public static /* synthetic */ String v(int i) {
        switch (i) {
            case 1:
                return "UNREACHABLE";
            case 2:
                return "SERVER";
            case 3:
                return "NO_SPACE";
            case 4:
                return "CORRUPT";
            case 5:
                return "NOT_ALLOWED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String w(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "RELEASED" : "READY" : "PENDING_RELEASE" : "INITIALIZING" : "NOT_INITIALIZED";
    }

    public static /* synthetic */ String x(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "UNKNOWN" : "LIKELY_ADULT" : "LIKELY_MINOR";
    }

    public static /* synthetic */ String y(int i) {
        switch (i) {
            case 1:
                return "KEY";
            case 2:
                return "QUOTA";
            case 3:
                return "BUSY";
            case 4:
                return "SCRIPT";
            case 5:
                return "REQUEST";
            case 6:
                return "SERVER";
            case 7:
                return "NETWORK";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "UNAVAILABLE" : "UNSURE" : "NOT_ENROLLED" : "HELD" : "IDENTIFIED";
    }
}
