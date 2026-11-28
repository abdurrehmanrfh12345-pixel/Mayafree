package defpackage;

import androidx.compose.foundation.layout.d;
import com.google.crypto.tink.shaded.protobuf.CodedOutputStream;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract /* synthetic */ class AT0 {
    public static /* synthetic */ boolean a(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            case 6:
            case 7:
                return false;
            default:
                throw null;
        }
    }

    public static int b(int i, int i2, int i3, int i4) {
        return CodedOutputStream.computeUInt32SizeNoTag(i) + i2 + i3 + i4;
    }

    public static Object c(TO to, boolean z, int i, InterfaceC1367Nd1 interfaceC1367Nd1) {
        to.r(z);
        to.b0(i);
        return interfaceC1367Nd1.getValue();
    }

    public static String d(int i, String str, String str2, String str3) {
        return str + i + str2 + str3;
    }

    public static String e(long j, String str) {
        return str + j;
    }

    public static String f(TO to, int i, int i2, TO to2, boolean z) {
        to.b0(i);
        String g = p13.g(i2, to2);
        to.r(z);
        return g;
    }

    public static String g(C9113zb1 c9113zb1, float f, TO to, int i, TO to2) {
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        return p13.g(i, to2);
    }

    public static String h(Object obj, JSONObject jSONObject, String str) {
        LX2.c(obj);
        return AbstractC1564Pa2.s0(jSONObject.optString(str)).toString();
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static JSONObject k(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        return jSONObject;
    }

    public static void l(String str, boolean z) {
        W5.c(str + z);
    }

    public static String m(TO to, int i, int i2, TO to2, boolean z) {
        to.b0(i);
        String g = p13.g(i2, to2);
        to.r(z);
        return g;
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "PLAIN";
        }
        if (i == 2) {
            return "PLAIN_DEVANAGARI";
        }
        if (i == 3) {
            return "HUNTER";
        }
        if (i == 4) {
            return "FREE";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        if (i == 1) {
            return "NOT_ARM64";
        }
        if (i == 2) {
            return "LOW_RAM";
        }
        if (i == 3) {
            return "LIBRARY";
        }
        throw null;
    }

    public static /* synthetic */ String p(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "LIBRARY" : "LOW_RAM" : "NOT_ARM64";
    }

    public static /* synthetic */ String q(int i) {
        return i != 1 ? i != 2 ? "null" : "DAMAGED" : "INCOMPLETE";
    }

    public static /* synthetic */ String r(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "SPEAKING" : "TOOLS" : "THINKING";
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }
}
