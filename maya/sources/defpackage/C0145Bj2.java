package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: Bj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145Bj2 implements InterfaceC6659pm2 {
    public static volatile String d;
    public static volatile String e;
    public final Context a;
    public final List b = TK.m("termux_run", "termux_run_in_ubuntu", "termux_read_more", "termux_find_in_output", "termux_open_session", "termux_status", "termux_install_package", "termux_write_file", "termux_read_file", "termux_setup_recipe", "termux_list_recipes", "termux_get_app");
    public static final Set c = AbstractC7835uU1.h("termux_read_more", "termux_find_in_output", "termux_list_recipes", "termux_get_app");
    public static final ConcurrentHashMap f = new ConcurrentHashMap();

    public C0145Bj2(Context context) {
        this.a = context;
    }

    public static JSONObject e(String str, String str2, C1596Pi2 c1596Pi2, boolean z) {
        C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
        List m = TK.m(AbstractC0141Bi2.d(c1596Pi2.a), AbstractC0141Bi2.d(c1596Pi2.b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        String R = SK.R(arrayList, "\n", null, null, null, 62);
        d = R;
        e = str;
        String j = AbstractC5894mj.j(z ? "(Ye usi run ka nateeja hai jo pehle se chal raha tha — maine ise dobara nahi chalaya.) " : "", c1596Pi2.a() ? AbstractC5894mj.j(str2, " me chal gaya (exit 0)") : AbstractC4244g8.k(str2, c1596Pi2.c, " me fail hua — exit code "));
        String str3 = c1596Pi2.a() ? null : "error";
        if (AbstractC2396Xa2.p(R)) {
            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC3830eU.j(j, ". Kuch print nahi hua.", c1596Pi2.a() ? "" : " Exit code hi ekmatra clue hai.\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), c1596Pi2.a());
            if (str3 != null && !AbstractC2396Xa2.p(str3)) {
                s.put("_reason", str3);
            }
            return s;
        }
        String b = AbstractC0141Bi2.b(1600, R);
        List a = c1596Pi2.a() ? H30.N : AbstractC0141Bi2.a(R);
        String concat = a.isEmpty() ? "" : "\n\nDhyaan dene layak lines:\n".concat(SK.R(a, "\n", null, null, null, 62));
        String str4 = c1596Pi2.d ? "\n\n(Termux ne output ko 100 KB pe kaat diya — shuruaat ka hissa gaya.)" : "";
        String str5 = c1596Pi2.a() ? "" : "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho.";
        boolean a2 = c1596Pi2.a();
        StringBuilder h = AbstractC8232w42.h(j, ".\n\n", b, concat, str4);
        h.append(str5);
        JSONObject s2 = AbstractC8195vw.s("success", "message", h.toString(), a2);
        if (str3 != null && !AbstractC2396Xa2.p(str3)) {
            s2.put("_reason", str3);
        }
        return s2;
    }

    public static String f(AbstractC2220Vi2 abstractC2220Vi2, String str) {
        int i;
        String str2;
        if (abstractC2220Vi2 instanceof C1388Ni2) {
            return UG.c0(C3138bi2.f, false);
        }
        if (abstractC2220Vi2 instanceof C1492Oi2) {
            return "Termux install hai aur permission bhi mili hui hai — dikkat sirf ye hai ki Termux abhi band pada hai aur Android ne mujhe use background me chalu nahi karne diya. User ko bolo ek baar Termux khol le aur use band na kare, phir wahi baat dobara bole. Baar-baar ho to Termux ki battery setting 'Unrestricted' kar de. 'Termux install nahi hai' ya 'permission do' MAT bolna — wo dono theek hain.";
        }
        if (abstractC2220Vi2 instanceof C1804Ri2) {
            return AbstractC1815Rl1.g("Termux ko command de hi nahi payi. System ne ye kaha: ", AbstractC1564Pa2.p0(200, ((C1804Ri2) abstractC2220Vi2).a), ". Termux install hai aur permission bhi mili hui hai, to baat un dono ki nahi hai. User se kaho ek baar Termux khol ke dekhe, phir dobara bole. Kya kharab hai iska andaza mat lagao — jo system ne kaha wahi batao.");
        }
        if (abstractC2220Vi2 instanceof C1284Mi2) {
            return "Mujhe Termux me command chalane ki permission nahi mili. Android Settings → Apps → Maya → Permissions me 'Run commands in Termux' allow kar do.";
        }
        if (abstractC2220Vi2 instanceof C1077Ki2) {
            return "Termux me external apps abhi band hain — ye ek baar ka setup hai jo tumhe khud Termux khol ke type karna padega, koi app ise apne aap nahi kar sakta. Ye line chalao:\n\nmkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings\n\nUske baad main sab kuch chala sakungi.";
        }
        if (abstractC2220Vi2 instanceof C1700Qi2) {
            C1700Qi2 c1700Qi2 = (C1700Qi2) abstractC2220Vi2;
            int i2 = c1700Qi2.a;
            String str3 = c1700Qi2.b;
            return AT0.d(i2, "Termux ne command lene se mana kar diya (error ", ")", AbstractC2396Xa2.p(str3) ^ true ? ": ".concat(AbstractC1564Pa2.p0(300, str3)) : ".");
        }
        if (abstractC2220Vi2 instanceof C1908Si2) {
            C1908Si2 c1908Si2 = (C1908Si2) abstractC2220Vi2;
            return SJ2.e(c1908Si2.a, str, "Termux", c1908Si2.b, false);
        }
        if (abstractC2220Vi2 instanceof C2116Ui2) {
            i = ((C2116Ui2) abstractC2220Vi2).a;
            str2 = " second me koi nateeja nahi aaya, aur maine dekha: Termux me iska koi process bhi nahi chal raha. Yaani ye ya to chali hi nahi, ya beech me maar di gayi (Android kabhi-kabhi Termux ke process maar deta hai). Ek baar dobara chalao; phir bhi yahi ho to termux_status chalao.";
        } else {
            if (!(abstractC2220Vi2 instanceof C2012Ti2)) {
                if (abstractC2220Vi2 instanceof C1181Li2) {
                    return "Session khul gaya.";
                }
                if (abstractC2220Vi2 instanceof C1596Pi2) {
                    return "";
                }
                throw new RuntimeException();
            }
            i = ((C2012Ti2) abstractC2220Vi2).a;
            str2 = " second me koi nateeja nahi aaya, aur Termux ne mere check ka bhi theek jawab nahi diya — to mujhe sach me nahi pata ki ye chal rahi hai, atki hai ya chali hi nahi. Andaza mat lagao aur 'ho gaya' mat bolo. termux_status chalao, aur user se kaho Termux khol ke dekh le.";
        }
        return AbstractC8195vw.j("'", str, "' ka ", i, str2);
    }

    public static /* synthetic */ Serializable p(C0145Bj2 c0145Bj2, String str, String str2, int i, int i2, MJ0 mj0, C5411kn0 c5411kn0, DS ds, int i3) {
        return c0145Bj2.o(str, str2, i, i2, (i3 & 16) != 0 ? MJ0.P : mj0, (i3 & 32) != 0 ? null : c5411kn0, ds);
    }

    public static JSONObject t(String str, String str2, C1596Pi2 c1596Pi2, C0973Ji2 c0973Ji2) {
        MZ2 mz2;
        if (c0973Ji2 != null) {
            C6139nh2 c6139nh2 = C6139nh2.a;
            mz2 = C6139nh2.t(c0973Ji2);
        } else {
            mz2 = null;
        }
        C4544hK0 c4544hK0 = mz2 instanceof C4544hK0 ? (C4544hK0) mz2 : null;
        if (c4544hK0 == null) {
            return null;
        }
        C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
        List m = TK.m(AbstractC0141Bi2.d(c1596Pi2.a), AbstractC0141Bi2.d(c1596Pi2.b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        String R = SK.R(arrayList, "\n", null, null, null, 62);
        d = R;
        e = str;
        JSONObject s = AbstractC8195vw.s("success", "message", SJ2.f(str, str2, AbstractC2396Xa2.p(R) ? "" : AbstractC0141Bi2.b(900, R), c1596Pi2.c, c4544hK0.a), true);
        if (!AbstractC2396Xa2.p("user_stopped")) {
            s.put("_reason", "user_stopped");
        }
        return s;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("termux_run"), C0573Fm2.a("termux_run_in_ubuntu"), C0573Fm2.a("termux_read_more"), C0573Fm2.a("termux_find_in_output"), C0573Fm2.a("termux_open_session"), C0573Fm2.a("termux_status"), C0573Fm2.a("termux_install_package"), C0573Fm2.a("termux_write_file"), C0573Fm2.a("termux_read_file"), C0573Fm2.a("termux_setup_recipe"), C0573Fm2.a("termux_list_recipes"), C0573Fm2.a("termux_get_app"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d8, code lost:
    
        if (r1 > 0) goto L50;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0096. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0405 A[PHI: r2
      0x0405: PHI (r2v46 java.lang.Object) = (r2v44 java.lang.Object), (r2v1 java.lang.Object) binds: [B:27:0x0402, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0404 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C5397kj2 c5397kj2;
        int i;
        JSONObject jSONObject2;
        C0145Bj2 c0145Bj2;
        Object d2;
        C0145Bj2 c0145Bj22;
        boolean z;
        List list;
        boolean z2;
        Integer num;
        Object obj;
        JSONObject jSONObject3;
        String str2 = str;
        if (cs instanceof C5397kj2) {
            c5397kj2 = (C5397kj2) cs;
            int i2 = c5397kj2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5397kj2.V = i2 - Integer.MIN_VALUE;
                C5397kj2 c5397kj22 = c5397kj2;
                Object obj2 = c5397kj22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5397kj22.V;
                if (i != 0) {
                    LX2.c(obj2);
                    if (c.contains(str2)) {
                        jSONObject2 = jSONObject;
                        c0145Bj2 = this;
                        c5397kj22.Q = null;
                        c5397kj22.R = null;
                        c5397kj22.S = null;
                        c5397kj22.V = 2;
                        c0145Bj2.getClass();
                        switch (str2.hashCode()) {
                            case -2139603371:
                                if (str2.equals("termux_read_file")) {
                                    obj = c0145Bj2.k(jSONObject2.optString("path"), c5397kj22);
                                    obj2 = obj;
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                            case -2139388882:
                                if (str2.equals("termux_read_more")) {
                                    int optInt = jSONObject2.optInt("page", 2);
                                    String str3 = d;
                                    if (str3 == null || AbstractC2396Xa2.p(str3)) {
                                        JSONObject s = AbstractC8195vw.s("success", "message", "Abhi tak koi Termux command ka output nahi hai jise aage padh sakun.", false);
                                        obj = s;
                                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                            s.put("_reason", "nothing_to_do");
                                            obj = s;
                                        }
                                    } else {
                                        C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                                        C0037Ai2 c0037Ai2 = (C0037Ai2) SK.N((optInt < 1 ? 1 : optInt) - 1, AbstractC0141Bi2.c(1600, str3));
                                        if (c0037Ai2 == null) {
                                            obj = AbstractC8195vw.s("success", "message", AbstractC8195vw.j("Itne page hain hi nahi — '", e, "' ka output ", AbstractC0141Bi2.c(1600, str3).size(), " page ka tha, bas."), false);
                                        } else {
                                            int i3 = c0037Ai2.b;
                                            String i4 = i3 < c0037Ai2.c ? AbstractC5894mj.i("\n\n(Aur peeche jaana ho to page ", i3 + 1, " bolo.)") : "\n\n(Yahi shuruaat hai, isse peeche kuch nahi.)";
                                            String str4 = e;
                                            int i5 = c0037Ai2.d;
                                            int i6 = c0037Ai2.e;
                                            int i7 = c0037Ai2.f;
                                            String str5 = c0037Ai2.a;
                                            StringBuilder q = AbstractC5894mj.q("'", i5, str4, "' — line ", " se ");
                                            AbstractC8195vw.x(q, i6, " (kul ", i7, "):\n\n");
                                            obj = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(q, str5, i4), true);
                                        }
                                    }
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case -1389358144:
                                if (str2.equals("termux_setup_recipe")) {
                                    obj = c0145Bj2.r(jSONObject2.optInt("start_at", 1), c5397kj22, jSONObject2.optString("name"));
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case -1128876079:
                                if (str2.equals("termux_open_session")) {
                                    obj = c0145Bj2.j(AbstractC1564Pa2.s0(jSONObject2.optString("command")).toString(), c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case -956091813:
                                Integer num2 = null;
                                if (str2.equals("termux_run")) {
                                    String optString = jSONObject2.optString("command");
                                    String optString2 = jSONObject2.optString("workdir");
                                    if (AbstractC2396Xa2.p(optString2)) {
                                        optString2 = "/data/data/com.termux/files/home";
                                    }
                                    if (jSONObject2.has("timeout_sec")) {
                                        z = false;
                                        int optInt2 = jSONObject2.optInt("timeout_sec", 0);
                                        Integer valueOf = Integer.valueOf(optInt2);
                                        if (optInt2 > 0) {
                                            num2 = valueOf;
                                        }
                                    } else {
                                        z = false;
                                    }
                                    obj = c0145Bj2.n(optString, optString2, num2 != null ? num2.intValue() : 30, jSONObject2.optBoolean("confirmed", z), false, jSONObject2.optBoolean("background", z), c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case -325487246:
                                if (str2.equals("termux_install_package")) {
                                    String k = AbstractC8195vw.k("packages", jSONObject2);
                                    obj = k.length() == 0 ? AbstractC8195vw.s("success", "message", "Kaunsa package install karna hai?", false) : c0145Bj2.n("pkg install -y ".concat(k), "/data/data/com.termux/files/home", 600, false, false, false, c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case -227824248:
                                if (str2.equals("termux_get_app")) {
                                    obj = c0145Bj2.h(c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case 468732037:
                                if (str2.equals("termux_find_in_output")) {
                                    String optString3 = jSONObject2.optString("text");
                                    String str6 = d;
                                    if (str6 == null || AbstractC2396Xa2.p(str6)) {
                                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi pichhla output hai hi nahi.", false);
                                        obj = s2;
                                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                            s2.put("_reason", "nothing_to_do");
                                            obj = s2;
                                        }
                                    } else if (AbstractC2396Xa2.p(optString3)) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Dhoondhna kya hai wo batao.", false);
                                        obj = s3;
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s3.put("_reason", "needs_input");
                                            obj = s3;
                                        }
                                    } else {
                                        C6534pH1 c6534pH12 = AbstractC0141Bi2.a;
                                        if (AbstractC2396Xa2.p(optString3)) {
                                            list = H30.N;
                                        } else {
                                            ArrayList arrayList = new ArrayList(30);
                                            int i8 = 0;
                                            for (Object obj3 : AbstractC1564Pa2.e0(str6, new String[]{"\n"})) {
                                                int i9 = i8 + 1;
                                                if (i8 < 0) {
                                                    TK.s();
                                                    throw null;
                                                }
                                                String str7 = (String) obj3;
                                                if (arrayList.size() < 30 && AbstractC1564Pa2.x(str7, optString3, true)) {
                                                    arrayList.add(i9 + ": " + AbstractC1564Pa2.s0(str7).toString());
                                                }
                                                i8 = i9;
                                            }
                                            list = arrayList;
                                        }
                                        if (list.isEmpty()) {
                                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString3, "' pichhle output me kahin nahi mila."), false);
                                            obj = s4;
                                            if (!AbstractC2396Xa2.p("not_found")) {
                                                s4.put("_reason", "not_found");
                                                obj = s4;
                                            }
                                        } else {
                                            int size = list.size();
                                            String R = SK.R(list, "\n", null, null, null, 62);
                                            StringBuilder q2 = AbstractC5894mj.q("'", size, optString3, "' — ", " jagah:\n");
                                            q2.append(R);
                                            obj = AbstractC8195vw.s("success", "message", q2.toString(), true);
                                        }
                                    }
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case 859015220:
                                if (str2.equals("termux_list_recipes")) {
                                    List<C0245Ci2> list2 = AbstractC0765Hi2.a;
                                    ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
                                    for (C0245Ci2 c0245Ci2 : list2) {
                                        String str8 = c0245Ci2.a;
                                        List list3 = c0245Ci2.d;
                                        Iterator it = list3.iterator();
                                        int i10 = 0;
                                        while (it.hasNext()) {
                                            i10 += ((C0349Di2) it.next()).c;
                                        }
                                        int size2 = list3.size();
                                        StringBuilder i11 = AbstractC1815Rl1.i(str8, " — ");
                                        i11.append(c0245Ci2.b);
                                        i11.append(": ");
                                        AbstractC6454oy.h(i10, c0245Ci2.c, " (~", " min, ", i11);
                                        i11.append(size2);
                                        i11.append(" step)");
                                        arrayList2.add(i11.toString());
                                    }
                                    obj = AbstractC8195vw.s("success", "message", "Termux me main ye cheezein khud install kar sakti hoon:\n".concat(SK.R(arrayList2, "\n", null, null, null, 62)), true);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case 1077861981:
                                if (str2.equals("termux_run_in_ubuntu")) {
                                    String optString4 = jSONObject2.optString("command");
                                    if (jSONObject2.has("timeout_sec")) {
                                        z2 = false;
                                        int optInt3 = jSONObject2.optInt("timeout_sec", 0);
                                        num = Integer.valueOf(optInt3);
                                        break;
                                    } else {
                                        z2 = false;
                                    }
                                    num = null;
                                    obj = c0145Bj2.n(optString4, "/data/data/com.termux/files/home", num != null ? num.intValue() : 45, jSONObject2.optBoolean("confirmed", z2), true, jSONObject2.optBoolean("background", z2), c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case 1319339554:
                                if (str2.equals("termux_status")) {
                                    obj = c0145Bj2.s(c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            case 1925089292:
                                if (str2.equals("termux_write_file")) {
                                    obj = c0145Bj2.u(jSONObject2, c5397kj22);
                                    obj2 = obj;
                                    if (obj2 == enumC7579tT) {
                                    }
                                }
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                            default:
                                obj = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                                obj2 = obj;
                                if (obj2 == enumC7579tT) {
                                }
                                break;
                        }
                    } else {
                        c5397kj22.Q = this;
                        c5397kj22.R = str2;
                        jSONObject2 = jSONObject;
                        c5397kj22.S = jSONObject2;
                        c5397kj22.V = 1;
                        d2 = d(c5397kj22);
                        if (d2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0145Bj22 = this;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj2);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    JSONObject jSONObject4 = c5397kj22.S;
                    String str9 = c5397kj22.R;
                    c0145Bj22 = c5397kj22.Q;
                    LX2.c(obj2);
                    jSONObject2 = jSONObject4;
                    str2 = str9;
                    d2 = obj2;
                }
                jSONObject3 = (JSONObject) d2;
                if (jSONObject3 == null) {
                    return jSONObject3;
                }
                c0145Bj2 = c0145Bj22;
                c5397kj22.Q = null;
                c5397kj22.R = null;
                c5397kj22.S = null;
                c5397kj22.V = 2;
                c0145Bj2.getClass();
                switch (str2.hashCode()) {
                    case -2139603371:
                        break;
                    case -2139388882:
                        break;
                    case -1389358144:
                        break;
                    case -1128876079:
                        break;
                    case -956091813:
                        break;
                    case -325487246:
                        break;
                    case -227824248:
                        break;
                    case 468732037:
                        break;
                    case 859015220:
                        break;
                    case 1077861981:
                        break;
                    case 1319339554:
                        break;
                    case 1925089292:
                        break;
                }
            }
        }
        c5397kj2 = new C5397kj2(this, cs);
        C5397kj2 c5397kj222 = c5397kj2;
        Object obj22 = c5397kj222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5397kj222.V;
        if (i != 0) {
        }
        jSONObject3 = (JSONObject) d2;
        if (jSONObject3 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        C5146jj2 c5146jj2;
        int i;
        C0145Bj2 c0145Bj2;
        AbstractC3639di2 abstractC3639di2;
        if (cs instanceof C5146jj2) {
            c5146jj2 = (C5146jj2) cs;
            int i2 = c5146jj2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5146jj2.T = i2 - Integer.MIN_VALUE;
                Object obj = c5146jj2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5146jj2.T;
                if (i != 0) {
                    LX2.c(obj);
                    C2112Uh2 c2112Uh2 = C2112Uh2.a;
                    c5146jj2.Q = this;
                    c5146jj2.T = 1;
                    obj = c2112Uh2.f(this.a, c5146jj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0145Bj2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0145Bj2 = c5146jj2.Q;
                    LX2.c(obj);
                }
                abstractC3639di2 = (AbstractC3639di2) obj;
                JSONObject jSONObject = null;
                if (!TX2.b(abstractC3639di2, C3138bi2.e)) {
                    if (TX2.b(abstractC3639di2, C3138bi2.f)) {
                        jSONObject = AbstractC8195vw.s("success", "message", UG.c0(abstractC3639di2, false), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            jSONObject.put("_reason", "not_found");
                        }
                    } else if (abstractC3639di2 instanceof C3388ci2) {
                        jSONObject = AbstractC8195vw.s("success", "message", UG.c0(abstractC3639di2, false), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            jSONObject.put("_reason", "not_found");
                        }
                    } else if (TX2.b(abstractC3639di2, C3138bi2.b)) {
                        C2112Uh2 c2112Uh22 = C2112Uh2.a;
                        Context context = c0145Bj2.a;
                        jSONObject = AbstractC8195vw.s("success", "message", UG.c0(abstractC3639di2, C2112Uh2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)))), false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            jSONObject.put("_reason", "needs_permission");
                        }
                    } else {
                        if (!(TX2.b(abstractC3639di2, C3138bi2.d) ? true : TX2.b(abstractC3639di2, C3138bi2.c))) {
                            throw new RuntimeException();
                        }
                        jSONObject = AbstractC8195vw.s("success", "message", UG.c0(abstractC3639di2, false), false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            jSONObject.put("_reason", "needs_permission");
                        }
                    }
                }
                return jSONObject;
            }
        }
        c5146jj2 = new C5146jj2(this, cs);
        Object obj2 = c5146jj2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5146jj2.T;
        if (i != 0) {
        }
        abstractC3639di2 = (AbstractC3639di2) obj2;
        JSONObject jSONObject2 = null;
        if (!TX2.b(abstractC3639di2, C3138bi2.e)) {
        }
        return jSONObject2;
    }

    public final JSONObject g(AbstractC2220Vi2 abstractC2220Vi2, String str, int i) {
        JSONObject s;
        if (abstractC2220Vi2 instanceof C1388Ni2) {
            s = AbstractC8195vw.s("success", "message", f(abstractC2220Vi2, str), false);
            if (!AbstractC2396Xa2.p("not_found")) {
                s.put("_reason", "not_found");
            }
        } else if (abstractC2220Vi2 instanceof C1284Mi2) {
            s = AbstractC8195vw.s("success", "message", f(abstractC2220Vi2, str), false);
            if (!AbstractC2396Xa2.p("needs_permission")) {
                s.put("_reason", "needs_permission");
            }
        } else {
            boolean z = abstractC2220Vi2 instanceof C1077Ki2;
            Context context = this.a;
            if (z) {
                C2112Uh2 c2112Uh2 = C2112Uh2.a;
                s = AbstractC8195vw.s("success", "message", C2112Uh2.g(context) ? "Termux me ek baar ka setup baaki hai jo sirf Termux ke andar se hota hai. Maine Termux khol diya hai aur line clipboard me daal di hai. User ko bolo: Termux ki screen pe ungli dabaye rakho, Paste dabao, phir Enter. Uske baad dobara bole — tab main sab kuch chala sakungi." : f(abstractC2220Vi2, str), false);
                if (!AbstractC2396Xa2.p("needs_permission")) {
                    s.put("_reason", "needs_permission");
                }
            } else if (abstractC2220Vi2 instanceof C1492Oi2) {
                C4395gj2 c4395gj2 = C4395gj2.a;
                boolean k = C4395gj2.k(context);
                File file = W5.a;
                W5.c("TERMUX not running, open tried=" + k);
                s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(f(abstractC2220Vi2, str), k ? " Maine Termux kholne ki koshish ki hai — screen pe Termux na dikhe to user khud khol le." : ""), false);
                if (!AbstractC2396Xa2.p("needs_permission")) {
                    s.put("_reason", "needs_permission");
                }
            } else {
                s = AbstractC8195vw.s("success", "message", f(abstractC2220Vi2, str), false);
                if (!AbstractC2396Xa2.p("error")) {
                    s.put("_reason", "error");
                }
            }
        }
        return s;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0077  */
    /* JADX WARN: Type inference failed for: r1v26, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        C5647lj2 c5647lj2;
        int i;
        C0145Bj2 c0145Bj2;
        AbstractC3639di2 q;
        AbstractC5643li2 abstractC5643li2;
        boolean equals;
        String concat;
        if (cs instanceof C5647lj2) {
            c5647lj2 = (C5647lj2) cs;
            int i2 = c5647lj2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5647lj2.T = i2 - Integer.MIN_VALUE;
                Object obj = c5647lj2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5647lj2.T;
                C4892ii2 c4892ii2 = C4892ii2.b;
                String str = "needs_input";
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C6397oj2 c6397oj2 = new C6397oj2(this, null);
                    c5647lj2.Q = this;
                    c5647lj2.T = 1;
                    obj = KX2.h(lv, c6397oj2, c5647lj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0145Bj2 = this;
                } else if (i == 1) {
                    c0145Bj2 = c5647lj2.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        abstractC5643li2 = (AbstractC5643li2) obj;
                        if (abstractC5643li2 == null) {
                            abstractC5643li2 = (AbstractC5643li2) C7892ui2.d.getValue();
                        }
                        File file = W5.a;
                        Set set = AbstractC5893mi2.a;
                        equals = abstractC5643li2.equals(c4892ii2);
                        C4892ii2 c4892ii22 = C4892ii2.c;
                        if (equals) {
                            concat = "idle";
                        } else if (abstractC5643li2.equals(C4892ii2.a)) {
                            concat = "finding";
                        } else if (abstractC5643li2 instanceof C4391gi2) {
                            concat = "downloading";
                        } else if (abstractC5643li2 instanceof C5393ki2) {
                            concat = "ready";
                        } else if (abstractC5643li2 instanceof C5142ji2) {
                            concat = "installing";
                        } else if (abstractC5643li2.equals(c4892ii22)) {
                            concat = "installed";
                        } else {
                            if (!(abstractC5643li2 instanceof C4642hi2)) {
                                throw new RuntimeException();
                            }
                            concat = "failed_".concat(AbstractC2628Zg2.n(((C4642hi2) abstractC5643li2).a).toLowerCase(Locale.ROOT));
                        }
                        YK1.d("TERMUX get tool -> ", concat);
                        if (abstractC5643li2 instanceof C4642hi2) {
                            String d2 = AbstractC5893mi2.d(abstractC5643li2);
                            int C = AbstractC8195vw.C(((C4642hi2) abstractC5643li2).a);
                            if (C == 0) {
                                str = "unreachable";
                            } else if (C == 1) {
                                str = "not_found";
                            } else if (C != 6) {
                                str = "error";
                            }
                            JSONObject s = AbstractC8195vw.s("success", "message", d2, false);
                            if (AbstractC2396Xa2.p(str)) {
                                return s;
                            }
                            s.put("_reason", str);
                            return s;
                        }
                        if (abstractC5643li2 instanceof C5393ki2 ? true : abstractC5643li2 instanceof C5142ji2) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5893mi2.d(abstractC5643li2), true);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s2;
                            }
                            s2.put("_reason", "needs_input");
                            return s2;
                        }
                        if (abstractC5643li2.equals(c4892ii22)) {
                            return AbstractC8195vw.s("success", "message", AbstractC5893mi2.d(abstractC5643li2), true);
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5893mi2.d(abstractC5643li2), true);
                        if (AbstractC2396Xa2.p("downloading")) {
                            return s3;
                        }
                        s3.put("_reason", "downloading");
                        return s3;
                    }
                    c0145Bj2 = c5647lj2.Q;
                    LX2.c(obj);
                    abstractC5643li2 = (AbstractC5643li2) obj;
                    if (!TX2.b(abstractC5643li2, c4892ii2) ? true : abstractC5643li2 instanceof C4642hi2) {
                        if (abstractC5643li2 instanceof C5393ki2) {
                            C7892ui2 c7892ui2 = C7892ui2.a;
                            C7892ui2.f(c0145Bj2.a.getApplicationContext());
                            abstractC5643li2 = (AbstractC5643li2) C7892ui2.d.getValue();
                        }
                        File file2 = W5.a;
                        Set set2 = AbstractC5893mi2.a;
                        equals = abstractC5643li2.equals(c4892ii2);
                        C4892ii2 c4892ii222 = C4892ii2.c;
                        if (equals) {
                        }
                        YK1.d("TERMUX get tool -> ", concat);
                        if (abstractC5643li2 instanceof C4642hi2) {
                        }
                    } else {
                        C7892ui2 c7892ui22 = C7892ui2.a;
                        C7892ui2.j(c0145Bj2.a, null);
                        ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                        c5647lj2.Q = null;
                        c5647lj2.T = 3;
                        obj = AbstractC6067nP2.e(8000L, abstractC8122vd2, c5647lj2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC5643li2 = (AbstractC5643li2) obj;
                        if (abstractC5643li2 == null) {
                        }
                        File file22 = W5.a;
                        Set set22 = AbstractC5893mi2.a;
                        equals = abstractC5643li2.equals(c4892ii2);
                        C4892ii2 c4892ii2222 = C4892ii2.c;
                        if (equals) {
                        }
                        YK1.d("TERMUX get tool -> ", concat);
                        if (abstractC5643li2 instanceof C4642hi2) {
                        }
                    }
                }
                C2887ai2 c2887ai2 = (C2887ai2) obj;
                q = UG.q(c2887ai2);
                if (TX2.b(q, C3138bi2.f)) {
                    if (q instanceof C3388ci2) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", UG.c0(q, false), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s4.put("_reason", "needs_input");
                        }
                        return s4;
                    }
                    String str2 = c2887ai2.b;
                    JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Termux pehle se is phone pe install hai", AbstractC2396Xa2.p(str2) ^ true ? AbstractC1815Rl1.g(" (version ", str2, ")") : "", " — download ki zarurat nahi. Koi Termux command chalani ho to seedha chalao."), true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s5.put("_reason", "nothing_to_do");
                    }
                    return s5;
                }
                C7892ui2 c7892ui23 = C7892ui2.a;
                Context context = c0145Bj2.a;
                c5647lj2.Q = c0145Bj2;
                c5647lj2.T = 2;
                obj = c7892ui23.c(context, c5647lj2);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC5643li2 = (AbstractC5643li2) obj;
                if (!TX2.b(abstractC5643li2, c4892ii2) ? true : abstractC5643li2 instanceof C4642hi2) {
                }
            }
        }
        c5647lj2 = new C5647lj2(this, cs);
        Object obj2 = c5647lj2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5647lj2.T;
        C4892ii2 c4892ii23 = C4892ii2.b;
        String str3 = "needs_input";
        if (i != 0) {
        }
        C2887ai2 c2887ai22 = (C2887ai2) obj2;
        q = UG.q(c2887ai22);
        if (TX2.b(q, C3138bi2.f)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(C0245Ci2 c0245Ci2, int i, C0349Di2 c0349Di2, C0973Ji2 c0973Ji2, Integer num, int i2, CS cs) {
        C6647pj2 c6647pj2;
        int i3;
        Integer num2;
        C0245Ci2 c0245Ci22;
        C0349Di2 c0349Di22;
        int i4;
        C0973Ji2 c0973Ji22;
        int i5;
        String str;
        String d2;
        Object obj;
        Object c0661Gi2;
        JSONObject s;
        if (cs instanceof C6647pj2) {
            c6647pj2 = (C6647pj2) cs;
            int i6 = c6647pj2.Y;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c6647pj2.Y = i6 - Integer.MIN_VALUE;
                C6647pj2 c6647pj22 = c6647pj2;
                Object obj2 = c6647pj22.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c6647pj22.Y;
                if (i3 != 0) {
                    LX2.c(obj2);
                    f.remove(c0245Ci2.a);
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    Context context = this.a;
                    String str2 = c0973Ji2.b;
                    String l = AbstractC2628Zg2.l("/data/data/com.termux/files/home", "/.maya/jobs/", str2, ".log");
                    c6647pj22.Q = c0245Ci2;
                    c6647pj22.R = c0349Di2;
                    c6647pj22.S = c0973Ji2;
                    c6647pj22.T = num;
                    c6647pj22.U = i;
                    c6647pj22.V = i2;
                    c6647pj22.Y = 1;
                    Object r = C4395gj2.r(c4395gj2, context, str2, 1, null, false, l, c6647pj22, 24);
                    if (r == enumC7579tT) {
                        return enumC7579tT;
                    }
                    num2 = num;
                    c0245Ci22 = c0245Ci2;
                    c0349Di22 = c0349Di2;
                    obj2 = r;
                    i4 = i2;
                    c0973Ji22 = c0973Ji2;
                    i5 = i;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c6647pj22.V;
                    i5 = c6647pj22.U;
                    Integer num3 = c6647pj22.T;
                    c0973Ji22 = c6647pj22.S;
                    c0349Di22 = c6647pj22.R;
                    c0245Ci22 = c6647pj22.Q;
                    LX2.c(obj2);
                    num2 = num3;
                }
                C0873Ij2 c0873Ij2 = (C0873Ij2) obj2;
                C4395gj2 c4395gj22 = C4395gj2.a;
                C4395gj2.e(c0973Ji22);
                C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                str = c0873Ij2 == null ? c0873Ij2.g : null;
                if (str == null) {
                    str = "";
                }
                d2 = AbstractC0141Bi2.d(str);
                if (!AbstractC2396Xa2.p(d2)) {
                    d = d2;
                    e = c0349Di22.b;
                }
                C6139nh2 c6139nh2 = C6139nh2.a;
                if (!(C6139nh2.t(c0973Ji22) instanceof C4544hK0)) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", c0245Ci22.b + ": step " + i5 + "/" + c0245Ci22.d.size() + " '" + c0349Di22.a + "' ko user ne Terminal page pe STOP daba ke rok diya. Ye galti nahi hai — baaki steps maine nahi chalaye aur dobara apne aap MAT chalana. Pehle ke " + i4 + " step ho chuke hain. User baad me kahe to start_at=" + i5 + " se wahin se aage chala sakti hoon.", true);
                    if (!AbstractC2396Xa2.p("user_stopped")) {
                        s2.put("_reason", "user_stopped");
                    }
                    return s2;
                }
                if (c0873Ij2 == null) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(c0245Ci22.b, " ka nateeja padh nahi payi — Termux ne mere check ka jawab nahi diya. 'Ho gaya' mat bolna. Thodi der baad dobara poochho, ya Termux khol ke dekho."), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s3.put("_reason", "error");
                    }
                    return s3;
                }
                String s4 = AbstractC2396Xa2.p(d2) ? "" : AbstractC5894mj.s("\n\n", AbstractC0141Bi2.b(700, d2));
                List list = AbstractC0765Hi2.a;
                List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(d2, "\r", "", false), new char[]{'\n'}, 0, 6);
                ArrayList arrayList = new ArrayList(UK.t(d0, 10));
                Iterator it = d0.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    Object previous = listIterator.previous();
                    if (((String) previous).length() > 0) {
                        obj = previous;
                        break;
                    }
                }
                String str3 = (String) obj;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = c0349Di22.g;
                C0557Fi2 c0557Fi2 = C0557Fi2.b;
                if (str4 == null || !str3.equals(str4)) {
                    String str5 = c0349Di22.h;
                    if (str5 == null || !AbstractC2396Xa2.u(str3, str5, false)) {
                        c0661Gi2 = new C0661Gi2(str3, num2);
                    } else {
                        String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X(str5, str3)).toString();
                        if (obj3.length() == 0) {
                            obj3 = "?";
                        }
                        c0661Gi2 = new C0453Ei2(obj3);
                    }
                } else {
                    c0661Gi2 = (num2 == null || num2.intValue() == 0) ? c0557Fi2 : new C0661Gi2(str3, num2);
                }
                if (c0661Gi2.equals(c0557Fi2)) {
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.l(c0245Ci22.b, " ho gaya — script ki aakhri line ", c0349Di22.g, " hai.\n\n", c0245Ci22.e), true);
                }
                if (c0661Gi2 instanceof C0453Ei2) {
                    StringBuilder h = AbstractC8232w42.h(c0245Ci22.b, " fail hua — script ne bataya: ", AbstractC1564Pa2.p0(200, ((C0453Ei2) c0661Gi2).b), ".", s4);
                    h.append("\n\nWajah user ko ek vaakya me batao; theek karke yahi recipe dobara chalao.");
                    s = AbstractC8195vw.s("success", "message", h.toString(), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s.put("_reason", "error");
                    }
                } else {
                    if (!(c0661Gi2 instanceof C0661Gi2)) {
                        throw new RuntimeException();
                    }
                    String str6 = c0245Ci22.b;
                    Object obj4 = num2;
                    if (num2 == null) {
                        obj4 = "?";
                    }
                    String str7 = c0349Di22.g;
                    C0661Gi2 c0661Gi22 = (C0661Gi2) c0661Gi2;
                    String g = true ^ AbstractC2396Xa2.p(c0661Gi22.b) ? AbstractC1815Rl1.g(" ('", AbstractC1564Pa2.p0(160, c0661Gi22.b), "')") : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append(str6);
                    sb.append(" khatam ho gaya (exit ");
                    sb.append(obj4);
                    sb.append("), par aakhri line ");
                    sb.append(str7);
                    s = AbstractC8195vw.s("success", "message", AbstractC5894mj.n(sb, " nahi thi", g, " — isliye main 'ho gaya' nahi keh sakti.", s4), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s.put("_reason", "error");
                    }
                }
                return s;
            }
        }
        c6647pj2 = new C6647pj2(this, cs);
        C6647pj2 c6647pj222 = c6647pj2;
        Object obj22 = c6647pj222.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c6647pj222.Y;
        if (i3 != 0) {
        }
        C0873Ij2 c0873Ij22 = (C0873Ij2) obj22;
        C4395gj2 c4395gj222 = C4395gj2.a;
        C4395gj2.e(c0973Ji22);
        C6534pH1 c6534pH12 = AbstractC0141Bi2.a;
        if (c0873Ij22 == null) {
        }
        if (str == null) {
        }
        d2 = AbstractC0141Bi2.d(str);
        if (!AbstractC2396Xa2.p(d2)) {
        }
        C6139nh2 c6139nh22 = C6139nh2.a;
        if (!(C6139nh2.t(c0973Ji22) instanceof C4544hK0)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C6897qj2 c6897qj2;
        int i;
        C7700tx0 c7700tx0;
        C8642xi2 c8642xi2;
        String str2;
        String str3;
        Object r;
        C0873Ij2 c0873Ij2;
        String str4;
        Object obj;
        boolean z;
        String g;
        String str5;
        JSONObject s;
        Object obj2;
        String str6 = str;
        if (cs instanceof C6897qj2) {
            c6897qj2 = (C6897qj2) cs;
            int i2 = c6897qj2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6897qj2.U = i2 - Integer.MIN_VALUE;
                C6897qj2 c6897qj22 = c6897qj2;
                Object obj3 = c6897qj22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6897qj22.U;
                if (i != 0) {
                    LX2.c(obj3);
                    boolean p = AbstractC2396Xa2.p(str);
                    Context context = this.a;
                    if (p) {
                        C4395gj2 c4395gj2 = C4395gj2.a;
                        return C4395gj2.k(context) ? AbstractC8195vw.s("success", "message", "Termux khol diya.", true) : AbstractC8195vw.s("success", "message", "Termux khul nahi paya — installed hai?", false);
                    }
                    C4646hj2 a = AbstractC4896ij2.a(str);
                    if (a.a == 2) {
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8232w42.g("Ye command visible session me bhi utni hi khatarnak hai:\n\n", str6, "\n\n"), a.b, "\n\nPehle user se poochho."), false);
                    }
                    C4395gj2 c4395gj22 = C4395gj2.a;
                    AbstractC2220Vi2 l = C4395gj2.l(context);
                    if (l != null) {
                        c7700tx0 = new C7700tx0(15, l, "");
                    } else {
                        int incrementAndGet = C4395gj2.b.incrementAndGet();
                        long j = C4395gj2.c;
                        if (j < 0) {
                            j = -(j + 1);
                        }
                        String l2 = Long.toString(j, 36);
                        if (incrementAndGet < 0) {
                            incrementAndGet = -(incrementAndGet + 1);
                        }
                        String k = AbstractC4244g8.k(l2, incrementAndGet, "x");
                        Intent intent = new Intent("com.termux.RUN_COMMAND");
                        intent.setClassName("com.termux", "com.termux.app.RunCommandService");
                        intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
                        intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", AbstractC5894mj.j(AT0.i("export MAYA_RUN=", k, "; { echo $$ > \"", AbstractC1815Rl1.g("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-", k, ".pid"), "\"; } 2>/dev/null\n"), str6)});
                        intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
                        intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", false);
                        intent.putExtra("com.termux.RUN_COMMAND_SESSION_ACTION", "0");
                        intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
                        AbstractC2220Vi2 f2 = C4395gj2.f(context, intent);
                        c7700tx0 = f2 != null ? new C7700tx0(15, f2, "") : new C7700tx0(15, C1181Li2.a, k);
                    }
                    AbstractC2220Vi2 abstractC2220Vi2 = (AbstractC2220Vi2) c7700tx0.O;
                    if (!(abstractC2220Vi2 instanceof C1181Li2)) {
                        return g(abstractC2220Vi2, str6, 0);
                    }
                    c8642xi2 = C9142zi2.a.a(str6).b;
                    boolean z2 = c8642xi2 == null;
                    c6897qj22.Q = str6;
                    c6897qj22.R = c8642xi2;
                    c6897qj22.U = 1;
                    boolean z3 = z2;
                    str2 = "success";
                    str3 = "message";
                    r = C4395gj2.r(c4395gj22, this.a, (String) c7700tx0.P, 10, c8642xi2, z3, null, c6897qj22, 32);
                    if (r == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8642xi2 c8642xi22 = c6897qj22.R;
                    String str7 = c6897qj22.Q;
                    LX2.c(obj3);
                    c8642xi2 = c8642xi22;
                    r = obj3;
                    str6 = str7;
                    str2 = "success";
                    str3 = "message";
                }
                c0873Ij2 = (C0873Ij2) r;
                C0977Jj2 c0977Jj2 = C0977Jj2.d;
                C1081Kj2 c1081Kj2 = C1081Kj2.d;
                C1288Mj2 c1288Mj2 = C1288Mj2.d;
                Object c1185Lj2 = c0873Ij2 != null ? c1288Mj2 : c0873Ij2.a().isEmpty() ^ true ? new C1185Lj2(c0873Ij2.a(), c0873Ij2.e) : (c0873Ij2.b || c0873Ij2.c) ? c0977Jj2 : c1081Kj2;
                File file = W5.a;
                String simpleName = c1185Lj2.getClass().getSimpleName();
                String R = c0873Ij2 == null ? SK.R(c0873Ij2.a(), ",", null, null, null, 62) : null;
                str4 = R != null ? R : "";
                obj = "-";
                if (str4.length() == 0) {
                    str4 = "-";
                }
                String num = c8642xi2 == null ? new Integer(c8642xi2.a) : "-";
                if (c0873Ij2 != null && (obj2 = c0873Ij2.e) != null) {
                    obj = obj2;
                }
                String p0 = AbstractC1564Pa2.p0(60, str6);
                StringBuilder sb = new StringBuilder("TERMUX session state=");
                sb.append(simpleName);
                sb.append(" pids=");
                sb.append((Object) str4);
                sb.append(" port=");
                sb.append(num);
                sb.append("/");
                sb.append(obj);
                sb.append(": ");
                AbstractC8195vw.y(sb, p0);
                z = c1185Lj2 instanceof C1185Lj2;
                boolean z4 = !z || (c1185Lj2 instanceof C0977Jj2);
                if (!z) {
                    C1185Lj2 c1185Lj22 = (C1185Lj2) c1185Lj2;
                    String concat = "PID ".concat(SK.R(c1185Lj22.d, ", ", null, null, null, 62));
                    EnumC0769Hj2 enumC0769Hj2 = c1185Lj22.e;
                    if (c8642xi2 != null && enumC0769Hj2 == EnumC0769Hj2.O) {
                        g = AbstractC5894mj.m(AbstractC8195vw.o("Termux ke naye session me '", str6, "' chal rahi hai (", concat, "), aur port "), c8642xi2.a, " pe connection lag raha hai — maine check kiya. Session user ke saamne hai; uska output main padh nahi sakti.");
                    } else if (c8642xi2 == null || enumC0769Hj2 != EnumC0769Hj2.P) {
                        g = AT0.i("Termux ke naye session me '", str6, "' shuru ho gayi hai (", concat, ") — itna maine dekha. Uska output main padh nahi sakti, wo screen pe hai; kuch type karna ho to user wahin kare.");
                    } else {
                        StringBuilder sb2 = new StringBuilder("curl -sI -m 3 http://");
                        sb2.append(c8642xi2.b);
                        sb2.append(":");
                        int i3 = c8642xi2.a;
                        String m = AbstractC5894mj.m(sb2, i3, "/ | head -n 1");
                        StringBuilder o = AbstractC8195vw.o("Termux ke naye session me '", str6, "' shuru ho gayi hai (", concat, "), par port ");
                        o.append(i3);
                        o.append(" pe abhi koi nahi sun raha. 'Server chal gaya' abhi mat bolo; do-teen second baad port dobara dekho: `");
                        o.append(m);
                        o.append("`.");
                        g = o.toString();
                    }
                } else if (c1185Lj2.equals(c0977Jj2)) {
                    g = AbstractC1815Rl1.g("'", str6, "' Termux ke session me chali aur khatam bhi ho gayi — wo window shayad band ho chuki hai. Uska output main padh nahi sakti. Nateeja chahiye to yahi command termux_run se chalao.");
                } else if (c1185Lj2.equals(c1081Kj2)) {
                    g = AbstractC1815Rl1.g("Maine Termux ko '", str6, "' naye session me chalane ko kaha, par kai second baad bhi wo shuru NAHI hui. Iski wajah lagbhag hamesha ek hi hoti hai: Termux apni window khud saamne nahi la paya (use 'Display over other apps' ki permission nahi mili hai), aur session ki command tab tak nahi chalti jab tak Termux screen pe na aaye. 'Chal padi' mat bolo. Do raaste hain: (1) user se kaho Termux ki notification pe tap kare — command tabhi chal padegi; (2) agar ise kisi sawaal ka jawab nahi chahiye (jaise server), to ise termux_run me background=true ke saath chalao — uske liye window nahi chahiye.");
                } else {
                    if (!c1185Lj2.equals(c1288Mj2)) {
                        throw new RuntimeException();
                    }
                    g = AbstractC1815Rl1.g("Maine Termux ko '", str6, "' naye session me chalane ko keh diya, par wo shuru hui ya nahi ye main check nahi kar payi. 'Chal padi' mat bolo — user se kaho Termux ki screen dekh le.");
                }
                str5 = !(c1185Lj2 instanceof C1081Kj2) ? "needs_permission" : z4 ? null : "error";
                s = AbstractC8195vw.s(str2, str3, g, z4);
                if (str5 != null && !AbstractC2396Xa2.p(str5)) {
                    s.put("_reason", str5);
                }
                return s;
            }
        }
        c6897qj2 = new C6897qj2(this, cs);
        C6897qj2 c6897qj222 = c6897qj2;
        Object obj32 = c6897qj222.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6897qj222.U;
        if (i != 0) {
        }
        c0873Ij2 = (C0873Ij2) r;
        C0977Jj2 c0977Jj22 = C0977Jj2.d;
        C1081Kj2 c1081Kj22 = C1081Kj2.d;
        C1288Mj2 c1288Mj22 = C1288Mj2.d;
        if (c0873Ij2 != null) {
        }
        File file2 = W5.a;
        String simpleName2 = c1185Lj2.getClass().getSimpleName();
        if (c0873Ij2 == null) {
        }
        if (R != null) {
        }
        obj = "-";
        if (str4.length() == 0) {
        }
        if (c8642xi2 == null) {
        }
        if (c0873Ij2 != null) {
            obj = obj2;
        }
        String p02 = AbstractC1564Pa2.p0(60, str6);
        StringBuilder sb3 = new StringBuilder("TERMUX session state=");
        sb3.append(simpleName2);
        sb3.append(" pids=");
        sb3.append((Object) str4);
        sb3.append(" port=");
        sb3.append(num);
        sb3.append("/");
        sb3.append(obj);
        sb3.append(": ");
        AbstractC8195vw.y(sb3, p02);
        z = c1185Lj2 instanceof C1185Lj2;
        if (z) {
        }
        if (!z) {
        }
        if (!(c1185Lj2 instanceof C1081Kj2)) {
        }
        s = AbstractC8195vw.s(str2, str3, g, z4);
        if (str5 != null) {
            s.put("_reason", str5);
        }
        return s;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, CS cs) {
        C7146rj2 c7146rj2;
        int i;
        String e2;
        C0145Bj2 c0145Bj2;
        AbstractC2220Vi2 abstractC2220Vi2;
        if (cs instanceof C7146rj2) {
            c7146rj2 = (C7146rj2) cs;
            int i2 = c7146rj2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7146rj2.U = i2 - Integer.MIN_VALUE;
                C7146rj2 c7146rj22 = c7146rj2;
                Object obj = c7146rj22.S;
                Object obj2 = EnumC7579tT.N;
                i = c7146rj22.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaun si file padhni hai, path batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    e2 = UJ2.e(str);
                    String s2 = AbstractC5894mj.s("cat -- ", AbstractC0765Hi2.b(e2));
                    String concat = "cat ".concat(e2);
                    c7146rj22.Q = this;
                    c7146rj22.R = e2;
                    c7146rj22.U = 1;
                    obj = p(this, s2, concat, 4, 30, null, null, c7146rj22, 48);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c0145Bj2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e2 = c7146rj22.R;
                    c0145Bj2 = c7146rj22.Q;
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                abstractC2220Vi2 = (AbstractC2220Vi2) c1727Qp1.N;
                C0973Ji2 c0973Ji2 = (C0973Ji2) c1727Qp1.O;
                if (abstractC2220Vi2 instanceof C1596Pi2) {
                    return c0145Bj2.g(abstractC2220Vi2, "cat " + e2, 30);
                }
                String s3 = AbstractC5894mj.s("cat ", e2);
                C1596Pi2 c1596Pi2 = (C1596Pi2) abstractC2220Vi2;
                c0145Bj2.getClass();
                JSONObject t = t(s3, "Termux", c1596Pi2, c0973Ji2);
                if (t != null) {
                    return t;
                }
                return e("cat " + e2, "Termux", c1596Pi2, false);
            }
        }
        c7146rj2 = new C7146rj2(this, cs);
        C7146rj2 c7146rj222 = c7146rj2;
        Object obj3 = c7146rj222.S;
        Object obj22 = EnumC7579tT.N;
        i = c7146rj222.U;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
        abstractC2220Vi2 = (AbstractC2220Vi2) c1727Qp12.N;
        C0973Ji2 c0973Ji22 = (C0973Ji2) c1727Qp12.O;
        if (abstractC2220Vi2 instanceof C1596Pi2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, String str2, String str3, String str4, int i, CS cs) {
        C7396sj2 c7396sj2;
        int i2;
        C0145Bj2 c0145Bj2;
        String str5;
        C2324Wi2 c2324Wi2;
        AbstractC2220Vi2 abstractC2220Vi2;
        String str6;
        int i3;
        String str7 = str;
        int i4 = i;
        if (cs instanceof C7396sj2) {
            c7396sj2 = (C7396sj2) cs;
            int i5 = c7396sj2.X;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c7396sj2.X = i5 - Integer.MIN_VALUE;
                C7396sj2 c7396sj22 = c7396sj2;
                Object obj = c7396sj22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7396sj22.X;
                if (i2 != 0) {
                    LX2.c(obj);
                    LJ0 lj0 = new LJ0(TX2.b(str4, "Ubuntu") ? MJ0.Q : MJ0.P, str3, str7);
                    C6139nh2 c6139nh2 = C6139nh2.a;
                    boolean p = C6139nh2.p(str2);
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    StringBuilder o = AbstractC8195vw.o("run\n", str4, "\n", str3, "\n");
                    o.append(str7);
                    WJ2 i6 = C4395gj2.i(c4395gj2, this.a, str3, o.toString(), new C7646tj2(str2, lj0, p, 0), 8);
                    if (i6 instanceof C2428Xi2) {
                        return g(((C2428Xi2) i6).h, str7, i4);
                    }
                    if (!(i6 instanceof C2324Wi2)) {
                        throw new RuntimeException();
                    }
                    C2324Wi2 c2324Wi22 = (C2324Wi2) i6;
                    if (p && !c2324Wi22.i) {
                        C6139nh2.d(this.a, c2324Wi22.h, lj0, 1, true, null, 96);
                    }
                    c7396sj22.Q = this;
                    c7396sj22.R = str7;
                    c7396sj22.S = str4;
                    c7396sj22.T = c2324Wi22;
                    c7396sj22.U = i4;
                    c7396sj22.X = 1;
                    Object a = c4395gj2.a(c2324Wi22.h, i4 * 1000, c7396sj22);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0145Bj2 = this;
                    str5 = str4;
                    c2324Wi2 = c2324Wi22;
                    obj = a;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = c7396sj22.U;
                        c2324Wi2 = c7396sj22.T;
                        str5 = c7396sj22.S;
                        str6 = c7396sj22.R;
                        c0145Bj2 = c7396sj22.Q;
                        LX2.c(obj);
                        abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                        i4 = i3;
                        str7 = str6;
                        if (!(abstractC2220Vi2 instanceof C2116Ui2) || (abstractC2220Vi2 instanceof C2012Ti2)) {
                            C6139nh2 c6139nh22 = C6139nh2.a;
                            C6139nh2.j(c2324Wi2.h.b);
                        }
                        if (abstractC2220Vi2 instanceof C1596Pi2) {
                            C1596Pi2 c1596Pi2 = (C1596Pi2) abstractC2220Vi2;
                            C0973Ji2 c0973Ji2 = c2324Wi2.h;
                            c0145Bj2.getClass();
                            JSONObject t = t(str7, str5, c1596Pi2, c0973Ji2);
                            return t == null ? e(str7, str5, c1596Pi2, c2324Wi2.i) : t;
                        }
                        if (!(abstractC2220Vi2 instanceof C1908Si2)) {
                            return c0145Bj2.g(abstractC2220Vi2, str7, i4);
                        }
                        C1908Si2 c1908Si2 = (C1908Si2) abstractC2220Vi2;
                        JSONObject s = AbstractC8195vw.s("success", "message", SJ2.e(c1908Si2.a, str7, str5, c1908Si2.b, c2324Wi2.i), true);
                        if (AbstractC2396Xa2.p("still_running")) {
                            return s;
                        }
                        s.put("_reason", "still_running");
                        return s;
                    }
                    int i7 = c7396sj22.U;
                    c2324Wi2 = c7396sj22.T;
                    str5 = c7396sj22.S;
                    String str8 = c7396sj22.R;
                    c0145Bj2 = c7396sj22.Q;
                    LX2.c(obj);
                    i4 = i7;
                    str7 = str8;
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                if (abstractC2220Vi2 == null) {
                    C4395gj2 c4395gj22 = C4395gj2.a;
                    Context context = c0145Bj2.a;
                    C0973Ji2 c0973Ji22 = c2324Wi2.h;
                    c7396sj22.Q = c0145Bj2;
                    c7396sj22.R = str7;
                    c7396sj22.S = str5;
                    c7396sj22.T = c2324Wi2;
                    c7396sj22.U = i4;
                    c7396sj22.X = 2;
                    obj = c4395gj22.d(context, c0973Ji22, str7, c7396sj22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str6 = str7;
                    i3 = i4;
                    abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                    i4 = i3;
                    str7 = str6;
                }
                if (!(abstractC2220Vi2 instanceof C2116Ui2)) {
                }
                C6139nh2 c6139nh222 = C6139nh2.a;
                C6139nh2.j(c2324Wi2.h.b);
                if (abstractC2220Vi2 instanceof C1596Pi2) {
                }
            }
        }
        c7396sj2 = new C7396sj2(this, cs);
        C7396sj2 c7396sj222 = c7396sj2;
        Object obj2 = c7396sj222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7396sj222.X;
        if (i2 != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
        if (abstractC2220Vi2 == null) {
        }
        if (!(abstractC2220Vi2 instanceof C2116Ui2)) {
        }
        C6139nh2 c6139nh2222 = C6139nh2.a;
        C6139nh2.j(c2324Wi2.h.b);
        if (abstractC2220Vi2 instanceof C1596Pi2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C0245Ci2 c0245Ci2, int i, C0349Di2 c0349Di2, int i2, CS cs) {
        C7896uj2 c7896uj2;
        int i3;
        C0973Ji2 c0973Ji2;
        String str;
        String str2;
        String str3;
        C0973Ji2 c0973Ji22;
        C0145Bj2 c0145Bj2;
        int i4;
        C0349Di2 c0349Di22;
        int i5;
        C0145Bj2 c0145Bj22;
        C0245Ci2 c0245Ci22;
        int i6;
        C0349Di2 c0349Di23;
        int i7;
        C0973Ji2 c0973Ji23;
        String str4;
        String str5;
        String str6;
        Object r;
        C0145Bj2 c0145Bj23;
        EnumC7579tT enumC7579tT;
        C0873Ij2 c0873Ij2;
        boolean z;
        String str7;
        ListIterator listIterator;
        Object obj;
        String str8;
        AbstractC2220Vi2 abstractC2220Vi2;
        C0245Ci2 c0245Ci23 = c0245Ci2;
        int i8 = i;
        C0349Di2 c0349Di24 = c0349Di2;
        int i9 = i2;
        if (cs instanceof C7896uj2) {
            c7896uj2 = (C7896uj2) cs;
            int i10 = c7896uj2.Y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7896uj2.Y = i10 - Integer.MIN_VALUE;
                Object obj2 = c7896uj2.W;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i3 = c7896uj2.Y;
                ConcurrentHashMap concurrentHashMap = f;
                if (i3 != 0) {
                    LX2.c(obj2);
                    c0973Ji2 = (C0973Ji2) concurrentHashMap.get(c0245Ci23.a);
                    if (c0973Ji2 != null) {
                        if (!c0973Ji2.e.d0()) {
                            C4395gj2 c4395gj2 = C4395gj2.a;
                            if (C4395gj2.g(c0973Ji2)) {
                                String g = AbstractC6454oy.g(new StringBuilder("/data/data/com.termux/files/home/.maya/jobs/"), c0973Ji2.b, ".log");
                                c7896uj2.Q = this;
                                c7896uj2.R = c0245Ci23;
                                c7896uj2.S = c0349Di24;
                                c7896uj2.T = c0973Ji2;
                                c7896uj2.U = i8;
                                c7896uj2.V = i9;
                                c7896uj2.Y = 1;
                                str4 = "success";
                                str5 = "message";
                                str6 = "_reason";
                                r = C4395gj2.r(c4395gj2, this.a, c0973Ji2.b, 1, null, false, g, c7896uj2, 24);
                                enumC7579tT2 = enumC7579tT2;
                                if (r == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                c0145Bj23 = this;
                                c0873Ij2 = (C0873Ij2) r;
                                if (c0873Ij2 == null) {
                                }
                                C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                                if (c0873Ij2 == null) {
                                }
                                if (str7 == null) {
                                }
                                List S = AbstractC1564Pa2.S(AbstractC0141Bi2.d(str7));
                                listIterator = S.listIterator(S.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                    }
                                }
                                str8 = (String) obj;
                                if (str8 == null) {
                                }
                                String str9 = c0245Ci23.b;
                                c0973Ji2.getClass();
                                int elapsedRealtime = ((int) ((SystemClock.elapsedRealtime() - c0973Ji2.d) / 1000)) / 60;
                                int i11 = c0349Di24.c;
                                if (AbstractC2396Xa2.p(str8) ^ z) {
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append(str9);
                                sb.append(" abhi background me chal raha hai (");
                                sb.append(elapsedRealtime);
                                sb.append(" minute ho gaye, kul ~");
                                sb.append(i11);
                                sb.append(" minute ka anuman). ");
                                sb.append(r2);
                                sb.append("'Ho gaya' tab tak MAT bolna jab tak iski aakhri line ");
                                JSONObject s = AbstractC8195vw.s(str4, str5, AbstractC6454oy.g(sb, c0349Di24.g, " na ho. Thodi der baad yahi recipe dobara chalao to bata dungi. Terminal page pe ye live dikh raha hai."), z);
                                if (!AbstractC2396Xa2.p("still_running")) {
                                }
                                return s;
                            }
                        }
                        c0145Bj22 = this;
                        c0245Ci22 = c0245Ci23;
                        i6 = i8;
                        c0349Di23 = c0349Di24;
                        i7 = i9;
                        c0973Ji23 = c0973Ji2;
                        C4395gj2 c4395gj22 = C4395gj2.a;
                        Integer c2 = C4395gj2.c(c0973Ji23);
                        c7896uj2.Q = null;
                        c7896uj2.R = null;
                        c7896uj2.S = null;
                        c7896uj2.T = null;
                        c7896uj2.Y = 2;
                        enumC7579tT = enumC7579tT2;
                        obj2 = c0145Bj22.i(c0245Ci22, i6, c0349Di23, c0973Ji23, c2, i7, c7896uj2);
                        if (obj2 != enumC7579tT) {
                        }
                    } else {
                        str = "success";
                        C4395gj2 c4395gj23 = C4395gj2.a;
                        StringBuilder sb2 = new StringBuilder("recipe\n");
                        String str10 = c0245Ci23.a;
                        sb2.append(str10);
                        sb2.append("\n");
                        sb2.append(i8);
                        str2 = "_reason";
                        str3 = "message";
                        WJ2 h = C4395gj2.h(this.a, "/data/data/com.termux/files/home", sb2.toString(), false, new C0121Bd2(c0349Di24, 2));
                        if (h instanceof C2428Xi2) {
                            return g(((C2428Xi2) h).h, c0349Di24.b, 0);
                        }
                        if (!(h instanceof C2324Wi2)) {
                            throw new RuntimeException();
                        }
                        C2324Wi2 c2324Wi2 = (C2324Wi2) h;
                        boolean a = AbstractC1177Lh2.a();
                        c0973Ji22 = c2324Wi2.h;
                        if (a && !c2324Wi2.i) {
                            C6139nh2 c6139nh2 = C6139nh2.a;
                            C6139nh2.d(this.a, c0973Ji22, new LJ0(MJ0.P, "/data/data/com.termux/files/home", c0349Di24.b), 2, false, null, 96);
                        }
                        concurrentHashMap.put(str10, c0973Ji22);
                        c7896uj2.Q = this;
                        c7896uj2.R = c0245Ci23;
                        c7896uj2.S = c0349Di24;
                        c7896uj2.T = c0973Ji22;
                        c7896uj2.U = i8;
                        c7896uj2.V = i9;
                        c7896uj2.Y = 3;
                        obj2 = c4395gj23.a(c0973Ji22, 800L, c7896uj2);
                        if (obj2 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c0145Bj2 = this;
                        i4 = i8;
                        c0349Di22 = c0349Di24;
                        i5 = i9;
                        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
                        if (abstractC2220Vi2 == null) {
                        }
                        if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
                        }
                    }
                } else {
                    if (i3 == 1) {
                        int i12 = c7896uj2.V;
                        i8 = c7896uj2.U;
                        C0973Ji2 c0973Ji24 = c7896uj2.T;
                        C0349Di2 c0349Di25 = c7896uj2.S;
                        C0245Ci2 c0245Ci24 = c7896uj2.R;
                        c0145Bj23 = c7896uj2.Q;
                        LX2.c(obj2);
                        str4 = "success";
                        str5 = "message";
                        str6 = "_reason";
                        i9 = i12;
                        c0245Ci23 = c0245Ci24;
                        r = obj2;
                        c0973Ji2 = c0973Ji24;
                        c0349Di24 = c0349Di25;
                        c0873Ij2 = (C0873Ij2) r;
                        if (c0873Ij2 == null) {
                            z = true;
                            if (!(!c0873Ij2.a().isEmpty())) {
                                i6 = i8;
                                c0349Di23 = c0349Di24;
                                i7 = i9;
                                c0973Ji23 = c0973Ji2;
                                c0145Bj22 = c0145Bj23;
                                c0245Ci22 = c0245Ci23;
                                C4395gj2 c4395gj222 = C4395gj2.a;
                                Integer c22 = C4395gj2.c(c0973Ji23);
                                c7896uj2.Q = null;
                                c7896uj2.R = null;
                                c7896uj2.S = null;
                                c7896uj2.T = null;
                                c7896uj2.Y = 2;
                                enumC7579tT = enumC7579tT2;
                                obj2 = c0145Bj22.i(c0245Ci22, i6, c0349Di23, c0973Ji23, c22, i7, c7896uj2);
                                if (obj2 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        } else {
                            z = true;
                        }
                        C6534pH1 c6534pH12 = AbstractC0141Bi2.a;
                        str7 = c0873Ij2 == null ? c0873Ij2.g : null;
                        if (str7 == null) {
                            str7 = "";
                        }
                        List S2 = AbstractC1564Pa2.S(AbstractC0141Bi2.d(str7));
                        listIterator = S2.listIterator(S2.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                obj = null;
                                break;
                            }
                            obj = listIterator.previous();
                            if (AbstractC2396Xa2.p((String) obj) ^ z) {
                                break;
                            }
                        }
                        str8 = (String) obj;
                        if (str8 == null) {
                            str8 = "";
                        }
                        String str92 = c0245Ci23.b;
                        c0973Ji2.getClass();
                        int elapsedRealtime2 = ((int) ((SystemClock.elapsedRealtime() - c0973Ji2.d) / 1000)) / 60;
                        int i112 = c0349Di24.c;
                        String g2 = AbstractC2396Xa2.p(str8) ^ z ? AbstractC1815Rl1.g("Aakhri line: '", AbstractC1564Pa2.p0(160, str8), "'. ") : "";
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str92);
                        sb3.append(" abhi background me chal raha hai (");
                        sb3.append(elapsedRealtime2);
                        sb3.append(" minute ho gaye, kul ~");
                        sb3.append(i112);
                        sb3.append(" minute ka anuman). ");
                        sb3.append(g2);
                        sb3.append("'Ho gaya' tab tak MAT bolna jab tak iski aakhri line ");
                        JSONObject s2 = AbstractC8195vw.s(str4, str5, AbstractC6454oy.g(sb3, c0349Di24.g, " na ho. Thodi der baad yahi recipe dobara chalao to bata dungi. Terminal page pe ye live dikh raha hai."), z);
                        if (!AbstractC2396Xa2.p("still_running")) {
                            s2.put(str6, "still_running");
                        }
                        return s2;
                    }
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                LX2.c(obj2);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i13 = c7896uj2.V;
                        int i14 = c7896uj2.U;
                        C0973Ji2 c0973Ji25 = c7896uj2.T;
                        C0349Di2 c0349Di26 = c7896uj2.S;
                        C0245Ci2 c0245Ci25 = c7896uj2.R;
                        c0145Bj2 = c7896uj2.Q;
                        LX2.c(obj2);
                        i5 = i13;
                        i4 = i14;
                        c0245Ci23 = c0245Ci25;
                        str = "success";
                        str3 = "message";
                        str2 = "_reason";
                        c0973Ji22 = c0973Ji25;
                        c0349Di22 = c0349Di26;
                        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
                        if (abstractC2220Vi2 == null && !(abstractC2220Vi2 instanceof C1596Pi2)) {
                            concurrentHashMap.remove(c0245Ci23.a);
                            return c0145Bj2.g(abstractC2220Vi2, c0349Di22.b, 0);
                        }
                        if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
                            Integer num = new Integer(((C1596Pi2) abstractC2220Vi2).c);
                            c7896uj2.Q = null;
                            c7896uj2.R = null;
                            c7896uj2.S = null;
                            c7896uj2.T = null;
                            c7896uj2.Y = 4;
                            obj2 = c0145Bj2.i(c0245Ci23, i4, c0349Di22, c0973Ji22, num, i5, c7896uj2);
                            return obj2 == enumC7579tT2 ? enumC7579tT2 : obj2;
                        }
                        C6139nh2 c6139nh22 = C6139nh2.a;
                        C6139nh2.h(c0973Ji22.b, true, true);
                        File file = W5.a;
                        W5.c("TERMUX recipe " + c0245Ci23.a + " step " + i4 + " started in the background");
                        int i15 = c0349Di22.c;
                        StringBuilder sb4 = new StringBuilder();
                        AbstractC6454oy.h(i15, c0245Ci23.b, " background me shuru ho gaya (~", " minute). ", sb4);
                        sb4.append(c0245Ci23.f);
                        sb4.append(" Ye beech me kuch nahi poochta. Khatam hone pe iski aakhri line '");
                        sb4.append(c0349Di22.g);
                        sb4.append("' hogi — wahi dekh ke main bataungi ki ho gaya. Abhi 'ho gaya' MAT bolna. User puchhe 'ho gaya?' to termux_setup_recipe name=");
                        JSONObject s3 = AbstractC8195vw.s(str, str3, AbstractC6454oy.g(sb4, c0245Ci23.a, " dobara chalao. Terminal page pe ye live dikh raha hai."), true);
                        if (!AbstractC2396Xa2.p("started_background")) {
                            s3.put(str2, "started_background");
                        }
                        return s3;
                    }
                    LX2.c(obj2);
                }
                return obj2;
            }
        }
        c7896uj2 = new C7896uj2(this, cs);
        Object obj22 = c7896uj2.W;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i3 = c7896uj2.Y;
        ConcurrentHashMap concurrentHashMap2 = f;
        if (i3 != 0) {
        }
        return obj22;
    }

    public final Object n(String str, String str2, int i, boolean z, boolean z2, boolean z3, C5397kj2 c5397kj2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            JSONObject s = AbstractC8195vw.s("success", "message", "Command to batao — khali command nahi chala sakti.", false);
            if (!AbstractC2396Xa2.p("needs_input")) {
                s.put("_reason", "needs_input");
            }
            return s;
        }
        C4646hj2 a = AbstractC4896ij2.a(obj);
        if (a.a == 2) {
            String concat = "termux:".concat(z2 ? "ubuntu" : "termux");
            if (!z || !JT1.b(concat, obj)) {
                JT1.e(JT1.a, concat, obj);
                StringBuilder sb = new StringBuilder("CONFIRM_REQUIRED — ye command chalane wali thi:\n\n");
                sb.append(obj);
                sb.append("\n\n");
                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, a.b, "\n\nUser ko ye poori command padh ke sunao aur poochho. Haan bole tabhi wahi command confirmed=true ke saath dobara bhejo."), false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    s2.put("_reason", "needs_input");
                }
                return s2;
            }
        }
        String str3 = z2 ? "Ubuntu" : "Termux";
        C8892yi2 a2 = C9142zi2.a.a(obj);
        if (!z3 && a2.a == 1) {
            return l(obj, z2 ? AbstractC0765Hi2.a(obj) : obj, str2, str3, BU2.l(i, 5, 1800), c5397kj2);
        }
        String b = C9142zi2.b(obj);
        if (z2) {
            b = AbstractC0765Hi2.a(b);
        }
        return q(obj, b, str2, str3, a2, c5397kj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable o(String str, String str2, int i, int i2, MJ0 mj0, C5411kn0 c5411kn0, CS cs) {
        C8146vj2 c8146vj2;
        int i3;
        UG1 ug1;
        AbstractC2220Vi2 abstractC2220Vi2;
        C0973Ji2 c0973Ji2;
        int i4 = 1;
        if (cs instanceof C8146vj2) {
            c8146vj2 = (C8146vj2) cs;
            int i5 = c8146vj2.T;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c8146vj2.T = i5 - Integer.MIN_VALUE;
                C8146vj2 c8146vj22 = c8146vj2;
                Object obj = c8146vj22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c8146vj22.T;
                if (i3 != 0) {
                    LX2.c(obj);
                    LJ0 lj0 = new LJ0(mj0, "/data/data/com.termux/files/home", str2);
                    C6139nh2 c6139nh2 = C6139nh2.a;
                    boolean p = C6139nh2.p(str);
                    ?? obj2 = new Object();
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    C8396wj2 c8396wj2 = new C8396wj2(obj2, p, this, lj0, i, c5411kn0);
                    C7646tj2 c7646tj2 = new C7646tj2(str, lj0, p, i4);
                    c8146vj22.Q = obj2;
                    c8146vj22.T = 1;
                    obj = c4395gj2.p(this.a, "/data/data/com.termux/files/home", i2, str, c8396wj2, c7646tj2, c8146vj22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug1 = obj2;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ug1 = c8146vj22.Q;
                    LX2.c(obj);
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                if ((abstractC2220Vi2 instanceof C2012Ti2) && (c0973Ji2 = (C0973Ji2) ug1.N) != null) {
                    C6139nh2 c6139nh22 = C6139nh2.a;
                    C6139nh2.j(c0973Ji2.b);
                }
                return new C1727Qp1(abstractC2220Vi2, ug1.N);
            }
        }
        c8146vj2 = new C8146vj2(this, cs);
        C8146vj2 c8146vj222 = c8146vj2;
        Object obj3 = c8146vj222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c8146vj222.T;
        if (i3 != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj3;
        if (abstractC2220Vi2 instanceof C2012Ti2) {
            C6139nh2 c6139nh222 = C6139nh2.a;
            C6139nh2.j(c0973Ji2.b);
        }
        return new C1727Qp1(abstractC2220Vi2, ug1.N);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x022d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03ad A[LOOP:0: B:58:0x03a7->B:60:0x03ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(String str, String str2, String str3, String str4, C8892yi2 c8892yi2, CS cs) {
        C8646xj2 c8646xj2;
        EnumC7579tT enumC7579tT;
        int i;
        C0145Bj2 c0145Bj2;
        String str5;
        C8642xi2 c8642xi2;
        C0973Ji2 c0973Ji2;
        C2324Wi2 c2324Wi2;
        AbstractC2220Vi2 abstractC2220Vi2;
        AbstractC2220Vi2 abstractC2220Vi22;
        AbstractC2220Vi2 abstractC2220Vi23;
        int i2;
        String str6;
        EnumC7579tT enumC7579tT2;
        Object q;
        C0145Bj2 c0145Bj22;
        C0973Ji2 c0973Ji22;
        String str7;
        C2324Wi2 c2324Wi22;
        String str8;
        C8892yi2 c8892yi22;
        C0873Ij2 c0873Ij2;
        String str9;
        String str10;
        C0973Ji2 c0973Ji23;
        ?? r3;
        AbstractC2220Vi2 abstractC2220Vi24;
        ?? a;
        C0873Ij2 c0873Ij22;
        C2324Wi2 c2324Wi23;
        C8892yi2 c8892yi23;
        C0145Bj2 c0145Bj23;
        String str11;
        String str12;
        AbstractC2220Vi2 abstractC2220Vi25;
        Integer num;
        Object obj;
        EnumC0769Hj2 enumC0769Hj2;
        String R;
        String str13;
        Object obj2;
        C1596Pi2 c1596Pi2;
        String str14;
        String str15;
        Iterator it;
        Iterator it2;
        String R2;
        boolean z;
        boolean z2;
        String i3;
        String str16;
        String l;
        AbstractC2220Vi2 abstractC2220Vi26;
        String str17 = str;
        String str18 = str4;
        C8892yi2 c8892yi24 = c8892yi2;
        if (cs instanceof C8646xj2) {
            c8646xj2 = (C8646xj2) cs;
            int i4 = c8646xj2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8646xj2.b0 = i4 - Integer.MIN_VALUE;
                ?? r5 = c8646xj2.Z;
                enumC7579tT = EnumC7579tT.N;
                i = c8646xj2.b0;
                if (i != 0) {
                    LX2.c(r5);
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    Context context = this.a;
                    StringBuilder o = AbstractC8195vw.o("job\n", str18, "\n", str3, "\n");
                    o.append(str17);
                    WJ2 h = C4395gj2.h(context, str3, o.toString(), false, new K22(str2, 11));
                    if (h instanceof C2428Xi2) {
                        return g(((C2428Xi2) h).h, str17, 0);
                    }
                    if (!(h instanceof C2324Wi2)) {
                        throw new RuntimeException();
                    }
                    C2324Wi2 c2324Wi24 = (C2324Wi2) h;
                    C0973Ji2 c0973Ji24 = c2324Wi24.h;
                    if (AbstractC1177Lh2.a() && !c2324Wi24.i) {
                        C6139nh2 c6139nh2 = C6139nh2.a;
                        C6139nh2.d(this.a, c0973Ji24, new LJ0(TX2.b(str18, "Ubuntu") ? MJ0.Q : MJ0.P, str3, str17), 2, false, null, 96);
                    }
                    String l2 = AbstractC2628Zg2.l("/data/data/com.termux/files/home", "/.maya/jobs/", c0973Ji24.b, ".log");
                    C8642xi2 c8642xi22 = c8892yi24.b;
                    c8646xj2.Q = this;
                    c8646xj2.R = str17;
                    c8646xj2.S = str18;
                    c8646xj2.T = c8892yi24;
                    c8646xj2.U = c2324Wi24;
                    c8646xj2.V = c0973Ji24;
                    c8646xj2.W = l2;
                    c8646xj2.X = c8642xi22;
                    c8646xj2.b0 = 1;
                    ?? a2 = c4395gj2.a(c0973Ji24, 800L, c8646xj2);
                    if (a2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0145Bj2 = this;
                    str5 = l2;
                    c8642xi2 = c8642xi22;
                    c0973Ji2 = c0973Ji24;
                    c2324Wi2 = c2324Wi24;
                    abstractC2220Vi2 = a2;
                } else if (i == 1) {
                    C8642xi2 c8642xi23 = c8646xj2.X;
                    String str19 = c8646xj2.W;
                    C0973Ji2 c0973Ji25 = c8646xj2.V;
                    C2324Wi2 c2324Wi25 = c8646xj2.U;
                    C8892yi2 c8892yi25 = c8646xj2.T;
                    String str20 = c8646xj2.S;
                    String str21 = c8646xj2.R;
                    C0145Bj2 c0145Bj24 = c8646xj2.Q;
                    LX2.c(r5);
                    c0145Bj2 = c0145Bj24;
                    c8642xi2 = c8642xi23;
                    str17 = str21;
                    c0973Ji2 = c0973Ji25;
                    str18 = str20;
                    c2324Wi2 = c2324Wi25;
                    c8892yi24 = c8892yi25;
                    abstractC2220Vi2 = r5;
                    str5 = str19;
                } else if (i == 2) {
                    AbstractC2220Vi2 abstractC2220Vi27 = (AbstractC2220Vi2) c8646xj2.Y;
                    c8642xi2 = c8646xj2.X;
                    String str22 = c8646xj2.W;
                    C0973Ji2 c0973Ji26 = c8646xj2.V;
                    C2324Wi2 c2324Wi26 = c8646xj2.U;
                    C8892yi2 c8892yi26 = c8646xj2.T;
                    str8 = c8646xj2.S;
                    str7 = c8646xj2.R;
                    c0145Bj22 = c8646xj2.Q;
                    LX2.c(r5);
                    abstractC2220Vi23 = abstractC2220Vi27;
                    c0973Ji22 = c0973Ji26;
                    str6 = "\n";
                    enumC7579tT2 = enumC7579tT;
                    i2 = 3;
                    c8892yi22 = c8892yi26;
                    c2324Wi22 = c2324Wi26;
                    q = r5;
                    str5 = str22;
                    c0873Ij2 = (C0873Ij2) q;
                    if (abstractC2220Vi23 != null) {
                        C4395gj2 c4395gj22 = C4395gj2.a;
                        c8646xj2.Q = c0145Bj22;
                        c8646xj2.R = str7;
                        c8646xj2.S = str8;
                        c8646xj2.T = c8892yi22;
                        c8646xj2.U = c2324Wi22;
                        c8646xj2.V = c0973Ji22;
                        c8646xj2.W = str5;
                        c8646xj2.X = c8642xi2;
                        c8646xj2.Y = c0873Ij2;
                        c8646xj2.b0 = i2;
                        if (c0973Ji22.e.d0()) {
                            str9 = str6;
                            r3 = c4395gj22.a(c0973Ji22, 0L, c8646xj2);
                        } else {
                            str9 = str6;
                            r3 = null;
                        }
                        if (r3 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c0973Ji23 = c0973Ji22;
                        String str23 = str5;
                        abstractC2220Vi24 = r3;
                        str10 = str23;
                        abstractC2220Vi23 = abstractC2220Vi24;
                        if (abstractC2220Vi23 == null) {
                            C4395gj2 c4395gj23 = C4395gj2.a;
                            c8646xj2.Q = c0145Bj22;
                            c8646xj2.R = str7;
                            c8646xj2.S = str8;
                            c8646xj2.T = c8892yi22;
                            c8646xj2.U = c2324Wi22;
                            c8646xj2.V = c0973Ji23;
                            c8646xj2.W = str10;
                            c8646xj2.X = c8642xi2;
                            c8646xj2.Y = c0873Ij2;
                            c8646xj2.b0 = 4;
                            a = c4395gj23.a(c0973Ji23, 800L, c8646xj2);
                            if (a != enumC7579tT2) {
                            }
                        }
                        abstractC2220Vi25 = abstractC2220Vi23;
                        if (abstractC2220Vi25 == null) {
                        }
                        if (!(abstractC2220Vi25 instanceof C1596Pi2)) {
                        }
                        if (r1 == null) {
                        }
                        C0665Gj2 c0665Gj2 = C0665Gj2.b;
                        if (c0873Ij2 == null) {
                        }
                        if (num == null) {
                        }
                        File file = W5.a;
                        int i5 = c8892yi22.a;
                        String simpleName = obj.getClass().getSimpleName();
                        if (c0873Ij2 == null) {
                        }
                        if (R == null) {
                        }
                        if (R.length() == 0) {
                        }
                        if (c8642xi2 == null) {
                        }
                        if (c0873Ij2 != null) {
                        }
                        Object obj3 = "-";
                        Object valueOf = c0873Ij2 != null ? Boolean.valueOf(c0873Ij2.f) : "-";
                        String str24 = str10;
                        boolean z3 = c2324Wi22.i;
                        c0973Ji23.getClass();
                        String str25 = str9;
                        c1596Pi2 = r1;
                        long elapsedRealtime = SystemClock.elapsedRealtime() - c0973Ji23.d;
                        C8642xi2 c8642xi24 = c8642xi2;
                        String p0 = AbstractC1564Pa2.p0(60, str7);
                        C2324Wi2 c2324Wi27 = c2324Wi22;
                        String str26 = str8;
                        StringBuilder sb = new StringBuilder("TERMUX job why=");
                        sb.append(AbstractC2628Zg2.A(i5));
                        sb.append(" state=");
                        sb.append(simpleName);
                        sb.append(" pids=");
                        sb.append((Object) R);
                        sb.append(" port=");
                        sb.append(obj2);
                        sb.append("/");
                        sb.append(obj3);
                        sb.append(" scan=");
                        sb.append(valueOf);
                        sb.append(" attached=");
                        sb.append(z3);
                        sb.append(" ms=");
                        sb.append(elapsedRealtime);
                        AbstractC8195vw.z(sb, ": ", p0);
                        if (c0873Ij2 == null) {
                        }
                        if (str14 == null) {
                        }
                        if (c1596Pi2 == null) {
                        }
                        if (str15 == null) {
                        }
                        List m = TK.m(str14, str15);
                        ArrayList arrayList = new ArrayList(UK.t(m, 10));
                        it = m.iterator();
                        while (it.hasNext()) {
                        }
                        ArrayList arrayList2 = new ArrayList();
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                        }
                        R2 = SK.R(arrayList2, "\n", null, null, null, 62);
                        if (!AbstractC2396Xa2.p(R2)) {
                        }
                        if (!AbstractC2396Xa2.p(R2)) {
                        }
                        C6139nh2 c6139nh22 = C6139nh2.a;
                        z = obj instanceof C0561Fj2;
                        C6139nh2.h(c0973Ji23.b, !z, false);
                        if (z) {
                        }
                        z2 = obj instanceof C0457Ej2;
                        EnumC0769Hj2 enumC0769Hj22 = EnumC0769Hj2.P;
                        EnumC0769Hj2 enumC0769Hj23 = EnumC0769Hj2.O;
                        if (z2) {
                        }
                    } else {
                        str9 = str6;
                        str10 = str5;
                        c0973Ji23 = c0973Ji22;
                        if (abstractC2220Vi23 == null) {
                        }
                        abstractC2220Vi25 = abstractC2220Vi23;
                        if (abstractC2220Vi25 == null) {
                        }
                        if (!(abstractC2220Vi25 instanceof C1596Pi2)) {
                        }
                        if (r1 == null) {
                        }
                        C0665Gj2 c0665Gj22 = C0665Gj2.b;
                        if (c0873Ij2 == null) {
                        }
                        if (num == null) {
                        }
                        File file2 = W5.a;
                        int i52 = c8892yi22.a;
                        String simpleName2 = obj.getClass().getSimpleName();
                        if (c0873Ij2 == null) {
                        }
                        if (R == null) {
                        }
                        if (R.length() == 0) {
                        }
                        if (c8642xi2 == null) {
                        }
                        if (c0873Ij2 != null) {
                        }
                        Object obj32 = "-";
                        Object valueOf2 = c0873Ij2 != null ? Boolean.valueOf(c0873Ij2.f) : "-";
                        String str242 = str10;
                        boolean z32 = c2324Wi22.i;
                        c0973Ji23.getClass();
                        String str252 = str9;
                        c1596Pi2 = r1;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - c0973Ji23.d;
                        C8642xi2 c8642xi242 = c8642xi2;
                        String p02 = AbstractC1564Pa2.p0(60, str7);
                        C2324Wi2 c2324Wi272 = c2324Wi22;
                        String str262 = str8;
                        StringBuilder sb2 = new StringBuilder("TERMUX job why=");
                        sb2.append(AbstractC2628Zg2.A(i52));
                        sb2.append(" state=");
                        sb2.append(simpleName2);
                        sb2.append(" pids=");
                        sb2.append((Object) R);
                        sb2.append(" port=");
                        sb2.append(obj2);
                        sb2.append("/");
                        sb2.append(obj32);
                        sb2.append(" scan=");
                        sb2.append(valueOf2);
                        sb2.append(" attached=");
                        sb2.append(z32);
                        sb2.append(" ms=");
                        sb2.append(elapsedRealtime2);
                        AbstractC8195vw.z(sb2, ": ", p02);
                        if (c0873Ij2 == null) {
                        }
                        if (str14 == null) {
                        }
                        if (c1596Pi2 == null) {
                        }
                        if (str15 == null) {
                        }
                        List m2 = TK.m(str14, str15);
                        ArrayList arrayList3 = new ArrayList(UK.t(m2, 10));
                        it = m2.iterator();
                        while (it.hasNext()) {
                        }
                        ArrayList arrayList22 = new ArrayList();
                        it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                        }
                        R2 = SK.R(arrayList22, "\n", null, null, null, 62);
                        if (!AbstractC2396Xa2.p(R2)) {
                        }
                        if (!AbstractC2396Xa2.p(R2)) {
                        }
                        C6139nh2 c6139nh222 = C6139nh2.a;
                        z = obj instanceof C0561Fj2;
                        C6139nh2.h(c0973Ji23.b, !z, false);
                        if (z) {
                        }
                        z2 = obj instanceof C0457Ej2;
                        EnumC0769Hj2 enumC0769Hj222 = EnumC0769Hj2.P;
                        EnumC0769Hj2 enumC0769Hj232 = EnumC0769Hj2.O;
                        if (z2) {
                        }
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0873Ij22 = (C0873Ij2) c8646xj2.Y;
                        c8642xi2 = c8646xj2.X;
                        str10 = c8646xj2.W;
                        c0973Ji23 = c8646xj2.V;
                        c2324Wi23 = c8646xj2.U;
                        c8892yi23 = c8646xj2.T;
                        str11 = c8646xj2.S;
                        str12 = c8646xj2.R;
                        c0145Bj23 = c8646xj2.Q;
                        LX2.c(r5);
                        str9 = "\n";
                        abstractC2220Vi26 = r5;
                        abstractC2220Vi23 = abstractC2220Vi26;
                        c8892yi22 = c8892yi23;
                        str7 = str12;
                        c2324Wi22 = c2324Wi23;
                        str8 = str11;
                        c0873Ij2 = c0873Ij22;
                        c0145Bj22 = c0145Bj23;
                        abstractC2220Vi25 = abstractC2220Vi23;
                        if (abstractC2220Vi25 == null && !(abstractC2220Vi25 instanceof C1596Pi2)) {
                            return c0145Bj22.g(abstractC2220Vi25, str7, 0);
                        }
                        C1596Pi2 c1596Pi22 = !(abstractC2220Vi25 instanceof C1596Pi2) ? (C1596Pi2) abstractC2220Vi25 : null;
                        num = c1596Pi22 == null ? new Integer(c1596Pi22.c) : null;
                        C0665Gj2 c0665Gj222 = C0665Gj2.b;
                        if (c0873Ij2 == null && (!c0873Ij2.a().isEmpty())) {
                            obj = new C0457Ej2(c0873Ij2.a(), c0873Ij2.e, num);
                        } else if (num == null) {
                            int intValue = num.intValue();
                            if (c0873Ij2 == null || (enumC0769Hj2 = c0873Ij2.e) == null) {
                                enumC0769Hj2 = EnumC0769Hj2.N;
                            }
                            obj = new C0561Fj2(intValue, enumC0769Hj2);
                        } else {
                            obj = c0665Gj222;
                        }
                        File file22 = W5.a;
                        int i522 = c8892yi22.a;
                        String simpleName22 = obj.getClass().getSimpleName();
                        R = c0873Ij2 == null ? SK.R(c0873Ij2.a(), ",", null, null, null, 62) : null;
                        if (R == null) {
                            R = "";
                        }
                        if (R.length() == 0) {
                            R = "-";
                        }
                        if (c8642xi2 == null) {
                            str13 = "";
                            obj2 = new Integer(c8642xi2.a);
                        } else {
                            str13 = "";
                            obj2 = "-";
                        }
                        if (c0873Ij2 != null || (obj32 = c0873Ij2.e) == null) {
                            Object obj322 = "-";
                        }
                        Object valueOf22 = c0873Ij2 != null ? Boolean.valueOf(c0873Ij2.f) : "-";
                        String str2422 = str10;
                        boolean z322 = c2324Wi22.i;
                        c0973Ji23.getClass();
                        String str2522 = str9;
                        c1596Pi2 = c1596Pi22;
                        long elapsedRealtime22 = SystemClock.elapsedRealtime() - c0973Ji23.d;
                        C8642xi2 c8642xi2422 = c8642xi2;
                        String p022 = AbstractC1564Pa2.p0(60, str7);
                        C2324Wi2 c2324Wi2722 = c2324Wi22;
                        String str2622 = str8;
                        StringBuilder sb22 = new StringBuilder("TERMUX job why=");
                        sb22.append(AbstractC2628Zg2.A(i522));
                        sb22.append(" state=");
                        sb22.append(simpleName22);
                        sb22.append(" pids=");
                        sb22.append((Object) R);
                        sb22.append(" port=");
                        sb22.append(obj2);
                        sb22.append("/");
                        sb22.append(obj322);
                        sb22.append(" scan=");
                        sb22.append(valueOf22);
                        sb22.append(" attached=");
                        sb22.append(z322);
                        sb22.append(" ms=");
                        sb22.append(elapsedRealtime22);
                        AbstractC8195vw.z(sb22, ": ", p022);
                        str14 = c0873Ij2 == null ? c0873Ij2.g : null;
                        if (str14 == null) {
                            str14 = str13;
                        }
                        if (c1596Pi2 == null) {
                            C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                            str15 = AbstractC0141Bi2.d(c1596Pi2.a + str2522 + c1596Pi2.b);
                        } else {
                            str15 = null;
                        }
                        if (str15 == null) {
                            str15 = str13;
                        }
                        List m22 = TK.m(str14, str15);
                        ArrayList arrayList32 = new ArrayList(UK.t(m22, 10));
                        it = m22.iterator();
                        while (it.hasNext()) {
                            arrayList32.add(AbstractC0141Bi2.d((String) it.next()));
                        }
                        ArrayList arrayList222 = new ArrayList();
                        it2 = arrayList32.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (!AbstractC2396Xa2.p((String) next)) {
                                arrayList222.add(next);
                            }
                        }
                        R2 = SK.R(arrayList222, "\n", null, null, null, 62);
                        if (!AbstractC2396Xa2.p(R2)) {
                            d = R2;
                            e = str7;
                        }
                        String b = !AbstractC2396Xa2.p(R2) ? str13 : AbstractC0141Bi2.b(900, R2);
                        C6139nh2 c6139nh2222 = C6139nh2.a;
                        z = obj instanceof C0561Fj2;
                        C6139nh2.h(c0973Ji23.b, !z, false);
                        if (z) {
                            MZ2 t = C6139nh2.t(c0973Ji23);
                            if (t instanceof C4544hK0) {
                                JSONObject s = AbstractC8195vw.s("success", "message", SJ2.f(str7, str2622, b, ((C0561Fj2) obj).b, ((C4544hK0) t).a), true);
                                if (!AbstractC2396Xa2.p("user_stopped")) {
                                    s.put("_reason", "user_stopped");
                                }
                                return s;
                            }
                        }
                        z2 = obj instanceof C0457Ej2;
                        EnumC0769Hj2 enumC0769Hj2222 = EnumC0769Hj2.P;
                        EnumC0769Hj2 enumC0769Hj2322 = EnumC0769Hj2.O;
                        if (z2) {
                            if (!z) {
                                if (!obj.equals(c0665Gj222)) {
                                    throw new RuntimeException();
                                }
                                JSONObject s2 = AbstractC8195vw.s("success", "message", c0873Ij2 != null ? AT0.i("'", str7, "' ", str2622, " ko de di, par na iska koi process dikha, na Termux ne iske khatam hone ki khabar di. To mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. termux_status chala ke dekho, phir dobara koshish karo.") : AT0.i("'", str7, "' ", str2622, " ko de di, par uske baad Termux ne mere check ka jawab nahi diya. Mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. User se kaho Termux khol ke dekhe, ya termux_status chalao."), false);
                                if (AbstractC2396Xa2.p("error")) {
                                    return s2;
                                }
                                s2.put("_reason", "error");
                                return s2;
                            }
                            C0561Fj2 c0561Fj2 = (C0561Fj2) obj;
                            if (c0561Fj2.b == 0) {
                                if (c8642xi2422 != null) {
                                    int i6 = c8642xi2422.a;
                                    EnumC0769Hj2 enumC0769Hj24 = c0561Fj2.c;
                                    if (enumC0769Hj24 == enumC0769Hj2322) {
                                        i3 = AbstractC5894mj.i(" Port ", i6, " phir bhi khula hai — yaani wahan koi aur sun raha hai, ya isne apna daemon peeche chhoda hai.");
                                    } else if (enumC0769Hj24 == enumC0769Hj2222) {
                                        i3 = AbstractC5894mj.i(" Port ", i6, " pe koi nahi sun raha.");
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2622, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", i3, !AbstractC2396Xa2.p(b) ? " Kuch print nahi hua." : "\n\n".concat(b)), true);
                                }
                                i3 = str13;
                                return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2622, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", i3, !AbstractC2396Xa2.p(b) ? " Kuch print nahi hua." : "\n\n".concat(b)), true);
                            }
                            String concat = AbstractC2396Xa2.p(b) ? " Kuch print nahi hua; exit code hi ekmatra clue hai." : "\n\n".concat(b);
                            StringBuilder i7 = AbstractC1815Rl1.i(str2622, " me ye shuru hote hi band ho gayi — exit code ");
                            i7.append(c0561Fj2.b);
                            i7.append(". Background me kuch nahi chal raha.");
                            i7.append(concat);
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(i7.toString(), "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), false);
                            if (AbstractC2396Xa2.p("error")) {
                                return s3;
                            }
                            s3.put("_reason", "error");
                            return s3;
                        }
                        C0457Ej2 c0457Ej2 = (C0457Ej2) obj;
                        boolean z4 = c2324Wi2722.i;
                        List list = c0457Ej2.b;
                        String concat2 = "PID ".concat(SK.R(list, ", ", null, null, null, 62));
                        EnumC0769Hj2 enumC0769Hj25 = c0457Ej2.c;
                        if (c8642xi2422 == null || enumC0769Hj25 != enumC0769Hj2322) {
                            str16 = "_reason";
                            if (c8642xi2422 != null && enumC0769Hj25 == enumC0769Hj2222) {
                                String str27 = c8642xi2422.c ? " (is program ka default — command me port likha nahi tha)" : str13;
                                StringBuilder sb3 = new StringBuilder("curl -sI -m 3 http://");
                                sb3.append(c8642xi2422.b);
                                sb3.append(":");
                                String m3 = AbstractC5894mj.m(sb3, c8642xi2422.a, "/ | head -n 1");
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(str2622);
                                sb4.append(" me background me process chal raha hai (");
                                sb4.append(concat2);
                                sb4.append("), PAR port ");
                                AbstractC8195vw.t(c8642xi2422.a, str27, " pe abhi koi nahi sun raha; maine kai baar khatkhataya. 'Server chal gaya' abhi MAT bolo. Neeche ka output padho — ho sakta hai wo abhi shuru ho raha ho, kisi aur port pe ho, ya error de raha ho — aur port dobara dekho: `", m3, sb4);
                                sb4.append("`.");
                                l = sb4.toString();
                            } else if (c8642xi2422 == null || enumC0769Hj25 != EnumC0769Hj2.Q) {
                                l = AbstractC2628Zg2.l(str2622, " me background me process chal raha hai (", concat2, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                            } else {
                                StringBuilder sb5 = new StringBuilder("curl -sI -m 3 http://");
                                sb5.append(c8642xi2422.b);
                                sb5.append(":");
                                l = str2622 + " me background me process chal raha hai (" + concat2 + ") — itna maine dekha. Port " + c8642xi2422.a + " ka check is phone pe ho nahi paya, isliye server ready hai ya nahi ye maine NAHI dekha. 'Server chal gaya' bolne se pehle ye chalao: `" + AbstractC5894mj.m(sb5, c8642xi2422.a, "/ | head -n 1") + "`.";
                            }
                        } else {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(str2622);
                            sb6.append(" me background me chal raha hai, aur maine check kiya: process zinda hai (");
                            sb6.append(concat2);
                            sb6.append(") aur port ");
                            l = AbstractC5894mj.m(sb6, c8642xi2422.a, " pe connection lag raha hai. Server chalu hai — ye ab bol sakti ho.");
                            str16 = "_reason";
                        }
                        Integer num2 = c0457Ej2.d;
                        String i8 = num2 != null ? AbstractC5894mj.i(" Command ka apna shell khatam ho chuka hai (exit ", num2.intValue(), "); ye process usne peeche chalte chhode hain.") : null;
                        String str28 = i8 == null ? str13 : i8;
                        String str29 = z4 ? "\n(Ye pehle se chal raha tha — maine ise dobara shuru nahi kiya.)" : str13;
                        String concat3 = AbstractC2396Xa2.p(b) ? "Ab tak kuch print nahi hua (ya command apna output khud kisi file me bhej rahi hai)." : "Ab tak ka output:\n".concat(b);
                        String i9 = AbstractC5894mj.i("kill -0 ", ((Number) SK.K(list)).intValue(), " 2>/dev/null && echo zinda || echo band");
                        String concat4 = "tail -n 40 ".concat(str2422);
                        String concat5 = "kill ".concat(SK.R(list, " ", null, null, null, 62));
                        StringBuilder h2 = AbstractC8232w42.h(l, str28, str29, "\nYe command khud khatam nahi hoti, isliye main iske khatam hone ka intezaar nahi kar rahi.\n\n", concat3);
                        AbstractC3637di0.o(h2, "\n\nAage ke liye — ye lines termux_run me jaisi hain waisi chalao:\n- zinda hai ya nahi: `", i9, "`\n- poora output: `", concat4);
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.k("`\n- band karna: `", concat5, "`\nYe Termux ka ek background task hai: Termux band hua, ya uski notification se Exit dabaya, to ye bhi band ho jayega.\nIske liye Termux se wake lock maanga gaya hai, taaki screen band hone par bhi ye chalta rahe; ye task band hote hi wo chhod diya jata hai. Jab tak ye chal raha hai battery zyada kharch hogi, isliye kaam ho jaye to ise band kar dena.", h2), true);
                        if (AbstractC2396Xa2.p("started_background")) {
                            return s4;
                        }
                        s4.put(str16, "started_background");
                        return s4;
                    }
                    C0873Ij2 c0873Ij23 = (C0873Ij2) c8646xj2.Y;
                    c8642xi2 = c8646xj2.X;
                    str10 = c8646xj2.W;
                    c0973Ji23 = c8646xj2.V;
                    C2324Wi2 c2324Wi28 = c8646xj2.U;
                    C8892yi2 c8892yi27 = c8646xj2.T;
                    str8 = c8646xj2.S;
                    str7 = c8646xj2.R;
                    C0145Bj2 c0145Bj25 = c8646xj2.Q;
                    LX2.c(r5);
                    str9 = "\n";
                    c8892yi22 = c8892yi27;
                    c0145Bj22 = c0145Bj25;
                    c2324Wi22 = c2324Wi28;
                    c0873Ij2 = c0873Ij23;
                    enumC7579tT2 = enumC7579tT;
                    abstractC2220Vi24 = r5;
                    abstractC2220Vi23 = abstractC2220Vi24;
                    if (abstractC2220Vi23 == null && c0873Ij2 != null && !(!c0873Ij2.a().isEmpty())) {
                        C4395gj2 c4395gj232 = C4395gj2.a;
                        c8646xj2.Q = c0145Bj22;
                        c8646xj2.R = str7;
                        c8646xj2.S = str8;
                        c8646xj2.T = c8892yi22;
                        c8646xj2.U = c2324Wi22;
                        c8646xj2.V = c0973Ji23;
                        c8646xj2.W = str10;
                        c8646xj2.X = c8642xi2;
                        c8646xj2.Y = c0873Ij2;
                        c8646xj2.b0 = 4;
                        a = c4395gj232.a(c0973Ji23, 800L, c8646xj2);
                        if (a != enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c0873Ij22 = c0873Ij2;
                        c2324Wi23 = c2324Wi22;
                        c8892yi23 = c8892yi22;
                        c0145Bj23 = c0145Bj22;
                        str11 = str8;
                        str12 = str7;
                        abstractC2220Vi26 = a;
                        abstractC2220Vi23 = abstractC2220Vi26;
                        c8892yi22 = c8892yi23;
                        str7 = str12;
                        c2324Wi22 = c2324Wi23;
                        str8 = str11;
                        c0873Ij2 = c0873Ij22;
                        c0145Bj22 = c0145Bj23;
                    }
                    abstractC2220Vi25 = abstractC2220Vi23;
                    if (abstractC2220Vi25 == null) {
                    }
                    if (!(abstractC2220Vi25 instanceof C1596Pi2)) {
                    }
                    if (c1596Pi22 == null) {
                    }
                    C0665Gj2 c0665Gj2222 = C0665Gj2.b;
                    if (c0873Ij2 == null) {
                    }
                    if (num == null) {
                    }
                    File file222 = W5.a;
                    int i5222 = c8892yi22.a;
                    String simpleName222 = obj.getClass().getSimpleName();
                    if (c0873Ij2 == null) {
                    }
                    if (R == null) {
                    }
                    if (R.length() == 0) {
                    }
                    if (c8642xi2 == null) {
                    }
                    if (c0873Ij2 != null) {
                    }
                    Object obj3222 = "-";
                    Object valueOf222 = c0873Ij2 != null ? Boolean.valueOf(c0873Ij2.f) : "-";
                    String str24222 = str10;
                    boolean z3222 = c2324Wi22.i;
                    c0973Ji23.getClass();
                    String str25222 = str9;
                    c1596Pi2 = c1596Pi22;
                    long elapsedRealtime222 = SystemClock.elapsedRealtime() - c0973Ji23.d;
                    C8642xi2 c8642xi24222 = c8642xi2;
                    String p0222 = AbstractC1564Pa2.p0(60, str7);
                    C2324Wi2 c2324Wi27222 = c2324Wi22;
                    String str26222 = str8;
                    StringBuilder sb222 = new StringBuilder("TERMUX job why=");
                    sb222.append(AbstractC2628Zg2.A(i5222));
                    sb222.append(" state=");
                    sb222.append(simpleName222);
                    sb222.append(" pids=");
                    sb222.append((Object) R);
                    sb222.append(" port=");
                    sb222.append(obj2);
                    sb222.append("/");
                    sb222.append(obj3222);
                    sb222.append(" scan=");
                    sb222.append(valueOf222);
                    sb222.append(" attached=");
                    sb222.append(z3222);
                    sb222.append(" ms=");
                    sb222.append(elapsedRealtime222);
                    AbstractC8195vw.z(sb222, ": ", p0222);
                    if (c0873Ij2 == null) {
                    }
                    if (str14 == null) {
                    }
                    if (c1596Pi2 == null) {
                    }
                    if (str15 == null) {
                    }
                    List m222 = TK.m(str14, str15);
                    ArrayList arrayList322 = new ArrayList(UK.t(m222, 10));
                    it = m222.iterator();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList2222 = new ArrayList();
                    it2 = arrayList322.iterator();
                    while (it2.hasNext()) {
                    }
                    R2 = SK.R(arrayList2222, "\n", null, null, null, 62);
                    if (!AbstractC2396Xa2.p(R2)) {
                    }
                    if (!AbstractC2396Xa2.p(R2)) {
                    }
                    C6139nh2 c6139nh22222 = C6139nh2.a;
                    z = obj instanceof C0561Fj2;
                    C6139nh2.h(c0973Ji23.b, !z, false);
                    if (z) {
                    }
                    z2 = obj instanceof C0457Ej2;
                    EnumC0769Hj2 enumC0769Hj22222 = EnumC0769Hj2.P;
                    EnumC0769Hj2 enumC0769Hj23222 = EnumC0769Hj2.O;
                    if (z2) {
                    }
                }
                abstractC2220Vi22 = abstractC2220Vi2;
                if (abstractC2220Vi22 == null && !(abstractC2220Vi22 instanceof C1596Pi2)) {
                    return c0145Bj2.g(abstractC2220Vi22, str17, 0);
                }
                int i10 = abstractC2220Vi22 == null ? 1 : c8642xi2 != null ? 16 : 6;
                C4395gj2 c4395gj24 = C4395gj2.a;
                Context context2 = c0145Bj2.a;
                String str30 = c0973Ji2.b;
                c8646xj2.Q = c0145Bj2;
                c8646xj2.R = str17;
                c8646xj2.S = str18;
                c8646xj2.T = c8892yi24;
                c8646xj2.U = c2324Wi2;
                c8646xj2.V = c0973Ji2;
                c8646xj2.W = str5;
                c8646xj2.X = c8642xi2;
                c8646xj2.Y = abstractC2220Vi22;
                String str31 = str17;
                c8646xj2.b0 = 2;
                abstractC2220Vi23 = abstractC2220Vi22;
                C2324Wi2 c2324Wi29 = c2324Wi2;
                C0973Ji2 c0973Ji27 = c0973Ji2;
                i2 = 3;
                String str32 = str18;
                C8892yi2 c8892yi28 = c8892yi24;
                str6 = "\n";
                enumC7579tT2 = enumC7579tT;
                q = c4395gj24.q(context2, str30, i10, c8642xi2, false, str5, c8646xj2);
                if (q != enumC7579tT2) {
                    return enumC7579tT2;
                }
                c0145Bj22 = c0145Bj2;
                c0973Ji22 = c0973Ji27;
                str7 = str31;
                c2324Wi22 = c2324Wi29;
                str8 = str32;
                c8892yi22 = c8892yi28;
                c0873Ij2 = (C0873Ij2) q;
                if (abstractC2220Vi23 != null) {
                }
            }
        }
        c8646xj2 = new C8646xj2(this, cs);
        ?? r52 = c8646xj2.Z;
        enumC7579tT = EnumC7579tT.N;
        i = c8646xj2.b0;
        if (i != 0) {
        }
        abstractC2220Vi22 = abstractC2220Vi2;
        if (abstractC2220Vi22 == null) {
        }
        if (abstractC2220Vi22 == null) {
        }
        C4395gj2 c4395gj242 = C4395gj2.a;
        Context context22 = c0145Bj2.a;
        String str302 = c0973Ji2.b;
        c8646xj2.Q = c0145Bj2;
        c8646xj2.R = str17;
        c8646xj2.S = str18;
        c8646xj2.T = c8892yi24;
        c8646xj2.U = c2324Wi2;
        c8646xj2.V = c0973Ji2;
        c8646xj2.W = str5;
        c8646xj2.X = c8642xi2;
        c8646xj2.Y = abstractC2220Vi22;
        String str312 = str17;
        c8646xj2.b0 = 2;
        abstractC2220Vi23 = abstractC2220Vi22;
        C2324Wi2 c2324Wi292 = c2324Wi2;
        C0973Ji2 c0973Ji272 = c0973Ji2;
        i2 = 3;
        String str322 = str18;
        C8892yi2 c8892yi282 = c8892yi24;
        str6 = "\n";
        enumC7579tT2 = enumC7579tT;
        q = c4395gj242.q(context22, str302, i10, c8642xi2, false, str5, c8646xj2);
        if (q != enumC7579tT2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x025e -> B:12:0x0269). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(int i, CS cs, String str) {
        C8896yj2 c8896yj2;
        int i2;
        Object obj;
        C0245Ci2 c0245Ci2;
        Object rk1;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list;
        C8896yj2 c8896yj22;
        Iterator it;
        int i3;
        C0145Bj2 c0145Bj2;
        Object obj2;
        C0245Ci2 c0245Ci22;
        String str2;
        String R;
        int i4 = i;
        if (cs instanceof C8896yj2) {
            c8896yj2 = (C8896yj2) cs;
            int i5 = c8896yj2.d0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c8896yj2.d0 = i5 - Integer.MIN_VALUE;
                Object obj3 = c8896yj2.b0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8896yj2.d0;
                String str3 = "_reason";
                String str4 = "";
                String str5 = "message";
                if (i2 != 0) {
                    LX2.c(obj3);
                    List list2 = AbstractC0765Hi2.a;
                    String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), " ", "-", false), "_", "-", false);
                    List list3 = AbstractC0765Hi2.a;
                    Iterator it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (TX2.b(((C0245Ci2) obj).a, s)) {
                            break;
                        }
                    }
                    c0245Ci2 = (C0245Ci2) obj;
                    if (c0245Ci2 == null) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it3.next();
                            if (AbstractC2396Xa2.u(((C0245Ci2) obj2).a, s, false)) {
                                break;
                            }
                        }
                        c0245Ci2 = (C0245Ci2) obj2;
                        if (c0245Ci2 == null) {
                            Iterator it4 = list3.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    c0245Ci22 = 0;
                                    break;
                                }
                                c0245Ci22 = it4.next();
                                if (AbstractC1564Pa2.x(((C0245Ci2) c0245Ci22).b.toLowerCase(Locale.ROOT), s, false)) {
                                    break;
                                }
                            }
                            c0245Ci2 = c0245Ci22;
                        }
                    }
                    if (c0245Ci2 == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", str, "' naam ki koi recipe nahi hai. Ye hain: ", SK.R(AbstractC0765Hi2.a, ", ", null, null, C3893ej2.Q, 30)), false);
                    }
                    try {
                        this.a.getPackageManager().getPackageInfo("com.termux", 0);
                        rk1 = Boolean.TRUE;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj4 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj4;
                    }
                    if (((Boolean) rk1).booleanValue() && this.a.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        list = c0245Ci2.d;
                        if (i4 > list.size()) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", c0245Ci2.b + " me kul " + list.size() + " step hain, aur tumne step " + i4 + " se shuru karne ko kaha — to kuch chala hi nahi. Poora install karna ho to start_at chhod do; beech se shuru karna ho to 1 se " + list.size() + " ke beech ka number do.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        c8896yj22 = c8896yj2;
                        it = list.iterator();
                        i3 = 0;
                        c0145Bj2 = this;
                        while (it.hasNext()) {
                        }
                        String str6 = str4;
                        String str7 = str5;
                        if (!arrayList.isEmpty()) {
                        }
                    } else {
                        c8896yj2.d0 = 1;
                        obj3 = s(c8896yj2);
                        if (obj3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj3);
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = c8896yj2.a0;
                        int i7 = c8896yj2.Z;
                        int i8 = c8896yj2.Y;
                        int i9 = c8896yj2.X;
                        C0349Di2 c0349Di2 = c8896yj2.W;
                        it = c8896yj2.V;
                        List list4 = c8896yj2.U;
                        ArrayList arrayList3 = c8896yj2.T;
                        ArrayList arrayList4 = c8896yj2.S;
                        C0245Ci2 c0245Ci23 = c8896yj2.R;
                        C0145Bj2 c0145Bj22 = c8896yj2.Q;
                        LX2.c(obj3);
                        String str8 = "_reason";
                        String str9 = "";
                        String str10 = "message";
                        ArrayList arrayList5 = arrayList4;
                        C0145Bj2 c0145Bj23 = c0145Bj22;
                        C8896yj2 c8896yj23 = c8896yj2;
                        List list5 = list4;
                        i3 = i8;
                        c0245Ci2 = c0245Ci23;
                        int i10 = i6;
                        ArrayList arrayList6 = arrayList3;
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj3;
                        AbstractC2220Vi2 abstractC2220Vi2 = (AbstractC2220Vi2) c1727Qp1.N;
                        C0973Ji2 c0973Ji2 = (C0973Ji2) c1727Qp1.O;
                        int i11 = i3;
                        int i12 = i9;
                        Iterator it5 = it;
                        if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
                            String str11 = str10;
                            if (!(abstractC2220Vi2 instanceof C2012Ti2)) {
                                return c0145Bj23.g(abstractC2220Vi2, c0349Di2.b, i10);
                            }
                            return AbstractC8195vw.s("success", str11, c0245Ci2.b + ": step " + i7 + " '" + c0349Di2.a + "' " + (i10 / 60) + " minute me bhi poora nahi hua. Ho sakta hai abhi bhi chal raha ho — Termux khol ke dekh lo. Phir start_at=" + i7 + " se resume kar sakte hain.", false);
                        }
                        if (c0973Ji2 != null) {
                            C6139nh2 c6139nh2 = C6139nh2.a;
                            if (C6139nh2.t(c0973Ji2) instanceof C4544hK0) {
                                C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                                C1596Pi2 c1596Pi2 = (C1596Pi2) abstractC2220Vi2;
                                d = AbstractC0141Bi2.d(c1596Pi2.a + "\n" + c1596Pi2.b);
                                e = c0349Di2.b;
                                JSONObject s3 = AbstractC8195vw.s("success", str10, c0245Ci2.b + ": step " + i7 + "/" + list5.size() + " '" + c0349Di2.a + "' ko user ne Terminal page pe STOP daba ke rok diya. Ye galti nahi hai — baaki steps maine nahi chalaye aur dobara apne aap MAT chalana. Pehle ke " + arrayList5.size() + " step ho chuke hain. User baad me kahe to start_at=" + i7 + " se wahin se aage chala sakti hoon.", true);
                                if (!AbstractC2396Xa2.p("user_stopped")) {
                                    s3.put(str8, "user_stopped");
                                }
                                return s3;
                            }
                        }
                        String str12 = str8;
                        String str13 = str10;
                        C1596Pi2 c1596Pi22 = (C1596Pi2) abstractC2220Vi2;
                        EnumC7579tT enumC7579tT2 = enumC7579tT;
                        if (c1596Pi22.a()) {
                            arrayList5.add(i7 + ". " + c0349Di2.a);
                        } else {
                            if (!c0349Di2.d) {
                                C6534pH1 c6534pH12 = AbstractC0141Bi2.a;
                                d = AbstractC0141Bi2.d(c1596Pi22.a + "\n" + c1596Pi22.b);
                                e = c0349Di2.b;
                                String str14 = d;
                                if (str14 == null) {
                                    str14 = str9;
                                }
                                List a = AbstractC0141Bi2.a(str14);
                                String str15 = c0245Ci2.b;
                                int size = list5.size();
                                String str16 = c0349Di2.a;
                                int i13 = c1596Pi22.c;
                                if (a.isEmpty()) {
                                    String str17 = d;
                                    R = AbstractC0141Bi2.b(700, str17 == null ? str9 : str17);
                                } else {
                                    R = SK.R(a, "\n", null, null, null, 62);
                                }
                                return AbstractC8195vw.s("success", str13, str15 + ": step " + i7 + "/" + size + " '" + str16 + "' fail ho gaya (exit " + i13 + ").\n\n" + R + "\n\nPehle ke " + arrayList5.size() + " step ho chuke hain. Dikkat theek karke start_at=" + i7 + " bolo, wahin se aage chalungi — sab dobara nahi karna padega.", false);
                            }
                            arrayList6.add(i7 + ". " + c0349Di2.a + " (optional, fail hua — chhod diya)");
                        }
                        i4 = i12;
                        arrayList = arrayList5;
                        str5 = str13;
                        arrayList2 = arrayList6;
                        list = list5;
                        c0145Bj2 = c0145Bj23;
                        c8896yj22 = c8896yj23;
                        it = it5;
                        str3 = str12;
                        enumC7579tT = enumC7579tT2;
                        str4 = str9;
                        i3 = i11;
                        while (it.hasNext()) {
                            i3++;
                            str9 = str4;
                            C0349Di2 c0349Di22 = (C0349Di2) it.next();
                            if (i3 < i4) {
                                str4 = str9;
                            } else {
                                if (c0349Di22.f) {
                                    int size2 = arrayList.size();
                                    c8896yj22.Q = null;
                                    c8896yj22.R = null;
                                    c8896yj22.S = null;
                                    c8896yj22.T = null;
                                    c8896yj22.U = null;
                                    c8896yj22.V = null;
                                    c8896yj22.W = null;
                                    c8896yj22.d0 = 2;
                                    obj3 = c0145Bj2.m(c0245Ci2, i3, c0349Di22, size2, c8896yj22);
                                    return obj3 == enumC7579tT ? enumC7579tT : obj3;
                                }
                                if (c0349Di22.e) {
                                    List list6 = AbstractC0765Hi2.a;
                                    str2 = AbstractC0765Hi2.a(c0349Di22.b);
                                } else {
                                    str2 = c0349Di22.b;
                                }
                                String str18 = str2;
                                str8 = str3;
                                str10 = str5;
                                int l = BU2.l(c0349Di22.c * 180, 120, 1800);
                                String str19 = c0349Di22.b;
                                MJ0 mj0 = c0349Di22.e ? MJ0.Q : MJ0.P;
                                c8896yj22.Q = c0145Bj2;
                                c8896yj22.R = c0245Ci2;
                                c8896yj22.S = arrayList;
                                c8896yj22.T = arrayList2;
                                c8896yj22.U = list;
                                c8896yj22.V = it;
                                c8896yj22.W = c0349Di22;
                                c8896yj22.X = i4;
                                c8896yj22.Y = i3;
                                c8896yj22.Z = i3;
                                c8896yj22.a0 = l;
                                c8896yj22.d0 = 3;
                                Serializable p = p(c0145Bj2, str18, str19, 3, l, mj0, null, c8896yj22, 32);
                                if (p == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c8896yj23 = c8896yj22;
                                c0349Di2 = c0349Di22;
                                c0145Bj23 = c0145Bj2;
                                i9 = i4;
                                i10 = l;
                                arrayList5 = arrayList;
                                obj3 = p;
                                list5 = list;
                                arrayList6 = arrayList2;
                                i7 = i3;
                                C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
                                AbstractC2220Vi2 abstractC2220Vi22 = (AbstractC2220Vi2) c1727Qp12.N;
                                C0973Ji2 c0973Ji22 = (C0973Ji2) c1727Qp12.O;
                                int i112 = i3;
                                int i122 = i9;
                                Iterator it52 = it;
                                if (!(abstractC2220Vi22 instanceof C1596Pi2)) {
                                }
                            }
                        }
                        String str62 = str4;
                        String str72 = str5;
                        if (!arrayList.isEmpty()) {
                            return AbstractC8195vw.s("success", str72, AbstractC2628Zg2.l(c0245Ci2.b, ": ek bhi step poora nahi hua", arrayList2.isEmpty() ? "." : " — jo the wo optional the aur fail ho gaye:\n".concat(SK.R(arrayList2, "\n", null, null, null, 62)), "\nIsliye main ye nahi keh sakti ki install ho gaya."), false);
                        }
                        String i14 = i4 > 1 ? AbstractC5894mj.i("Step ", i4, " se aage") : "Sab steps";
                        String str20 = c0245Ci2.b;
                        int size3 = arrayList.size();
                        String concat = arrayList2.isEmpty() ? str62 : SK.R(arrayList2, "\n", null, null, null, 62).concat("\n");
                        String str21 = c0245Ci2.e;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str20);
                        sb.append(" install ho gaya. ");
                        sb.append(i14);
                        sb.append(" poore hue (");
                        sb.append(size3);
                        return AbstractC8195vw.s("success", str72, AbstractC5894mj.n(sb, ").\n", concat, "\n", str21), true);
                    }
                    LX2.c(obj3);
                }
                return obj3;
            }
        }
        c8896yj2 = new C8896yj2(this, cs);
        Object obj32 = c8896yj2.b0;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i2 = c8896yj2.d0;
        String str32 = "_reason";
        String str42 = "";
        String str52 = "message";
        if (i2 != 0) {
        }
        return obj32;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(CS cs) {
        C9146zj2 c9146zj2;
        int i;
        Object rk1;
        boolean z;
        C0145Bj2 c0145Bj2;
        AbstractC2220Vi2 abstractC2220Vi2;
        Object obj;
        Context context = this.a;
        if (cs instanceof C9146zj2) {
            c9146zj2 = (C9146zj2) cs;
            int i2 = c9146zj2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9146zj2.T = i2 - Integer.MIN_VALUE;
                C9146zj2 c9146zj22 = c9146zj2;
                Object obj2 = c9146zj22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9146zj22.T;
                if (i != 0) {
                    LX2.c(obj2);
                    try {
                        context.getPackageManager().getPackageInfo("com.termux", 0);
                        rk1 = Boolean.TRUE;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj3;
                    }
                    if (!((Boolean) rk1).booleanValue()) {
                        return AbstractC8195vw.s("success", "message", "Termux is phone pe install hi nahi hai. Main khud la sakti hoon: termux_get_app chalao — owner ke Turmux-setup release se Termux.apk (~114 MB) download karke installer kholta hai, user ko sirf Install dabana hai (pehle size bata dena). Play Store wala mat lena — wo purana hai aur chalega nahi.", false);
                    }
                    if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0) {
                        return AbstractC8195vw.s("success", "message", "Termux to hai, par mujhe usme command chalane ki permission nahi mili. Ye ek runtime permission hai — Android Settings → Apps → Maya → Permissions me 'Run commands in Termux' allow karna padega.", false);
                    }
                    C4395gj2 c4395gj2 = C4395gj2.a;
                    c9146zj22.Q = this;
                    c9146zj22.T = 1;
                    z = true;
                    obj2 = c4395gj2.p(this.a, "/data/data/com.termux/files/home", 30, "echo \"termux-ok\"\nfor t in python node npm git rg hermes openclaw proot-distro tmux; do\n  p=$(command -v $t 2>/dev/null) && echo \"have $t\" || echo \"no $t\"\ndone\n[ -d $PREFIX/var/lib/proot-distro/installed-rootfs/ubuntu ] && echo \"have ubuntu\" || echo \"no ubuntu\"\ndf -h $HOME 2>/dev/null | tail -1", C3893ej2.P, new K22("echo \"termux-ok\"\nfor t in python node npm git rg hermes openclaw proot-distro tmux; do\n  p=$(command -v $t 2>/dev/null) && echo \"have $t\" || echo \"no $t\"\ndone\n[ -d $PREFIX/var/lib/proot-distro/installed-rootfs/ubuntu ] && echo \"have ubuntu\" || echo \"no ubuntu\"\ndf -h $HOME 2>/dev/null | tail -1", 10), c9146zj22);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0145Bj2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C0145Bj2 c0145Bj22 = c9146zj22.Q;
                    LX2.c(obj2);
                    c0145Bj2 = c0145Bj22;
                    z = true;
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
                if (abstractC2220Vi2 instanceof C1596Pi2) {
                    return c0145Bj2.g(abstractC2220Vi2, "status check", 30);
                }
                C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                String d2 = AbstractC0141Bi2.d(((C1596Pi2) abstractC2220Vi2).a);
                List S = AbstractC1564Pa2.S(d2);
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : S) {
                    if (AbstractC2396Xa2.u((String) obj4, "have ", false)) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC1564Pa2.X("have ", (String) it.next()));
                }
                List S2 = AbstractC1564Pa2.S(d2);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : S2) {
                    if (AbstractC2396Xa2.u((String) obj5, "no ", false)) {
                        arrayList3.add(obj5);
                    }
                }
                ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(AbstractC1564Pa2.X("no ", (String) it2.next()));
                }
                List S3 = AbstractC1564Pa2.S(d2);
                ListIterator listIterator = S3.listIterator(S3.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (AbstractC1564Pa2.x((String) obj, "%", false)) {
                        break;
                    }
                }
                String str = (String) obj;
                if (str == null) {
                    str = "";
                }
                return AbstractC8195vw.s("success", "message", AT0.i("Termux chalu hai aur main usme command chala sakti hoon.\nMila: ", arrayList2.isEmpty() ? "kuch khaas nahi" : SK.R(arrayList2, ", ", null, null, null, 62), "\nNahi hai: ", arrayList4.isEmpty() ? "kuch nahi" : SK.R(arrayList4, ", ", null, null, null, 62), AbstractC2396Xa2.p(str) ^ z ? "\nJagah: ".concat(str) : ""), z);
            }
        }
        c9146zj2 = new C9146zj2(this, cs);
        C9146zj2 c9146zj222 = c9146zj2;
        Object obj22 = c9146zj222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9146zj222.T;
        if (i != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj22;
        if (abstractC2220Vi2 instanceof C1596Pi2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(JSONObject jSONObject, CS cs) {
        C0041Aj2 c0041Aj2;
        int i;
        String str;
        C0145Bj2 c0145Bj2;
        int i2;
        boolean z;
        String str2;
        String str3;
        AbstractC2220Vi2 abstractC2220Vi2;
        if (cs instanceof C0041Aj2) {
            c0041Aj2 = (C0041Aj2) cs;
            int i3 = c0041Aj2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0041Aj2.X = i3 - Integer.MIN_VALUE;
                C0041Aj2 c0041Aj22 = c0041Aj2;
                Object obj = c0041Aj22.V;
                Object obj2 = EnumC7579tT.N;
                i = c0041Aj22.X;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "path");
                    if (h.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "File ka path batao.", false);
                    }
                    String e2 = UJ2.e(h);
                    String optString = jSONObject.optString("content");
                    boolean optBoolean = jSONObject.optBoolean("executable", false);
                    String b = AbstractC0765Hi2.b(e2);
                    String concat = "termux_write:".concat(e2);
                    String e3 = AT0.e(System.currentTimeMillis(), "MAYA_EOF_");
                    StringBuilder sb = new StringBuilder();
                    sb.append("mkdir -p \"$(dirname " + b + ")\" && ");
                    str = "message";
                    sb.append(AbstractC5894mj.n(new StringBuilder("cat > "), b, " << '", e3, "'\n"));
                    sb.append(optString);
                    if (!AbstractC2396Xa2.m(optString, "\n", false)) {
                        sb.append("\n");
                    }
                    sb.append(e3 + "\n");
                    if (optBoolean) {
                        AbstractC1815Rl1.k("chmod +x ", b, "\n", sb);
                    }
                    sb.append("wc -l < " + b);
                    String sb2 = sb.toString();
                    int i4 = (jSONObject.optBoolean("confirmed", false) && JT1.b(concat, e2)) ? 1 : 0;
                    if (i4 == 0) {
                        sb2 = AbstractC6454oy.g(AbstractC8195vw.o("if [ -e ", b, " ]; then echo MAYA_FILE_EXISTS; wc -l < ", b, "; else\n"), sb2, "\nfi");
                    }
                    String concat2 = "cat > ".concat(e2);
                    C5411kn0 c5411kn0 = new C5411kn0(e2, optString, false);
                    c0041Aj22.Q = this;
                    c0041Aj22.R = e2;
                    c0041Aj22.S = concat;
                    c0041Aj22.T = optBoolean;
                    c0041Aj22.U = i4;
                    c0041Aj22.X = 1;
                    obj = p(this, sb2, concat2, 4, 30, null, c5411kn0, c0041Aj22, 16);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c0145Bj2 = this;
                    i2 = i4;
                    z = optBoolean;
                    str2 = e2;
                    str3 = concat;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c0041Aj22.U;
                    z = c0041Aj22.T;
                    str3 = c0041Aj22.S;
                    str2 = c0041Aj22.R;
                    c0145Bj2 = c0041Aj22.Q;
                    LX2.c(obj);
                    str = "message";
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                abstractC2220Vi2 = (AbstractC2220Vi2) c1727Qp1.N;
                C0973Ji2 c0973Ji2 = (C0973Ji2) c1727Qp1.O;
                if (abstractC2220Vi2 instanceof C1596Pi2) {
                    return c0145Bj2.g(abstractC2220Vi2, "file likhna", 30);
                }
                C1596Pi2 c1596Pi2 = (C1596Pi2) abstractC2220Vi2;
                c0145Bj2.getClass();
                JSONObject t = t("file likhna", "Termux", c1596Pi2, c0973Ji2);
                if (t != null) {
                    return t;
                }
                C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                String obj3 = AbstractC1564Pa2.s0(AbstractC0141Bi2.d(c1596Pi2.a)).toString();
                if (AbstractC2396Xa2.u(obj3, "MAYA_FILE_EXISTS", false)) {
                    JT1.e(JT1.a, str3, str2);
                    String obj4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("MAYA_FILE_EXISTS", obj3)).toString();
                    JSONObject s = AbstractC8195vw.s("success", str, AT0.i("CONFIRM_REQUIRED — '", str2, "' pehle se maujood hai", obj4.length() > 0 ? AbstractC1815Rl1.g(" (", obj4, " line ki file hai)") : "", ". Likhne se uska poora purana content mit jayega aur wapas nahi aayega. User ko file ka poora path aur yahi baat bata ke poochho. Haan bole tabhi `termux_write_file` ko wahi path aur confirmed=true ke saath dobara bhejo."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                String str4 = str;
                if (!c1596Pi2.a()) {
                    return AbstractC8195vw.s("success", str4, "File likhi nahi ja saki: ".concat(AbstractC1564Pa2.p0(300, AbstractC0141Bi2.d(c1596Pi2.b))), false);
                }
                String str5 = z ? " Executable bhi kar di." : "";
                String str6 = i2 != 0 ? " Purana content chala gaya." : "";
                StringBuilder h2 = AbstractC8232w42.h(str2, " likh di — ", obj3, " line.", str5);
                h2.append(str6);
                return AbstractC8195vw.s("success", str4, h2.toString(), true);
            }
        }
        c0041Aj2 = new C0041Aj2(this, cs);
        C0041Aj2 c0041Aj222 = c0041Aj2;
        Object obj5 = c0041Aj222.V;
        Object obj22 = EnumC7579tT.N;
        i = c0041Aj222.X;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj5;
        abstractC2220Vi2 = (AbstractC2220Vi2) c1727Qp12.N;
        C0973Ji2 c0973Ji22 = (C0973Ji2) c1727Qp12.O;
        if (abstractC2220Vi2 instanceof C1596Pi2) {
        }
    }
}
