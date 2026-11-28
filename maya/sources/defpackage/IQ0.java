package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class IQ0 {
    public static final C3180bt0 k = new C3180bt0(3);
    public static volatile IQ0 l;
    public final File a;
    public final AS b;
    public final M92 c;
    public final ME1 d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public final ME1 h;
    public volatile boolean i;
    public volatile boolean j;

    public IQ0(Context context) {
        this.a = new File(context.getFilesDir(), "market.json");
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.b = a;
        H30 h30 = H30.N;
        M92 b = AbstractC8066vP2.b(h30);
        this.c = b;
        this.d = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(h30);
        this.e = b2;
        this.f = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(h30);
        this.g = b3;
        this.h = new ME1(b3);
        KX2.d(a, null, 0, new GQ0(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7013rC1 a(IQ0 iq0, String str, String str2, double d, Boolean bool, Double d2, String str3, int i) {
        int i2;
        boolean z;
        boolean z2;
        String str4 = (i & 32) != 0 ? "" : str3;
        synchronized (iq0) {
            try {
                iq0.e();
                String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
                if (upperCase.length() == 0 || d <= 0.0d) {
                    return null;
                }
                Iterable iterable = (Iterable) iq0.g.getValue();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = iterable.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((C7013rC1) it.next()).b() && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i2 >= 30) {
                    return null;
                }
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = true;
                    if (d2 != null && d < d2.doubleValue()) {
                        z2 = false;
                        C7013rC1 c7013rC1 = new C7013rC1(iq0.h(), upperCase, !AbstractC2396Xa2.p(str2) ? upperCase : str2, z2, d, str4, System.currentTimeMillis(), null, false);
                        M92 m92 = iq0.g;
                        ArrayList e0 = SK.e0(c7013rC1, (Collection) m92.getValue());
                        m92.getClass();
                        m92.j(null, e0);
                        iq0.i();
                        return c7013rC1;
                    }
                }
                z2 = z;
                C7013rC1 c7013rC12 = new C7013rC1(iq0.h(), upperCase, !AbstractC2396Xa2.p(str2) ? upperCase : str2, z2, d, str4, System.currentTimeMillis(), null, false);
                M92 m922 = iq0.g;
                ArrayList e02 = SK.e0(c7013rC12, (Collection) m922.getValue());
                m922.getClass();
                m922.j(null, e02);
                iq0.i();
                return c7013rC12;
            } finally {
            }
        }
    }

    public final synchronized C8660xn0 b(String str, String str2, double d, double d2) {
        Object obj;
        C8660xn0 c8660xn0;
        try {
            e();
            String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
            if (upperCase.length() != 0 && d > 0.0d && d2 > 0.0d) {
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (TX2.b(((C8660xn0) obj).a, upperCase)) {
                        break;
                    }
                }
                C8660xn0 c8660xn02 = (C8660xn0) obj;
                if (c8660xn02 == null) {
                    c8660xn0 = new C8660xn0(upperCase, AbstractC2396Xa2.p(str2) ? upperCase : str2, d, d2, System.currentTimeMillis());
                } else {
                    double d3 = c8660xn02.c;
                    double d4 = d3 + d;
                    c8660xn0 = new C8660xn0(c8660xn02.a, c8660xn02.b, d4, ((d * d2) + (d3 * c8660xn02.d)) / d4, c8660xn02.e);
                }
                M92 m92 = this.e;
                Iterable iterable = (Iterable) m92.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!TX2.b(((C8660xn0) obj2).a, upperCase)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList e0 = SK.e0(c8660xn0, arrayList);
                m92.getClass();
                m92.j(null, e0);
                i();
                return c8660xn0;
            }
            return null;
        } finally {
        }
    }

    public final synchronized boolean c(String str, String str2, String str3) {
        e();
        String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
        if (upperCase.length() != 0 && !f(upperCase)) {
            if (((List) this.c.getValue()).size() >= 40) {
                return false;
            }
            M92 m92 = this.c;
            ArrayList e0 = SK.e0(new C4757iA2(upperCase, System.currentTimeMillis(), AbstractC2396Xa2.p(str2) ? upperCase : str2, str3), (Collection) m92.getValue());
            m92.getClass();
            m92.j(null, e0);
            i();
            return true;
        }
        return false;
    }

    public final ArrayList d() {
        e();
        Iterable iterable = (Iterable) this.g.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((C7013rC1) obj).b()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized void e() {
        if (this.i) {
            return;
        }
        this.i = true;
        g();
    }

    public final boolean f(String str) {
        e();
        Iterable iterable = (Iterable) this.c.getValue();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (AbstractC2396Xa2.o(((C4757iA2) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:3:0x0004, B:7:0x001e, B:10:0x0037, B:11:0x0048, B:13:0x004c, B:15:0x0056, B:22:0x0086, B:26:0x006b, B:30:0x008c, B:32:0x009e, B:33:0x00af, B:35:0x00b3, B:37:0x00bd, B:42:0x00d0, B:47:0x00e7, B:49:0x00fe, B:56:0x0106, B:58:0x0117, B:59:0x0129, B:61:0x012d, B:63:0x0137, B:70:0x01b4, B:74:0x014b, B:77:0x0156, B:81:0x016a, B:83:0x0176, B:85:0x0191, B:86:0x019e, B:88:0x0171, B:93:0x01b9), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [H30] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        ArrayList arrayList;
        ArrayList arrayList2;
        C7013rC1 c7013rC1;
        JSONArray jSONArray;
        C8660xn0 c8660xn0;
        C4757iA2 c4757iA2;
        C4757iA2 c4757iA22;
        try {
            C1074Ki c = T03.c(this.a, new C3071bS(1, 5));
            this.j = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            M92 m92 = this.c;
            JSONArray optJSONArray = jSONObject.optJSONArray("watchlist");
            Object obj = H30.N;
            String str2 = null;
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("symbol");
                        String str3 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
                        if (str3 == null) {
                            c4757iA22 = null;
                        } else {
                            c4757iA22 = new C4757iA2(str3, optJSONObject.optLong("addedAt"), optJSONObject.optString("name", str3), optJSONObject.optString("note"));
                        }
                        c4757iA2 = c4757iA22;
                    } else {
                        c4757iA2 = null;
                    }
                    if (c4757iA2 != null) {
                        arrayList.add(c4757iA2);
                    }
                }
            } else {
                arrayList = obj;
            }
            m92.getClass();
            m92.j(null, arrayList);
            M92 m922 = this.e;
            JSONArray optJSONArray2 = jSONObject.optJSONArray("holdings");
            if (optJSONArray2 != null) {
                C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
                arrayList2 = new ArrayList();
                C8954yy0 it2 = v2.iterator();
                while (it2.P) {
                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it2.a());
                    if (optJSONObject2 != null) {
                        String optString2 = optJSONObject2.optString("symbol");
                        if (!AbstractC2396Xa2.p(optString2)) {
                            str2 = optString2;
                        }
                        if (str2 != null) {
                            jSONArray = optJSONArray2;
                            double optDouble = optJSONObject2.optDouble("qty", 0.0d);
                            double optDouble2 = optJSONObject2.optDouble("avgPrice", 0.0d);
                            if (optDouble > 0.0d && optDouble2 > 0.0d) {
                                c8660xn0 = new C8660xn0(str2, optJSONObject2.optString("name", str2), optDouble, optDouble2, optJSONObject2.optLong("addedAt"));
                                if (c8660xn0 != null) {
                                    arrayList2.add(c8660xn0);
                                }
                                optJSONArray2 = jSONArray;
                                str2 = null;
                            }
                            c8660xn0 = null;
                            if (c8660xn0 != null) {
                            }
                            optJSONArray2 = jSONArray;
                            str2 = null;
                        }
                    }
                    jSONArray = optJSONArray2;
                    c8660xn0 = null;
                    if (c8660xn0 != null) {
                    }
                    optJSONArray2 = jSONArray;
                    str2 = null;
                }
            } else {
                arrayList2 = obj;
            }
            m922.getClass();
            m922.j(null, arrayList2);
            M92 m923 = this.g;
            JSONArray optJSONArray3 = jSONObject.optJSONArray("alerts");
            if (optJSONArray3 != null) {
                C9204zy0 v3 = BU2.v(0, optJSONArray3.length());
                obj = new ArrayList();
                C8954yy0 it3 = v3.iterator();
                while (it3.P) {
                    JSONObject optJSONObject3 = optJSONArray3.optJSONObject(it3.a());
                    if (optJSONObject3 != null) {
                        String optString3 = optJSONObject3.optString("symbol");
                        if (!(!AbstractC2396Xa2.p(optString3))) {
                            optString3 = null;
                        }
                        if (optString3 != null) {
                            double optDouble3 = optJSONObject3.optDouble("price", 0.0d);
                            if (optDouble3 > 0.0d) {
                                long optLong = optJSONObject3.optLong("id");
                                Long valueOf = Long.valueOf(optLong);
                                if (optLong <= 0) {
                                    valueOf = null;
                                }
                                c7013rC1 = new C7013rC1(valueOf != null ? valueOf.longValue() : h(), optString3, optJSONObject3.optString("name", optString3), optJSONObject3.optBoolean("above", true), optDouble3, optJSONObject3.optString("note"), optJSONObject3.optLong("createdAt"), optJSONObject3.has("firedAt") ? Long.valueOf(optJSONObject3.optLong("firedAt")) : null, optJSONObject3.optBoolean("repeat", false));
                            }
                        }
                        c7013rC1 = null;
                    } else {
                        c7013rC1 = null;
                    }
                    if (c7013rC1 != null) {
                        obj.add(c7013rC1);
                    }
                }
            }
            m923.getClass();
            m923.j(null, obj);
        } catch (Exception unused) {
        }
    }

    public final synchronized long h() {
        long currentTimeMillis;
        try {
            currentTimeMillis = System.currentTimeMillis();
            Iterable iterable = (Iterable) this.g.getValue();
            ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((C7013rC1) it.next()).a));
            }
            while (SK.t0(arrayList).contains(Long.valueOf(currentTimeMillis))) {
                currentTimeMillis++;
            }
        } catch (Throwable th) {
            throw th;
        }
        return currentTimeMillis;
    }

    public final void i() {
        KX2.d(this.b, null, 0, new HQ0(this, (List) this.c.getValue(), (List) this.e.getValue(), (List) this.g.getValue(), null), 3);
    }

    public final synchronized int j(String str) {
        int size;
        try {
            e();
            List list = (List) this.g.getValue();
            M92 m92 = this.g;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC2396Xa2.o(((C7013rC1) obj).b, AbstractC1564Pa2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            m92.getClass();
            m92.j(null, arrayList);
            size = list.size() - ((List) this.g.getValue()).size();
            if (size > 0) {
                i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return size;
    }

    public final synchronized boolean k(String str) {
        try {
            e();
            List list = (List) this.e.getValue();
            M92 m92 = this.e;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC2396Xa2.o(((C8660xn0) obj).a, AbstractC1564Pa2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            m92.getClass();
            m92.j(null, arrayList);
            if (((List) this.e.getValue()).size() == list.size()) {
                return false;
            }
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean l(String str) {
        try {
            e();
            List list = (List) this.c.getValue();
            M92 m92 = this.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC2396Xa2.o(((C4757iA2) obj).a, AbstractC1564Pa2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            m92.getClass();
            m92.j(null, arrayList);
            if (((List) this.c.getValue()).size() == list.size()) {
                return false;
            }
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
