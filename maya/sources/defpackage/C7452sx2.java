package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: sx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7452sx2 implements InterfaceC6659pm2 {
    public final Context a;
    public final C5843mW0 b;
    public final List c = TK.m("enroll_voice", "list_voices", "remove_voice", "set_voice_role", "arm_guard", "disarm_guard", "whose_voice", "set_listen_mode");

    public C7452sx2(C5843mW0 c5843mW0, Context context) {
        this.a = context;
        this.b = c5843mW0;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("enroll_voice"), C0573Fm2.a("list_voices"), C0573Fm2.a("remove_voice"), C0573Fm2.a("set_voice_role"), C0573Fm2.a("arm_guard"), C0573Fm2.a("disarm_guard"), C0573Fm2.a("whose_voice"), C0573Fm2.a("set_listen_mode"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        switch (str.hashCode()) {
            case -1640380670:
                if (str.equals("arm_guard")) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    if (!C2172Uw2.t()) {
                        return AbstractC8195vw.s("success", "message", "Pehle apni awaaz boss ke roop me save karo ('meri awaaz save karlo'), tabhi guard mode ka matlab banega.", false);
                    }
                    if (!C2172Uw2.z()) {
                        C2172Uw2.U(true);
                    }
                    C2172Uw2.p();
                    C2172Uw2.o = true;
                    C2172Uw2.A = 0L;
                    C2172Uw2.B = 0;
                    C2172Uw2.h();
                    C2172Uw2.y = 0L;
                    C2172Uw2.O = false;
                    C2172Uw2.T();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Guard mode ON 🔴 — main phone ki nigrani kar rahi hoon. Koi anjaan aawaz chhedchhad karegi to pehle warning dungi, phir phone lock kar dungi. Aaram se jao boss 😎.");
                    return jSONObject2;
                }
                break;
            case -1212809026:
                if (str.equals("set_listen_mode")) {
                    String optString = jSONObject.optString("mode");
                    if (!AbstractC1564Pa2.s0(optString).toString().toLowerCase(Locale.ROOT).equals("everyone")) {
                        C2172Uw2 c2172Uw22 = C2172Uw2.a;
                        if (!C2172Uw2.t()) {
                            return AbstractC8195vw.s("success", "message", "Pehle apni awaaz save karo ('meri awaaz save karlo') — tabhi main pehchan paungi ki sirf kiski sunni hai.", false);
                        }
                    }
                    C2172Uw2 c2172Uw23 = C2172Uw2.a;
                    String V = C2172Uw2.V(optString);
                    if (V == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Do hi mode hain: sabki suno (everyone) ya sirf ", C2172Uw2.d(), " ki (boss). Family wala alag mode ab nahi hai — kaunsa chahiye?"), false);
                    }
                    if (!C2172Uw2.z() && !V.equals("everyone")) {
                        C2172Uw2.U(true);
                    }
                    return V.equals("boss") ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ho gaya 🎧 — ab main SIRF ", C2172Uw2.d(), " ki awaaz sunungi. Baaki log kitna bhi bolein, unki awaaz mujh tak aayegi hi nahi. Wapas normal karne ke liye 'sabki suno' bol dena."), true) : AbstractC8195vw.s("success", "message", "Ab main sabki awaaz sun rahi hoon — filter off.", true);
                }
                break;
            case -508114505:
                if (str.equals("remove_voice")) {
                    String optString2 = jSONObject.optString("name");
                    if (AbstractC2396Xa2.p(optString2)) {
                        return AbstractC8195vw.s("success", "message", "Kiski awaaz hataun? Naam batao.", false);
                    }
                    C2172Uw2 c2172Uw24 = C2172Uw2.a;
                    return C2172Uw2.P(optString2) ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString2, "' ki awaaz meri yaad se hata di."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString2, "' naam ki koi enrolled awaaz nahi mili."), false);
                }
                break;
            case -492126119:
                if (str.equals("enroll_voice")) {
                    return d(jSONObject.optString("name"), jSONObject.optString("role"), cs);
                }
                break;
            case -274924861:
                if (str.equals("whose_voice")) {
                    return e(cs);
                }
                break;
            case -211505312:
                if (str.equals("set_voice_role")) {
                    String optString3 = jSONObject.optString("name");
                    String optString4 = jSONObject.optString("role");
                    if (AbstractC2396Xa2.p(optString3) || AbstractC2396Xa2.p(optString4)) {
                        return AbstractC8195vw.s("success", "message", "Naam aur naya role dono batao.", false);
                    }
                    C2172Uw2 c2172Uw25 = C2172Uw2.a;
                    C2172Uw2.p();
                    synchronized (C2172Uw2.j) {
                        try {
                            int x = C2172Uw2.x(optString3);
                            if (x < 0) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString3, "' naam ki koi enrolled awaaz nahi mili."), false);
                            }
                            ((JSONObject) C2172Uw2.k.get(x)).put("role", C2172Uw2.J(optString4));
                            C2172Uw2.h();
                            if (C2172Uw2.J(optString4).equals("boss")) {
                                C2172Uw2.p = ((JSONObject) C2172Uw2.k.get(x)).optString("name");
                                C2172Uw2.T();
                            }
                            C2172Uw2.S();
                            return AbstractC8195vw.s("success", "message", AT0.i("'", optString3, "' ka role ab ", C2172Uw2.J(optString4), " kar diya."), true);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                break;
            case 544883778:
                if (str.equals("list_voices")) {
                    C2172Uw2 c2172Uw26 = C2172Uw2.a;
                    ArrayList A = C2172Uw2.A();
                    if (A.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi awaaz enrolled nahi hai. 'meri awaaz save karlo' bolo.", true);
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Enrolled voices:\n", SK.R(A, "\n", null, null, C7686tt2.f0, 30), C2172Uw2.o ? " · Guard mode ON 🔴" : ""), true);
                }
                break;
            case 1852408372:
                if (str.equals("disarm_guard")) {
                    C2172Uw2 c2172Uw27 = C2172Uw2.a;
                    C2172Uw2.l();
                    C2172Uw2.A = 0L;
                    C2172Uw2.B = 0;
                    C2172Uw2.K = 0L;
                    return AbstractC8195vw.s("success", "message", "Guard mode OFF — welcome back boss 🥰. Ab sab normal hai.", true);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0224, code lost:
    
        if (r6 == null) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, CS cs) {
        C6703px2 c6703px2;
        int i;
        char c;
        float[] fArr;
        I72 i72;
        Object obj;
        String str3;
        if (cs instanceof C6703px2) {
            c6703px2 = (C6703px2) cs;
            int i2 = c6703px2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6703px2.S = i2 - Integer.MIN_VALUE;
                Object obj2 = c6703px2.Q;
                Object obj3 = EnumC7579tT.N;
                i = c6703px2.S;
                if (i != 0) {
                    LX2.c(obj2);
                    I72 g = I72.g.g(this.a);
                    if (g == null) {
                        return AbstractC8195vw.s("success", "message", "Speaker recognition model abhi is phone pe nahi hai — Settings → Voice Guardian me 'Recognition model' se download hota hai (Powerful ya Light). Tab tak awaaz save nahi ho sakti.", false);
                    }
                    String obj4 = AbstractC1564Pa2.s0(str).toString();
                    if (obj4.length() == 0) {
                        C2172Uw2 c2172Uw2 = C2172Uw2.a;
                        obj4 = !C2172Uw2.t() ? "Boss" : "Someone";
                    }
                    String str4 = obj4;
                    String obj5 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj5.length() == 0) {
                        C2172Uw2 c2172Uw22 = C2172Uw2.a;
                        obj5 = !C2172Uw2.t() ? "boss" : "guest";
                    }
                    String str5 = obj5;
                    Map map = AbstractC5749m82.a;
                    String c2 = C8266wD0.c(3, 0L);
                    String obj6 = c2 != null ? AbstractC1564Pa2.s0(c2).toString() : null;
                    if (obj6 == null) {
                        obj6 = "";
                    }
                    if (obj6.length() == 0) {
                        c = 5;
                    } else {
                        String g2 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(obj6)), " ");
                        List list = AbstractC5749m82.n;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC1564Pa2.x(g2, (String) it.next(), false)) {
                                    c = 2;
                                    break;
                                }
                            }
                        }
                        List list2 = AbstractC5749m82.m;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC1564Pa2.x(g2, (String) it2.next(), false)) {
                                    c = 1;
                                    break;
                                }
                            }
                        }
                        List list3 = AbstractC5749m82.o;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC1564Pa2.x(g2, (String) it3.next(), false)) {
                                    c = 3;
                                    break;
                                }
                            }
                        }
                        c = 4;
                    }
                    if (c == 3) {
                        C2172Uw2 c2172Uw23 = C2172Uw2.a;
                        if (C2172Uw2.t()) {
                            c6703px2.S = 1;
                            obj2 = e(c6703px2);
                            if (obj2 == obj3) {
                                return obj3;
                            }
                        }
                    }
                    if (c == 4) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Awaaz save NAHI ki: user ki abhi ki baat me awaaz save karne ka zikr nahi tha. Agar unhone yahi maanga tha to ek line me poochho: \"Aapki awaaz save karun? To bolo 'meri awaaz save karo'.\" Warna is baat ko chhod do aur unki asli baat ka jawab do.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    R72 r72 = this.b.a.S1;
                    if (r72 != null) {
                        synchronized (r72.e) {
                            int i3 = r72.h;
                            if (i3 < 32000) {
                                fArr = new float[0];
                            } else {
                                float[] fArr2 = new float[i3];
                                int i4 = i3 < 160000 ? 0 : r72.g;
                                for (int i5 = 0; i5 < i3; i5++) {
                                    fArr2[i5] = r72.f[(i4 + i5) % 160000];
                                }
                                fArr = fArr2;
                            }
                        }
                    } else {
                        fArr = new float[0];
                    }
                    if (fArr.length < 8000) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi thodi der aur bolo phir se — main tumhari awaaz theek se sun ke save karungi. (2-3 second saaf bolo, phir dobara 'meri awaaz save karlo' bolo.)", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    float[] b = C2994b82.d.p(this.a).b(fArr);
                    float length = b.length / 16000.0f;
                    if (length < 1.5f) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Tumhari awaaz theek se sunayi nahi di (sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1)), "s). Ek poora vaakya bolo, phir dobara 'meri awaaz save karlo' bolo."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s3.put("_reason", "needs_input");
                        }
                        return s3;
                    }
                    boolean z = c == 2;
                    if (!z) {
                        C2172Uw2 c2172Uw24 = C2172Uw2.a;
                        String G = C2172Uw2.G(str4);
                        if (G != null) {
                            H72 h72 = I72.g;
                            i72 = H72.e(this.a, G);
                        }
                    }
                    i72 = g;
                    float[] e = i72.e(b);
                    if (e == null) {
                        return AbstractC8195vw.s("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo, phir try karo.", false);
                    }
                    if (z) {
                        C2172Uw2 c2172Uw25 = C2172Uw2.a;
                        C2172Uw2.g(str4);
                        C1727Qp1 o = C2172Uw2.o(str4, str5, Collections.singletonList(e), g.d, 0.4f, "");
                        String str6 = (String) o.N;
                        String str7 = (String) o.O;
                        C2172Uw2.R(str6, b);
                        if (!C2172Uw2.z()) {
                            C2172Uw2.U(true);
                        }
                        return AbstractC8195vw.s("success", "message", AT0.i("Ho gaya — '", str6, "' ki purani awaaz hata ke nayi save kar di (role: ", str7, "). Aur pakka karne ke liye Settings → Voice Guardian me 'Add samples' se 4-5 aur recordings jod do."), true);
                    }
                    C1727Qp1 b2 = C2172Uw2.a.b(str4, str5, i72.d, Collections.singletonList(e));
                    EnumC1652Pw2 enumC1652Pw2 = (EnumC1652Pw2) b2.N;
                    String str8 = (String) b2.O;
                    int ordinal = enumC1652Pw2.ordinal();
                    if (ordinal == 2) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye awaaz '", str8, "' ki saved awaaz se nahi mil rahi, isliye kuch nahi badla. Agar ye koi aur hai to uska naam batao; agar tum hi ho aur awaaz naye sire se save karni hai to bolo 'meri awaaz naye sire se save karo'."), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s4;
                        }
                        s4.put("_reason", "needs_input");
                        return s4;
                    }
                    if (ordinal == 3) {
                        return AbstractC8195vw.s("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo.", false);
                    }
                    C2172Uw2.R(str8, b);
                    C2172Uw2.E();
                    if (!C2172Uw2.z()) {
                        C2172Uw2.U(true);
                    }
                    int intValue = ((Number) C2172Uw2.L(str8).N).intValue();
                    Iterator it4 = C2172Uw2.A().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next = it4.next();
                        if (TX2.b(((C7420sp2) next).N, str8)) {
                            obj = next;
                            break;
                        }
                    }
                    C7420sp2 c7420sp2 = (C7420sp2) obj;
                    if (c7420sp2 != null && (str3 = (String) c7420sp2.O) != null) {
                        str5 = str3;
                    }
                    return enumC1652Pw2 == EnumC1652Pw2.N ? AbstractC8195vw.s("success", "message", AT0.i("Ho gaya — '", str8, "' ki awaaz save ho gayi (role: ", str5, "). Pehchan aur pakki karne ke liye Settings → Voice Guardian me 'Add samples' se kuch aur recordings jod dena."), true) : AbstractC8195vw.s("success", "message", AbstractC8195vw.j("Ho gaya — '", str8, "' ki awaaz me ek aur sample jod diya (ab ", intValue, "/10). Purane samples bhi rakhe hain, isliye pehchan pehle se pakki hogi."), true);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj2);
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("User ne awaaz PEHCHANNE ko kaha tha, save karne ko nahi — isliye kuch save nahi kiya. ", ((JSONObject) obj2).optString("message")), true);
            }
        }
        c6703px2 = new C6703px2(this, cs);
        Object obj22 = c6703px2.Q;
        Object obj32 = EnumC7579tT.N;
        i = c6703px2.S;
        if (i != 0) {
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("User ne awaaz PEHCHANNE ko kaha tha, save karne ko nahi — isliye kuch save nahi kiya. ", ((JSONObject) obj22).optString("message")), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x007a, code lost:
    
        if (r14 <= 10000) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        C6953qx2 c6953qx2;
        int i;
        C1860Rw2 c1860Rw2;
        C1964Sw2 j;
        long j2;
        C1964Sw2 c1964Sw2;
        boolean z;
        boolean z2;
        if (cs instanceof C6953qx2) {
            c6953qx2 = (C6953qx2) cs;
            int i2 = c6953qx2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6953qx2.U = i2 - Integer.MIN_VALUE;
                Object obj = c6953qx2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6953qx2.U;
                if (i != 0) {
                    LX2.c(obj);
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    if (!C2172Uw2.z()) {
                        return AbstractC8195vw.s("success", "message", "Voice Guardian abhi off hai.", true);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    byte[] bArr = C7562tO2.R;
                    c1860Rw2 = null;
                    if (bArr != null) {
                        long j3 = currentTimeMillis - C7562tO2.S;
                        if (0 <= j3) {
                        }
                    }
                    bArr = null;
                    if (bArr != null) {
                        LV lv = AbstractC7349sY.b;
                        C7202rx2 c7202rx2 = new C7202rx2(bArr, null);
                        c6953qx2.Q = this;
                        c6953qx2.U = 1;
                        obj = KX2.h(lv, c7202rx2, c6953qx2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    if (c1860Rw2 != null) {
                        try {
                            File file = W5.a;
                            W5.c("GUARD whose from=asked conf=" + AbstractC2628Zg2.s(c1860Rw2.h).toLowerCase(Locale.ROOT) + " score=" + String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c1860Rw2.c)}, 1)) + " speech=" + String.format("%.1f", Arrays.copyOf(new Object[]{new Float(c1860Rw2.i)}, 1)) + "s");
                        } catch (Throwable unused) {
                        }
                    }
                    C2172Uw2 c2172Uw22 = C2172Uw2.a;
                    j = C2172Uw2.j();
                    long currentTimeMillis2 = C2172Uw2.v <= 0 ? Long.MAX_VALUE : System.currentTimeMillis() - C2172Uw2.v;
                    if (c1860Rw2 != null) {
                        boolean z3 = c1860Rw2.d;
                        c1964Sw2 = new C1964Sw2(z3 ? c1860Rw2.a : "Unknown", z3 ? c1860Rw2.b : "unknown", c1860Rw2.c, true, c1860Rw2.h, c1860Rw2.i);
                        float f = 100;
                        String format = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c1964Sw2.c * f)}, 1));
                        C2172Uw2 c2172Uw23 = C2172Uw2.a;
                        String format2 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.q * f)}, 1));
                        String format3 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.u() * f)}, 1));
                        if (!c1964Sw2.d) {
                        }
                    } else {
                        c6953qx2.Q = j;
                        c6953qx2.R = currentTimeMillis2;
                        c6953qx2.U = 2;
                        if (c2172Uw22.q(3000L, c6953qx2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j2 = currentTimeMillis2;
                        C2172Uw2 c2172Uw24 = C2172Uw2.a;
                        c1964Sw2 = C2172Uw2.j();
                        float f2 = c1964Sw2.f;
                        z = false;
                        if (f2 <= 0.0f) {
                        }
                        if (j.f >= 1.0f) {
                            z = true;
                        }
                        if (z2) {
                            c1964Sw2 = new C1964Sw2(j.a, j.b, j.c, true, j.e, j.f);
                        }
                        float f3 = 100;
                        String format4 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c1964Sw2.c * f3)}, 1));
                        C2172Uw2 c2172Uw232 = C2172Uw2.a;
                        String format22 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.q * f3)}, 1));
                        String format32 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.u() * f3)}, 1));
                        if (!c1964Sw2.d) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j2 = c6953qx2.R;
                        j = (C1964Sw2) c6953qx2.Q;
                        LX2.c(obj);
                        C2172Uw2 c2172Uw242 = C2172Uw2.a;
                        c1964Sw2 = C2172Uw2.j();
                        float f22 = c1964Sw2.f;
                        z = false;
                        z2 = f22 <= 0.0f && f22 < 1.0f;
                        if (j.f >= 1.0f && !AbstractC2628Zg2.a(j.e) && 0 <= j2 && j2 < 6001) {
                            z = true;
                        }
                        if (z2 && z) {
                            c1964Sw2 = new C1964Sw2(j.a, j.b, j.c, true, j.e, j.f);
                        }
                        float f32 = 100;
                        String format42 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c1964Sw2.c * f32)}, 1));
                        C2172Uw2 c2172Uw2322 = C2172Uw2.a;
                        String format222 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.q * f32)}, 1));
                        String format322 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C2172Uw2.u() * f32)}, 1));
                        return !c1964Sw2.d ? AbstractC8195vw.s("success", "message", AT0.i("Sirf itna bolo: 'Thoda aur bolo, pehchan nahi paayi.' (Detail, sirf poochhne par: threshold ", format222, "%, confirm awaaz ", format322, "% tak chalti hai.)"), true) : (TX2.b(c1964Sw2.a, "Unknown") || TX2.b(c1964Sw2.b, "unknown")) ? AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Sirf itna bolo: 'Pehchan nahi paayi.' (Detail, sirf poochhne par: best match ", format42, "%, chahiye ", format222, "%+, confirm awaaz "), format322, "% tak.)"), true) : AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Abhi bol rahe hain: ", c1964Sw2.a, " (role: ", c1964Sw2.b, ", match "), format42, "%)."), true);
                    }
                    LX2.c(obj);
                }
                c1860Rw2 = (C1860Rw2) obj;
                if (c1860Rw2 != null) {
                }
                C2172Uw2 c2172Uw222 = C2172Uw2.a;
                j = C2172Uw2.j();
                if (C2172Uw2.v <= 0) {
                }
                if (c1860Rw2 != null) {
                }
            }
        }
        c6953qx2 = new C6953qx2(this, cs);
        Object obj2 = c6953qx2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6953qx2.U;
        if (i != 0) {
        }
        c1860Rw2 = (C1860Rw2) obj2;
        if (c1860Rw2 != null) {
        }
        C2172Uw2 c2172Uw2222 = C2172Uw2.a;
        j = C2172Uw2.j();
        if (C2172Uw2.v <= 0) {
        }
        if (c1860Rw2 != null) {
        }
    }
}
