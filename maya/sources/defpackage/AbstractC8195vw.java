package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: vw */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC8195vw {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};

    public static JSONObject A(String str, String str2, String str3, String str4) {
        return new JSONObject().put(str, str2).put(str3, str4);
    }

    public static /* synthetic */ String B(int i) {
        if (i == 1) {
            return "MISSING";
        }
        if (i == 2) {
            return "TOO_OLD";
        }
        if (i == 3) {
            return "INCOMPLETE";
        }
        throw null;
    }

    public static /* synthetic */ int C(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] D(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "answer";
        }
        if (i == 2) {
            return "silent";
        }
        if (i == 3) {
            return "llm";
        }
        throw null;
    }

    public static C5744m71 c(C5744m71 c5744m71, String str) {
        return AbstractC7583tU.d(c5744m71 + str);
    }

    public static C0868Ii1 d(C0764Hi1 c0764Hi1, long j, TimeUnit timeUnit, C0764Hi1 c0764Hi12) {
        c0764Hi1.d(j, timeUnit);
        return new C0868Ii1(c0764Hi12);
    }

    public static SharedPreferences.Editor e(int i, Context context, String str) {
        return context.getApplicationContext().getSharedPreferences(str, i).edit();
    }

    public static String f(int i, String str) {
        return i + str;
    }

    public static String g(Context context, String str, int i, String str2, String str3) {
        return context.getApplicationContext().getSharedPreferences(str, i).getString(str2, str3);
    }

    public static String h(String str, int i) {
        return AbstractC1564Pa2.p0(i, AbstractC1564Pa2.s0(str).toString());
    }

    public static String i(String str, int i, String str2, String str3, String str4) {
        return str + i + str2 + str3 + str4;
    }

    public static String j(String str, String str2, String str3, int i, String str4) {
        return str + str2 + str3 + i + str4;
    }

    public static String k(String str, JSONObject jSONObject) {
        return AbstractC1564Pa2.s0(jSONObject.optString(str)).toString();
    }

    public static StringBuilder l(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder m(String str, long j, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static List p(String str, int i, String str2) {
        return new C6534pH1(str).h(i, str2);
    }

    public static JSONObject q(String str, String str2) {
        return new JSONObject().put(str, str2);
    }

    public static JSONObject r(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        jSONObject.put(str3, str4);
        return jSONObject;
    }

    public static JSONObject s(String str, String str2, String str3, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, z);
        jSONObject.put(str2, str3);
        return jSONObject;
    }

    public static void t(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void u(String str, int i, String str2) {
        W5.c(str + i + str2);
    }

    public static void v(String str, String str2, String str3) {
        W5.c(str + str2 + str3);
    }

    public static void w(String str, ArrayList arrayList) {
        arrayList.add(AbstractC1564Pa2.s0(str).toString());
    }

    public static void x(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void y(StringBuilder sb, String str) {
        sb.append(str);
        W5.c(sb.toString());
    }

    public static void z(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        W5.c(sb.toString());
    }
}
