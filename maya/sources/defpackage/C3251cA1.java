package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: cA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3251cA1 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("play_move_for_me", "play_suggest", "play_invite", "play_answer_invite", "play_friends", "play_message", "play_find_match", "play_cancel_match");

    public C3251cA1(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        List list = this.b;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0573Fm2.a((String) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x014c, code lost:
    
        if (r1.equals("play_suggest") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x016d, code lost:
    
        r2 = defpackage.C4910in0.a;
        r4.Q = r19;
        r4.R = r1;
        r4.S = r2;
        r4.T = r1;
        r4.W = 2;
        r3 = h(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x017e, code lost:
    
        if (r3 != r5) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0180, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0181, code lost:
    
        r15 = r19;
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0169, code lost:
    
        if (r1.equals("play_move_for_me") == false) goto L38;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x00be. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0035. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C1767Qz1 c1767Qz1;
        C3299cM1 c3299cM1;
        String str2;
        Object c4660hn0;
        String str3 = str;
        if (cs instanceof C1767Qz1) {
            c1767Qz1 = (C1767Qz1) cs;
            int i = c1767Qz1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1767Qz1.W = i - Integer.MIN_VALUE;
                Object obj = c1767Qz1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c1767Qz1.W) {
                    case 0:
                        LX2.c(obj);
                        i().P();
                        if ((TX2.b(str3, "play_move_for_me") || TX2.b(str3, "play_suggest")) && (c3299cM1 = (C3299cM1) i().i.N.getValue()) != null && c3299cM1.c()) {
                            if (c3299cM1.h == EnumC3550dM1.P) {
                                JSONObject s = AbstractC8195vw.s("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                                if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                    s.put("_reason", "blocked_by_policy");
                                }
                                return s;
                            }
                        }
                        switch (str.hashCode()) {
                            case -1747272196:
                                str2 = "message";
                                if (str3.equals("play_message")) {
                                    c1767Qz1.W = 9;
                                    obj = k(jSONObject, c1767Qz1);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            case -1095793551:
                                break;
                            case -716677516:
                                if (str3.equals("play_invite")) {
                                    c1767Qz1.W = 6;
                                    obj = j(jSONObject, c1767Qz1);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            case -270586503:
                                break;
                            case -145111638:
                                if (str3.equals("play_find_match")) {
                                    c1767Qz1.W = 1;
                                    obj = f(jSONObject, c1767Qz1);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            case 80153823:
                                if (str3.equals("play_answer_invite")) {
                                    c1767Qz1.W = 7;
                                    obj = d(jSONObject, c1767Qz1);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            case 992675722:
                                if (str3.equals("play_friends")) {
                                    c1767Qz1.W = 8;
                                    obj = g(c1767Qz1);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            case 1813240555:
                                if (str3.equals("play_cancel_match")) {
                                    if (((AbstractC2825aT0) i().o.N.getValue()).a()) {
                                        i().k();
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", "Random match ki search band kar di. Kisi se match nahi hua tha.");
                                        return jSONObject2;
                                    }
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi koi random match search chal hi nahi rahi.", false);
                                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                                        return s2;
                                    }
                                    s2.put("_reason", "nothing_to_do");
                                    return s2;
                                }
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                            default:
                                str2 = "message";
                                return AbstractC8195vw.s("success", str2, "Unknown tool: ".concat(str3), false);
                        }
                    case 1:
                        LX2.c(obj);
                    case 2:
                        str3 = c1767Qz1.T;
                        C4910in0 c4910in0 = c1767Qz1.S;
                        String str4 = c1767Qz1.R;
                        C3251cA1 c3251cA1 = c1767Qz1.Q;
                        LX2.c(obj);
                        String str5 = (String) obj;
                        c4910in0.getClass();
                        boolean equals = str3.equals("play_move_for_me");
                        C4158fn0 c4158fn0 = C4158fn0.b;
                        if (equals) {
                            if (str5 != null) {
                                int hashCode = str5.hashCode();
                                if (hashCode != -1367590532) {
                                    if (hashCode != -898031821) {
                                        if (hashCode == 3333076 && str5.equals("ludo")) {
                                            c4660hn0 = new C4660hn0("ludo_play_for_me", false);
                                            if (!c4660hn0.equals(c4158fn0)) {
                                                boolean b = TX2.b(str4, "play_move_for_me");
                                                q13 q13Var = q13.V;
                                                if (!b) {
                                                    c1767Qz1.Q = null;
                                                    c1767Qz1.R = null;
                                                    c1767Qz1.S = null;
                                                    c1767Qz1.T = null;
                                                    c1767Qz1.W = 4;
                                                    obj = q13Var.O(c1767Qz1);
                                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                                }
                                                Context context = c3251cA1.a;
                                                c1767Qz1.Q = null;
                                                c1767Qz1.R = null;
                                                c1767Qz1.S = null;
                                                c1767Qz1.T = null;
                                                c1767Qz1.W = 3;
                                                obj = q13Var.C(context, c1767Qz1);
                                                return obj == enumC7579tT ? enumC7579tT : obj;
                                            }
                                            if (!(c4660hn0 instanceof C4660hn0)) {
                                                if (!(c4660hn0 instanceof C4409gn0)) {
                                                    throw new RuntimeException();
                                                }
                                                JSONObject i2 = IB0.i("success", false);
                                                i2.put("message", ((C4409gn0) c4660hn0).b);
                                                if (AbstractC2396Xa2.p("nothing_to_do")) {
                                                    return i2;
                                                }
                                                i2.put("_reason", "nothing_to_do");
                                                return i2;
                                            }
                                            C4660hn0 c4660hn02 = (C4660hn0) c4660hn0;
                                            c1767Qz1.Q = null;
                                            c1767Qz1.R = null;
                                            c1767Qz1.S = null;
                                            c1767Qz1.T = null;
                                            c1767Qz1.W = 5;
                                            c3251cA1.getClass();
                                            JSONObject jSONObject3 = new JSONObject();
                                            if (c4660hn02.c) {
                                                jSONObject3.put("by_maya", true);
                                            }
                                            String str6 = c4660hn02.b;
                                            boolean u = AbstractC2396Xa2.u(str6, "ludo_", false);
                                            Context context2 = c3251cA1.a;
                                            obj = u ? new MO0(context2).c(str6, jSONObject3, c1767Qz1) : AbstractC2396Xa2.u(str6, "carrom_", false) ? new KB(context2).c(str6, jSONObject3, c1767Qz1) : AbstractC2396Xa2.u(str6, "snakes_", false) ? new P42(context2, 0).c(str6, jSONObject3, c1767Qz1) : AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str6), false);
                                            return obj == enumC7579tT ? enumC7579tT : obj;
                                        }
                                    } else if (str5.equals("snakes")) {
                                        c4660hn0 = new C4660hn0("snakes_roll", true);
                                        if (!c4660hn0.equals(c4158fn0)) {
                                        }
                                    }
                                } else if (str5.equals("carrom")) {
                                    c4660hn0 = new C4660hn0("carrom_play_for_me", false);
                                    if (!c4660hn0.equals(c4158fn0)) {
                                    }
                                }
                            }
                            c4660hn0 = c4158fn0;
                            if (!c4660hn0.equals(c4158fn0)) {
                            }
                        } else {
                            if (str3.equals("play_suggest") && str5 != null) {
                                int hashCode2 = str5.hashCode();
                                if (hashCode2 != -1367590532) {
                                    if (hashCode2 != -898031821) {
                                        if (hashCode2 == 3333076 && str5.equals("ludo")) {
                                            c4660hn0 = new C4409gn0("Ludo me chaal sujhane wala tool nahi hai: dice aane ke baad kaunsi goti chalani hai, ye Boss khud chunein (ludo_move), ya 'tu chal de' bolein to ludo_play_for_me. Koi chaal ya number khud mat banana.");
                                            if (!c4660hn0.equals(c4158fn0)) {
                                            }
                                        }
                                    } else if (str5.equals("snakes")) {
                                        c4660hn0 = new C4409gn0("Saanp-seedhi me sujhane layak kuch nahi hota: bas dice phenkna hai (snakes_roll). Koi number khud mat banana.");
                                        if (!c4660hn0.equals(c4158fn0)) {
                                        }
                                    }
                                } else if (str5.equals("carrom")) {
                                    c4660hn0 = new C4660hn0("carrom_suggest", false);
                                    if (!c4660hn0.equals(c4158fn0)) {
                                    }
                                }
                            }
                            c4660hn0 = c4158fn0;
                            if (!c4660hn0.equals(c4158fn0)) {
                            }
                        }
                        break;
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        LX2.c(obj);
                    case 7:
                        LX2.c(obj);
                    case 8:
                        LX2.c(obj);
                    case 9:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1767Qz1 = new C1767Qz1(this, cs);
        Object obj2 = c1767Qz1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c1767Qz1.W) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x03b4, code lost:
    
        if (r0 == null) goto L162;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x0343. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0040. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0285 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x037e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0426 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0291  */
    /* JADX WARN: Type inference failed for: r0v43, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(JSONObject jSONObject, CS cs) {
        C1247Lz1 c1247Lz1;
        int i;
        q13 q13Var;
        CharSequence charSequence;
        String str;
        C0623Fz0 c0623Fz0;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        boolean z2;
        Object obj;
        Object d;
        String str6;
        Object obj2;
        C3251cA1 c3251cA1;
        Object obj3;
        AbstractC4701hx1 abstractC4701hx1;
        String str7;
        Object e;
        C3251cA1 c3251cA12;
        C0623Fz0 c0623Fz02;
        String str8;
        boolean z3;
        C3299cM1 c3299cM1;
        String str9;
        q13 q13Var2;
        C3251cA1 c3251cA13;
        String str10;
        boolean z4;
        boolean z5;
        boolean z6;
        PE pe;
        String str11;
        boolean z7;
        String str12;
        if (cs instanceof C1247Lz1) {
            c1247Lz1 = (C1247Lz1) cs;
            int i2 = c1247Lz1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1247Lz1.W = i2 - Integer.MIN_VALUE;
                Object obj4 = c1247Lz1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1247Lz1.W;
                q13 q13Var3 = q13.V;
                String str13 = "carrom";
                String str14 = "ludo";
                String str15 = "chess";
                switch (i) {
                    case 0:
                        LX2.c(obj4);
                        if (!jSONObject.has("accept")) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Accept karna hai ya mana? Boss se poochho.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        boolean optBoolean = jSONObject.optBoolean("accept", false);
                        Iterable iterable = (Iterable) i().g.N.getValue();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            String str16 = str15;
                            Object next = it.next();
                            Iterator it2 = it;
                            C0623Fz0 c0623Fz03 = (C0623Fz0) next;
                            String str17 = str14;
                            if (!c0623Fz03.c && !c0623Fz03.f.O && c0623Fz03.b != null) {
                                arrayList.add(next);
                            }
                            str15 = str16;
                            it = it2;
                            str14 = str17;
                        }
                        String str18 = str15;
                        String str19 = str14;
                        if (arrayList.isEmpty()) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi kisi dost ka invite aaya hua nahi hai (ya uska time nikal gaya).", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s2.put("_reason", "nothing_to_do");
                            }
                            return s2;
                        }
                        String k = AbstractC8195vw.k("friend", jSONObject);
                        if (k.length() > 0) {
                            charSequence = "nothing_to_do";
                            if (arrayList.size() > 1) {
                                Set set = AbstractC5629lf0.a;
                                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Iterator it4 = it3;
                                    C5756mA1 c5756mA1 = ((C0623Fz0) it3.next()).d;
                                    arrayList2.add(new C4628hf0(c5756mA1.a, c5756mA1.b));
                                    it3 = it4;
                                    q13Var3 = q13Var3;
                                    str13 = str13;
                                }
                                q13Var = q13Var3;
                                str = str13;
                                AbstractC7074rR2 b = AbstractC5629lf0.b(k, arrayList2);
                                C5379kf0 c5379kf0 = b instanceof C5379kf0 ? (C5379kf0) b : null;
                                if (c5379kf0 != null) {
                                    Iterator it5 = arrayList.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            obj3 = it5.next();
                                            if (TX2.b(((C0623Fz0) obj3).d.a, c5379kf0.a.a)) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    c0623Fz0 = (C0623Fz0) obj3;
                                    if (c0623Fz0 != null) {
                                        String d2 = FZ2.d(c0623Fz0.d.b);
                                        C0204By1 i3 = i();
                                        c1247Lz1.Q = this;
                                        c1247Lz1.R = c0623Fz0;
                                        c1247Lz1.S = d2;
                                        c1247Lz1.T = optBoolean;
                                        c1247Lz1.W = 1;
                                        str2 = str18;
                                        str3 = str19;
                                        z = optBoolean;
                                        str4 = "message";
                                        str5 = "_reason";
                                        z2 = true;
                                        obj = "snakes";
                                        d = i3.d(c0623Fz0.b, optBoolean, 6000L, c1247Lz1);
                                        if (d != enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        str6 = d2;
                                        obj2 = d;
                                        c3251cA1 = this;
                                        abstractC4701hx1 = (AbstractC4701hx1) obj2;
                                        if (abstractC4701hx1 instanceof C4199fx1) {
                                            if (!(abstractC4701hx1 instanceof C3697dx1)) {
                                                String str20 = str5;
                                                if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                                                    JSONObject s3 = AbstractC8195vw.s("success", str4, "Games server se jud nahi paaye: jawab nahi gaya.", false);
                                                    if (AbstractC2396Xa2.p("unreachable")) {
                                                        return s3;
                                                    }
                                                    s3.put(str20, "unreachable");
                                                    return s3;
                                                }
                                                if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                                                    JSONObject s4 = AbstractC8195vw.s("success", str4, "Jawab bheja par server ka jawab nahi aaya: pakka nahi. Screen pe dekho.", false);
                                                    if (AbstractC2396Xa2.p("unverified")) {
                                                        return s4;
                                                    }
                                                    s4.put(str20, "unverified");
                                                    return s4;
                                                }
                                                if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                                    throw new RuntimeException();
                                                }
                                                JSONObject s5 = AbstractC8195vw.s("success", str4, AbstractC1815Rl1.g("Jawab nahi gaya (", ((C4450gx1) abstractC4701hx1).a, ")."), false);
                                                if (AbstractC2396Xa2.p("error")) {
                                                    return s5;
                                                }
                                                s5.put(str20, "error");
                                                return s5;
                                            }
                                            C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                                            String str21 = c3697dx1.a;
                                            if (TX2.b(str21, "not_found")) {
                                                JSONObject s6 = AbstractC8195vw.s("success", str4, AbstractC5894mj.j(str6, " ka invite ab nahi raha (time khatam ya unhone wapas le liya)."), false);
                                                if (AbstractC2396Xa2.p(charSequence)) {
                                                    return s6;
                                                }
                                                s6.put(str5, charSequence);
                                                return s6;
                                            }
                                            CharSequence charSequence2 = charSequence;
                                            String str22 = str5;
                                            if (TX2.b(str21, "already")) {
                                                JSONObject s7 = AbstractC8195vw.s("success", str4, "Ek game pehle se chal rahi hai, isliye ye accept nahi hua.", false);
                                                if (AbstractC2396Xa2.p(charSequence2)) {
                                                    return s7;
                                                }
                                                s7.put(str22, charSequence2);
                                                return s7;
                                            }
                                            JSONObject s8 = AbstractC8195vw.s("success", str4, AbstractC6454oy.g(new StringBuilder("Jawab nahi gaya ("), c3697dx1.a, ")."), false);
                                            if (AbstractC2396Xa2.p("error")) {
                                                return s8;
                                            }
                                            s8.put(str22, "error");
                                            return s8;
                                        }
                                        if (!z) {
                                            String str23 = c0623Fz0.e;
                                            switch (str23.hashCode()) {
                                                case -1367590532:
                                                    String str24 = str;
                                                    if (str23.equals(str24)) {
                                                        str8 = str24;
                                                        break;
                                                    }
                                                    str8 = "game";
                                                    break;
                                                case -898031821:
                                                    if (str23.equals(obj)) {
                                                        str8 = "saanp-seedhi";
                                                        break;
                                                    }
                                                    str8 = "game";
                                                    break;
                                                case 3333076:
                                                    if (str23.equals(str3)) {
                                                        str8 = "Ludo";
                                                        break;
                                                    }
                                                    str8 = "game";
                                                    break;
                                                case 94627584:
                                                    if (str23.equals(str2)) {
                                                        str8 = str2;
                                                        break;
                                                    }
                                                    str8 = "game";
                                                    break;
                                                default:
                                                    str8 = "game";
                                                    break;
                                            }
                                            return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ka ", str8, " invite mana kar diya."), z2);
                                        }
                                        str7 = str;
                                        C1455Nz1 c1455Nz1 = new C1455Nz1(c3251cA1, null);
                                        c1247Lz1.Q = c3251cA1;
                                        c1247Lz1.R = c0623Fz0;
                                        c1247Lz1.S = str6;
                                        c1247Lz1.W = 2;
                                        e = AbstractC6067nP2.e(4000L, c1455Nz1, c1247Lz1);
                                        if (e == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c3251cA12 = c3251cA1;
                                        c0623Fz02 = c0623Fz0;
                                        z3 = z2;
                                        c3299cM1 = (C3299cM1) e;
                                        if ((c3299cM1 == null ? c3299cM1.h : null) != EnumC3550dM1.S) {
                                            Context context = c3251cA12.a;
                                            c1247Lz1.Q = str6;
                                            c1247Lz1.R = c3299cM1;
                                            c1247Lz1.S = null;
                                            c1247Lz1.W = 3;
                                            obj4 = q13Var.L(context, c1247Lz1);
                                            if (obj4 == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            str10 = str6;
                                            z4 = z3;
                                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                                            int size = c3299cM1.c.size();
                                            String str25 = booleanValue ? " Lobby screen pe hai." : "";
                                            StringBuilder q = AbstractC5894mj.q("Boss ", size, str10, " ki lobby me baith gaye (", " khiladi abhi). Game tab shuru hogi jab host Start dabayenge; shuru hote hi board khud khulega. Abhi 'game shuru' mat bolna.");
                                            q.append(str25);
                                            return AbstractC8195vw.s("success", str4, q.toString(), z4);
                                        }
                                        str9 = "Boss ";
                                        q13Var2 = q13Var;
                                        String str26 = c0623Fz02.e;
                                        switch (str26.hashCode()) {
                                            case -1367590532:
                                                if (str26.equals(str7)) {
                                                    C7363sb1 c7363sb1 = C7363sb1.e0;
                                                    Context context2 = c3251cA12.a;
                                                    c1247Lz1.Q = null;
                                                    c1247Lz1.R = null;
                                                    c1247Lz1.S = null;
                                                    c1247Lz1.W = 5;
                                                    obj4 = c7363sb1.e(c1247Lz1, context2, str6);
                                                    return obj4 == enumC7579tT ? enumC7579tT : obj4;
                                                }
                                                Context context3 = c3251cA12.a;
                                                c1247Lz1.Q = str6;
                                                c1247Lz1.R = null;
                                                c1247Lz1.S = null;
                                                c1247Lz1.W = 7;
                                                obj4 = q13Var2.L(context3, c1247Lz1);
                                                z5 = z3;
                                                if (obj4 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                                            case -898031821:
                                                if (str26.equals(obj)) {
                                                    J42 j42 = P42.d;
                                                    Context context4 = c3251cA12.a;
                                                    c1247Lz1.Q = null;
                                                    c1247Lz1.R = null;
                                                    c1247Lz1.S = null;
                                                    c1247Lz1.W = 6;
                                                    obj4 = j42.a(c1247Lz1, context4, str6);
                                                    return obj4 == enumC7579tT ? enumC7579tT : obj4;
                                                }
                                                Context context32 = c3251cA12.a;
                                                c1247Lz1.Q = str6;
                                                c1247Lz1.R = null;
                                                c1247Lz1.S = null;
                                                c1247Lz1.W = 7;
                                                obj4 = q13Var2.L(context32, c1247Lz1);
                                                z5 = z3;
                                                if (obj4 == enumC7579tT) {
                                                }
                                                return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                                            case 3333076:
                                                if (str26.equals(str3)) {
                                                    C0779Hm0 c0779Hm0 = MO0.c;
                                                    Context context5 = c3251cA12.a;
                                                    c1247Lz1.Q = null;
                                                    c1247Lz1.R = null;
                                                    c1247Lz1.S = null;
                                                    c1247Lz1.W = 4;
                                                    obj4 = c0779Hm0.a(c1247Lz1, context5, str6);
                                                    return obj4 == enumC7579tT ? enumC7579tT : obj4;
                                                }
                                                Context context322 = c3251cA12.a;
                                                c1247Lz1.Q = str6;
                                                c1247Lz1.R = null;
                                                c1247Lz1.S = null;
                                                c1247Lz1.W = 7;
                                                obj4 = q13Var2.L(context322, c1247Lz1);
                                                z5 = z3;
                                                if (obj4 == enumC7579tT) {
                                                }
                                                return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                                            case 94627584:
                                                if (str26.equals(str2)) {
                                                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                                                    c1247Lz1.Q = c3251cA12;
                                                    c1247Lz1.R = str6;
                                                    c1247Lz1.S = null;
                                                    c1247Lz1.W = 8;
                                                    obj4 = AbstractC6067nP2.e(4000L, abstractC8122vd2, c1247Lz1);
                                                    if (obj4 == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                    c3251cA13 = c3251cA12;
                                                    z6 = z3;
                                                    pe = (PE) obj4;
                                                    Context context6 = c3251cA13.a;
                                                    c1247Lz1.Q = str6;
                                                    c1247Lz1.R = pe;
                                                    c1247Lz1.W = 9;
                                                    obj4 = q13Var2.L(context6, c1247Lz1);
                                                    if (obj4 != enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                    str11 = str6;
                                                    z7 = z6;
                                                    boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                                                    if (pe != null) {
                                                        int i4 = pe.d;
                                                        str12 = AbstractC5894mj.k((i4 ^ z7) == 0 ? "safed" : "kaala", ". ", pe.l ? "Pehli chaal Boss ki." : AbstractC1815Rl1.g("Pehli chaal ", str11, " ki."), AbstractC8195vw.o(str9, i4 == 0 ? "safed" : "kaala", " hain, ", str11, " "));
                                                        break;
                                                    }
                                                    str12 = "Board aate hi dikhega kaun safed hai.";
                                                    StringBuilder h = AbstractC8232w42.h(str11, " ke saath chess shuru. ", str12, " ", !booleanValue2 ? "Board screen pe hai. " : "");
                                                    h.append("Boss ki chaal chess_move se, 'tu chal de' pe play_move_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
                                                    return AbstractC8195vw.s("success", str4, h.toString(), z7);
                                                }
                                                Context context3222 = c3251cA12.a;
                                                c1247Lz1.Q = str6;
                                                c1247Lz1.R = null;
                                                c1247Lz1.S = null;
                                                c1247Lz1.W = 7;
                                                obj4 = q13Var2.L(context3222, c1247Lz1);
                                                z5 = z3;
                                                if (obj4 == enumC7579tT) {
                                                }
                                                return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                                            default:
                                                Context context32222 = c3251cA12.a;
                                                c1247Lz1.Q = str6;
                                                c1247Lz1.R = null;
                                                c1247Lz1.S = null;
                                                c1247Lz1.W = 7;
                                                obj4 = q13Var2.L(context32222, c1247Lz1);
                                                z5 = z3;
                                                if (obj4 == enumC7579tT) {
                                                }
                                                return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                                        }
                                    }
                                }
                                JSONObject s9 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Kai invite aaye hain: ", SK.R(arrayList, ", ", null, null, C5690lu1.f0, 30), ". Kiska?"), false);
                                if (!AbstractC2396Xa2.p("ambiguous")) {
                                    s9.put("_reason", "ambiguous");
                                }
                                return s9;
                            }
                            q13Var = q13Var3;
                        } else {
                            q13Var = q13Var3;
                            charSequence = "nothing_to_do";
                        }
                        str = "carrom";
                        if (arrayList.size() > 1) {
                            JSONObject s10 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Kai invite aaye hain: ", SK.R(arrayList, ", ", null, null, C5690lu1.g0, 30), ". Kiska?"), false);
                            if (!AbstractC2396Xa2.p("ambiguous")) {
                                s10.put("_reason", "ambiguous");
                            }
                            return s10;
                        }
                        c0623Fz0 = (C0623Fz0) arrayList.get(0);
                        String d22 = FZ2.d(c0623Fz0.d.b);
                        C0204By1 i32 = i();
                        c1247Lz1.Q = this;
                        c1247Lz1.R = c0623Fz0;
                        c1247Lz1.S = d22;
                        c1247Lz1.T = optBoolean;
                        c1247Lz1.W = 1;
                        str2 = str18;
                        str3 = str19;
                        z = optBoolean;
                        str4 = "message";
                        str5 = "_reason";
                        z2 = true;
                        obj = "snakes";
                        d = i32.d(c0623Fz0.b, optBoolean, 6000L, c1247Lz1);
                        if (d != enumC7579tT) {
                        }
                        break;
                    case 1:
                        boolean z8 = c1247Lz1.T;
                        String str27 = c1247Lz1.S;
                        C0623Fz0 c0623Fz04 = (C0623Fz0) c1247Lz1.R;
                        C3251cA1 c3251cA14 = (C3251cA1) c1247Lz1.Q;
                        LX2.c(obj4);
                        z = z8;
                        str2 = "chess";
                        str5 = "_reason";
                        q13Var = q13Var3;
                        c0623Fz0 = c0623Fz04;
                        charSequence = "nothing_to_do";
                        str = "carrom";
                        z2 = true;
                        obj2 = obj4;
                        str3 = "ludo";
                        obj = "snakes";
                        str6 = str27;
                        c3251cA1 = c3251cA14;
                        str4 = "message";
                        abstractC4701hx1 = (AbstractC4701hx1) obj2;
                        if (abstractC4701hx1 instanceof C4199fx1) {
                        }
                        break;
                    case 2:
                        String str28 = c1247Lz1.S;
                        c0623Fz02 = (C0623Fz0) c1247Lz1.R;
                        c3251cA12 = (C3251cA1) c1247Lz1.Q;
                        LX2.c(obj4);
                        str2 = "chess";
                        str3 = "ludo";
                        q13Var = q13Var3;
                        str7 = "carrom";
                        z3 = true;
                        str6 = str28;
                        str4 = "message";
                        e = obj4;
                        obj = "snakes";
                        c3299cM1 = (C3299cM1) e;
                        if ((c3299cM1 == null ? c3299cM1.h : null) != EnumC3550dM1.S) {
                        }
                        break;
                    case 3:
                        C3299cM1 c3299cM12 = (C3299cM1) c1247Lz1.R;
                        str10 = (String) c1247Lz1.Q;
                        LX2.c(obj4);
                        z4 = true;
                        c3299cM1 = c3299cM12;
                        str4 = "message";
                        boolean booleanValue3 = ((Boolean) obj4).booleanValue();
                        int size2 = c3299cM1.c.size();
                        if (booleanValue3) {
                        }
                        StringBuilder q2 = AbstractC5894mj.q("Boss ", size2, str10, " ki lobby me baith gaye (", " khiladi abhi). Game tab shuru hogi jab host Start dabayenge; shuru hote hi board khud khulega. Abhi 'game shuru' mat bolna.");
                        q2.append(str25);
                        return AbstractC8195vw.s("success", str4, q2.toString(), z4);
                    case 4:
                        LX2.c(obj4);
                    case 5:
                        LX2.c(obj4);
                    case 6:
                        LX2.c(obj4);
                    case 7:
                        String str29 = (String) c1247Lz1.Q;
                        LX2.c(obj4);
                        str6 = str29;
                        str4 = "message";
                        z5 = true;
                        return AbstractC8195vw.s("success", str4, AbstractC2628Zg2.l(str6, " ke saath game shuru. ", !((Boolean) obj4).booleanValue() ? "Board screen pe hai. " : "", "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. "), z5);
                    case 8:
                        String str30 = (String) c1247Lz1.R;
                        c3251cA13 = (C3251cA1) c1247Lz1.Q;
                        LX2.c(obj4);
                        str6 = str30;
                        str4 = "message";
                        q13Var2 = q13Var3;
                        str9 = "Boss ";
                        z6 = true;
                        pe = (PE) obj4;
                        Context context62 = c3251cA13.a;
                        c1247Lz1.Q = str6;
                        c1247Lz1.R = pe;
                        c1247Lz1.W = 9;
                        obj4 = q13Var2.L(context62, c1247Lz1);
                        if (obj4 != enumC7579tT) {
                        }
                        break;
                    case 9:
                        PE pe2 = (PE) c1247Lz1.R;
                        str11 = (String) c1247Lz1.Q;
                        LX2.c(obj4);
                        pe = pe2;
                        str4 = "message";
                        str9 = "Boss ";
                        z7 = 1;
                        boolean booleanValue22 = ((Boolean) obj4).booleanValue();
                        if (pe != null) {
                        }
                        str12 = "Board aate hi dikhega kaun safed hai.";
                        StringBuilder h2 = AbstractC8232w42.h(str11, " ke saath chess shuru. ", str12, " ", !booleanValue22 ? "Board screen pe hai. " : "");
                        h2.append("Boss ki chaal chess_move se, 'tu chal de' pe play_move_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
                        return AbstractC8195vw.s("success", str4, h2.toString(), z7);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1247Lz1 = new C1247Lz1(this, cs);
        Object obj42 = c1247Lz1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1247Lz1.W;
        q13 q13Var32 = q13.V;
        String str132 = "carrom";
        String str142 = "ludo";
        String str152 = "chess";
        switch (i) {
        }
    }

    public final C1727Qp1 e(String str) {
        C1727Qp1 c1727Qp1;
        String obj = AbstractC1564Pa2.s0(str).toString();
        List list = ((C0308Cy1) i().e.N.getValue()).b;
        if (obj.length() == 0) {
            JSONObject s = AbstractC8195vw.s("success", "message", "Kis dost ko? Naam batao.", false);
            if (!AbstractC2396Xa2.p("needs_input")) {
                s.put("_reason", "needs_input");
            }
            return new C1727Qp1(null, s);
        }
        if (list.isEmpty()) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", "Boss ki friend list khaali hai. Games with Maya -> Dost me ID se dost jodo.", false);
            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                s2.put("_reason", "nothing_to_do");
            }
            return new C1727Qp1(null, s2);
        }
        AbstractC7074rR2 b = AbstractC5629lf0.b(obj, list);
        if (b instanceof C5379kf0) {
            return new C1727Qp1(((C5379kf0) b).a, null);
        }
        if (b instanceof C4878if0) {
            JSONObject s3 = AbstractC8195vw.s("success", "message", AT0.i("'", obj, "' naam ke kai dost hain: ", SK.R(((C4878if0) b).a, ", ", null, null, C5690lu1.h0, 30), ". Boss se poochho kaun."), false);
            if (!AbstractC2396Xa2.p("ambiguous")) {
                s3.put("_reason", "ambiguous");
            }
            c1727Qp1 = new C1727Qp1(null, s3);
        } else {
            if (!b.equals(C5128jf0.a)) {
                throw new RuntimeException();
            }
            JSONObject s4 = AbstractC8195vw.s("success", "message", AT0.i("'", obj, "' naam ka koi dost list me nahi. Dost: ", SK.R(SK.l0(list, 10), ", ", null, null, C5690lu1.i0, 30), "."), false);
            if (!AbstractC2396Xa2.p("not_found")) {
                s4.put("_reason", "not_found");
            }
            c1727Qp1 = new C1727Qp1(null, s4);
        }
        return c1727Qp1;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(JSONObject jSONObject, CS cs) {
        C1871Rz1 c1871Rz1;
        Object obj;
        int i;
        String str;
        C3251cA1 c3251cA1;
        JSONObject jSONObject2;
        AbstractC2825aT0 abstractC2825aT0;
        String str2;
        C3251cA1 c3251cA12;
        AbstractC2825aT0 abstractC2825aT02;
        String str3;
        if (cs instanceof C1871Rz1) {
            c1871Rz1 = (C1871Rz1) cs;
            int i2 = c1871Rz1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1871Rz1.V = i2 - Integer.MIN_VALUE;
                obj = c1871Rz1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1871Rz1.V;
                if (i != 0) {
                    String lowerCase = AT0.h(obj, jSONObject, "game").toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        lowerCase = "chess";
                    }
                    str = lowerCase.equals("shatranj") ? "chess" : Q42.a(lowerCase) ? "snakes" : lowerCase;
                    if (!C3204bz1.b.contains(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Random match chess, Ludo, saanp-seedhi aur carrom me hai. Boss se poochho kaunsa.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C3299cM1 c3299cM1 = (C3299cM1) i().i.N.getValue();
                    if (c3299cM1 != null) {
                        C5756mA1 c5756mA1 = ((C0308Cy1) i().e.N.getValue()).a;
                        String str4 = c5756mA1 != null ? c5756mA1.a : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (!c3299cM1.f(str4)) {
                            c3299cM1 = null;
                        }
                        if (c3299cM1 != null) {
                            q13 q13Var = q13.V;
                            c1871Rz1.V = 1;
                            obj = q13Var.L(this.a, c1871Rz1);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Boss ki ek game pehle se chal rahi hai: nayi search tab hogi jab ye khatam ho. ".concat(((Boolean) obj).booleanValue() ? "Wo game screen pe khol di." : ""), false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            }
                            return s2;
                        }
                    }
                    c1871Rz1.Q = this;
                    c1871Rz1.R = str;
                    c1871Rz1.V = 2;
                    obj = l(6000L, c1871Rz1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3251cA1 = this;
                    jSONObject2 = (JSONObject) obj;
                    if (jSONObject2 == null) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        JSONObject s22 = AbstractC8195vw.s("success", "message", "Boss ki ek game pehle se chal rahi hai: nayi search tab hogi jab ye khatam ho. ".concat(((Boolean) obj).booleanValue() ? "Wo game screen pe khol di." : ""), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s22.put("_reason", "nothing_to_do");
                        }
                        return s22;
                    }
                    if (i == 2) {
                        str = c1871Rz1.R;
                        c3251cA1 = c1871Rz1.Q;
                        LX2.c(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 == null) {
                            return jSONObject2;
                        }
                        AbstractC2825aT0 abstractC2825aT03 = (AbstractC2825aT0) c3251cA1.i().o.N.getValue();
                        c1871Rz1.Q = c3251cA1;
                        c1871Rz1.R = str;
                        c1871Rz1.S = abstractC2825aT03;
                        c1871Rz1.V = 3;
                        Object m = c3251cA1.m(str, c1871Rz1);
                        if (m == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC2825aT0 = abstractC2825aT03;
                        obj = m;
                    } else {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str2 = c1871Rz1.R;
                            c3251cA12 = c1871Rz1.Q;
                            LX2.c(obj);
                            abstractC2825aT02 = (AbstractC2825aT0) obj;
                            if (abstractC2825aT02 == null) {
                                abstractC2825aT02 = (AbstractC2825aT0) c3251cA12.i().o.N.getValue();
                            }
                            c3251cA12.getClass();
                            switch (str2.hashCode()) {
                                case -1367590532:
                                    if (str2.equals("carrom")) {
                                        str2 = "Carrom";
                                        break;
                                    }
                                    break;
                                case -898031821:
                                    if (str2.equals("snakes")) {
                                        str2 = "Saanp-seedhi";
                                        break;
                                    }
                                    break;
                                case 3333076:
                                    if (str2.equals("ludo")) {
                                        str2 = "Ludo";
                                        break;
                                    }
                                    break;
                                case 94627584:
                                    if (str2.equals("chess")) {
                                        str2 = "Chess";
                                        break;
                                    }
                                    break;
                            }
                            if (!(abstractC2825aT02 instanceof YS0)) {
                                return AbstractC8195vw.s("success", "message", str2.concat(" ke liye random khiladi ki search shuru (screen pe timer chal raha hai). Abhi kisi se match NAHI hua: match milte hi game khud khulegi aur tumhe bataya jayega. 'Match ho gaya' tab tak mat bolna. Is game me tum Boss ki jagah nahi chal sakti."), true);
                            }
                            if (abstractC2825aT02 instanceof XS0) {
                                return AbstractC8195vw.s("success", "message", str2.concat(" me random khiladi mil gaya: game khul rahi hai. Is game me tum Boss ki jagah nahi chal sakti aur chaal nahi bata sakti."), true);
                            }
                            if (abstractC2825aT02 instanceof ZS0) {
                                JSONObject s3 = AbstractC8195vw.s("success", "message", "2 minute me koi khiladi nahi mila. Screen pe 'Phir try karo' hai, ya Boss tumhare saath khel lein.", false);
                                if (AbstractC2396Xa2.p("nothing_to_do")) {
                                    return s3;
                                }
                                s3.put("_reason", "nothing_to_do");
                                return s3;
                            }
                            if (!(abstractC2825aT02 instanceof US0)) {
                                JSONObject s4 = AbstractC8195vw.s("success", "message", "Match ka page khula, par server ka jawab abhi nahi aaya: search shuru hui ya nahi, pakka nahi. Screen pe dikhega.", false);
                                if (AbstractC2396Xa2.p("unverified")) {
                                    return s4;
                                }
                                s4.put("_reason", "unverified");
                                return s4;
                            }
                            US0 us0 = (US0) abstractC2825aT02;
                            switch (AbstractC8195vw.C(us0.b)) {
                                case 0:
                                    str3 = "Random match abhi games server pe nahi hai (server ka naya version aana baaki hai). Kuch shuru nahi hua.";
                                    break;
                                case 1:
                                    str3 = "Is game ka random match server abhi nahi karta. Kuch shuru nahi hua.";
                                    break;
                                case 2:
                                    str3 = "Server ke hisaab se Boss ki ek game pehle se chal rahi hai: pehle wo khatam ho.";
                                    break;
                                case 3:
                                    str3 = "Games server se jud nahi paaye: search shuru nahi hui.";
                                    break;
                                case 4:
                                    str3 = "Search bheji par server ka jawab nahi aaya: shuru hui ya nahi, pakka nahi. Screen pe 'Phir try karo' hai.";
                                    break;
                                case 5:
                                    str3 = "Connection toot gaya, isliye search ruk gayi. Screen pe 'Phir try karo' hai.";
                                    break;
                                case 6:
                                    str3 = "Bahut jaldi jaldi search: thodi der baad. Abhi kuch shuru nahi hua.";
                                    break;
                                case 7:
                                    str3 = "Online games licence walon ke liye hain: search nahi hui.";
                                    break;
                                case 8:
                                    str3 = "Server ne search mana ki. Kuch shuru nahi hua.";
                                    break;
                                default:
                                    throw new RuntimeException();
                            }
                            String str5 = us0.b == 4 ? "unreachable" : "blocked_by_policy";
                            JSONObject s5 = AbstractC8195vw.s("success", "message", str3, false);
                            if (!AbstractC2396Xa2.p(str5)) {
                                s5.put("_reason", str5);
                            }
                            return s5;
                        }
                        AbstractC2825aT0 abstractC2825aT04 = c1871Rz1.S;
                        String str6 = c1871Rz1.R;
                        C3251cA1 c3251cA13 = c1871Rz1.Q;
                        LX2.c(obj);
                        abstractC2825aT0 = abstractC2825aT04;
                        str = str6;
                        c3251cA1 = c3251cA13;
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", "Search shuru NAHI ki: match ka page screen pe nahi aa paya (phone lock ho sakta hai). Random match sirf page khula ho tab dhundha jaata hai. Boss app khol ke Games -> Random match dabayein.", false);
                    if (!AbstractC2396Xa2.p("unverified")) {
                        s6.put("_reason", "unverified");
                    }
                    return s6;
                }
                C2079Tz1 c2079Tz1 = new C2079Tz1(c3251cA1, abstractC2825aT0, null);
                c1871Rz1.Q = c3251cA1;
                c1871Rz1.R = str;
                c1871Rz1.S = null;
                c1871Rz1.V = 4;
                obj = AbstractC6067nP2.e(10000L, c2079Tz1, c1871Rz1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str;
                c3251cA12 = c3251cA1;
                abstractC2825aT02 = (AbstractC2825aT0) obj;
                if (abstractC2825aT02 == null) {
                }
                c3251cA12.getClass();
                switch (str2.hashCode()) {
                    case -1367590532:
                        break;
                    case -898031821:
                        break;
                    case 3333076:
                        break;
                    case 94627584:
                        break;
                }
                if (!(abstractC2825aT02 instanceof YS0)) {
                }
            }
        }
        c1871Rz1 = new C1871Rz1(this, cs);
        obj = c1871Rz1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1871Rz1.V;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C2183Uz1 c2183Uz1;
        int i;
        C3251cA1 c3251cA1;
        C0308Cy1 c0308Cy1;
        String str;
        String str2;
        if (cs instanceof C2183Uz1) {
            c2183Uz1 = (C2183Uz1) cs;
            int i2 = c2183Uz1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2183Uz1.T = i2 - Integer.MIN_VALUE;
                Object obj = c2183Uz1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2183Uz1.T;
                if (i != 0) {
                    LX2.c(obj);
                    c2183Uz1.Q = this;
                    c2183Uz1.T = 1;
                    if (l(3000L, c2183Uz1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3251cA1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3251cA1 = c2183Uz1.Q;
                    LX2.c(obj);
                }
                c0308Cy1 = (C0308Cy1) c3251cA1.i().e.N.getValue();
                int i3 = 0;
                boolean z = ((C2379Ww1) c3251cA1.i().c.N.getValue()).a != 6;
                if (!c0308Cy1.b.isEmpty()) {
                    C5756mA1 c5756mA1 = c0308Cy1.a;
                    if (c5756mA1 == null || (str2 = AbstractC6454oy.g(new StringBuilder("Boss ki apni ID: "), c5756mA1.a, ".")) == null) {
                        str2 = "";
                    }
                    return AbstractC8195vw.s("success", "message", "Boss ki friend list khaali hai. Games with Maya -> Dost me dost ki ID daal ke jodo. ".concat(str2), true);
                }
                StringBuilder sb = new StringBuilder(z ? "Dost (abhi ka haal): " : "Dost (server se abhi jude nahi, ye pichhla haal hai): ");
                for (C4628hf0 c4628hf0 : SK.l0(SK.k0(c0308Cy1.b, new C8403wl1(11)), 20)) {
                    int ordinal = c4628hf0.c.ordinal();
                    if (ordinal == 0) {
                        str = "online";
                    } else if (ordinal == 1) {
                        str = "game khel rahe hain";
                    } else if (ordinal == 2) {
                        str = "offline";
                    } else {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        str = "pata nahi";
                    }
                    String str3 = c4628hf0.b;
                    if (AbstractC2396Xa2.p(str3)) {
                        str3 = c4628hf0.a;
                    }
                    sb.append(((Object) str3) + " (" + str + "); ");
                }
                Iterable iterable = (Iterable) c3251cA1.i().g.N.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    C0623Fz0 c0623Fz0 = (C0623Fz0) obj2;
                    if (!c0623Fz0.c && !c0623Fz0.f.O) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    AbstractC1815Rl1.k("Invite aaya hua hai: ", SK.R(arrayList, ", ", null, null, C5690lu1.j0, 30), ". ", sb);
                }
                List list = c0308Cy1.c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if ((!((C5879mf0) it.next()).c) && (i3 = i3 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i3 > 0) {
                    sb.append(i3 + " dosti request baaki. ");
                }
                return AbstractC8195vw.s("success", "message", AbstractC4244g8.l(sb), true);
            }
        }
        c2183Uz1 = new C2183Uz1(this, cs);
        Object obj3 = c2183Uz1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2183Uz1.T;
        if (i != 0) {
        }
        c0308Cy1 = (C0308Cy1) c3251cA1.i().e.N.getValue();
        int i32 = 0;
        if (((C2379Ww1) c3251cA1.i().c.N.getValue()).a != 6) {
        }
        if (!c0308Cy1.b.isEmpty()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:1|(2:3|(21:5|6|(1:(1:(1:(11:11|12|13|14|(1:16)|17|(1:19)|20|(1:24)|25|(2:32|(2:34|35)(1:36))(2:29|30))(2:39|40))(17:41|42|43|45|46|(1:48)|49|14|(0)|17|(0)|20|(2:22|24)|25|(1:27)|32|(0)(0)))(3:53|54|55))(5:65|(1:67)(2:82|(1:84)(2:85|(1:87)(2:88|(1:90)(1:91))))|68|(1:70)(1:81)|(2:72|73)(4:74|75|(1:77)|78))|57|58|(1:60)|61|45|46|(0)|49|14|(0)|17|(0)|20|(0)|25|(0)|32|(0)(0)))|92|6|(0)(0)|57|58|(0)|61|45|46|(0)|49|14|(0)|17|(0)|20|(0)|25|(0)|32|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        C2287Vz1 c2287Vz1;
        EnumC7579tT enumC7579tT;
        int i;
        String str;
        String str2;
        C3251cA1 c3251cA1;
        C3251cA1 c3251cA12;
        N32 n32;
        Context context;
        String str3;
        C2748aA c2748aA;
        Context context2;
        C6836qU1 c6836qU1;
        C6758qB c6758qB;
        C6836qU1 a;
        if (cs instanceof C2287Vz1) {
            c2287Vz1 = (C2287Vz1) cs;
            int i2 = c2287Vz1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2287Vz1.U = i2 - Integer.MIN_VALUE;
                Object obj = c2287Vz1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c2287Vz1.U;
                if (i != 0) {
                    LX2.c(obj);
                    KE ke = KE.a;
                    if (KE.c()) {
                        str = "chess";
                    } else {
                        KN0 kn0 = KN0.a;
                        if (KN0.b()) {
                            str = "ludo";
                        } else {
                            C3479d42 c3479d42 = C3479d42.a;
                            if (C3479d42.b()) {
                                str = "snakes";
                            } else {
                                CA ca = CA.a;
                                str = CA.b() ? "carrom" : null;
                            }
                        }
                    }
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    str2 = MainActivity.l0 ? MainActivity.o0 : null;
                    if (str != null) {
                        C4910in0 c4910in0 = C4910in0.a;
                        return str;
                    }
                    try {
                        C5056jN0 c5056jN0 = C5056jN0.a;
                        Context context3 = this.a;
                        c2287Vz1.Q = this;
                        c2287Vz1.R = str2;
                        c2287Vz1.U = 1;
                        if (c5056jN0.c(context3, c2287Vz1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } catch (Throwable unused) {
                    }
                    c3251cA1 = this;
                } else if (i == 1) {
                    str2 = c2287Vz1.R;
                    c3251cA1 = (C3251cA1) c2287Vz1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable unused2) {
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = (String) c2287Vz1.Q;
                        try {
                            LX2.c(obj);
                        } catch (Throwable unused3) {
                        }
                        c6836qU1 = new C6836qU1();
                        if (((TM0) C5056jN0.e.N.getValue()).c) {
                            c6836qU1.add("ludo");
                        }
                        if (((C8728y32) N32.e.N.getValue()).b) {
                            c6836qU1.add("snakes");
                        }
                        c6758qB = ((C0830Hz) C2748aA.i.N.getValue()).b;
                        if (c6758qB != null && !c6758qB.b()) {
                            c6836qU1.add("carrom");
                        }
                        a = AbstractC7835uU1.a(c6836qU1);
                        C4910in0 c4910in02 = C4910in0.a;
                        if (str3 == null && C4910in0.b.contains(str3)) {
                            return str3;
                        }
                        if (a.d() != 1) {
                            return (String) SK.g0(a);
                        }
                        return null;
                    }
                    str2 = c2287Vz1.R;
                    c3251cA12 = (C3251cA1) c2287Vz1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable unused4) {
                    }
                    c2748aA = C2748aA.a;
                    context2 = c3251cA12.a;
                    c2287Vz1.Q = str2;
                    c2287Vz1.R = null;
                    c2287Vz1.U = 3;
                    if (c2748aA.b(context2, c2287Vz1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str2;
                    c6836qU1 = new C6836qU1();
                    if (((TM0) C5056jN0.e.N.getValue()).c) {
                    }
                    if (((C8728y32) N32.e.N.getValue()).b) {
                    }
                    c6758qB = ((C0830Hz) C2748aA.i.N.getValue()).b;
                    if (c6758qB != null) {
                        c6836qU1.add("carrom");
                    }
                    a = AbstractC7835uU1.a(c6836qU1);
                    C4910in0 c4910in022 = C4910in0.a;
                    if (str3 == null) {
                    }
                    if (a.d() != 1) {
                    }
                }
                n32 = N32.a;
                context = c3251cA1.a;
                c2287Vz1.Q = c3251cA1;
                c2287Vz1.R = str2;
                c2287Vz1.U = 2;
                if (n32.c(context, c2287Vz1) == enumC7579tT) {
                    return enumC7579tT;
                }
                c3251cA12 = c3251cA1;
                c2748aA = C2748aA.a;
                context2 = c3251cA12.a;
                c2287Vz1.Q = str2;
                c2287Vz1.R = null;
                c2287Vz1.U = 3;
                if (c2748aA.b(context2, c2287Vz1) == enumC7579tT) {
                }
                str3 = str2;
                c6836qU1 = new C6836qU1();
                if (((TM0) C5056jN0.e.N.getValue()).c) {
                }
                if (((C8728y32) N32.e.N.getValue()).b) {
                }
                c6758qB = ((C0830Hz) C2748aA.i.N.getValue()).b;
                if (c6758qB != null) {
                }
                a = AbstractC7835uU1.a(c6836qU1);
                C4910in0 c4910in0222 = C4910in0.a;
                if (str3 == null) {
                }
                if (a.d() != 1) {
                }
            }
        }
        c2287Vz1 = new C2287Vz1(this, cs);
        Object obj2 = c2287Vz1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c2287Vz1.U;
        if (i != 0) {
        }
        n32 = N32.a;
        context = c3251cA1.a;
        c2287Vz1.Q = c3251cA1;
        c2287Vz1.R = str2;
        c2287Vz1.U = 2;
        if (n32.c(context, c2287Vz1) == enumC7579tT) {
        }
        c3251cA12 = c3251cA1;
        c2748aA = C2748aA.a;
        context2 = c3251cA12.a;
        c2287Vz1.Q = str2;
        c2287Vz1.R = null;
        c2287Vz1.U = 3;
        if (c2748aA.b(context2, c2287Vz1) == enumC7579tT) {
        }
        str3 = str2;
        c6836qU1 = new C6836qU1();
        if (((TM0) C5056jN0.e.N.getValue()).c) {
        }
        if (((C8728y32) N32.e.N.getValue()).b) {
        }
        c6758qB = ((C0830Hz) C2748aA.i.N.getValue()).b;
        if (c6758qB != null) {
        }
        a = AbstractC7835uU1.a(c6836qU1);
        C4910in0 c4910in02222 = C4910in0.a;
        if (str3 == null) {
        }
        if (a.d() != 1) {
        }
    }

    public final C0204By1 i() {
        return C0204By1.Y.n(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(JSONObject jSONObject, CS cs) {
        C2391Wz1 c2391Wz1;
        int i;
        String lowerCase;
        String str;
        Object l;
        C3251cA1 c3251cA1;
        JSONObject jSONObject2;
        C4628hf0 c4628hf0;
        String str2;
        String str3;
        C3251cA1 c3251cA12;
        AbstractC4701hx1 abstractC4701hx1;
        ListIterator listIterator;
        Object obj;
        C1727Qp1 c1727Qp1;
        JSONObject jSONObject3 = jSONObject;
        if (cs instanceof C2391Wz1) {
            c2391Wz1 = (C2391Wz1) cs;
            int i2 = c2391Wz1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2391Wz1.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c2391Wz1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2391Wz1.W;
                String str4 = "game";
                if (i != 0) {
                    lowerCase = AT0.h(obj2, jSONObject3, "game").toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        lowerCase = "chess";
                    }
                    if (lowerCase.equals("shatranj")) {
                        lowerCase = "chess";
                    } else if (Q42.a(lowerCase)) {
                        lowerCase = "snakes";
                    }
                    if (!C3204bz1.b.contains(lowerCase)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Dost ke saath abhi chess, Ludo, saanp-seedhi aur carrom hain.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s.put("_reason", "not_found");
                        }
                        return s;
                    }
                    KE ke = KE.a;
                    if (!KE.c()) {
                        C3479d42 c3479d42 = C3479d42.a;
                        if (!C3479d42.b()) {
                            KN0 kn0 = KN0.a;
                            if (!KN0.b()) {
                                CA ca = CA.a;
                                if (!CA.b()) {
                                    c2391Wz1.Q = this;
                                    c2391Wz1.R = jSONObject3;
                                    c2391Wz1.S = lowerCase;
                                    c2391Wz1.W = 1;
                                    str = "_reason";
                                    l = l(6000L, c2391Wz1);
                                    if (l == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c3251cA1 = this;
                                }
                            }
                        }
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi ek game chal rahi hai; nayi bulane se pehle wo khatam ho.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s2.put("_reason", "nothing_to_do");
                    }
                    return s2;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str5 = c2391Wz1.T;
                    str3 = c2391Wz1.S;
                    C4628hf0 c4628hf02 = (C4628hf0) c2391Wz1.R;
                    c3251cA12 = c2391Wz1.Q;
                    LX2.c(obj2);
                    str4 = str5;
                    c4628hf0 = c4628hf02;
                    str = "_reason";
                    str2 = null;
                    abstractC4701hx1 = (AbstractC4701hx1) obj2;
                    List list = (List) c3251cA12.i().g.N.getValue();
                    listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj = str2;
                        } else {
                            obj = listIterator.previous();
                            C0623Fz0 c0623Fz0 = (C0623Fz0) obj;
                            if (!c0623Fz0.c || !TX2.b(c0623Fz0.d.a, c4628hf0.a)) {
                            }
                        }
                    }
                    C0623Fz0 c0623Fz02 = (C0623Fz0) obj;
                    if (!(abstractC4701hx1 instanceof C4199fx1)) {
                        if (c0623Fz02 != null) {
                            KE ke2 = KE.a;
                            Set set = KE.t;
                            set.add(c0623Fz02.a);
                            String str6 = c0623Fz02.b;
                            if (str6 != null) {
                                set.add(str6);
                            }
                        }
                        List list2 = C2954az1.a;
                        JSONObject jSONObject4 = ((C4199fx1) abstractC4701hx1).a;
                        String u = C2954az1.u("invite", jSONObject4);
                        if (u == null) {
                            c1727Qp1 = str2;
                        } else {
                            String t = C2954az1.t(jSONObject4);
                            if (t == null) {
                                t = "";
                            }
                            c1727Qp1 = new C1727Qp1(u, t);
                        }
                        if (c1727Qp1 != 0) {
                            str2 = (String) c1727Qp1.O;
                        }
                        String str7 = str2 != null ? str2 : "";
                        C0779Hm0 c0779Hm0 = EnumC0831Hz0.P;
                        if (str7.equals("ringing")) {
                            StringBuilder h = AbstractC8232w42.h(str4, " ka invite ", str3, " ke phone pe pahunch gaya: ghanti baj rahi hai (2 minute tak). Unke accept karte hi ", str4);
                            h.append(" ka board khulega aur tumhe bataya jayega. Abhi 'accept kar liya' mat bolna, sirf itna ki bula liya hai.");
                            return AbstractC8195vw.s("success", "message", h.toString(), true);
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str4, " ka invite server pe hai, par ", str3, " ka phone abhi juda nahi (unka app band ho sakta hai). 2 minute me unka phone judta hai to ghanti bajegi, warna time khatam. Boss ko sach batao: abhi unhe mila NAHI."), true);
                        if (AbstractC2396Xa2.p("unverified")) {
                            return s3;
                        }
                        s3.put(str, "unverified");
                        return s3;
                    }
                    if (!(abstractC4701hx1 instanceof C3697dx1)) {
                        if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Games server se connection toot gaya: invite nahi gaya.", false);
                            if (AbstractC2396Xa2.p("unreachable")) {
                                return s4;
                            }
                            s4.put(str, "unreachable");
                            return s4;
                        }
                        if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Invite bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi. Games -> Dost page pe dikhega.", false);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s5;
                            }
                            s5.put(str, "unverified");
                            return s5;
                        }
                        if (!(abstractC4701hx1 instanceof C4450gx1)) {
                            throw new RuntimeException();
                        }
                        JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Invite nahi gaya (", ((C4450gx1) abstractC4701hx1).a, ")."), false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s6;
                        }
                        s6.put(str, "error");
                        return s6;
                    }
                    C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                    String str8 = c3697dx1.a;
                    switch (str8.hashCode()) {
                        case -1625724613:
                            if (str8.equals("rate_limited")) {
                                JSONObject s7 = AbstractC8195vw.s("success", "message", "Abhi bahut invite bhej diye: thodi der baad. Ye wala nahi gaya.", false);
                                if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                    return s7;
                                }
                                s7.put(str, "blocked_by_policy");
                                return s7;
                            }
                            break;
                        case -906121128:
                            if (str8.equals("already")) {
                                JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str3, " ko pehle se ek invite gaya hua hai (ya koi game chal rahi hai). Naya nahi bheja."), false);
                                if (AbstractC2396Xa2.p("nothing_to_do")) {
                                    return s8;
                                }
                                s8.put(str, "nothing_to_do");
                                return s8;
                            }
                            break;
                        case -21437972:
                            if (str8.equals("blocked")) {
                                JSONObject s9 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str3, " block hain (ya unhone block kiya), invite nahi gaya."), false);
                                if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                    return s9;
                                }
                                s9.put(str, "blocked_by_policy");
                                return s9;
                            }
                            break;
                        case 2112493609:
                            if (str8.equals("not_friends")) {
                                JSONObject s10 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str3, " ab Boss ki friend list me nahi hain, invite nahi gaya."), false);
                                if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                    return s10;
                                }
                                s10.put(str, "blocked_by_policy");
                                return s10;
                            }
                            break;
                    }
                    JSONObject s11 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Invite nahi gaya ("), c3697dx1.a, ")."), false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s11;
                    }
                    s11.put(str, "error");
                    return s11;
                }
                String str9 = c2391Wz1.S;
                JSONObject jSONObject5 = (JSONObject) c2391Wz1.R;
                C3251cA1 c3251cA13 = c2391Wz1.Q;
                LX2.c(obj2);
                l = obj2;
                lowerCase = str9;
                jSONObject3 = jSONObject5;
                str = "_reason";
                c3251cA1 = c3251cA13;
                jSONObject2 = (JSONObject) l;
                if (jSONObject2 == null) {
                    return jSONObject2;
                }
                C1727Qp1 e = c3251cA1.e(jSONObject3.optString("friend"));
                c4628hf0 = (C4628hf0) e.N;
                JSONObject jSONObject6 = (JSONObject) e.O;
                if (c4628hf0 == null) {
                    return jSONObject6;
                }
                String str10 = c4628hf0.b;
                String d = FZ2.d(str10);
                switch (lowerCase.hashCode()) {
                    case -1367590532:
                        if (lowerCase.equals("carrom")) {
                            str4 = "carrom";
                            break;
                        }
                        break;
                    case -898031821:
                        if (lowerCase.equals("snakes")) {
                            str4 = "saanp-seedhi";
                            break;
                        }
                        break;
                    case 3333076:
                        if (lowerCase.equals("ludo")) {
                            str4 = "Ludo";
                            break;
                        }
                        break;
                    case 94627584:
                        if (lowerCase.equals("chess")) {
                            str4 = "chess";
                            break;
                        }
                        break;
                }
                C0204By1 i3 = c3251cA1.i();
                C5756mA1 c5756mA1 = new C5756mA1(c4628hf0.a, str10);
                c2391Wz1.Q = c3251cA1;
                c2391Wz1.R = c4628hf0;
                c2391Wz1.S = d;
                c2391Wz1.T = str4;
                c2391Wz1.W = 2;
                str2 = null;
                obj2 = i3.I(c5756mA1, lowerCase, null, c2391Wz1);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = d;
                c3251cA12 = c3251cA1;
                abstractC4701hx1 = (AbstractC4701hx1) obj2;
                List list3 = (List) c3251cA12.i().g.N.getValue();
                listIterator = list3.listIterator(list3.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                    }
                }
                C0623Fz0 c0623Fz022 = (C0623Fz0) obj;
                if (!(abstractC4701hx1 instanceof C4199fx1)) {
                }
            }
        }
        c2391Wz1 = new C2391Wz1(this, cs);
        Object obj22 = c2391Wz1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2391Wz1.W;
        String str42 = "game";
        if (i != 0) {
        }
        jSONObject2 = (JSONObject) l;
        if (jSONObject2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(JSONObject jSONObject, CS cs) {
        C2495Xz1 c2495Xz1;
        int i;
        String k;
        C3299cM1 c3299cM1;
        String str;
        EnumC7579tT enumC7579tT;
        CharSequence charSequence;
        int i2;
        String str2;
        String d;
        int a;
        EnumC7579tT enumC7579tT2;
        C3251cA1 c3251cA1;
        String str3;
        JSONObject jSONObject2;
        String str4;
        AbstractC4701hx1 abstractC4701hx1;
        if (cs instanceof C2495Xz1) {
            c2495Xz1 = (C2495Xz1) cs;
            int i3 = c2495Xz1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2495Xz1.Y = i3 - Integer.MIN_VALUE;
                Object obj = c2495Xz1.W;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c2495Xz1.Y;
                if (i != 0) {
                    LX2.c(obj);
                    List list = LC.a;
                    k = AbstractC8195vw.k("text", jSONObject);
                    if (k.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kya likhna hai? Boss se poochho.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    boolean optBoolean = jSONObject.optBoolean("confirmed", false);
                    C1727Qp1 e = e(jSONObject.optString("friend"));
                    C4628hf0 c4628hf0 = (C4628hf0) e.N;
                    JSONObject jSONObject3 = (JSONObject) e.O;
                    c3299cM1 = (C3299cM1) i().i.N.getValue();
                    C5756mA1 c5756mA1 = ((C0308Cy1) i().e.N.getValue()).a;
                    String str5 = c5756mA1 != null ? c5756mA1.a : null;
                    str = "";
                    if (str5 == null) {
                        str5 = "";
                    }
                    RL1 g = c3299cM1 != null ? c3299cM1.g(str5) : null;
                    if (c4628hf0 != null || g == null) {
                        enumC7579tT = enumC7579tT3;
                        charSequence = "needs_input";
                    } else {
                        charSequence = "needs_input";
                        C0308Cy1 c0308Cy1 = (C0308Cy1) i().e.N.getValue();
                        enumC7579tT = enumC7579tT3;
                        String str6 = g.a;
                        if (!c0308Cy1.d(str6)) {
                            Set set = AbstractC5629lf0.a;
                            if (AbstractC5629lf0.b(jSONObject.optString("friend"), Collections.singletonList(new C4628hf0(str6, g.b))) instanceof C5379kf0) {
                                i2 = 1;
                                if (c4628hf0 != null && i2 == 0) {
                                    return jSONObject3;
                                }
                                if (c4628hf0 != null || (str2 = c4628hf0.a) == null) {
                                    str2 = g.a;
                                }
                                if (c4628hf0 != null || (r5 = c4628hf0.b) == null) {
                                    String str7 = g.b;
                                }
                                d = FZ2.d(str7);
                                a = i2 == 0 ? LC.a(k, c3299cM1, false, ((C0308Cy1) i().e.N.getValue()).c(str2)) : ((C0308Cy1) i().e.N.getValue()).c(str2) ? 6 : LC.b(k);
                                if (a == 1) {
                                    switch (AbstractC8195vw.C(a)) {
                                        case 0:
                                            break;
                                        case 1:
                                            str = "Kya likhna hai?";
                                            break;
                                        case 2:
                                            str = "Message 500 akshar se lamba hai: chhota karo.";
                                            break;
                                        case 3:
                                            str = "Message me ajeeb characters hain: nahi bheja.";
                                            break;
                                        case 4:
                                            str = d.concat(" dost nahi hain: message nahi jaata.");
                                            break;
                                        case 5:
                                            str = d.concat(" block hain: message nahi jaata.");
                                            break;
                                        case 6:
                                            str = d.concat(" dost nahi hain: game me text ke liye pehle screen se 'chat request' bhejni hogi. Emoji aur quick lines bina request ke chalti hain.");
                                            break;
                                        case 7:
                                            str = d.concat(" ne chat request ka jawab abhi nahi diya: text tab tak nahi jaata.");
                                            break;
                                        case 8:
                                            str = d.concat(" ne is game me text chat mana kiya hai.");
                                            break;
                                        case 9:
                                            str = "Koi game room nahi hai.";
                                            break;
                                        case 10:
                                            str = "Ye random group game hai (3-4 anjaan khiladi): isme text nahi jaata, sirf emoji aur quick lines. Message nahi gaya.";
                                            break;
                                        default:
                                            throw new RuntimeException();
                                    }
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", str, false);
                                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                        s2.put("_reason", "blocked_by_policy");
                                    }
                                    return s2;
                                }
                                String s3 = AbstractC5894mj.s("play:", str2);
                                if (!optBoolean || !JT1.b(s3, k)) {
                                    if (optBoolean && JT1.a(s3, k)) {
                                        JSONObject s4 = AbstractC8195vw.s("success", "message", AT0.i("Abhi kuch bheja NAHI: Boss ne 'haan' nahi bola. Message pehle suna diya tha: \"", k, "\" -> ", d, ". Unke saaf 'haan' ke baad hi dobara call karo."), false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                            s4.put("_reason", charSequence);
                                        }
                                        return s4;
                                    }
                                    JT1.e(JT1.a, s3, k);
                                    str = optBoolean ? " (confirmed=true pehli baar me nahi chalta: pehle Boss sune.)" : "";
                                    StringBuilder o = AbstractC8195vw.o("CONFIRM_REQUIRED - abhi kuch bheja NAHI. ", d, " ko ye message jayega: \"", k, "\". Boss ko EK BAAR sunao aur poochho 'bhejun?'. Saaf 'haan' ke baad YAHI tool dobara call karo, same friend aur same text, confirmed=true. 'Nahi' bole to kuch mat karo.");
                                    o.append(str);
                                    return AbstractC8195vw.s("success", "message", o.toString(), true);
                                }
                                c2495Xz1.Q = this;
                                c2495Xz1.R = k;
                                c2495Xz1.S = c3299cM1;
                                c2495Xz1.T = str2;
                                c2495Xz1.U = d;
                                c2495Xz1.V = i2;
                                c2495Xz1.Y = 1;
                                obj = l(6000L, c2495Xz1);
                                enumC7579tT2 = enumC7579tT;
                                if (obj == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                c3251cA1 = this;
                                str3 = str2;
                            }
                        }
                    }
                    i2 = 0;
                    if (c4628hf0 != null) {
                    }
                    if (c4628hf0 != null) {
                    }
                    str2 = g.a;
                    if (c4628hf0 != null) {
                    }
                    String str72 = g.b;
                    d = FZ2.d(str72);
                    if (i2 == 0) {
                    }
                    if (a == 1) {
                    }
                } else if (i == 1) {
                    i2 = c2495Xz1.V;
                    d = c2495Xz1.U;
                    str3 = c2495Xz1.T;
                    C3299cM1 c3299cM12 = c2495Xz1.S;
                    k = c2495Xz1.R;
                    c3251cA1 = (C3251cA1) c2495Xz1.Q;
                    LX2.c(obj);
                    c3299cM1 = c3299cM12;
                    enumC7579tT2 = enumC7579tT3;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = c2495Xz1.V;
                        str4 = (String) c2495Xz1.Q;
                        LX2.c(obj);
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        if (!(abstractC4701hx1 instanceof C4199fx1)) {
                            boolean optBoolean2 = ((C4199fx1) abstractC4701hx1).a.optBoolean("delivered", true);
                            if (i2 != 0 || optBoolean2) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Message ", str4, " ko pahunch gaya."), true);
                            }
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Message server pe hai; ", str4, " ka phone abhi juda nahi, app khulte hi unhe milega. Abhi padha nahi gaya."), true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s5;
                            }
                            s5.put("_reason", "unverified");
                            return s5;
                        }
                        if (!(abstractC4701hx1 instanceof C3697dx1)) {
                            if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                                JSONObject s6 = AbstractC8195vw.s("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                                if (AbstractC2396Xa2.p("unreachable")) {
                                    return s6;
                                }
                                s6.put("_reason", "unreachable");
                                return s6;
                            }
                            if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                                JSONObject s7 = AbstractC8195vw.s("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                                if (AbstractC2396Xa2.p("unverified")) {
                                    return s7;
                                }
                                s7.put("_reason", "unverified");
                                return s7;
                            }
                            if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                throw new RuntimeException();
                            }
                            JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Message nahi gaya (", ((C4450gx1) abstractC4701hx1).a, ")."), false);
                            if (AbstractC2396Xa2.p("error")) {
                                return s8;
                            }
                            s8.put("_reason", "error");
                            return s8;
                        }
                        C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                        String str8 = c3697dx1.a;
                        switch (str8.hashCode()) {
                            case -1625724613:
                                if (str8.equals("rate_limited")) {
                                    JSONObject s9 = AbstractC8195vw.s("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                                    if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                        return s9;
                                    }
                                    s9.put("_reason", "blocked_by_policy");
                                    return s9;
                                }
                                break;
                            case -21437972:
                                if (str8.equals("blocked")) {
                                    JSONObject s10 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str4, " block hain: message nahi gaya."), false);
                                    if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                        return s10;
                                    }
                                    s10.put("_reason", "blocked_by_policy");
                                    return s10;
                                }
                                break;
                            case 247578960:
                                if (str8.equals("room_closed")) {
                                    JSONObject s11 = AbstractC8195vw.s("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                                        return s11;
                                    }
                                    s11.put("_reason", "nothing_to_do");
                                    return s11;
                                }
                                break;
                            case 2112493609:
                                if (str8.equals("not_friends")) {
                                    JSONObject s12 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str4, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                                    if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                        return s12;
                                    }
                                    s12.put("_reason", "blocked_by_policy");
                                    return s12;
                                }
                                break;
                        }
                        JSONObject s13 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Message nahi gaya ("), c3697dx1.a, ")."), false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s13;
                        }
                        s13.put("_reason", "error");
                        return s13;
                    }
                    i2 = c2495Xz1.V;
                    str4 = (String) c2495Xz1.Q;
                    LX2.c(obj);
                    abstractC4701hx1 = (AbstractC4701hx1) obj;
                    if (!(abstractC4701hx1 instanceof C4199fx1)) {
                    }
                }
                jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return jSONObject2;
                }
                C0204By1 i4 = c3251cA1.i();
                c2495Xz1.Q = d;
                c2495Xz1.R = null;
                c2495Xz1.S = null;
                c2495Xz1.T = null;
                c2495Xz1.U = null;
                c2495Xz1.V = i2;
                if (i2 != 0) {
                    c2495Xz1.Y = 2;
                    obj = i4.F(c3299cM1.a, k, c2495Xz1);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    str4 = d;
                    abstractC4701hx1 = (AbstractC4701hx1) obj;
                    if (!(abstractC4701hx1 instanceof C4199fx1)) {
                    }
                } else {
                    c2495Xz1.Y = 3;
                    obj = i4.H(str3, k, c2495Xz1);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    str4 = d;
                    abstractC4701hx1 = (AbstractC4701hx1) obj;
                    if (!(abstractC4701hx1 instanceof C4199fx1)) {
                    }
                }
            }
        }
        c2495Xz1 = new C2495Xz1(this, cs);
        Object obj2 = c2495Xz1.W;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c2495Xz1.Y;
        if (i != 0) {
        }
        jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(long j, CS cs) {
        C2599Yz1 c2599Yz1;
        Object obj;
        int i;
        C3251cA1 c3251cA1;
        JSONObject s;
        if (cs instanceof C2599Yz1) {
            c2599Yz1 = (C2599Yz1) cs;
            int i2 = c2599Yz1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2599Yz1.T = i2 - Integer.MIN_VALUE;
                obj = c2599Yz1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2599Yz1.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (((C2379Ww1) i().c.N.getValue()).a == 6) {
                        return null;
                    }
                    i().t("voice");
                    C2750aA1 c2750aA1 = new C2750aA1(this, null);
                    c2599Yz1.Q = this;
                    c2599Yz1.T = 1;
                    obj = AbstractC6067nP2.e(j, c2750aA1, c2599Yz1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3251cA1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3251cA1 = c2599Yz1.Q;
                    LX2.c(obj);
                }
                if (((C2379Ww1) obj) == null) {
                    return null;
                }
                C2379Ww1 c2379Ww1 = (C2379Ww1) c3251cA1.i().c.N.getValue();
                int C = AbstractC8195vw.C(c2379Ww1.a);
                if (C == 1) {
                    s = AbstractC8195vw.s("success", "message", "Dost ke saath games licence walon ke liye hain: is phone pe licence active nahi.", false);
                    if (!AbstractC2396Xa2.p("unlicensed")) {
                        s.put("_reason", "unlicensed");
                    }
                } else if (C == 7) {
                    s = AbstractC8195vw.s("success", "message", "Boss ki games ID abhi doosre phone pe khuli hai, isliye yahan se kuch nahi gaya. Games page pe 'Phir se try karo'.", false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                        s.put("_reason", "blocked_by_policy");
                    }
                } else if (C != 8) {
                    s = AbstractC8195vw.s("success", "message", "Games server se abhi jud nahi paaye: kuch nahi gaya. Internet dekh ke dobara.", false);
                    if (!AbstractC2396Xa2.p("unreachable")) {
                        s.put("_reason", "unreachable");
                    }
                } else {
                    s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Games server ne mana kiya ("), c2379Ww1.c, "). Kuch nahi gaya."), false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                        s.put("_reason", "blocked_by_policy");
                    }
                }
                return s;
            }
        }
        c2599Yz1 = new C2599Yz1(this, cs);
        obj = c2599Yz1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2599Yz1.T;
        if (i != 0) {
        }
        if (((C2379Ww1) obj) == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:10:0x007c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        C3001bA1 c3001bA1;
        int i;
        C1310Mp0 c1310Mp0;
        int i2;
        int i3;
        if (cs instanceof C3001bA1) {
            c3001bA1 = (C3001bA1) cs;
            int i4 = c3001bA1.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3001bA1.V = i4 - Integer.MIN_VALUE;
                Object obj = c3001bA1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3001bA1.V;
                if (i != 0) {
                    LX2.c(obj);
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    String concat = "play_match/".concat(str);
                    if (MainActivity.l0) {
                        MainActivity.m0.i(concat);
                    } else {
                        try {
                            Context context = this.a;
                            Intent intent = new Intent(this.a, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", concat);
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    i2 = 30;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c3001bA1.S;
                    i2 = c3001bA1.R;
                    c1310Mp0 = c3001bA1.Q;
                    LX2.c(obj);
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, "play_match/{game}")) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 < i2) {
                        c3001bA1.Q = c1310Mp0;
                        c3001bA1.R = i2;
                        c3001bA1.S = i3;
                        c3001bA1.V = 1;
                        if (AbstractC4040fJ2.d(100L, c3001bA1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1310Mp0.getClass();
                        if (!MainActivity.l0) {
                        }
                        i3++;
                        if (i3 < i2) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c3001bA1 = new C3001bA1(this, cs);
        Object obj2 = c3001bA1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3001bA1.V;
        if (i != 0) {
        }
    }
}
