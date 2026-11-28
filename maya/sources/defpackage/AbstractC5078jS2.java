package defpackage;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: jS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5078jS2 {
    public static AbstractC5387kh0 a(EnumC2418Xg0 enumC2418Xg0, Long l, Long l2) {
        int ordinal = enumC2418Xg0.ordinal();
        if (ordinal == 0) {
            return new C2626Zg0(l2);
        }
        if (ordinal == 1) {
            return new C4886ih0(l, l2);
        }
        if (ordinal == 2) {
            return new C3132bh0(l, l2);
        }
        if (ordinal == 3) {
            return new C5136jh0(l);
        }
        throw new RuntimeException();
    }

    public static C2756aC b() {
        C0622Fz c0622Fz = new C0622Fz(1, false);
        c0622Fz.b("getmaya.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
        c0622Fz.b("*.getmaya.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
        c0622Fz.b("sync.hunterislive.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
        c0622Fz.b("ops.hunterailabs.online", "sha256/C5+lpZ7tcVwmwQIMcRtPbsQtWLABXhQzejna0wHFr8M=", "sha256/diGVwiVYbubAI3RW4hB9xU8e/CH2GnkuvVFZE8zmgzI=", "sha256/nWN7PSep5XDQdge5zK24CnCRXHr3KvzhKEGxsdqCX9E=", "sha256/fk6IOKit1ild5647BH06ujSIq5XbCgqlbYl6ANhhi88=", "sha256/brzvtCELCIZUo4sD/qPX0ccRtPsd3DY6RfmxpOU9oB4=", "sha256/s/tdAOmUzd8syaTuqfgGvFcn6DzA5Cmb+Vby1ST+U3Y=", "sha256/sCkq5UWXjg+7mKu9lMhhYF5bGLsy7VI/UNW3tccdR7w=");
        return new C2756aC(SK.t0(c0622Fz.a), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [H30] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    public static AbstractC5387kh0 c(int i, String str) {
        AbstractC5387kh0 c3382ch0;
        Object rk1;
        JSONArray optJSONArray;
        int i2;
        Object obj;
        Object obj2;
        Object obj3;
        Object rk12;
        String optString;
        int i3 = 1;
        ?? r5 = 0;
        if (200 <= i && i < 300) {
            if (!AbstractC1564Pa2.x(str, "blockReason", false) && !AbstractC1564Pa2.x(str, "finishReason", false)) {
                return null;
            }
            try {
                rk12 = new JSONObject(str);
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            boolean z = rk12 instanceof RK1;
            Object obj4 = rk12;
            if (z) {
                obj4 = null;
            }
            JSONObject jSONObject = (JSONObject) obj4;
            if (jSONObject == null) {
                return null;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("promptFeedback");
            if (optJSONObject != null && (optString = optJSONObject.optString("blockReason")) != null) {
                if (!(!AbstractC2396Xa2.p(optString))) {
                    optString = null;
                }
                if (optString != null) {
                    return new C4385gh0(optString);
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("candidates");
            JSONObject optJSONObject2 = optJSONArray2 != null ? optJSONArray2.optJSONObject(0) : null;
            if (optJSONObject2 == null) {
                return null;
            }
            String upperCase = optJSONObject2.optString("finishReason").toUpperCase(Locale.ROOT);
            if (!AbstractC5387kh0.d.contains(upperCase)) {
                return null;
            }
            JSONObject optJSONObject3 = optJSONObject2.optJSONObject("content");
            JSONArray optJSONArray3 = optJSONObject3 != null ? optJSONObject3.optJSONArray("parts") : null;
            if (optJSONArray3 != null) {
                int length = optJSONArray3.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject optJSONObject4 = optJSONArray3.optJSONObject(i4);
                    String optString2 = optJSONObject4 != null ? optJSONObject4.optString("text") : null;
                    if (optString2 == null) {
                        optString2 = "";
                    }
                    if (!AbstractC2396Xa2.p(optString2)) {
                        return null;
                    }
                }
            }
            return new C4385gh0(upperCase);
        }
        if (i == 429) {
            EE1 a = FE1.a(null, str);
            boolean x = AbstractC1564Pa2.x(str, "QuotaFailure", false);
            ?? r10 = H30.N;
            if (x) {
                try {
                    JSONObject optJSONObject5 = new JSONObject(str).optJSONObject("error");
                    rk1 = optJSONObject5 != null ? optJSONObject5.optJSONArray("details") : null;
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                boolean z2 = rk1 instanceof RK1;
                Object obj5 = rk1;
                if (z2) {
                    obj5 = null;
                }
                JSONArray jSONArray = (JSONArray) obj5;
                if (jSONArray != null) {
                    r10 = new ArrayList();
                    int length2 = jSONArray.length();
                    int i5 = 0;
                    while (i5 < length2) {
                        JSONObject optJSONObject6 = jSONArray.optJSONObject(i5);
                        if (optJSONObject6 != null && AbstractC2396Xa2.m(optJSONObject6.optString("@type"), "QuotaFailure", r5) && (optJSONArray = optJSONObject6.optJSONArray("violations")) != null) {
                            int length3 = optJSONArray.length();
                            int i6 = r5;
                            while (i6 < length3) {
                                JSONObject optJSONObject7 = optJSONArray.optJSONObject(i6);
                                if (optJSONObject7 == null) {
                                    i2 = i3;
                                } else {
                                    r10.add(new C2522Yg0(optJSONObject7.optString("quotaId"), optJSONObject7.optString("quotaMetric"), optJSONObject7.optString("description"), AbstractC2292Wa2.l(AbstractC1564Pa2.s0(optJSONObject7.optString("quotaValue")).toString())));
                                    i2 = 1;
                                }
                                i6 += i2;
                                i3 = i2;
                            }
                        }
                        int i7 = i3;
                        i5 += i7;
                        i3 = i7;
                        r5 = 0;
                    }
                }
            }
            int i8 = (r10.isEmpty() ? 1 : 0) ^ i3;
            Long l = a.a;
            if (i8 != 0) {
                if (!r10.isEmpty()) {
                    Iterator it = r10.iterator();
                    while (it.hasNext()) {
                        Long l2 = ((C2522Yg0) it.next()).d;
                        if (l2 != null && l2.longValue() == 0) {
                            c3382ch0 = new C3382ch0(429, true);
                            break;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(UK.t(r10, 10));
                for (C2522Yg0 c2522Yg0 : r10) {
                    List list = AbstractC5387kh0.b;
                    StringBuilder i9 = AbstractC1815Rl1.i(c2522Yg0.a, " ");
                    i9.append(c2522Yg0.b);
                    i9.append(" ");
                    i9.append(c2522Yg0.c);
                    arrayList.add(new C1727Qp1(d(i9.toString()), c2522Yg0));
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (((C1727Qp1) obj).N == EnumC2418Xg0.N) {
                        break;
                    }
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                if (c1727Qp1 == null) {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it3.next();
                        if (((C1727Qp1) obj2).N == EnumC2418Xg0.O) {
                            break;
                        }
                    }
                    c1727Qp1 = (C1727Qp1) obj2;
                    if (c1727Qp1 == null) {
                        Iterator it4 = arrayList.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it4.next();
                            if (((C1727Qp1) obj3).N == EnumC2418Xg0.P) {
                                break;
                            }
                        }
                        c1727Qp1 = (C1727Qp1) obj3;
                        if (c1727Qp1 == null) {
                            c1727Qp1 = (C1727Qp1) SK.K(arrayList);
                        }
                    }
                }
                EnumC2418Xg0 enumC2418Xg0 = (EnumC2418Xg0) c1727Qp1.N;
                Long l3 = ((C2522Yg0) c1727Qp1.O).d;
                if (l3 == null) {
                    C3577dT0 b = C6534pH1.b(FE1.d, str);
                    l3 = b != null ? AbstractC2292Wa2.l((String) ((C3076bT0) b.a()).get(1)) : null;
                }
                c3382ch0 = a(enumC2418Xg0, l, l3);
            } else if (a.c) {
                c3382ch0 = new C3382ch0(429, true);
            } else {
                EnumC2418Xg0 d = d(e(str));
                C3577dT0 b2 = C6534pH1.b(FE1.d, str);
                c3382ch0 = a(d, l, b2 != null ? AbstractC2292Wa2.l((String) ((C3076bT0) b2.a()).get(1)) : null);
            }
        } else {
            if (i == 401 || i == 403) {
                return new C2881ah0(i);
            }
            if (i == 400) {
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                String e = e(str);
                String lowerCase2 = e.toLowerCase(locale);
                List list2 = AbstractC5387kh0.b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it5.next(), false)) {
                            c3382ch0 = new C2881ah0(400);
                            break;
                        }
                    }
                }
                if (AbstractC1564Pa2.x(lowerCase, "thinking", false)) {
                    c3382ch0 = new C3883eh0(400, AbstractC1564Pa2.p0(160, e));
                } else {
                    if (AbstractC1564Pa2.x(lowerCase2, "model", false)) {
                        List list3 = AbstractC5387kh0.c;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it6 = list3.iterator();
                            while (it6.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase2, (String) it6.next(), false)) {
                                    c3382ch0 = new C3382ch0(400, false);
                                    break;
                                }
                            }
                        }
                    }
                    c3382ch0 = new C3883eh0(400, AbstractC1564Pa2.p0(160, e));
                }
            } else {
                if (i != 404) {
                    return (i == 408 || i == 504) ? new C4636hh0(0L, false) : i == 499 ? new C3633dh0("cancelled (499)") : i >= 500 ? new C4134fh0(i) : new C3883eh0(i, AbstractC1564Pa2.p0(160, e(str)));
                }
                c3382ch0 = new C3382ch0(404, false);
            }
        }
        return c3382ch0;
    }

    public static EnumC2418Xg0 d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return (AbstractC1564Pa2.x(lowerCase, "perday", false) || AbstractC1564Pa2.x(lowerCase, "per_day", false) || AbstractC1564Pa2.x(lowerCase, "per day", false) || AbstractC1564Pa2.x(lowerCase, "daily", false)) ? EnumC2418Xg0.N : AbstractC1564Pa2.x(lowerCase, "token", false) ? EnumC2418Xg0.O : (AbstractC1564Pa2.x(lowerCase, "perminute", false) || AbstractC1564Pa2.x(lowerCase, "per_minute", false) || AbstractC1564Pa2.x(lowerCase, "per minute", false)) ? EnumC2418Xg0.P : EnumC2418Xg0.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    public static String e(String str) {
        String rk1;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("error");
            rk1 = optJSONObject != null ? optJSONObject.optString("message") : null;
            if (rk1 == null) {
                rk1 = "";
            }
            if (AbstractC2396Xa2.p(rk1)) {
                rk1 = str;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (!(rk1 instanceof RK1)) {
            str = rk1;
        }
        return str.replace('\n', ' ');
    }

    public static void f(View view) {
        try {
            if (!C7194rv2.i0) {
                C7194rv2.i0 = true;
                if (Build.VERSION.SDK_INT < 28) {
                    C7194rv2.g0 = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    C7194rv2.h0 = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    C7194rv2.g0 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    C7194rv2.h0 = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = C7194rv2.g0;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = C7194rv2.h0;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = C7194rv2.h0;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = C7194rv2.g0;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            C7194rv2.j0 = true;
        }
    }
}
