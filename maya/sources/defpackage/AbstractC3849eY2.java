package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: eY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3849eY2 {
    public static C0918Iv a(C4691hv c4691hv, long j, InterfaceC0439Ef0 interfaceC0439Ef0) {
        String str = c4691hv.b;
        if (str.length() == 0) {
            str = (String) interfaceC0439Ef0.a();
        }
        return new C0918Iv(str, TX2.b(c4691hv.c, "duet") ? "duet" : "call", false, C6192nv.a(c4691hv.d, c4691hv.a, null, null, null, 0, 0, false, 126), j, j);
    }

    public static boolean b(AbstractC4100fY2 abstractC4100fY2, Object obj, String str) {
        Object obj2;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        if (c0918Iv == null) {
            return false;
        }
        C6192nv c6192nv = c0918Iv.d;
        if (obj == null || (obj2 = c6192nv.a) == null || obj.equals(obj2)) {
            return str.length() > 0 ? str.equals(c0918Iv.a) : !c6192nv.b();
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        ArrayList e = e(str);
        ArrayList e2 = e(str2);
        if (e.isEmpty() || e2.isEmpty()) {
            return false;
        }
        if (e.equals(e2)) {
            return true;
        }
        if (e.size() >= e2.size() ? SK.l0(e, e2.size()).equals(e2) : SK.l0(e2, e.size()).equals(e)) {
            return true;
        }
        List p = AbstractC0748He1.p(str);
        List p2 = AbstractC0748He1.p(str2);
        if (p.isEmpty() || p2.isEmpty()) {
            return false;
        }
        List list = p.size() <= p2.size() ? p : p2;
        if (p.size() <= p2.size()) {
            p = p2;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((C0540Fe1) it.next()).c.length();
        }
        if (i < 3) {
            return false;
        }
        Iterable k = TK.k(list);
        if ((k instanceof Collection) && ((Collection) k).isEmpty()) {
            return false;
        }
        C8954yy0 it2 = k.iterator();
        while (it2.P) {
            int a = it2.a();
            if (((C0540Fe1) list.get(a)).d != ((C0540Fe1) p.get(a)).d) {
                return AbstractC0748He1.h(list, p);
            }
        }
        return false;
    }

    public static C5255kA0 d(JSONObject jSONObject) {
        List list;
        JSONArray optJSONArray = jSONObject.optJSONArray("last");
        String k = AbstractC8195vw.k("job_id", jSONObject);
        double optDouble = jSONObject.optDouble("seq", 0.0d);
        int i = Double.isNaN(optDouble) ? 0 : (int) optDouble;
        String k2 = AbstractC8195vw.k("state", jSONObject);
        int optInt = jSONObject.optInt("steps", 0);
        String str = null;
        if (optJSONArray == null) {
            list = H30.N;
        } else {
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = v.iterator();
            while (((C8954yy0) it).P) {
                String optString = optJSONArray.optString(((AbstractC7704ty0) it).a());
                if (!(!AbstractC2396Xa2.p(optString))) {
                    optString = null;
                }
                if (optString != null) {
                    arrayList.add(optString);
                }
            }
            list = arrayList;
        }
        String optString2 = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
        double optDouble2 = jSONObject.optDouble("took_sec", 0.0d);
        if (Double.isNaN(optDouble2)) {
            optDouble2 = 0.0d;
        }
        boolean optBoolean = jSONObject.optBoolean("told", false);
        String optString3 = jSONObject.isNull("task") ? "" : jSONObject.optString("task");
        if (jSONObject.has("told_req") && !jSONObject.isNull("told_req")) {
            String k3 = AbstractC8195vw.k("told_req", jSONObject);
            if (k3.length() != 0) {
                str = k3;
            }
        }
        return new C5255kA0(k, i, k2, optInt, list, optString2, optDouble2, optBoolean, optString3, str);
    }

    public static ArrayList e(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
