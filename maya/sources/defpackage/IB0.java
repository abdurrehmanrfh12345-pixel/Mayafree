package defpackage;

import androidx.compose.foundation.layout.d;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract /* synthetic */ class IB0 {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "High";
        }
        if (i == 2) {
            return "Medium";
        }
        if (i == 3) {
            return "Low";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "Couldn't reach the server. Check your internet and try again.";
            case 2:
                return "Our server had a problem. Nothing wrong on your side — try again in a minute.";
            case 3:
                return "Too many attempts. Wait a minute, then try again.";
            case 4:
                return "That email and password don't match an account.";
            case 5:
                return "That email already has an account. Use Login instead.";
            case 6:
                return "That code is expired or already used. Generate a new QR on your PC.";
            case 7:
                return "The server's reply didn't make sense. Try again, or update the app.";
            case 8:
                return "The server refused that. Try again, or contact us from getmaya.online/contact.";
            case 9:
                return "Sign in first, then link this phone.";
            case 10:
                return "That QR doesn't carry a server address. Generate a new one on your PC.";
            case 11:
                return "That QR's server address isn't valid. Generate a new one on your PC.";
            case 12:
                return "That QR points at an unencrypted address, so it was not used.";
            case TYPE_UINT32_VALUE:
                return "That QR points at a server that isn't Maya's, so it was ignored. Only a QR from the Maya app on your PC can link this phone.";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "photo";
        }
        if (i == 2) {
            return "screen";
        }
        if (i == 3) {
            return "file";
        }
        throw null;
    }

    public static int d(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int e(int i, int i2, int i3, int i4) {
        return PK.E(i) + i2 + i3 + i4;
    }

    public static C3419cq1 f(int i, C7562tO2 c7562tO2, TO to) {
        C3419cq1 g = AbstractC6217o03.g(Integer.valueOf(i), c7562tO2);
        to.l0(g);
        return g;
    }

    public static String g(int i, String str, String str2, String str3) {
        return str + str2 + i + str3;
    }

    public static String h(C9113zb1 c9113zb1, float f, TO to, int i, TO to2) {
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        return p13.g(i, to2);
    }

    public static JSONObject i(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, z);
        return jSONObject;
    }

    public static void j(C0622Fz c0622Fz, float f, float f2, float f3, float f4) {
        c0622Fz.e();
        c0622Fz.l(f, f2);
        c0622Fz.j(f3, f4);
    }

    public static /* synthetic */ void k(Object obj) {
        throw new ClassCastException();
    }

    public static void l(String str, String str2, String str3, String str4) {
        W5.c(str + str2 + str3 + str4);
    }

    public static /* synthetic */ String m(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "ROUTINE";
            case 3:
                return "RETRY";
            case 4:
                return "BUSY";
            case 5:
                return "QUOTA";
            case 6:
                return "FATAL";
            case 7:
                return "UNDECLARED_CALL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "MOVED";
        }
        if (i == 2) {
            return "AT_END";
        }
        if (i == 3) {
            return "NOT_MOVED";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "Idle" : "LookaheadLayingOut" : "LayingOut" : "LookaheadMeasuring" : "Measuring";
    }

    public static /* synthetic */ String p(int i) {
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
                return "ROLL_FIRST";
            case 6:
                return "ILLEGAL";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "NOT_MOVED" : "AT_END" : "MOVED";
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "ROUTINE";
            case 3:
                return "RETRY";
            case 4:
                return "BUSY";
            case 5:
                return "QUOTA";
            case 6:
                return "FATAL";
            case 7:
                return "UNDECLARED_CALL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "AUTO" : "ASK" : "OFF";
    }

    public static /* synthetic */ String t(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "INTERNAL" : "NO_SPACE" : "TOO_BIG" : "TERMUX_REFUSED" : "NO_TERMUX";
    }
}
