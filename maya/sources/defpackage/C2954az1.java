package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: az1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2954az1 {
    public static final List a = Collections.singletonList("rooms4");

    public static String a(Object obj) {
        if (obj == null ? true : obj.equals(JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Number)) {
            return obj.toString();
        }
        Number number = (Number) obj;
        return number.doubleValue() == ((double) number.longValue()) ? String.valueOf(number.longValue()) : number.toString();
    }

    public static List b(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(optJSONArray.opt(((AbstractC7704ty0) it).a()));
        }
        return arrayList;
    }

    public static LY c(JSONObject jSONObject) {
        String u;
        C5756mA1 m = m(jSONObject.opt("from"));
        if ((m == null || (u = m.a) == null) && (u = u("from", jSONObject)) == null) {
            return null;
        }
        String str = u;
        if (jSONObject.has("text")) {
            return new LY(str, false, jSONObject.optString("text"), d(jSONObject.optLong("ts", 0L)), jSONObject.optLong("seq", 0L));
        }
        return null;
    }

    public static long d(long j) {
        if (j <= 0) {
            return 0L;
        }
        return j < 100000000000L ? j * 1000 : j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x020d, code lost:
    
        if (r21.equals("room.back") == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0219, code lost:
    
        r17 = a(r22.opt("seat"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0221, code lost:
    
        if (r17 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0223, code lost:
    
        r14 = new defpackage.C1451Ny1(u("room", r22), r17, r21.equals("room.away"), d(r22.optLong("claimable_at", 0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:?, code lost:
    
        return f(r21, r14, "seat");
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0215, code lost:
    
        if (r21.equals("room.away") == false) goto L169;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001d. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OS2 e(String str, JSONObject jSONObject) {
        String u;
        switch (str.hashCode()) {
            case -2097441429:
                if (str.equals("invite.incoming")) {
                    C7196rw0 h = h(jSONObject);
                    return f(str, h != null ? new C0828Hy1(h) : null, "invite/from");
                }
                return new C2699Zy1(str);
            case -1956245177:
                if (str.equals("queue.matched")) {
                    String u2 = u("room", jSONObject);
                    if (u2 == null) {
                        JSONObject optJSONObject = jSONObject.optJSONObject("room");
                        if (optJSONObject != null) {
                            String u3 = u("room", optJSONObject);
                            u2 = u3 == null ? u("id", optJSONObject) : u3;
                        } else {
                            u2 = null;
                        }
                    }
                    if (u2 != null) {
                        String u4 = u("game", jSONObject);
                        r14 = new C1140Ky1(u4 != null ? u4 : "", u2);
                    }
                    return f(str, r14, "room");
                }
                return new C2699Zy1(str);
            case -1485865486:
                if (str.equals("room.chat_answer")) {
                    return f(str, jSONObject.has("accept") ? new C1555Oy1(u("room", jSONObject), jSONObject.optBoolean("accept", false)) : null, "accept");
                }
                return new C2699Zy1(str);
            case -1334580816:
                if (str.equals("friend.added")) {
                    C4628hf0 g = g(jSONObject.optJSONObject("friend"));
                    return f(str, g != null ? new C0516Ey1(g) : null, "friend");
                }
                return new C2699Zy1(str);
            case -1276666629:
                if (str.equals("presence")) {
                    String u5 = u("id", jSONObject);
                    if (u5 != null) {
                        C2566Yr0 c2566Yr0 = NB1.O;
                        String optString = jSONObject.optString("status");
                        c2566Yr0.getClass();
                        r14 = new C1036Jy1(u5, C2566Yr0.y(optString), d(jSONObject.optLong("last_seen", 0L)));
                    }
                    return f(str, r14, "id");
                }
                return new C2699Zy1(str);
            case -1169065253:
                if (str.equals("room.chat_request")) {
                    C5756mA1 m = m(jSONObject.opt("from"));
                    if ((m == null || (u = m.a) == null) && (u = u("from", jSONObject)) == null) {
                        u = a(jSONObject.opt("seat"));
                    }
                    return f(str, u != null ? new C1763Qy1(u("room", jSONObject), u) : null, "from");
                }
                return new C2699Zy1(str);
            case -1113199583:
                break;
            case -1113190886:
                break;
            case -1112889030:
                if (str.equals("room.left")) {
                    String a2 = a(jSONObject.opt("seat"));
                    return f(str, a2 != null ? new C1867Ry1(u("room", jSONObject), a2, a(jSONObject.opt("turn")), u("reason", jSONObject)) : null, "seat");
                }
                return new C2699Zy1(str);
            case -1112650144:
                if (str.equals("room.text")) {
                    NL1 k = k(jSONObject, 3, "text");
                    return f(str, k != null ? new C1659Py1(k) : null, "room/text");
                }
                return new C2699Zy1(str);
            case -567068817:
                if (str.equals("queue.status")) {
                    String u6 = u("game", jSONObject);
                    return f(str, u6 != null ? new C1243Ly1(u6, i("waiting", jSONObject), i("online", jSONObject), i("size", jSONObject)) : null, "game");
                }
                return new C2699Zy1(str);
            case -391990000:
                if (str.equals("friend.removed")) {
                    String u7 = u("id", jSONObject);
                    return f(str, u7 != null ? new C0620Fy1(u7) : null, "id");
                }
                return new C2699Zy1(str);
            case -388133057:
                if (str.equals("friend.request")) {
                    C5756mA1 m2 = m(jSONObject.opt("from"));
                    return f(str, m2 != null ? new C0724Gy1(m2) : null, "from");
                }
                return new C2699Zy1(str);
            case -138585120:
                if (str.equals("room.moved")) {
                    String u8 = u("room", jSONObject);
                    OL1 l = l(jSONObject, null);
                    if (u8 != null && l != null) {
                        r14 = new C1971Sy1(u8, l, a(jSONObject.opt("turn")));
                    }
                    return f(str, r14, "room/seq");
                }
                return new C2699Zy1(str);
            case -134724838:
                if (str.equals("room.quick")) {
                    NL1 k2 = k(jSONObject, 2, "key");
                    return f(str, k2 != null ? new C1659Py1(k2) : null, "room/key");
                }
                return new C2699Zy1(str);
            case -134285652:
                if (str.equals("room.react")) {
                    NL1 k3 = k(jSONObject, 1, "emoji");
                    return f(str, k3 != null ? new C1659Py1(k3) : null, "room/emoji");
                }
                return new C2699Zy1(str);
            case -132914754:
                if (str.equals("room.state")) {
                    C3299cM1 q = q(jSONObject);
                    return f(str, q != null ? new C2179Uy1(q) : null, "room/game");
                }
                return new C2699Zy1(str);
            case 3209:
                if (str.equals("dm")) {
                    LY c = c(jSONObject);
                    return f(str, c != null ? new C0412Dy1(c) : null, "from/text");
                }
                return new C2699Zy1(str);
            case 141683279:
                if (str.equals("room.rolled")) {
                    String u9 = u("room", jSONObject);
                    Integer i = i("seq", jSONObject);
                    Integer i2 = i("value", jSONObject);
                    if (u9 != null && i != null && i2 != null) {
                        int intValue = i.intValue();
                        String a3 = a(jSONObject.opt("seat"));
                        r14 = new C2075Ty1(intValue, i2.intValue(), u9, a3 != null ? a3 : "");
                    }
                    return f(str, r14, "room/seq/value");
                }
                return new C2699Zy1(str);
            case 183948676:
                if (str.equals("queue.timeout")) {
                    String u10 = u("game", jSONObject);
                    if (u10 == null) {
                        u10 = "";
                    }
                    return f(str, new C1347My1(u10, i("size", jSONObject)), "");
                }
                return new C2699Zy1(str);
            case 1822554743:
                if (str.equals("invite.status")) {
                    String u11 = u("invite", jSONObject);
                    String t = t(jSONObject);
                    if (u11 != null && t != null) {
                        r14 = new C0932Iy1(u11, t, r(jSONObject));
                    }
                    return f(str, r14, "invite/status");
                }
                return new C2699Zy1(str);
            default:
                return new C2699Zy1(str);
        }
    }

    public static final OS2 f(String str, MS2 ms2, String str2) {
        return ms2 != null ? new C2387Wy1(ms2) : new C2491Xy1(AbstractC3830eU.j(str, ": ", str2));
    }

    public static C4628hf0 g(JSONObject jSONObject) {
        String u;
        if (jSONObject == null || (u = u("id", jSONObject)) == null) {
            return null;
        }
        String optString = jSONObject.optString("name");
        C2566Yr0 c2566Yr0 = NB1.O;
        String optString2 = jSONObject.optString("status");
        c2566Yr0.getClass();
        return new C4628hf0(u, optString, C2566Yr0.y(optString2), d(jSONObject.optLong("last_seen", 0L)));
    }

    public static C7196rw0 h(JSONObject jSONObject) {
        C5756mA1 m;
        String str;
        int intValue;
        String u = u("invite", jSONObject);
        if (u == null || (m = m(jSONObject.opt("from"))) == null) {
            return null;
        }
        String optString = jSONObject.optString("game");
        JSONObject optJSONObject = jSONObject.optJSONObject("options");
        if (optJSONObject == null || (str = optJSONObject.toString()) == null) {
            str = "{}";
        }
        String str2 = str;
        int l = BU2.l(jSONObject.optInt("expires_in", 120), 0, 120);
        String u2 = u("room", jSONObject);
        Integer i = i("size", jSONObject);
        return new C7196rw0(u, m, optString, str2, l, u2, (i == null || 2 > (intValue = i.intValue()) || intValue >= 5) ? null : i);
    }

    public static Integer i(String str, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        if (opt instanceof Number) {
            return Integer.valueOf(((Number) opt).intValue());
        }
        if (opt instanceof String) {
            return AbstractC2292Wa2.k(10, (String) opt);
        }
        return null;
    }

    public static JSONObject j(String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONObject();
        }
        return (JSONObject) rk1;
    }

    public static NL1 k(JSONObject jSONObject, int i, String str) {
        String str2;
        String str3;
        String u = u("room", jSONObject);
        if (u == null || !jSONObject.has(str)) {
            return null;
        }
        C5756mA1 m = m(jSONObject.opt("from"));
        if (m == null || (str3 = m.a) == null) {
            String u2 = u("from", jSONObject);
            if (u2 == null && (u2 = a(jSONObject.opt("seat"))) == null && (u2 = u("by", jSONObject)) == null) {
                u2 = "";
            }
            str2 = u2;
        } else {
            str2 = str3;
        }
        return new NL1(i, d(jSONObject.optLong("ts", 0L)), u, str2, jSONObject.optString(str));
    }

    public static OL1 l(JSONObject jSONObject, Integer num) {
        int intValue;
        String jSONObject2;
        Object opt = jSONObject.opt("move");
        Integer i = i("seq", jSONObject);
        C0740Hc1 c0740Hc1 = null;
        if (i == null) {
            if (num != null) {
                intValue = num.intValue();
            }
            return null;
        }
        intValue = i.intValue();
        int i2 = intValue;
        if (i2 <= 0) {
            return null;
        }
        if (opt instanceof JSONObject) {
            jSONObject2 = opt.toString();
        } else {
            if (!(opt instanceof String)) {
                if (opt == null && num != null) {
                    jSONObject2 = jSONObject.toString();
                }
                return null;
            }
            jSONObject2 = new JSONObject().put("raw", opt).toString();
        }
        String str = jSONObject2;
        String a2 = a(jSONObject.opt("seat"));
        if (a2 == null) {
            a2 = "";
        }
        String str2 = a2;
        String optString = jSONObject.optString("hash");
        boolean optBoolean = jSONObject.optBoolean("by_maya", false);
        JSONObject optJSONObject = jSONObject.optJSONObject("end");
        if (optJSONObject != null) {
            String optString2 = optJSONObject.optString("reason");
            if (optString2.length() <= 0) {
                optString2 = null;
            }
            if (optString2 != null) {
                c0740Hc1 = new C0740Hc1(a(optJSONObject.opt("winner")), optString2);
            }
        }
        return new OL1(i2, c0740Hc1, str2, str, optString, null, optBoolean);
    }

    public static C5756mA1 m(Object obj) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String u = u("id", jSONObject);
            if (u != null) {
                return new C5756mA1(u, jSONObject.optString("name"));
            }
            return null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        if (!(!AbstractC2396Xa2.p((String) obj))) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            return new C5756mA1(str, "");
        }
        return null;
    }

    public static String n(int i, String str, int i2) {
        String str2;
        if (str.equals("carrom")) {
            Set set = AbstractC5003jA.a;
            str2 = new JSONObject().put("physics", 1).toString();
        } else {
            str2 = "{}";
        }
        C1727Qp1 c1727Qp1 = new C1727Qp1("game", str);
        C1727Qp1 c1727Qp12 = new C1727Qp1("options", j(str2));
        Integer valueOf = Integer.valueOf(i2);
        if (i2 == 2) {
            valueOf = null;
        }
        return p("queue.join", i, c1727Qp1, c1727Qp12, new C1727Qp1("size", valueOf));
    }

    public static String o(int i) {
        return p("queue.leave", i, new C1727Qp1[0]);
    }

    public static String p(String str, int i, C1727Qp1... c1727Qp1Arr) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("t", str);
        jSONObject.put("id", i);
        for (C1727Qp1 c1727Qp1 : c1727Qp1Arr) {
            String str2 = (String) c1727Qp1.N;
            Object obj = c1727Qp1.O;
            if (obj != null) {
                jSONObject.put(str2, obj);
            }
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b8  */
    /* JADX WARN: Type inference failed for: r15v7, types: [zy0, xy0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3299cM1 q(JSONObject jSONObject) {
        int i;
        int i2;
        JSONObject optJSONObject;
        String str;
        ZL1 zl1;
        JSONArray optJSONArray;
        JSONObject optJSONObject2;
        List list;
        C1427Ns1 c1427Ns1;
        JSONObject optJSONObject3;
        String a2;
        Iterator it;
        Object obj;
        String optString;
        String str2;
        Iterator it2;
        ZL1 zl12;
        Set set;
        Iterator it3;
        int intValue;
        C1427Ns1 c1427Ns12;
        String u;
        RL1 rl1;
        String u2 = u("room", jSONObject);
        if (u2 == null && (u2 = u("id", jSONObject)) == null) {
            return null;
        }
        String str3 = u2;
        String u3 = u("game", jSONObject);
        if (u3 == null) {
            return null;
        }
        List b = b("players", jSONObject);
        ArrayList arrayList = new ArrayList();
        Iterator it4 = b.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            JSONObject jSONObject2 = next instanceof JSONObject ? (JSONObject) next : null;
            if (jSONObject2 == null || (u = u("id", jSONObject2)) == null) {
                rl1 = null;
            } else {
                String optString2 = jSONObject2.optString("name");
                String a3 = a(jSONObject2.opt("seat"));
                rl1 = new RL1(u, optString2, a3 != null ? a3 : "");
            }
            if (rl1 != null) {
                arrayList.add(rl1);
            }
        }
        List b2 = b("moves", jSONObject);
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        for (Object obj2 : b2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                TK.s();
                throw null;
            }
            OL1 l = obj2 instanceof JSONObject ? l((JSONObject) obj2, Integer.valueOf(i4)) : null;
            if (l != null) {
                arrayList2.add(l);
            }
            i3 = i4;
        }
        List k0 = SK.k0(arrayList2, new C8403wl1(9));
        Integer i5 = i("seq", jSONObject);
        if (i5 != null) {
            i2 = i5.intValue();
        } else {
            OL1 ol1 = (OL1) SK.T(k0);
            if (ol1 == null) {
                i = 0;
                optJSONObject = jSONObject.optJSONObject("result");
                if (optJSONObject == null) {
                    str = "";
                    zl1 = new ZL1(i("seq", optJSONObject), a(optJSONObject.opt("winner")), optJSONObject.optString("reason"), a(optJSONObject.opt("by")));
                } else {
                    str = "";
                    zl1 = null;
                }
                optJSONArray = jSONObject.optJSONArray("away");
                optJSONObject2 = jSONObject.optJSONObject("roll");
                if (optJSONObject2 == null) {
                    Integer i6 = i("seq", optJSONObject2);
                    Integer i7 = i("value", optJSONObject2);
                    if (i6 == null || i6.intValue() <= 0 || i7 == null) {
                        list = k0;
                    } else {
                        list = k0;
                        if (new C8704xy0(1, 6, 1).e(i7.intValue())) {
                            int intValue2 = i6.intValue();
                            String a4 = a(optJSONObject2.opt("seat"));
                            if (a4 == null) {
                                a4 = str;
                            }
                            c1427Ns12 = new C1427Ns1(intValue2, a4, i7.intValue());
                            c1427Ns1 = c1427Ns12;
                        }
                    }
                    c1427Ns12 = null;
                    c1427Ns1 = c1427Ns12;
                } else {
                    list = k0;
                    c1427Ns1 = null;
                }
                optJSONObject3 = jSONObject.optJSONObject("options");
                if (optJSONObject3 != null || (r8 = optJSONObject3.toString()) == null) {
                    String str4 = "{}";
                }
                a2 = a(jSONObject.opt("turn"));
                if (a2 == null) {
                    a2 = str;
                }
                C3180bt0 c3180bt0 = EnumC3550dM1.O;
                String optString3 = jSONObject.optString("status");
                c3180bt0.getClass();
                it = EnumC3550dM1.U.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (TX2.b(((EnumC3550dM1) obj).N, optString3)) {
                        break;
                    }
                }
                EnumC3550dM1 enumC3550dM1 = (EnumC3550dM1) obj;
                EnumC3550dM1 enumC3550dM12 = enumC3550dM1 != null ? EnumC3550dM1.R : enumC3550dM1;
                String a5 = a(jSONObject.opt("result"));
                optString = jSONObject.optString("reason");
                if (optString.length() == 0) {
                    optString = null;
                }
                if (optString == null) {
                    if (zl1 == null || (optString = zl1.b) == null) {
                        str2 = null;
                        boolean optBoolean = jSONObject.optBoolean("chat_open", false);
                        String a6 = a(jSONObject.opt("draw_offer"));
                        List b3 = b("rematch", jSONObject);
                        ArrayList arrayList3 = new ArrayList();
                        it2 = b3.iterator();
                        while (it2.hasNext()) {
                            Iterator it5 = it2;
                            String a7 = a(it2.next());
                            if (a7 != null) {
                                arrayList3.add(a7);
                            }
                            it2 = it5;
                        }
                        Set t0 = SK.t0(arrayList3);
                        String u4 = u("next_room", jSONObject);
                        String a8 = a(jSONObject.opt("chat_request"));
                        if (optJSONArray != null) {
                            C9204zy0 v = BU2.v(0, optJSONArray.length());
                            ArrayList arrayList4 = new ArrayList();
                            C8954yy0 it6 = v.iterator();
                            zl12 = zl1;
                            while (it6.P) {
                                String a9 = a(optJSONArray.opt(it6.a()));
                                if (a9 != null) {
                                    arrayList4.add(a9);
                                }
                            }
                            set = SK.t0(arrayList4);
                        } else {
                            zl12 = zl1;
                            set = M30.N;
                        }
                        boolean z = optJSONArray != null;
                        Integer i8 = i("size", jSONObject);
                        Integer num = (i8 != null || 1 > (intValue = i8.intValue()) || intValue >= 9) ? null : i8;
                        String a10 = a(jSONObject.opt("host"));
                        List b4 = b("left", jSONObject);
                        ArrayList arrayList5 = new ArrayList();
                        it3 = b4.iterator();
                        while (it3.hasNext()) {
                            String a11 = a(it3.next());
                            if (a11 != null) {
                                arrayList5.add(a11);
                            }
                        }
                        return new C3299cM1(str3, u3, arrayList, str4, a2, i, list, enumC3550dM12, a5, str2, optBoolean, set, c1427Ns1 != null ? Integer.valueOf(c1427Ns1.c) : null, 1, zl12, a6, t0, u4, a8, z, I30.N, num, a10, SK.t0(arrayList5), c1427Ns1);
                    }
                    if (optString.length() == 0) {
                        optString = null;
                    }
                }
                str2 = optString;
                boolean optBoolean2 = jSONObject.optBoolean("chat_open", false);
                String a62 = a(jSONObject.opt("draw_offer"));
                List b32 = b("rematch", jSONObject);
                ArrayList arrayList32 = new ArrayList();
                it2 = b32.iterator();
                while (it2.hasNext()) {
                }
                Set t02 = SK.t0(arrayList32);
                String u42 = u("next_room", jSONObject);
                String a82 = a(jSONObject.opt("chat_request"));
                if (optJSONArray != null) {
                }
                if (optJSONArray != null) {
                }
                Integer i82 = i("size", jSONObject);
                if (i82 != null) {
                }
                String a102 = a(jSONObject.opt("host"));
                List b42 = b("left", jSONObject);
                ArrayList arrayList52 = new ArrayList();
                it3 = b42.iterator();
                while (it3.hasNext()) {
                }
                return new C3299cM1(str3, u3, arrayList, str4, a2, i, list, enumC3550dM12, a5, str2, optBoolean2, set, c1427Ns1 != null ? Integer.valueOf(c1427Ns1.c) : null, 1, zl12, a62, t02, u42, a82, z, I30.N, num, a102, SK.t0(arrayList52), c1427Ns1);
            }
            i2 = ol1.a;
        }
        i = i2;
        optJSONObject = jSONObject.optJSONObject("result");
        if (optJSONObject == null) {
        }
        optJSONArray = jSONObject.optJSONArray("away");
        optJSONObject2 = jSONObject.optJSONObject("roll");
        if (optJSONObject2 == null) {
        }
        optJSONObject3 = jSONObject.optJSONObject("options");
        if (optJSONObject3 != null) {
        }
        String str42 = "{}";
        a2 = a(jSONObject.opt("turn"));
        if (a2 == null) {
        }
        C3180bt0 c3180bt02 = EnumC3550dM1.O;
        String optString32 = jSONObject.optString("status");
        c3180bt02.getClass();
        it = EnumC3550dM1.U.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        EnumC3550dM1 enumC3550dM13 = (EnumC3550dM1) obj;
        if (enumC3550dM13 != null) {
        }
        String a52 = a(jSONObject.opt("result"));
        optString = jSONObject.optString("reason");
        if (optString.length() == 0) {
        }
        if (optString == null) {
        }
        str2 = optString;
        boolean optBoolean22 = jSONObject.optBoolean("chat_open", false);
        String a622 = a(jSONObject.opt("draw_offer"));
        List b322 = b("rematch", jSONObject);
        ArrayList arrayList322 = new ArrayList();
        it2 = b322.iterator();
        while (it2.hasNext()) {
        }
        Set t022 = SK.t0(arrayList322);
        String u422 = u("next_room", jSONObject);
        String a822 = a(jSONObject.opt("chat_request"));
        if (optJSONArray != null) {
        }
        if (optJSONArray != null) {
        }
        Integer i822 = i("size", jSONObject);
        if (i822 != null) {
        }
        String a1022 = a(jSONObject.opt("host"));
        List b422 = b("left", jSONObject);
        ArrayList arrayList522 = new ArrayList();
        it3 = b422.iterator();
        while (it3.hasNext()) {
        }
        return new C3299cM1(str3, u3, arrayList, str42, a2, i, list, enumC3550dM12, a52, str2, optBoolean22, set, c1427Ns1 != null ? Integer.valueOf(c1427Ns1.c) : null, 1, zl12, a622, t022, u422, a822, z, I30.N, num, a1022, SK.t0(arrayList522), c1427Ns1);
    }

    public static String r(JSONObject jSONObject) {
        String u;
        String u2 = u("room", jSONObject);
        if (u2 != null) {
            return u2;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("room");
        if (optJSONObject != null) {
            String u3 = u("room", optJSONObject);
            if (u3 == null) {
                u3 = u("id", optJSONObject);
            }
            if (u3 != null) {
                return u3;
            }
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("status");
        if (optJSONObject2 == null) {
            return null;
        }
        String u4 = u("room", optJSONObject2);
        if (u4 != null) {
            return u4;
        }
        Iterator<String> keys = optJSONObject2.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject3 = optJSONObject2.optJSONObject(keys.next());
            if (optJSONObject3 != null && (u = u("room", optJSONObject3)) != null) {
                return u;
            }
        }
        return null;
    }

    public static final Map s(String str, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return I30.N;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Integer i = i(next, optJSONObject);
            if (i != null) {
                int intValue = i.intValue();
                if (intValue < 0) {
                    intValue = 0;
                }
                hashMap.put(next, Integer.valueOf(intValue));
            }
        }
        return hashMap;
    }

    public static String t(JSONObject jSONObject) {
        Object opt = jSONObject.opt("status");
        if (opt == null) {
            return null;
        }
        if (opt instanceof String) {
            if (((String) opt).length() <= 0) {
                opt = null;
            }
            return (String) opt;
        }
        if (!(opt instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) opt;
        String optString = jSONObject2.optString("name");
        return optString.length() == 0 ? (String) XT1.g(XT1.d(jSONObject2.keys())) : optString;
    }

    public static String u(String str, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        if ((opt instanceof String) && (!AbstractC2396Xa2.p((CharSequence) opt))) {
            return (String) opt;
        }
        return null;
    }

    public static String v(String str, int i, String str2, C1727Qp1... c1727Qp1Arr) {
        C0622Fz c0622Fz = new C0622Fz(3);
        C1727Qp1 c1727Qp1 = new C1727Qp1("to", str2);
        ArrayList arrayList = c0622Fz.a;
        arrayList.add(c1727Qp1);
        arrayList.add(new C1727Qp1("player", str2));
        c0622Fz.c(c1727Qp1Arr);
        return p(str, i, (C1727Qp1[]) arrayList.toArray(new C1727Qp1[arrayList.size()]));
    }
}
