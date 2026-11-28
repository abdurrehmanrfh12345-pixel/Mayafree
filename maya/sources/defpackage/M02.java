package defpackage;

import java.io.File;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class M02 implements InterfaceC6659pm2 {
    public static final List e = TK.m("thoda sa nakhra — jaane ka mann nahi hai tumhara", "pyaar bhari fikr — khana, neend, dhyaan rakhna", "us mazaak pe ek chhoti si chhed jo abhi chal raha tha", "aaj ki baat ka ek pyaara sa yaad-dilaana", "seedha, sweet, chhota — bas ek line", "halki si udaasi ki wo ja rahe hain, par has ke", "excited — kal ke liye, ya jo plan tha uske liye");
    public final C5843mW0 a;
    public final long b = 2000;
    public final List c = Collections.singletonList("go_to_sleep");
    public final Object d = new Object();

    public M02(C5843mW0 c5843mW0) {
        this.a = c5843mW0;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("go_to_sleep"));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r5v16, types: [zy0, xy0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a0 -> B:10:0x00a3). Please report as a decompilation issue!!! */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        L02 l02;
        M02 m02;
        int i;
        K02 d;
        long j;
        M02 m022;
        String str2;
        String str3;
        C0025Af2 u;
        String c;
        String str4;
        String g;
        if (cs instanceof L02) {
            l02 = (L02) cs;
            int i2 = l02.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l02.U = i2 - Integer.MIN_VALUE;
                m02 = this;
                Object obj = l02.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = l02.U;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = l02.R;
                    m022 = l02.Q;
                    LX2.c(obj);
                    d = m022.d();
                    if (!d.a) {
                        long currentTimeMillis = System.currentTimeMillis();
                        C8266wD0 c8266wD0 = C8266wD0.a;
                        long j2 = C8266wD0.c;
                        L02 l022 = l02;
                        boolean z = d.b != 8;
                        if (currentTimeMillis - j < m022.b && (!z || (j2 > 0 && currentTimeMillis - j2 < 700))) {
                            l02 = l022;
                            l02.Q = m022;
                            l02.R = j;
                            l02.U = 1;
                            if (AbstractC4040fJ2.d(100L, l02) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            d = m022.d();
                            if (!d.a) {
                            }
                        }
                    }
                    File file = W5.a;
                    switch (d.b) {
                        case 1:
                            str2 = null;
                            str3 = "asked";
                            break;
                        case 2:
                            str2 = null;
                            str3 = "typed";
                            break;
                        case 3:
                            str2 = null;
                            str3 = "asked_earlier";
                            break;
                        case 4:
                            str2 = null;
                            str3 = "answered_her";
                            break;
                        case 5:
                            str2 = null;
                            str3 = "app_ending";
                            break;
                        case 6:
                            str2 = null;
                            str3 = "weak_only";
                            break;
                        case 7:
                            str2 = null;
                            str3 = "other_words";
                            break;
                        case 8:
                            str2 = null;
                            str3 = "no_words";
                            break;
                        default:
                            throw null;
                    }
                    W5.c("SLEEP gate " + str3 + " waited_ms=" + (System.currentTimeMillis() - j));
                    if (d.a) {
                        int i3 = d.b;
                        String str5 = d.c;
                        if (str5 == null) {
                            g = "Nahi soyi - user ne abhi kuch bola ya likha hi nahi jo sone ko kahe. Tum jaag rahi ho aur sun rahi ho: bye, good night ya 'chup ho rahi hoon' MAT bolo, aur khud se baat khatam MAT karo. Chup raho ya baat wahin se jaari rakho; jab user khud 'so jao' / 'bye' bole ya likhe, tab ye tool call karo.";
                        } else {
                            boolean z2 = i3 == 6;
                            g = AbstractC6454oy.g(AbstractC8195vw.o("Nahi soyi — user ne sone/chup hone ko nahi bola tha (suna: \"", AbstractC1564Pa2.p0(60, str5), "\"). ", z2 ? "'Theek hai', 'ok', 'chalo', 'ruko', 'rehne do' jaise shabd akele sone ko nahi kehte (wo sirf haan ya 'ye kaam chhodo' hain). " : "", "Tum jaag rahi ho aur sun rahi ho: bye, good night ya 'chup ho rahi hoon' MAT bolo. "), z2 ? "Baat wahin se jaari rakho; " : "Ab usi baat ka jawab do: usme koi kaam kaha hai to wo ABHI sahi tool se karo, sawaal hai to jawab do, baat saaf nahi thi to chhote me ek baar poochh lo ki kya chahiye. TV, koi aur ya shor tha (tumse nahi kaha) to koi tool mat chalao. Is baat pe go_to_sleep dobara MAT karna; ", "agar user sach me 'so jao' bole tabhi ye tool call karo.");
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", g, false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    synchronized (m022.d) {
                        C5843mW0 c5843mW0 = m022.a;
                        long j3 = c5843mW0.a.O3;
                        if (j3 > 0 && System.currentTimeMillis() - j3 < c5843mW0.a.P3 + 5000) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            jSONObject2.put("message", "Sone ki tayyari ho chuki hai. Bas apni ek bye line bolo (agar nahi boli) — go_to_sleep dobara MAT call karna.");
                            return jSONObject2;
                        }
                        m022.a.b();
                        C2885ai0 c2885ai0 = AbstractC4389gi0.b;
                        int i4 = Calendar.getInstance().get(11);
                        synchronized (c2885ai0) {
                            if (c2885ai0.b()) {
                                WW ww = c2885ai0.d;
                                if (ww != null && (u = ww.u(((Number) c2885ai0.a.a()).longValue())) != null) {
                                    if (!u.e && !c2885ai0.e.a) {
                                        long j4 = u.d;
                                        if (j4 >= 300000 && u.c < Math.max(180000L, (long) (j4 * 0.3d))) {
                                            long f = BU2.f((u.c + 59999) / 60000, 1L);
                                            C6909qm2 c6909qm2 = C6909qm2.a;
                                            c = C6909qm2.c("gfShortTime", new C1727Qp1("minutes", String.valueOf(f)), new C1727Qp1("usual", String.valueOf(u.d / 60000)));
                                        } else if ((i4 >= 22 || i4 < 5) && u.c >= 600000 && c2885ai0.e.a(false)) {
                                            C6909qm2 c6909qm22 = C6909qm2.a;
                                            c = C6909qm2.c("gfTears", new C1727Qp1("kind", "night"));
                                            if (c != null) {
                                                C3887ei0 c3887ei0 = c2885ai0.e;
                                                c3887ei0.h = c3887ei0.g;
                                            }
                                        }
                                        str2 = c;
                                    }
                                }
                            }
                        }
                        int i5 = Calendar.getInstance().get(11);
                        List list = e;
                        CE1 ce1 = DE1.N;
                        if (list.isEmpty()) {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                        int size = list.size();
                        ce1.getClass();
                        String str6 = (String) SK.H(list, DE1.O.f(size));
                        boolean z3 = BU2.s(new C8704xy0(0, 2, 1), ce1) == 0;
                        String str7 = (4 > i5 || i5 >= 12) ? (12 > i5 || i5 >= 17) ? (17 > i5 || i5 >= 21) ? "raat hai — good night chalega, par har baar wahi nahi" : "shaam hai — 'good night' NAHI" : "dopahar hai — 'good night' NAHI" : "subah hai — 'good night' NAHI";
                        String str8 = z3 ? "Ek baar halke se yaad dila sakti ho ki 'Wake up Maya' bolke bula lenge. " : "'Wake up Maya' ka zikr is baar mat karo. ";
                        StringBuilder o = AbstractC8195vw.o("Soyi nahi abhi — pehle bye bolo, uske baad main sone jaungi. Abhi ", str7, ". Is baar ka andaaz: ", str6, ". Bye us baat se nikle jo abhi chal rahi thi — jo plan bataya, jo mood tha, jo mazaak chal raha tha. Ek-do line, bas. Ye jumle BILKUL nahi: 'sapno me milte hain', 'sapne acche aayein', 'main so rahi hoon', 'main chup ho jaati hoon', 'Wake up Maya bolke jaga lena', 'zaroorat pade to bula lena'. ");
                        o.append(str8);
                        String sb = o.toString();
                        if (str2 == null || (str4 = str2.concat(" ")) == null) {
                            str4 = "";
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(sb, str4, "Is bye ke liye go_to_sleep ek hi baar kaafi hai — bye bolte waqt dobara call MAT karna. (Agar ye sona radd ho jaye aur user baad me PHIR sone ko kahe, tab dobara call karna.)"), true);
                    }
                }
                LX2.c(obj);
                if (!TX2.b(str, "go_to_sleep")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                d = d();
                j = currentTimeMillis2;
                m022 = m02;
                if (!d.a) {
                }
                File file2 = W5.a;
                switch (d.b) {
                }
                W5.c("SLEEP gate " + str3 + " waited_ms=" + (System.currentTimeMillis() - j));
                if (d.a) {
                }
            }
        }
        m02 = this;
        l02 = new L02(m02, cs);
        Object obj2 = l02.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = l02.U;
        if (i == 0) {
        }
    }

    public final K02 d() {
        boolean z;
        String c = C8266wD0.c(3, 0L);
        long j = C8266wD0.c;
        String c2 = C8266wD0.c(2, 60000L);
        String e2 = C8266wD0.e(3, 0L);
        long j2 = C8266wD0.f;
        String F = C3841eW2.F(3, 0L);
        C5843mW0 c5843mW0 = this.a;
        c5843mW0.getClass();
        if (System.currentTimeMillis() - c5843mW0.a.N3 < 90000) {
            return new K02(null, 5, true);
        }
        if (c == null || !(!AbstractC2396Xa2.p(c))) {
            c = null;
        }
        if (e2 == null || !(!AbstractC2396Xa2.p(e2))) {
            e2 = null;
        }
        boolean z2 = e2 != null && (c == null || j2 >= j);
        if (z2) {
            c = e2;
        }
        if (c == null) {
            if (c2 == null || !(!AbstractC2396Xa2.p(c2)) || (e2 != null && j <= j2)) {
                c2 = null;
            }
            return (c2 == null || AbstractC5749m82.g(c2) != 1) ? new K02(null, 8, false) : new K02(c2, 3, true);
        }
        if (AbstractC5749m82.g(c) == 1) {
            return new K02(c, z2 ? 2 : 1, true);
        }
        String obj = AbstractC1564Pa2.s0(c).toString();
        if (obj == null) {
            obj = "";
        }
        if (obj.length() != 0) {
            String g = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(obj)), " ");
            if (!AbstractC5749m82.a(g)) {
                List list = (List) AbstractC5749m82.w.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC1564Pa2.x(g, (String) it.next(), false)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        }
        z = false;
        if (z) {
            Map map = AbstractC5749m82.a;
            String obj2 = F != null ? AbstractC1564Pa2.s0(F).toString() : null;
            String str = obj2 != null ? obj2 : "";
            if (str.length() != 0) {
                String g2 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str)), " ");
                List list2 = AbstractC5749m82.x;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(g2, (String) it2.next(), false)) {
                            return new K02(c, 4, true);
                        }
                    }
                }
            }
        }
        return new K02(c, z ? 6 : 7, false);
    }
}
