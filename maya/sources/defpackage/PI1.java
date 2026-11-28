package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PI1 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("ask_my_pc", "call_my_pc", "duet_call_pc", "end_pc_call", "control_my_pc", "pc_job_status", "stop_pc_job", "send_file_to_pc");

    public PI1(Context context) {
        this.a = context;
    }

    public static JSONObject d(String str) {
        JSONObject s = AbstractC8195vw.s("success", "message", str.equals("duet") ? "Duet pehle se chal raha hai (ya lag raha hai) — dobara mat lagao. Bas PC wali Maya se baat karti raho." : "PC se call pehle se chal rahi hai (ya lag rahi hai) — dobara mat lagao.", false);
        if (!AbstractC2396Xa2.p("nothing_to_do")) {
            s.put("_reason", "nothing_to_do");
        }
        return s;
    }

    public static JSONObject f(String str) {
        JSONObject s = AbstractC8195vw.s("success", "message", str.concat(" nahi laga payi — PC se relay connection hi nahi hai. PC pe Maya ya link agent chalu karo aur dono devices ka internet check karo."), false);
        if (!AbstractC2396Xa2.p("unreachable")) {
            s.put("_reason", "unreachable");
        }
        return s;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("ask_my_pc"), C0573Fm2.a("call_my_pc"), C0573Fm2.a("duet_call_pc"), C0573Fm2.a("end_pc_call"), C0573Fm2.a("control_my_pc"), C0573Fm2.a("pc_job_status"), C0573Fm2.a("stop_pc_job"), C0573Fm2.a("send_file_to_pc"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:205:0x00f0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x003e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0523 A[PHI: r3
      0x0523: PHI (r3v52 java.lang.Object) = (r3v51 java.lang.Object), (r3v1 java.lang.Object) binds: [B:82:0x0520, B:78:0x0070] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0522 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        OI1 oi1;
        int i;
        C3534dI1 v;
        String str2;
        String str3;
        boolean z;
        PI1 pi1;
        C3534dI1 c3534dI1;
        boolean z2;
        String str4;
        String str5;
        String str6;
        Object k;
        PI1 pi12;
        PI1 pi13;
        C3534dI1 c3534dI12;
        PI1 pi14;
        C3534dI1 c3534dI13;
        String k2;
        String str7;
        int ordinal;
        String str8;
        int ordinal2;
        List list;
        Iterator it;
        int i2;
        int C;
        int C2;
        String str9;
        JSONObject s;
        List list2;
        Iterator it2;
        CharSequence charSequence;
        Object f;
        AbstractC2355Wq1 abstractC2355Wq1;
        String str10;
        if (cs instanceof OI1) {
            oi1 = (OI1) cs;
            int i3 = oi1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                oi1.U = i3 - Integer.MIN_VALUE;
                OI1 oi12 = oi1;
                Object obj = oi12.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = oi12.U;
                C1012Js1 c1012Js1 = C1012Js1.a;
                String str11 = "";
                String str12 = "unreachable";
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        if (!C4971j2.f.t(this.a).i()) {
                            return AbstractC8195vw.s("success", "message", "Abhi PC se phone link nahi hai. Maya account se dono devices link karo.", false);
                        }
                        v = C3534dI1.X.v(this.a);
                        switch (str.hashCode()) {
                            case -1235093938:
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                if (str.equals("stop_pc_job")) {
                                    oi12.Q = this;
                                    oi12.R = v;
                                    oi12.U = 7;
                                    if (e(v, oi12) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    pi1 = this;
                                    c3534dI1 = v;
                                    Context context = pi1.a;
                                    oi12.Q = null;
                                    oi12.R = null;
                                    oi12.U = 8;
                                    obj = c1012Js1.d(context, c3534dI1, oi12);
                                    return obj != enumC7579tT ? enumC7579tT : obj;
                                }
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s2.put(str2, "needs_input");
                                    }
                                    return s2;
                                }
                                oi12.Q = v;
                                oi12.R = k2;
                                oi12.U = 10;
                                if (e(v, oi12) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str7 = k2;
                                oi12.Q = c1012Js1;
                                oi12.R = null;
                                oi12.U = 11;
                                charSequence = "pc_timeout";
                                str12 = str3;
                                f = v.f(str7, "pc", 45000L, oi12);
                                if (f == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                abstractC2355Wq1 = (AbstractC2355Wq1) f;
                                c1012Js1.getClass();
                                if (abstractC2355Wq1 instanceof C1731Qq1) {
                                    String str13 = ((C1731Qq1) abstractC2355Wq1).a;
                                    if (AbstractC2396Xa2.p(str13)) {
                                        str13 = "PC ne jawab me kuch nahi likha.";
                                    }
                                    return AbstractC8195vw.s("success", "message", str13, true);
                                }
                                if (abstractC2355Wq1 instanceof C2043Tq1) {
                                    C2043Tq1 c2043Tq1 = (C2043Tq1) abstractC2355Wq1;
                                    String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c2043Tq1.a).toString(), '.', ' ');
                                    if (AbstractC2396Xa2.p(v0)) {
                                        v0 = "(PC ne koi line nahi bheji)";
                                    }
                                    C3677ds1 c3677ds1 = c2043Tq1.b;
                                    if (c3677ds1 == null || (str10 = AbstractC1815Rl1.g(" (", C1012Js1.a(c3677ds1, System.currentTimeMillis()), ")")) == null) {
                                        str10 = "";
                                    }
                                    JSONObject s3 = AbstractC8195vw.s("success", "message", AT0.i("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", str10, ". Kaam abhi poora NAHI hua. PC ki line: ", v0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                                    if (AbstractC2396Xa2.p("unverified")) {
                                        return s3;
                                    }
                                    s3.put(str2, "unverified");
                                    return s3;
                                }
                                if (abstractC2355Wq1 instanceof C1835Rq1) {
                                    C1835Rq1 c1835Rq1 = (C1835Rq1) abstractC2355Wq1;
                                    int ordinal3 = c1835Rq1.b.ordinal();
                                    String str14 = c1835Rq1.a;
                                    if (ordinal3 == 2) {
                                        if (AbstractC2396Xa2.p(str14)) {
                                            str14 = "PC pe kaam poora ho gaya.";
                                        }
                                        return AbstractC8195vw.s("success", "message", str14, true);
                                    }
                                    if (ordinal3 == 4) {
                                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("PC pe wo kaam rok diya gaya. PC ne kaha: ", str14), true);
                                    }
                                    JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str14), z);
                                    if (AbstractC2396Xa2.p("error")) {
                                        return s4;
                                    }
                                    s4.put(str2, "error");
                                    return s4;
                                }
                                if (abstractC2355Wq1 instanceof C1939Sq1) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Yahi kaam PC pe pehle se chal raha hai (", C1012Js1.a(((C1939Sq1) abstractC2355Wq1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                                }
                                if (abstractC2355Wq1 instanceof C2251Vq1) {
                                    JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder(), ((C2251Vq1) abstractC2355Wq1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                                    if (AbstractC2396Xa2.p(str12)) {
                                        return s5;
                                    }
                                    s5.put(str2, str12);
                                    return s5;
                                }
                                if (!(abstractC2355Wq1 instanceof C2147Uq1)) {
                                    throw new RuntimeException();
                                }
                                JSONObject s6 = AbstractC8195vw.s("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                    return s6;
                                }
                                s6.put(str2, charSequence);
                                return s6;
                            case -1199777077:
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                if (str.equals("send_file_to_pc")) {
                                    Context context2 = this.a;
                                    oi12.U = 9;
                                    obj = c1012Js1.b(context2, jSONObject, oi12);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            case 2558406:
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                if (str.equals("end_pc_call")) {
                                    boolean z3 = (v.B instanceof C0918Iv) || v.p();
                                    v.l("hangup");
                                    if (z3) {
                                        return AbstractC8195vw.s("success", "message", "Call kaat di.", true);
                                    }
                                    JSONObject s7 = AbstractC8195vw.s("success", "message", "PC se koi call chalu hi nahi thi.", false);
                                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                                        return s7;
                                    }
                                    s7.put(str2, "nothing_to_do");
                                    return s7;
                                }
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            case 879367296:
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                if (str.equals("pc_job_status")) {
                                    Context context3 = this.a;
                                    oi12.U = 6;
                                    obj = c1012Js1.c(context3, oi12);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            case 1221592068:
                                if (str.equals("control_my_pc")) {
                                    String k3 = AbstractC8195vw.k("action", jSONObject);
                                    if (k3.length() == 0) {
                                        JSONObject s8 = AbstractC8195vw.s("success", "message", "PC pe kya karna hai? Action batao.", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s8.put("_reason", "needs_input");
                                        }
                                        return s8;
                                    }
                                    z2 = false;
                                    JSONObject jSONObject2 = new JSONObject();
                                    String optString = jSONObject.optString("level");
                                    if (!(!AbstractC2396Xa2.p(optString))) {
                                        optString = null;
                                    }
                                    if (optString != null) {
                                        jSONObject2.put("level", optString);
                                    }
                                    oi12.Q = this;
                                    oi12.U = 5;
                                    str4 = "pc_timeout";
                                    str5 = "_reason";
                                    str6 = str12;
                                    k = v.k(k3, jSONObject2, 40000L, oi12);
                                    if (k == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    pi12 = this;
                                    String str15 = (String) k;
                                    pi12.getClass();
                                    List list3 = HI1.a;
                                    String lowerCase = str15.toLowerCase(Locale.ROOT);
                                    list = HI1.a;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), z2)) {
                                                i2 = 3;
                                                C = AbstractC8195vw.C(i2);
                                                if (C != 0) {
                                                    if (C == 1) {
                                                        str15 = str15.concat(" PC pe Maya ya link agent chalu hai aur dono devices net pe hain — ye check karo.");
                                                    } else {
                                                        if (C != 2) {
                                                            throw new RuntimeException();
                                                        }
                                                        str15 = str15.concat(" Ho sakta hai PC busy ho ya so gaya ho. Boss ko yahi batao; khud se dobara mat chalao, Boss kahe tabhi.");
                                                    }
                                                }
                                                boolean z4 = i2 != 1 ? true : z2;
                                                List list4 = HI1.a;
                                                C2 = AbstractC8195vw.C(i2);
                                                if (C2 != 0) {
                                                    if (C2 == 1) {
                                                        str11 = str6;
                                                    } else {
                                                        if (C2 != 2) {
                                                            throw new RuntimeException();
                                                        }
                                                        str11 = str4;
                                                    }
                                                }
                                                str9 = str11.length() <= 0 ? str11 : null;
                                                s = AbstractC8195vw.s("success", "message", str15, z4);
                                                if (str9 != null && !AbstractC2396Xa2.p(str9)) {
                                                    s.put(str5, str9);
                                                }
                                                return s;
                                            }
                                        }
                                    }
                                    list2 = HI1.b;
                                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                        it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), z2)) {
                                                i2 = 2;
                                                C = AbstractC8195vw.C(i2);
                                                if (C != 0) {
                                                }
                                                if (i2 != 1) {
                                                }
                                                List list42 = HI1.a;
                                                C2 = AbstractC8195vw.C(i2);
                                                if (C2 != 0) {
                                                }
                                                if (str11.length() <= 0) {
                                                }
                                                s = AbstractC8195vw.s("success", "message", str15, z4);
                                                if (str9 != null) {
                                                    s.put(str5, str9);
                                                }
                                                return s;
                                            }
                                        }
                                    }
                                    i2 = 1;
                                    C = AbstractC8195vw.C(i2);
                                    if (C != 0) {
                                    }
                                    if (i2 != 1) {
                                    }
                                    List list422 = HI1.a;
                                    C2 = AbstractC8195vw.C(i2);
                                    if (C2 != 0) {
                                    }
                                    if (str11.length() <= 0) {
                                    }
                                    s = AbstractC8195vw.s("success", "message", str15, z4);
                                    if (str9 != null) {
                                    }
                                    return s;
                                }
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            case 1260999477:
                                if (str.equals("duet_call_pc")) {
                                    oi12.Q = this;
                                    oi12.R = v;
                                    oi12.U = 3;
                                    obj = e(v, oi12);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    pi13 = this;
                                    c3534dI12 = v;
                                    if (((Boolean) obj).booleanValue()) {
                                        pi13.getClass();
                                        return f("Duet");
                                    }
                                    oi12.Q = pi13;
                                    oi12.R = c3534dI12;
                                    oi12.U = 4;
                                    c3534dI12.getClass();
                                    obj = KX2.h(c3534dI12.z, new SH1(null, c3534dI12, "duet"), oi12);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ordinal2 = ((B92) obj).ordinal();
                                    if (ordinal2 != 0) {
                                        return AbstractC8195vw.s("success", "message", "Duet laga rahi hoon — main aur PC wali Maya baat karenge, tum suno aur beech me bol dena. Rokne ke liye 'call kaat do' bolna.", true);
                                    }
                                    if (ordinal2 == 1) {
                                        pi13.getClass();
                                        return d("duet");
                                    }
                                    if (ordinal2 == 2) {
                                        return AbstractC8195vw.s("success", "message", "Isi call ko duet bana rahi hoon — ab main aur PC wali Maya baat karenge, tum beech me bol sakte ho.", true);
                                    }
                                    if (ordinal2 != 3) {
                                        throw new RuntimeException();
                                    }
                                    String r = c3534dI12.r();
                                    str8 = r.length() != 0 ? r : "call";
                                    pi13.getClass();
                                    return d(str8);
                                }
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            case 1925813317:
                                if (str.equals("call_my_pc")) {
                                    if ((v.B instanceof C0918Iv) && v.r().equals("duet")) {
                                        return d("duet");
                                    }
                                    oi12.Q = this;
                                    oi12.R = v;
                                    oi12.U = 1;
                                    obj = e(v, oi12);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    pi14 = this;
                                    c3534dI13 = v;
                                    if (((Boolean) obj).booleanValue()) {
                                        pi14.getClass();
                                        return f("Call");
                                    }
                                    oi12.Q = pi14;
                                    oi12.R = c3534dI13;
                                    oi12.U = 2;
                                    c3534dI13.getClass();
                                    obj = KX2.h(c3534dI13.z, new SH1(null, c3534dI13, "call"), oi12);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ordinal = ((B92) obj).ordinal();
                                    if (ordinal != 0) {
                                        return AbstractC8195vw.s("success", "message", "PC pe call laga rahi hoon — agar PC wali Maya band hai to wo start ho rahi hai, thoda ruko, ju jaayegi. Ju jaaye to seedhe baat karna.", true);
                                    }
                                    if (ordinal == 1) {
                                        pi14.getClass();
                                        return d("call");
                                    }
                                    String r2 = c3534dI13.r();
                                    str8 = r2.length() != 0 ? r2 : "call";
                                    pi14.getClass();
                                    return d(str8);
                                }
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                            default:
                                str2 = "_reason";
                                str3 = str12;
                                z = false;
                                k2 = AbstractC8195vw.k("question", jSONObject);
                                if (k2.length() != 0) {
                                }
                                break;
                        }
                    case 1:
                        c3534dI13 = (C3534dI1) oi12.R;
                        pi14 = (PI1) oi12.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 2:
                        c3534dI13 = (C3534dI1) oi12.R;
                        pi14 = (PI1) oi12.Q;
                        LX2.c(obj);
                        ordinal = ((B92) obj).ordinal();
                        if (ordinal != 0) {
                        }
                        break;
                    case 3:
                        c3534dI12 = (C3534dI1) oi12.R;
                        pi13 = (PI1) oi12.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 4:
                        c3534dI12 = (C3534dI1) oi12.R;
                        pi13 = (PI1) oi12.Q;
                        LX2.c(obj);
                        ordinal2 = ((B92) obj).ordinal();
                        if (ordinal2 != 0) {
                        }
                        break;
                    case 5:
                        PI1 pi15 = (PI1) oi12.Q;
                        LX2.c(obj);
                        pi12 = pi15;
                        k = obj;
                        str4 = "pc_timeout";
                        z2 = false;
                        str5 = "_reason";
                        str6 = str12;
                        String str152 = (String) k;
                        pi12.getClass();
                        List list32 = HI1.a;
                        String lowerCase2 = str152.toLowerCase(Locale.ROOT);
                        list = HI1.a;
                        if (list instanceof Collection) {
                            break;
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                        }
                        list2 = HI1.b;
                        if (list2 instanceof Collection) {
                            break;
                        }
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                        }
                        i2 = 1;
                        C = AbstractC8195vw.C(i2);
                        if (C != 0) {
                        }
                        if (i2 != 1) {
                        }
                        List list4222 = HI1.a;
                        C2 = AbstractC8195vw.C(i2);
                        if (C2 != 0) {
                        }
                        if (str11.length() <= 0) {
                        }
                        s = AbstractC8195vw.s("success", "message", str152, z4);
                        if (str9 != null) {
                        }
                        return s;
                    case 6:
                        LX2.c(obj);
                    case 7:
                        c3534dI1 = (C3534dI1) oi12.R;
                        pi1 = (PI1) oi12.Q;
                        LX2.c(obj);
                        Context context4 = pi1.a;
                        oi12.Q = null;
                        oi12.R = null;
                        oi12.U = 8;
                        obj = c1012Js1.d(context4, c3534dI1, oi12);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 8:
                        LX2.c(obj);
                    case 9:
                        LX2.c(obj);
                    case 10:
                        String str16 = (String) oi12.R;
                        C3534dI1 c3534dI14 = (C3534dI1) oi12.Q;
                        LX2.c(obj);
                        str7 = str16;
                        v = c3534dI14;
                        z = false;
                        str2 = "_reason";
                        str3 = str12;
                        oi12.Q = c1012Js1;
                        oi12.R = null;
                        oi12.U = 11;
                        charSequence = "pc_timeout";
                        str12 = str3;
                        f = v.f(str7, "pc", 45000L, oi12);
                        if (f == enumC7579tT) {
                        }
                        abstractC2355Wq1 = (AbstractC2355Wq1) f;
                        c1012Js1.getClass();
                        if (abstractC2355Wq1 instanceof C1731Qq1) {
                        }
                        break;
                    case 11:
                        c1012Js1 = (C1012Js1) oi12.Q;
                        LX2.c(obj);
                        f = obj;
                        charSequence = "pc_timeout";
                        z = false;
                        str2 = "_reason";
                        abstractC2355Wq1 = (AbstractC2355Wq1) f;
                        c1012Js1.getClass();
                        if (abstractC2355Wq1 instanceof C1731Qq1) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        oi1 = new OI1(this, cs);
        OI1 oi122 = oi1;
        Object obj2 = oi122.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = oi122.U;
        C1012Js1 c1012Js12 = C1012Js1.a;
        String str112 = "";
        String str122 = "unreachable";
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:10:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(C3534dI1 c3534dI1, CS cs) {
        NI1 ni1;
        int i;
        int i2;
        if (cs instanceof NI1) {
            ni1 = (NI1) cs;
            int i3 = ni1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ni1.U = i3 - Integer.MIN_VALUE;
                Object obj = ni1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ni1.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (c3534dI1.v) {
                        return Boolean.TRUE;
                    }
                    c3534dI1.I();
                    i2 = 0;
                    if (c3534dI1.v) {
                    }
                    return Boolean.valueOf(c3534dI1.v);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = ni1.R;
                C3534dI1 c3534dI12 = ni1.Q;
                LX2.c(obj);
                i2 = i4 + 150;
                c3534dI1 = c3534dI12;
                if (!c3534dI1.v || i2 >= 3000) {
                    return Boolean.valueOf(c3534dI1.v);
                }
                ni1.Q = c3534dI1;
                ni1.R = i2;
                ni1.U = 1;
                if (AbstractC4040fJ2.d(150L, ni1) == enumC7579tT) {
                    return enumC7579tT;
                }
                c3534dI12 = c3534dI1;
                i4 = i2;
                i2 = i4 + 150;
                c3534dI1 = c3534dI12;
                if (c3534dI1.v) {
                }
                return Boolean.valueOf(c3534dI1.v);
            }
        }
        ni1 = new NI1(this, cs);
        Object obj2 = ni1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ni1.U;
        if (i != 0) {
        }
    }
}
