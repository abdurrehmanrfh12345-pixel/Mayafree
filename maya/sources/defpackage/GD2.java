package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GD2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ HD2 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GD2(String str, HD2 hd2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = hd2;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GD2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GD2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object obj2;
        boolean z;
        Object rk12;
        Object rk13;
        M90 m90;
        LX2.c(obj);
        String str = this.R;
        Object obj3 = null;
        switch (str.hashCode()) {
            case -2028368319:
                if (str.equals("list_procedures")) {
                    List b = DC1.f.o(this.S.a).b();
                    return b.isEmpty() ? AbstractC8195vw.s("success", "message", "Abhi koi tarika seekha nahi hai. Jab ek hi tarah ka kaam kai baar successfully ho jayega, tab main use yaad rakh lungi.", true) : AbstractC8195vw.s("success", "message", "Ye tarike seekhe hain:\n".concat(SK.R(b, "\n", null, null, C4514hC2.b0, 30)), true);
                }
                break;
            case -1113567336:
                if (str.equals("read_page")) {
                    HD2 hd2 = this.S;
                    String optString = this.T.optString("name");
                    SimpleDateFormat simpleDateFormat = HD2.c;
                    hd2.getClass();
                    ED2.Q.getClass();
                    Iterator it = ED2.a0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (AbstractC2396Xa2.o(((ED2) next).N, AbstractC1564Pa2.s0(optString).toString())) {
                                obj3 = next;
                            }
                        }
                    }
                    ED2 ed2 = (ED2) obj3;
                    if (ed2 == null) {
                        ED2.Q.getClass();
                        JSONObject s = AbstractC8195vw.s("success", "message", AT0.i("'", optString, "' naam ka koi page nahi hai. Ye hain: ", SK.R(ED2.a0, ", ", null, null, C4514hC2.X, 30), "."), false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s;
                        }
                        s.put("_reason", "not_found");
                        return s;
                    }
                    String obj4 = AbstractC1564Pa2.s0(C4526hF2.W.n(hd2.a).J(ed2)).toString();
                    int length = obj4.length();
                    String str2 = ed2.N;
                    if (length != 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("[", str2, "]\n", obj4), true);
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' page abhi khaali hai — itna data jama nahi hua ki kuch likha ja sake. Jo yaad hai usi se kaam chalao."), false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s2;
                    }
                    s2.put("_reason", "nothing_to_do");
                    return s2;
                }
                break;
            case 106127174:
                if (str.equals("recall_episodes")) {
                    HD2 hd22 = this.S;
                    String optString2 = this.T.optString("query");
                    Integer k = AbstractC2292Wa2.k(10, this.T.optString("days"));
                    int intValue = k != null ? k.intValue() : 7;
                    SimpleDateFormat simpleDateFormat2 = HD2.c;
                    hd22.getClass();
                    long currentTimeMillis = System.currentTimeMillis() - (BU2.l(intValue, 1, 365) * 86400000);
                    try {
                        rk1 = C5735m50.h.E(hd22.a).i();
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj5 = H30.N;
                    if (rk1 instanceof RK1) {
                        rk1 = obj5;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : (Iterable) rk1) {
                        if (((C3731e50) obj6).b >= currentTimeMillis) {
                            arrayList.add(obj6);
                        }
                    }
                    String lowerCase = AbstractC1564Pa2.s0(optString2).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            C3731e50 c3731e50 = (C3731e50) next2;
                            if (!AbstractC1564Pa2.x(c3731e50.d.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                List list = c3731e50.f;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        if (AbstractC1564Pa2.x(((String) it3.next()).toLowerCase(Locale.ROOT), lowerCase, false)) {
                                        }
                                    }
                                }
                                String str3 = c3731e50.g.h;
                                if (str3 != null && AbstractC1564Pa2.x(str3.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                }
                            }
                            arrayList2.add(next2);
                        }
                        arrayList = arrayList2;
                    }
                    List m0 = SK.m0(25, arrayList);
                    if (m0.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", lowerCase.length() == 0 ? AbstractC5894mj.i("Pichhle ", intValue, " din me kuch record nahi hua.") : AbstractC8195vw.j("'", optString2, "' se related pichhle ", intValue, " din me kuch nahi mila."), true);
                    }
                    String R = SK.R(m0, "\n", null, null, C4514hC2.c0, 30);
                    return AbstractC8195vw.s("success", "message", m0.size() + " entries (last " + intValue + " days):\n" + R, true);
                }
                break;
            case 1215142657:
                if (str.equals("forget_procedure")) {
                    HD2 hd23 = this.S;
                    String optString3 = this.T.optString("find");
                    SimpleDateFormat simpleDateFormat3 = HD2.c;
                    hd23.getClass();
                    String lowerCase2 = AbstractC1564Pa2.s0(optString3).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase2.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Kaunsa tarika bhoolna hai? Thoda naam batao.", false);
                    }
                    DC1 o = DC1.f.o(hd23.a);
                    Iterator it4 = o.b().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj2 = it4.next();
                            C8763yC1 c8763yC1 = (C8763yC1) obj2;
                            if (!AbstractC1564Pa2.x(c8763yC1.b.toLowerCase(Locale.ROOT), lowerCase2, false) && !AbstractC9013zC1.c(AbstractC9013zC1.d(optString3), c8763yC1.c)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    C8763yC1 c8763yC12 = (C8763yC1) obj2;
                    if (c8763yC12 == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString3, "' se koi seekha hua tarika nahi mila. list_procedures se dekh lo."), false);
                    }
                    String str4 = c8763yC12.a;
                    synchronized (o.c) {
                        z = o.c().remove(str4) != null;
                    }
                    if (z) {
                        KX2.d(o.e, null, 0, new BC1(o, null), 3);
                    }
                    return z ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Bhool gayi - '", c8763yC12.b, "' ab naye sire se karungi."), true) : AbstractC8195vw.s("success", "message", "Hata nahi payi.", false);
                }
                break;
            case 1482771461:
                if (str.equals("note_outcome")) {
                    HD2 hd24 = this.S;
                    JSONObject jSONObject = this.T;
                    SimpleDateFormat simpleDateFormat4 = HD2.c;
                    hd24.getClass();
                    try {
                        rk12 = EnumC2447Xn1.valueOf(AbstractC1564Pa2.s0(jSONObject.optString("outcome")).toString().toUpperCase(Locale.ROOT));
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    EnumC2447Xn1 enumC2447Xn1 = (EnumC2447Xn1) rk12;
                    if (enumC2447Xn1 == null) {
                        return AbstractC8195vw.s("success", "message", "outcome me se ek do: confirmed, corrected, rejected, undone, failed.", false);
                    }
                    if (enumC2447Xn1 == EnumC2447Xn1.N || enumC2447Xn1 == EnumC2447Xn1.S) {
                        return AbstractC8195vw.s("success", "message", "Ye apne aap track hota hai — isko manually mat likho.", false);
                    }
                    String upperCase = AbstractC8195vw.k("reason", jSONObject).toUpperCase(Locale.ROOT);
                    if (upperCase.length() <= 0) {
                        upperCase = null;
                    }
                    if (upperCase != null) {
                        try {
                            rk13 = M90.valueOf(upperCase);
                        } catch (Throwable th3) {
                            rk13 = new RK1(th3);
                        }
                        if (rk13 instanceof RK1) {
                            rk13 = null;
                        }
                        m90 = (M90) rk13;
                    } else {
                        m90 = null;
                    }
                    C5735m50 E = C5735m50.h.E(hd24.a);
                    List i = E.i();
                    ListIterator listIterator = i.listIterator(i.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            Object previous = listIterator.previous();
                            if (!((C3731e50) previous).f.isEmpty()) {
                                obj3 = previous;
                            }
                        }
                    }
                    C3731e50 c3731e502 = (C3731e50) obj3;
                    if (c3731e502 == null) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi action record nahi hua jispe ye laga sakein.", false);
                    }
                    long j = c3731e502.a;
                    E.g(j, enumC2447Xn1, m90);
                    String k2 = AbstractC8195vw.k("note", jSONObject);
                    if (k2.length() > 0) {
                        C5735m50.h(E, EnumC4233g50.Q, AbstractC1564Pa2.p0(160, k2), R2.O, C7562tO2.E(14, hd24.a, false, false), null, null, null, Collections.singletonList(Long.valueOf(j)), 112);
                    }
                    return AbstractC8195vw.s("success", "message", "Note kar liya.", true);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", this.R), false);
    }
}
