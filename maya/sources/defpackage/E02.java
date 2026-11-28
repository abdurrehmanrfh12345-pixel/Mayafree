package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class E02 implements InterfaceC6659pm2 {
    public final InterfaceC1063Kf0 a;
    public final B02 b;
    public final List c = TK.m("use_skill", "list_skills", "skill_store", "install_skill", "uninstall_skill", "create_skill");

    public E02(Context context, C3362cc0 c3362cc0) {
        this.a = c3362cc0;
        this.b = B02.g.i(context);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("use_skill"), C0573Fm2.a("list_skills"), C0573Fm2.a("skill_store"), C0573Fm2.a("install_skill"), C0573Fm2.a("uninstall_skill"), C0573Fm2.a("create_skill"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:97:0x0093. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0371 A[LOOP:1: B:52:0x036b->B:54:0x0371, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0088  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C02 c02;
        int i;
        E02 e02;
        String k;
        E02 e022;
        String k2;
        E02 e023;
        C6965r02 c6965r02;
        JSONObject jSONObject2;
        String str2;
        C6965r02 c6965r022;
        SB sb;
        Iterator it;
        Iterator it2;
        Object obj;
        TB tb;
        TB tb2;
        String str3;
        JSONObject jSONObject3 = jSONObject;
        if (cs instanceof C02) {
            c02 = (C02) cs;
            int i2 = c02.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c02.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c02.V;
                if (i != 0) {
                    LX2.c(obj2);
                    int hashCode = str.hashCode();
                    B02 b02 = this.b;
                    switch (hashCode) {
                        case -1706597005:
                            if (str.equals("skill_store")) {
                                c02.Q = this;
                                c02.V = 3;
                                C0779Hm0 c0779Hm0 = B02.g;
                                b02.getClass();
                                obj2 = KX2.h(AbstractC7349sY.b, new C8215w02(false, b02, null), c02);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                e02 = this;
                                sb = (SB) obj2;
                                List a = e02.b.a();
                                ArrayList arrayList = new ArrayList(UK.t(a, 10));
                                it = a.iterator();
                                while (it.hasNext()) {
                                }
                                Set t0 = SK.t0(arrayList);
                                if (sb.a.isEmpty()) {
                                }
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        case -1329106259:
                            if (str.equals("install_skill")) {
                                k = AbstractC8195vw.k("name", jSONObject3);
                                c02.Q = this;
                                c02.R = k;
                                c02.V = 4;
                                C0779Hm0 c0779Hm02 = B02.g;
                                b02.getClass();
                                obj2 = KX2.h(AbstractC7349sY.b, new C8215w02(false, b02, null), c02);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                e022 = this;
                                it2 = ((SB) obj2).a.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                    }
                                }
                                tb = (TB) obj;
                                if (tb != null) {
                                }
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        case -816077644:
                            if (str.equals("uninstall_skill")) {
                                String k3 = AbstractC8195vw.k("name", jSONObject3);
                                if (b02.o(k3)) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Skill '", k3, "' hata di."), true);
                                }
                                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k3, "' naam ki koi installed skill nahi mili."), false);
                                if (AbstractC2396Xa2.p("not_found")) {
                                    return s;
                                }
                                s.put("_reason", "not_found");
                                return s;
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        case -186224231:
                            if (str.equals("use_skill")) {
                                k2 = AbstractC8195vw.k("name", jSONObject3);
                                LV lv = AbstractC7349sY.b;
                                D02 d02 = new D02(this, k2, null);
                                c02.Q = this;
                                c02.R = jSONObject3;
                                c02.S = k2;
                                c02.V = 1;
                                obj2 = KX2.h(lv, d02, c02);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                e023 = this;
                                c6965r02 = (C6965r02) obj2;
                                if (c6965r02 == null) {
                                    break;
                                }
                                jSONObject2 = null;
                                if (jSONObject2 == null) {
                                }
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        case 455311107:
                            if (str.equals("list_skills")) {
                                List a2 = b02.a();
                                return a2.isEmpty() ? AbstractC8195vw.s("success", "message", "Abhi koi skill installed nahi hai. skill_store se nayi skills mil sakti hain.", true) : AbstractC8195vw.s("success", "message", AT0.d(a2.size(), "Installed skills (", "/25):\n", SK.R(a2, "\n", null, null, RU1.V, 30)), true);
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        case 1878204750:
                            if (str.equals("create_skill")) {
                                String k4 = AbstractC8195vw.k("name", jSONObject3);
                                String k5 = AbstractC8195vw.k("description", jSONObject3);
                                String k6 = AbstractC8195vw.k("instructions", jSONObject3);
                                if (k4.length() == 0 || k5.length() == 0 || k6.length() == 0) {
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Skill ke liye name, description aur instructions teeno chahiye.", false);
                                    if (AbstractC2396Xa2.p("needs_input")) {
                                        return s2;
                                    }
                                    s2.put("_reason", "needs_input");
                                    return s2;
                                }
                                String concat = "skill:".concat(k4);
                                String j = AbstractC3830eU.j(k5, "\n", k6);
                                JT1 jt1 = JT1.a;
                                if (JT1.b(concat, j)) {
                                    StringBuilder o = AbstractC8195vw.o("---\nname: ", k4, "\ndescription: ", k5, "\n---\n");
                                    o.append(k6);
                                    String f = b02.f(o.toString(), "custom", "");
                                    return f == null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Skill '", k4, "' ban gayi 💪 (agle session se prompt index me bhi aa jayegi; abhi bhi use_skill se use kar sakti ho)."), true) : AbstractC8195vw.s("success", "message", f, false);
                                }
                                JT1.e(jt1, concat, j);
                                JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.k(AbstractC1564Pa2.p0(300, k6), k6.length() > 300 ? "..." : "", "\nUser ko ye padh ke suna do aur poochho 'save kar doon?'. Unke haan bolne ke BAAD hi yahi create_skill dobara call karna.", AbstractC8195vw.o("Ye skill save karne wali hoon — '", k4, "': ", k5, "\nSteps: ")), false);
                                if (AbstractC2396Xa2.p("needs_input")) {
                                    return s3;
                                }
                                s3.put("_reason", "needs_input");
                                return s3;
                            }
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        default:
                            return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    }
                }
                if (i == 1) {
                    k2 = c02.S;
                    jSONObject3 = (JSONObject) c02.R;
                    e023 = (E02) c02.Q;
                    LX2.c(obj2);
                    c6965r02 = (C6965r02) obj2;
                    if (c6965r02 == null && e023.a != null && AbstractC2650Zm0.a.containsKey(AbstractC1564Pa2.s0(c6965r02.a).toString().toLowerCase(Locale.ROOT))) {
                        String k7 = AbstractC8195vw.k("task", jSONObject3);
                        if (AbstractC2396Xa2.p(k7)) {
                            k7 = null;
                        }
                        c02.Q = k2;
                        c02.R = c6965r02;
                        c02.S = null;
                        c02.V = 2;
                        Object i3 = e023.a.i(c6965r02, k7, c02);
                        if (i3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str2 = k2;
                        c6965r022 = c6965r02;
                        obj2 = i3;
                        jSONObject2 = (JSONObject) obj2;
                        c6965r02 = c6965r022;
                        k2 = str2;
                        if (jSONObject2 == null) {
                        }
                    } else {
                        jSONObject2 = null;
                        if (jSONObject2 == null) {
                        }
                    }
                } else {
                    if (i == 2) {
                        c6965r022 = (C6965r02) c02.R;
                        str2 = (String) c02.Q;
                        LX2.c(obj2);
                        jSONObject2 = (JSONObject) obj2;
                        c6965r02 = c6965r022;
                        k2 = str2;
                        if (jSONObject2 == null) {
                            return jSONObject2;
                        }
                        if (c6965r02 == null) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k2, "' naam ki koi skill installed nahi hai, isliye kuch nahi chala. list_skills se sahi naam dekho."), false);
                            if (AbstractC2396Xa2.p("not_found")) {
                                return s4;
                            }
                            s4.put("_reason", "not_found");
                            return s4;
                        }
                        return AbstractC8195vw.s("success", "message", "SKILL '" + c6965r02.a + "' — ab ye kaam EXACTLY in instructions ke hisaab se karo:\n" + c6965r02.c, true);
                    }
                    if (i == 3) {
                        e02 = (E02) c02.Q;
                        LX2.c(obj2);
                        sb = (SB) obj2;
                        List a3 = e02.b.a();
                        ArrayList arrayList2 = new ArrayList(UK.t(a3, 10));
                        it = a3.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((C6965r02) it.next()).a.toLowerCase(Locale.ROOT));
                        }
                        Set t02 = SK.t0(arrayList2);
                        if (sb.a.isEmpty()) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Skill store:\n", SK.R(sb.a, "\n", null, null, new P71(t02, 2), 30), sb.b != 1 ? "\n(Ye app ke andar wali / saved list hai — GitHub abhi jawab nahi de raha, install phir bhi ho jayega.)" : ""), true);
                        }
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Store abhi nahi khul raha — GitHub thodi der ke liye rate-limit kar raha hai.", false);
                        if (AbstractC2396Xa2.p("unreachable")) {
                            return s5;
                        }
                        s5.put("_reason", "unreachable");
                        return s5;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        tb2 = (TB) c02.Q;
                        LX2.c(obj2);
                        str3 = (String) obj2;
                        if (str3 != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Skill '", tb2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                        }
                        JSONObject s6 = AbstractC8195vw.s("success", "message", str3, false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s6;
                        }
                        s6.put("_reason", "error");
                        return s6;
                    }
                    k = (String) c02.R;
                    e022 = (E02) c02.Q;
                    LX2.c(obj2);
                    it2 = ((SB) obj2).a.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = null;
                        } else {
                            obj = it2.next();
                            if (AbstractC2396Xa2.o(((TB) obj).a, k)) {
                            }
                        }
                    }
                    tb = (TB) obj;
                    if (tb != null) {
                        JSONObject s7 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Store me '", k, "' naam ki skill nahi mili — skill_store se sahi naam dekho."), false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s7;
                        }
                        s7.put("_reason", "not_found");
                        return s7;
                    }
                    B02 b022 = e022.b;
                    c02.Q = tb;
                    c02.R = null;
                    c02.V = 5;
                    b022.getClass();
                    Object h = KX2.h(AbstractC7349sY.b, new C7965v02(b022, tb, null), c02);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj2 = h;
                    tb2 = tb;
                    str3 = (String) obj2;
                    if (str3 != null) {
                    }
                }
            }
        }
        c02 = new C02(this, cs);
        Object obj22 = c02.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c02.V;
        if (i != 0) {
        }
    }
}
