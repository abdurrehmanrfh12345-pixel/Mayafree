package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Gi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659Gi0 {
    public final C8890yi0 a;
    public final String b;

    public C0659Gi0(C8890yi0 c8890yi0, String str) {
        this.a = c8890yi0;
        this.b = str;
    }

    public static JSONArray a(C0659Gi0 c0659Gi0, String str, String str2) {
        c0659Gi0.getClass();
        return new JSONArray(b(c0659Gi0.a.c(str, "application/vnd.github+json"), str2));
    }

    public static String b(AbstractC5391ki0 abstractC5391ki0, String str) {
        if (abstractC5391ki0 instanceof C5140ji0) {
            return ((C5140ji0) abstractC5391ki0).a;
        }
        throw new C0763Hi0(c(abstractC5391ki0, str));
    }

    public static String c(AbstractC5391ki0 abstractC5391ki0, String str) {
        if (abstractC5391ki0 instanceof C4890ii0) {
            return C3841eW2.j(str, 1, 0, null, null, null, 124);
        }
        if (abstractC5391ki0 instanceof C4640hi0) {
            C4640hi0 c4640hi0 = (C4640hi0) abstractC5391ki0;
            return C3841eW2.j(str, C3841eW2.m(c4640hi0.b, c4640hi0.a, c4640hi0.c), c4640hi0.a, c4640hi0.b, c4640hi0.d, c4640hi0.e, 64);
        }
        if (abstractC5391ki0 instanceof C5140ji0) {
            return "";
        }
        throw new RuntimeException();
    }

    public static JSONObject d(C0659Gi0 c0659Gi0, String str, String str2) {
        c0659Gi0.getClass();
        return new JSONObject(b(c0659Gi0.a.c(str, "application/vnd.github+json"), str2));
    }

    public static JSONObject e(C0659Gi0 c0659Gi0, String str) {
        Object rk1;
        AbstractC5391ki0 c = c0659Gi0.a.c(str, "application/vnd.github+json");
        if (c instanceof C5140ji0) {
            try {
                rk1 = new JSONObject(((C5140ji0) c).a);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
        }
        if ((c instanceof C4640hi0) && ((C4640hi0) c).a == 404) {
            return null;
        }
        throw new C0763Hi0(c(c, "wo file"));
    }

    public static String g(C0659Gi0 c0659Gi0, JSONObject jSONObject) {
        c0659Gi0.getClass();
        C5744m71 c5744m71 = C8890yi0.b;
        return q13.y(jSONObject.optString("repo"), c0659Gi0.b);
    }

    public static String h(C0659Gi0 c0659Gi0, String str, String str2) {
        return b(c0659Gi0.a.c(str, "application/vnd.github.raw"), str2);
    }

    public final JSONObject f(String str, String str2, JSONObject jSONObject) {
        return new JSONObject(b(this.a.g("POST", str, jSONObject.toString()), str2));
    }
}
