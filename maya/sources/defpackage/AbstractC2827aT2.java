package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: aT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2827aT2 {
    public static final boolean a(OA1 oa1) {
        return !oa1.h && oa1.d;
    }

    public static final boolean b(OA1 oa1) {
        return (oa1.b() || !oa1.h || oa1.d) ? false : true;
    }

    public static final boolean c(OA1 oa1) {
        return oa1.h && !oa1.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r5 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context) {
        String str = null;
        String g = AbstractC8195vw.g(context, "maya_guardian_models", 0, "chosen_model", null);
        if (g != null) {
            if (!(!AbstractC2396Xa2.p(g))) {
                g = null;
            }
        }
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        String m = C2172Uw2.m();
        if (m != null && (m.equals("rdn2b6s") || m.equals("ecapa6s") || m.equals("mvid1"))) {
            str = m;
        }
        g = str == null ? "rdn2b6s" : str;
        return (g.equals("ecapa6s") || g.equals("mvid1")) ? "rdn2b6s" : g;
    }

    public static C2392Wz2 e(JSONObject jSONObject) {
        C2566Yr0 c2566Yr0 = EnumC2288Vz2.O;
        String optString = jSONObject.optString("kind");
        c2566Yr0.getClass();
        EnumC2288Vz2 z = C2566Yr0.z(optString);
        if (z == null) {
            return null;
        }
        long optLong = jSONObject.optLong("id", 0L);
        if (optLong <= 0) {
            return null;
        }
        return new C2392Wz2(optLong, z, jSONObject.optString("what"), jSONObject.optString("needle"), jSONObject.optString("app"), jSONObject.optString("say"), jSONObject.optLong("createdAt", 0L), jSONObject.optLong("expiresAt", Long.MAX_VALUE), jSONObject.optBoolean("once", true), jSONObject.optLong("firedAt", 0L));
    }

    public static final boolean f(OA1 oa1, long j) {
        long j2 = oa1.c;
        float e = C7891ui1.e(j2);
        float f = C7891ui1.f(j2);
        return e < 0.0f || e > ((float) ((int) (j >> 32))) || f < 0.0f || f > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean g(OA1 oa1, long j, long j2) {
        if (!AbstractC5333kT2.j(oa1.i, 1)) {
            return f(oa1, j);
        }
        long j3 = oa1.c;
        float e = C7891ui1.e(j3);
        float f = C7891ui1.f(j3);
        return e < (-C5716m02.d(j2)) || e > C5716m02.d(j2) + ((float) ((int) (j >> 32))) || f < (-C5716m02.b(j2)) || f > C5716m02.b(j2) + ((float) ((int) (j & 4294967295L)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static List h(String str) {
        ?? rk1;
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("watches");
            C9204zy0 v = BU2.v(0, jSONArray.length());
            rk1 = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                C2392Wz2 e = e(jSONArray.getJSONObject(it.a()));
                if (e != null) {
                    rk1.add(e);
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = rk1 instanceof RK1;
        List list = rk1;
        if (z) {
            list = null;
        }
        return list;
    }

    public static final long i(OA1 oa1, boolean z) {
        long h = C7891ui1.h(oa1.c, oa1.g);
        if (z || !oa1.b()) {
            return h;
        }
        return 0L;
    }

    public static final void j(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255));
    }
}
