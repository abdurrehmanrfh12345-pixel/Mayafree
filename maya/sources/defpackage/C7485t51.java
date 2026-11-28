package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: t51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7485t51 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ JSONObject S;
    public final /* synthetic */ C51 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7485t51(JSONObject jSONObject, C51 c51, CS cs) {
        super(2, cs);
        this.S = jSONObject;
        this.T = c51;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7485t51) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7485t51(this.S, this.T, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01f8, code lost:
    
        if ((r14 instanceof defpackage.C2730a51) == false) goto L127;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:84:0x022d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0212  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2;
        Boolean bool;
        String str;
        W41 w41;
        W41 w412;
        Object d;
        Object f;
        Object i;
        Object e;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 != 0) {
            if (i2 == 1) {
                LX2.c(obj);
                i = obj;
                return (JSONObject) i;
            }
            if (i2 == 2) {
                LX2.c(obj);
                d = obj;
                return (JSONObject) d;
            }
            if (i2 == 3) {
                LX2.c(obj);
                f = obj;
                return (JSONObject) f;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            e = obj;
            return (JSONObject) e;
        }
        LX2.c(obj);
        JSONObject jSONObject = this.S;
        String k = jSONObject.has("value") ? AbstractC8195vw.k("value", jSONObject) : null;
        List list = AbstractC6236o51.a;
        String optString = jSONObject.optString("action");
        String optString2 = jSONObject.optString("key");
        List list2 = C51.e;
        int e2 = CP0.e(UK.t(list2, 10));
        if (e2 < 16) {
            e2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e2);
        for (Object obj3 : list2) {
            linkedHashMap.put(obj3, jSONObject.optString((String) obj3));
        }
        Iterator it = C51.f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (jSONObject.has((String) obj2)) {
                break;
            }
        }
        String str2 = (String) obj2;
        if (str2 != null) {
            List list3 = AbstractC6236o51.a;
            bool = AbstractC6236o51.h(jSONObject.optString(str2));
        } else {
            bool = null;
        }
        if (k == null) {
            k = bool != null ? bool.booleanValue() ? "on" : "off" : null;
        }
        Iterator it2 = TK.m("page", "section", "screen").iterator();
        while (true) {
            if (!it2.hasNext()) {
                str = null;
                break;
            }
            String str3 = (String) linkedHashMap.get((String) it2.next());
            if (str3 == null || (str = AbstractC1564Pa2.s0(str3).toString()) == null || str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                break;
            }
        }
        if (str == null) {
            str = "";
        }
        String obj4 = AbstractC1564Pa2.s0(optString2).toString();
        if (obj4.length() == 0) {
            String str4 = (String) linkedHashMap.get("setting");
            obj4 = str4 != null ? AbstractC1564Pa2.s0(str4).toString() : null;
            if (obj4 == null) {
                obj4 = "";
            }
        }
        if (obj4.length() == 0) {
            String str5 = (String) linkedHashMap.get("name");
            obj4 = str5 != null ? AbstractC1564Pa2.s0(str5).toString() : null;
            if (obj4 == null) {
                obj4 = "";
            }
        }
        String c = AbstractC6236o51.c(optString);
        if (AbstractC6236o51.g.contains(c)) {
            w41 = new W41("list", obj4, k);
        } else if (AbstractC6236o51.h.contains(c)) {
            if (obj4.length() != 0) {
                str = obj4;
            }
            w41 = new W41("get", str, k);
        } else if (AbstractC6236o51.i.contains(c)) {
            if (obj4.length() != 0) {
                str = obj4;
            }
            w41 = new W41("set", str, k);
        } else if (AbstractC6236o51.j.contains(c)) {
            if (obj4.length() != 0) {
                str = obj4;
            }
            if (str.length() == 0) {
                str = k != null ? k : "";
            }
            w41 = new W41("open", str, k);
        } else if (c.length() != 0) {
            C4234g51 a = AbstractC6236o51.a(c);
            if (a != null) {
                X41 x41 = X41.b;
                U03 u03 = a.e;
                if (!TX2.b(u03, x41)) {
                }
                if (a != null || k == null) {
                    if (a == null) {
                        w412 = new W41("get", a.a, null);
                    } else if (AbstractC6236o51.b(c) != null) {
                        w412 = new W41("open", c, null);
                    } else {
                        w41 = new W41(c, obj4, k);
                    }
                    w41 = w412;
                } else {
                    w41 = new W41("set", a.a, k);
                }
            }
            a = null;
            if (a != null) {
            }
            if (a == null) {
            }
            w41 = w412;
        } else if (obj4.length() <= 0 || k == null) {
            w412 = obj4.length() > 0 ? new W41("get", obj4, null) : str.length() > 0 ? new W41("open", str, null) : new W41("list", "", null);
            w41 = w412;
        } else {
            w41 = new W41("set", obj4, k);
        }
        String str6 = w41.a;
        int hashCode = str6.hashCode();
        C51 c51 = this.T;
        String str7 = w41.b;
        switch (hashCode) {
            case 102230:
                if (str6.equals("get")) {
                    this.R = 2;
                    d = C51.d(c51, str7, this);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) d;
                }
                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC2396Xa2.p("needs_input")) {
                    return s;
                }
                s.put("_reason", "needs_input");
                return s;
            case 113762:
                if (str6.equals("set")) {
                    this.R = 3;
                    f = C51.f(c51, str7, w41.c, this);
                    if (f == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) f;
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC2396Xa2.p("needs_input")) {
                }
                break;
            case 3322014:
                if (str6.equals("list")) {
                    this.R = 1;
                    i = c51.i(this);
                    if (i == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) i;
                }
                JSONObject s22 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC2396Xa2.p("needs_input")) {
                }
                break;
            case 3417674:
                if (str6.equals("open")) {
                    this.R = 4;
                    e = C51.e(c51, str7, this);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) e;
                }
                JSONObject s222 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC2396Xa2.p("needs_input")) {
                }
                break;
            default:
                JSONObject s2222 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC2396Xa2.p("needs_input")) {
                }
                break;
        }
    }
}
