package defpackage;

import android.content.SharedPreferences;
import androidx.compose.foundation.layout.d;

/* renamed from: g8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC4244g8 {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "live";
            case 2:
                return "hunter";
            case 3:
                return "hunter_local";
            case 4:
                return "gemini_tts";
            case 5:
                return "openrouter";
            case 6:
                return "ultra";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "tier_unknown";
            case 2:
                return "not_licensed";
            case 3:
                return "already_on_disk";
            case 4:
                return "downloading";
            case 5:
                return "waiting_for_wifi";
            case 6:
                return "not_supported";
            case 7:
                return "language";
            case 8:
                return "disk_unreadable";
            case 9:
                return "key_not_included";
            case 10:
                return "key_refused";
            case 11:
                return "retry_gap";
            case 12:
                return "no_network";
            case TYPE_UINT32_VALUE:
                return "network_unknown";
            case TYPE_ENUM_VALUE:
                return "data_saver";
            case 15:
                return "in_session";
            default:
                throw null;
        }
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static InterfaceC0216Cb1 d(C9113zb1 c9113zb1, float f, TO to, C9113zb1 c9113zb12, float f2) {
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        return d.d(c9113zb12, f2);
    }

    public static SD1 e(long j, C4061fP c4061fP) {
        return c4061fP.a(new ZK(j));
    }

    public static C5276kF1 f(TO to, boolean z, boolean z2) {
        to.r(z);
        to.r(z2);
        return to.v();
    }

    public static OJ1 g(String str) {
        OJ1 oj1 = new OJ1();
        oj1.f(str);
        return oj1;
    }

    public static Object h(int i, int i2, TO to) {
        to.b0(i);
        to.b0(i2);
        return to.Q();
    }

    public static Object i(C9113zb1 c9113zb1, float f, TO to, InterfaceC1367Nd1 interfaceC1367Nd1) {
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        return interfaceC1367Nd1.getValue();
    }

    public static String j(String str, int i) {
        return str + i;
    }

    public static String k(String str, int i, String str2) {
        return str + str2 + i;
    }

    public static String l(StringBuilder sb) {
        return AbstractC1564Pa2.s0(sb.toString()).toString();
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static void n(int i, TO to, int i2, C6060nO c6060nO) {
        to.l0(Integer.valueOf(i));
        to.c(Integer.valueOf(i2), c6060nO);
    }

    public static void o(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(c2663Zp1.h() + i);
    }

    public static void p(SharedPreferences sharedPreferences, String str, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).apply();
    }

    public static float q(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static Object r(C9113zb1 c9113zb1, float f, TO to, InterfaceC1367Nd1 interfaceC1367Nd1) {
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        return interfaceC1367Nd1.getValue();
    }

    public static /* synthetic */ String s(int i) {
        if (i == 1) {
            return "OFFLINE";
        }
        if (i == 2) {
            return "BUSY";
        }
        if (i == 3) {
            return "SERVER";
        }
        if (i == 4) {
            return "REFUSED";
        }
        throw null;
    }

    public static /* synthetic */ String t(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "REFUSED" : "SERVER" : "BUSY" : "OFFLINE";
    }

    public static /* synthetic */ String u(int i) {
        return i != 1 ? i != 2 ? "null" : "CLOCK_SKEW" : "FORGED";
    }

    public static /* synthetic */ String v(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "UNREADABLE" : "NONE" : "BACKUP" : "PRIMARY";
    }
}
