package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.ArrayList;

/* renamed from: oy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6454oy {
    public static C0622Fz a(float f, float f2) {
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(f, f2);
        return c0622Fz;
    }

    public static C7121rd1 b(TO to) {
        C7121rd1 c7121rd1 = new C7121rd1();
        to.l0(c7121rd1);
        return c7121rd1;
    }

    public static C3419cq1 c(boolean z, C7562tO2 c7562tO2, TO to) {
        C3419cq1 g = AbstractC6217o03.g(Boolean.valueOf(z), c7562tO2);
        to.l0(g);
        return g;
    }

    public static Object d(ArrayList arrayList, int i) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String e(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String f(C9113zb1 c9113zb1, float f, TO to, int i, TO to2) {
        AbstractC8216w03.a(to, d.p(c9113zb1, f));
        return p13.g(i, to2);
    }

    public static String g(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void h(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void i(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        BT2.g(sb.toString());
        throw null;
    }

    public static /* synthetic */ String j(int i) {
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
                return "STRIKER_ON_COIN";
            case 6:
                return "BAD_SHOT";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            case 9:
                return "PHYSICS_OLDER";
            case 10:
                return "PHYSICS_NEWER";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String k(int i) {
        switch (i) {
            case 1:
                return "OK";
            case 2:
                return "EMPTY";
            case 3:
                return "TOO_LONG";
            case 4:
                return "BAD_CHARACTERS";
            case 5:
                return "NOT_FRIENDS";
            case 6:
                return "BLOCKED";
            case 7:
                return "ASK_FIRST";
            case 8:
                return "ASKED";
            case 9:
                return "DECLINED";
            case 10:
                return "ROOM_CLOSED";
            case 11:
                return "RANDOM_GROUP";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String l(int i) {
        switch (i) {
            case 1:
                return "UNINITIALIZED";
            case 2:
                return "INITIALIZED";
            case 3:
                return "GET_SURFACE";
            case 4:
                return "OPENING";
            case 5:
                return "OPENED";
            case 6:
                return "CLOSED";
            case 7:
                return "RELEASING";
            case 8:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String m(int i) {
        return i != 1 ? i != 2 ? "null" : "TOO_BIG" : "NO_PROGRESS";
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "TASK_CAP";
            case 2:
                return "DAY_LIMIT";
            case 3:
                return "WEEK_LIMIT";
            case 4:
                return "PLAN_ENDED";
            case 5:
                return "REFUSED";
            case 6:
                return "DOWN";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String o(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "COLLAPSED" : "NOT_CROSSED" : "CROSSED";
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
                return "STRIKER_ON_COIN";
            case 6:
                return "BAD_SHOT";
            case 7:
                return "BAD_HISTORY";
            case 8:
                return "RATED";
            case 9:
                return "PHYSICS_OLDER";
            case 10:
                return "PHYSICS_NEWER";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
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
                return "ILLEGAL";
            case 6:
                return "BAD_HISTORY";
            case 7:
                return "RATED";
            default:
                return "null";
        }
    }
}
