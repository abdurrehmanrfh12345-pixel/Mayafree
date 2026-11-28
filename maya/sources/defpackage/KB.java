package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KB implements InterfaceC6659pm2 {
    public static final C1779Rc1 c = new C1779Rc1(22);
    public static final List d = TK.m("easy", "aasaan", "asaan", "simple", "medium", "normal", "hard", "mushkil", "tough", "expert", "level");
    public static final List e = TK.m("carrom_status", "carrom_play_for_me", "carrom_suggest");
    public final Context a;
    public final List b = TK.m("carrom_start", "carrom_status", "carrom_play_for_me", "carrom_suggest", "carrom_resign");

    public KB(Context context) {
        this.a = context;
    }

    public static JSONObject g(UY2 uy2, String str) {
        JSONObject s;
        if (uy2 instanceof C5504lA) {
            C5504lA c5504lA = (C5504lA) uy2;
            int C = AbstractC8195vw.C(c5504lA.a);
            if (C != 3) {
                int i = c5504lA.a;
                switch (C) {
                    case 6:
                        s = AbstractC8195vw.s("success", "message", "Board ka hisaab mel nahi kha raha, shot NAHI gaya.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s.put("_reason", "error");
                            break;
                        }
                        break;
                    case 7:
                        s = AbstractC8195vw.s("success", "message", "Ye rated game hai: tum Boss ki jagah shot nahi maar sakti.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                            break;
                        }
                        break;
                    case 8:
                    case 9:
                        boolean z = i == 10;
                        String obj = AbstractC1564Pa2.s0(str).toString();
                        String str2 = "dost";
                        if (obj.length() != 0) {
                            if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj).find()) {
                                obj = "dost";
                            }
                            str2 = obj;
                        }
                        s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo."), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                            break;
                        }
                        break;
                    default:
                        s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Shot nahi ja sakta (", AbstractC6454oy.j(i).toLowerCase(Locale.ROOT), ")."), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                            break;
                        }
                        break;
                }
            } else {
                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ", str, " ki baari hai, Boss ki nahi."), false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s.put("_reason", "nothing_to_do");
                }
            }
        } else if (TX2.b(uy2, C5254kA.b)) {
            s = AbstractC8195vw.s("success", "message", "Games server se connection nahi: shot NAHI gaya.", false);
            if (!AbstractC2396Xa2.p("unreachable")) {
                s.put("_reason", "unreachable");
            }
        } else if (TX2.b(uy2, C5254kA.c)) {
            s = AbstractC8195vw.s("success", "message", "Shot bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi. 'Ho gaya' mat bolo; carrom_status dekho.", false);
            if (!AbstractC2396Xa2.p("unverified")) {
                s.put("_reason", "unverified");
            }
        } else if (TX2.b(uy2, C5254kA.a)) {
            s = AbstractC8195vw.s("success", "message", "Koi shot nahi ban paya. Kuch nahi gaya.", false);
            if (!AbstractC2396Xa2.p("error")) {
                s.put("_reason", "error");
            }
        } else {
            if (!(uy2 instanceof C5754mA)) {
                throw new RuntimeException();
            }
            C5754mA c5754mA = (C5754mA) uy2;
            String str3 = c5754mA.a;
            if (TX2.b(str3, "bad_seq")) {
                s = AbstractC8195vw.s("success", "message", "Beech me board badal gaya: shot NAHI gaya. carrom_status dekho.", false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    s.put("_reason", "needs_input");
                }
            } else if (TX2.b(str3, "not_your_turn")) {
                s = AbstractC8195vw.s("success", "message", "Server ke hisaab se abhi Boss ki baari nahi: shot NAHI gaya.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s.put("_reason", "nothing_to_do");
                }
            } else {
                s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Server ne shot nahi liya ("), c5754mA.a, "). Kuch nahi gaya."), false);
                if (!AbstractC2396Xa2.p("error")) {
                    s.put("_reason", "error");
                }
            }
        }
        return s;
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
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x006f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        EB eb;
        KB kb;
        if (cs instanceof EB) {
            eb = (EB) cs;
            int i = eb.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                eb.V = i - Integer.MIN_VALUE;
                Object obj = eb.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (eb.V) {
                    case 0:
                        LX2.c(obj);
                        C2748aA c2748aA = C2748aA.a;
                        eb.Q = this;
                        eb.R = str;
                        eb.S = jSONObject;
                        eb.V = 1;
                        if (c2748aA.b(this.a, eb) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        kb = this;
                        try {
                            CA.a.f(kb.a);
                        } catch (Throwable unused) {
                        }
                        switch (str.hashCode()) {
                            case -1646783551:
                                if (str.equals("carrom_suggest")) {
                                    eb.Q = null;
                                    eb.R = null;
                                    eb.S = null;
                                    eb.V = 5;
                                    obj = kb.j(eb);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 735115923:
                                if (str.equals("carrom_resign")) {
                                    eb.Q = null;
                                    eb.R = null;
                                    eb.S = null;
                                    eb.V = 6;
                                    obj = kb.f(eb);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 777072661:
                                if (str.equals("carrom_status")) {
                                    eb.Q = null;
                                    eb.R = null;
                                    eb.S = null;
                                    eb.V = 3;
                                    obj = kb.i(eb);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 864563702:
                                if (str.equals("carrom_play_for_me")) {
                                    eb.Q = null;
                                    eb.R = null;
                                    eb.S = null;
                                    eb.V = 4;
                                    obj = kb.d(eb);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1826182111:
                                if (str.equals("carrom_start")) {
                                    eb.Q = null;
                                    eb.R = null;
                                    eb.S = null;
                                    eb.V = 2;
                                    obj = kb.h(jSONObject, eb);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        jSONObject = eb.S;
                        str = eb.R;
                        kb = eb.Q;
                        LX2.c(obj);
                        CA.a.f(kb.a);
                        switch (str.hashCode()) {
                            case -1646783551:
                                break;
                            case 735115923:
                                break;
                            case 777072661:
                                break;
                            case 864563702:
                                break;
                            case 1826182111:
                                break;
                        }
                    case 2:
                        LX2.c(obj);
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        eb = new EB(this, cs);
        Object obj2 = eb.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (eb.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        FB fb;
        int i;
        String str;
        C0830Hz c0830Hz;
        KB kb;
        ZA za;
        KB kb2;
        String str2;
        RL1 rl1;
        UY2 uy2;
        RL1 rl12;
        int i2;
        C6758qB c6758qB;
        C0830Hz c0830Hz2;
        MY1 my1;
        KB kb3;
        String str3;
        if (cs instanceof FB) {
            fb = (FB) cs;
            int i3 = fb.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fb.W = i3 - Integer.MIN_VALUE;
                Object obj = fb.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = fb.W;
                str = "";
                if (i != 0) {
                    LX2.c(obj);
                    JSONObject e2 = e();
                    if (e2 != null) {
                        return e2;
                    }
                    CA ca = CA.a;
                    boolean b = CA.b();
                    List list = e;
                    if (b) {
                        C0261Cm2 c0261Cm2 = C0261Cm2.a;
                        C0261Cm2.a(list);
                        za = (ZA) CA.h.getValue();
                        String str4 = (za == null || (rl1 = za.e) == null) ? null : rl1.b;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String obj2 = AbstractC1564Pa2.s0(str4).toString();
                        if (obj2.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj2).find()) {
                            obj2 = "dost";
                        }
                        fb.Q = this;
                        fb.R = za;
                        fb.S = obj2;
                        fb.W = 1;
                        obj = ca.j(true, fb);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        kb2 = this;
                        str2 = obj2;
                        C6004nA c6004nA = (C6004nA) obj;
                        uy2 = c6004nA.a;
                        if (uy2 == null) {
                        }
                    } else {
                        C2748aA c2748aA = C2748aA.a;
                        c0830Hz = (C0830Hz) C2748aA.i.N.getValue();
                        if (c0830Hz.b == null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi carrom game nahi chal rahi. carrom_start se shuru karo.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s.put("_reason", "nothing_to_do");
                            }
                            return s;
                        }
                        C0261Cm2 c0261Cm22 = C0261Cm2.a;
                        C0261Cm2.a(list);
                        fb.Q = this;
                        fb.R = c0830Hz;
                        fb.W = 2;
                        obj = c2748aA.i(true, fb);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        kb = this;
                        C0726Gz c0726Gz = (C0726Gz) obj;
                        i2 = c0726Gz.a;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    if (i == 1) {
                        str2 = (String) fb.S;
                        za = (ZA) fb.R;
                        kb2 = fb.Q;
                        LX2.c(obj);
                        C6004nA c6004nA2 = (C6004nA) obj;
                        uy2 = c6004nA2.a;
                        if (uy2 == null) {
                            kb2.getClass();
                            return g(uy2, str2);
                        }
                        C2752aB c2752aB = c6004nA2.b.g;
                        C6758qB c6758qB2 = c2752aB.a;
                        MY1 my12 = c2752aB.b;
                        String b2 = AbstractC3853eZ2.b(my12.b);
                        String k = AbstractC3853eZ2.k("Shot", my12);
                        int b3 = za != null ? za.b() : 0;
                        String str5 = (za == null || (rl12 = za.e) == null) ? null : rl12.b;
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.o("Boss ki jagah tumne shot maara (tumhara bot, simulator se; ", str2, " ki screen pe tumhara mark): ", b2, ". "), k, " ", AbstractC3853eZ2.l(c6758qB2, b3, str5 != null ? str5 : ""), " Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
                    }
                    if (i == 2) {
                        c0830Hz = (C0830Hz) fb.R;
                        kb = fb.Q;
                        LX2.c(obj);
                        C0726Gz c0726Gz2 = (C0726Gz) obj;
                        i2 = c0726Gz2.a;
                        if (i2 == 0) {
                            kb.getClass();
                            int C = AbstractC8195vw.C(i2);
                            if (C == 0) {
                                str3 = "Abhi koi carrom game nahi chal rahi.";
                            } else if (C == 1) {
                                str3 = "Abhi Boss ki baari nahi (tumhara shot chal raha hai ya soch rahi ho). carrom_status dekho.";
                            } else if (C == 2) {
                                str3 = "Game khatam ho chuki. Nayi ke liye carrom_start.";
                            } else if (C == 3) {
                                str3 = "Striker goti ke upar tha, shot nahi gaya.";
                            } else if (C == 4) {
                                str3 = "Shot nahi bana.";
                            } else {
                                if (C != 5) {
                                    throw new RuntimeException();
                                }
                                str3 = "Pichhla shot abhi chal raha hai, ek second ruk ke.";
                            }
                            String str6 = i2 != 1 ? "needs_input" : "nothing_to_do";
                            JSONObject s2 = AbstractC8195vw.s("success", "message", str3, false);
                            if (!AbstractC2396Xa2.p(str6)) {
                                s2.put("_reason", str6);
                            }
                            return s2;
                        }
                        C1779Rc1 c1779Rc1 = c;
                        Context context = kb.a;
                        fb.Q = kb;
                        fb.R = c0830Hz;
                        MY1 my13 = c0726Gz2.b;
                        fb.S = my13;
                        C6758qB c6758qB3 = c0726Gz2.c;
                        fb.T = c6758qB3;
                        fb.W = 3;
                        Object H = c1779Rc1.H(context, fb);
                        if (H == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6758qB = c6758qB3;
                        obj = H;
                        c0830Hz2 = c0830Hz;
                        my1 = my13;
                        kb3 = kb;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6758qB = fb.T;
                        my1 = (MY1) fb.S;
                        c0830Hz2 = (C0830Hz) fb.R;
                        kb3 = fb.Q;
                        LX2.c(obj);
                    }
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String b4 = AbstractC3853eZ2.b(my1.b);
                String k2 = AbstractC3853eZ2.k("Shot", my1);
                String l = AbstractC3853eZ2.l(c6758qB, c0830Hz2.c, null);
                kb3.getClass();
                String str7 = !booleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ";
                if (!c6758qB.b() && c6758qB.f != c0830Hz2.c) {
                    str = "Ab tumhara apna shot app khud maarega, uske baad batayega. ";
                }
                StringBuilder o = AbstractC8195vw.o("Boss ki jagah tumne shot maara: ", b4, ". ", k2, " ");
                AbstractC3637di0.o(o, l, " ", str7, str);
                o.append("Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
                return AbstractC8195vw.s("success", "message", o.toString(), true);
            }
        }
        fb = new FB(this, cs);
        Object obj3 = fb.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fb.W;
        str = "";
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
        String b42 = AbstractC3853eZ2.b(my1.b);
        String k22 = AbstractC3853eZ2.k("Shot", my1);
        String l2 = AbstractC3853eZ2.l(c6758qB, c0830Hz2.c, null);
        kb3.getClass();
        if (!booleanValue2) {
        }
        if (!c6758qB.b()) {
            str = "Ab tumhara apna shot app khud maarega, uske baad batayega. ";
        }
        StringBuilder o2 = AbstractC8195vw.o("Boss ki jagah tumne shot maara: ", b42, ". ", k22, " ");
        AbstractC3637di0.o(o2, l2, " ", str7, str);
        o2.append("Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
        return AbstractC8195vw.s("success", "message", o2.toString(), true);
    }

    public final JSONObject e() {
        C3299cM1 c3299cM1;
        CA ca = CA.a;
        if (CA.b() && (c3299cM1 = (C3299cM1) C0204By1.Y.n(this.a).i.N.getValue()) != null && c3299cM1.c()) {
            if (c3299cM1.h == EnumC3550dM1.P) {
                JSONObject s = AbstractC8195vw.s("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                if (AbstractC2396Xa2.p("blocked_by_policy")) {
                    return s;
                }
                s.put("_reason", "blocked_by_policy");
                return s;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        GB gb;
        Object obj;
        int i;
        if (cs instanceof GB) {
            gb = (GB) cs;
            int i2 = gb.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gb.S = i2 - Integer.MIN_VALUE;
                obj = gb.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = gb.S;
                if (i != 0) {
                    LX2.c(obj);
                    CA ca = CA.a;
                    if (CA.b()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Dost ke saath game me haar maanna Boss khud screen pe 'Resign' se karein; aawaz se nahi.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    C2748aA c2748aA = C2748aA.a;
                    gb.S = 1;
                    obj = c2748aA.f(gb);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return AbstractC8195vw.s("success", "message", "Boss ne carrom game chhod di, tum jeet gayi. Pyaar se lo, aur poochho nayi game?", true);
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi carrom game chal hi nahi rahi.", false);
                if (AbstractC2396Xa2.p("nothing_to_do")) {
                    return s2;
                }
                s2.put("_reason", "nothing_to_do");
                return s2;
            }
        }
        gb = new GB(this, cs);
        obj = gb.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = gb.S;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x015d, code lost:
    
        if (r14.equals("her") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0139, code lost:
    
        if (r14.equals("maya") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0142, code lost:
    
        if (r14.equals("you") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014b, code lost:
    
        if (r14.equals("tum") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0154, code lost:
    
        if (r14.equals("she") == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0199 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, CS cs) {
        HB hb;
        EnumC7579tT enumC7579tT;
        int i;
        String lowerCase;
        Object c2;
        EnumC2999bA enumC2999bA;
        EnumC2999bA enumC2999bA2;
        KB kb;
        RL1 rl1;
        Object H;
        EnumC2999bA enumC2999bA3;
        C0830Hz c0830Hz;
        KB kb2;
        StringBuilder sb;
        int ordinal;
        String str;
        if (cs instanceof HB) {
            hb = (HB) cs;
            int i2 = hb.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hb.W = i2 - Integer.MIN_VALUE;
                Object obj = hb.U;
                enumC7579tT = EnumC7579tT.N;
                i = hb.W;
                if (i != 0) {
                    LX2.c(obj);
                    CA ca = CA.a;
                    boolean z = false;
                    EnumC2999bA enumC2999bA4 = null;
                    r7 = null;
                    String str2 = null;
                    enumC2999bA4 = null;
                    if (CA.b()) {
                        ZA za = (ZA) CA.h.getValue();
                        if (za != null && (rl1 = za.e) != null) {
                            str2 = rl1.b;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        String obj2 = AbstractC1564Pa2.s0(str2).toString();
                        String str3 = "dost";
                        if (obj2.length() != 0) {
                            if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj2).find()) {
                                obj2 = "dost";
                            }
                            str3 = obj2;
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ", str3, " ke saath carrom chal raha hai. Nayi game ke liye pehle wo khatam ho."), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                        }
                        return s;
                    }
                    C7363sb1 c7363sb1 = EnumC2999bA.S;
                    String optString = jSONObject.optString("level");
                    c7363sb1.getClass();
                    EnumC2999bA o = C7363sb1.o(optString);
                    ArrayList<String> d0 = SK.d0(AbstractC6140ni.v(new String[]{C8266wD0.c(2, 30000L), C8266wD0.e(2, 30000L)}), C8266wD0.b(3, 0L));
                    if (d0.isEmpty()) {
                        d0 = null;
                    }
                    if (d0 != null) {
                        if (!d0.isEmpty()) {
                            loop0: for (String str4 : d0) {
                                List list = d;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        if (AbstractC1564Pa2.x(str4.toLowerCase(Locale.ROOT), (String) it.next(), false)) {
                                        }
                                    }
                                }
                            }
                        }
                        lowerCase = AbstractC8195vw.k("first", jSONObject).toLowerCase(Locale.ROOT);
                        switch (lowerCase.hashCode()) {
                            case 103189:
                                break;
                            case 113840:
                                break;
                            case 115212:
                                break;
                            case 119839:
                                break;
                            case 3344284:
                                break;
                            default:
                                z = true;
                                break;
                        }
                        C2748aA c2748aA = C2748aA.a;
                        Boolean valueOf = Boolean.valueOf(z);
                        hb.Q = this;
                        hb.R = o;
                        hb.S = enumC2999bA4;
                        hb.W = 1;
                        c2 = c2748aA.c(enumC2999bA4, valueOf, hb);
                        if (c2 != enumC7579tT) {
                            return enumC7579tT;
                        }
                        enumC2999bA = o;
                        obj = c2;
                        enumC2999bA2 = enumC2999bA4;
                        kb = this;
                    }
                    enumC2999bA4 = o;
                    lowerCase = AbstractC8195vw.k("first", jSONObject).toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case 103189:
                            break;
                        case 113840:
                            break;
                        case 115212:
                            break;
                        case 119839:
                            break;
                        case 3344284:
                            break;
                    }
                    C2748aA c2748aA2 = C2748aA.a;
                    Boolean valueOf2 = Boolean.valueOf(z);
                    hb.Q = this;
                    hb.R = o;
                    hb.S = enumC2999bA4;
                    hb.W = 1;
                    c2 = c2748aA2.c(enumC2999bA4, valueOf2, hb);
                    if (c2 != enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0830Hz = hb.T;
                        enumC2999bA3 = hb.S;
                        enumC2999bA = hb.R;
                        kb2 = hb.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        sb = new StringBuilder("Carrom shuru, Boss ke saath. ");
                        sb.append(c0830Hz.c != 0 ? "Boss safed goti se hain aur pehla shot (break) Boss ka. " : "Tum safed ho aur break tum karogi (app abhi tumhara shot maarega); Boss kaali goti se hain. ");
                        kb2.getClass();
                        ordinal = c0830Hz.d.ordinal();
                        if (ordinal != 0) {
                            str = "aasaan";
                        } else if (ordinal == 1) {
                            str = "medium";
                        } else {
                            if (ordinal != 2) {
                                throw new RuntimeException();
                            }
                            str = "mushkil";
                        }
                        AbstractC1815Rl1.k("Tumhara level: ", str, ". ", sb);
                        if (enumC2999bA != null && enumC2999bA3 == null) {
                            sb.append("Level wahi raha: Boss ne koi level nahi bola, khud mat chuno. ");
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, !booleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ", "Boss shot ungli se maarte hain: striker baseline pe khiskao, peeche kheencho, chhodo. 'Tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
                    }
                    enumC2999bA2 = hb.S;
                    enumC2999bA = hb.R;
                    kb = hb.Q;
                    LX2.c(obj);
                }
                C0830Hz c0830Hz2 = (C0830Hz) obj;
                kb.getClass();
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(e);
                C1779Rc1 c1779Rc1 = c;
                hb.Q = kb;
                hb.R = enumC2999bA;
                hb.S = enumC2999bA2;
                hb.T = c0830Hz2;
                hb.W = 2;
                H = c1779Rc1.H(kb.a, hb);
                if (H != enumC7579tT) {
                    return enumC7579tT;
                }
                enumC2999bA3 = enumC2999bA2;
                c0830Hz = c0830Hz2;
                obj = H;
                kb2 = kb;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                sb = new StringBuilder("Carrom shuru, Boss ke saath. ");
                sb.append(c0830Hz.c != 0 ? "Boss safed goti se hain aur pehla shot (break) Boss ka. " : "Tum safed ho aur break tum karogi (app abhi tumhara shot maarega); Boss kaali goti se hain. ");
                kb2.getClass();
                ordinal = c0830Hz.d.ordinal();
                if (ordinal != 0) {
                }
                AbstractC1815Rl1.k("Tumhara level: ", str, ". ", sb);
                if (enumC2999bA != null) {
                    sb.append("Level wahi raha: Boss ne koi level nahi bola, khud mat chuno. ");
                }
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, !booleanValue2 ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ", "Boss shot ungli se maarte hain: striker baseline pe khiskao, peeche kheencho, chhodo. 'Tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
            }
        }
        hb = new HB(this, cs);
        Object obj3 = hb.U;
        enumC7579tT = EnumC7579tT.N;
        i = hb.W;
        if (i != 0) {
        }
        C0830Hz c0830Hz22 = (C0830Hz) obj3;
        kb.getClass();
        C0261Cm2 c0261Cm22 = C0261Cm2.a;
        C0261Cm2.a(e);
        C1779Rc1 c1779Rc12 = c;
        hb.Q = kb;
        hb.R = enumC2999bA;
        hb.S = enumC2999bA2;
        hb.T = c0830Hz22;
        hb.W = 2;
        H = c1779Rc12.H(kb.a, hb);
        if (H != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        IB ib;
        int i;
        C0830Hz c0830Hz;
        C6758qB c6758qB;
        KB kb;
        String str;
        String str2;
        int ordinal;
        String str3;
        if (cs instanceof IB) {
            ib = (IB) cs;
            int i2 = ib.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ib.V = i2 - Integer.MIN_VALUE;
                Object obj = ib.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ib.V;
                if (i != 0) {
                    LX2.c(obj);
                    CA ca = CA.a;
                    ZA za = (ZA) CA.h.getValue();
                    if (za != null) {
                        if (!za.a() && za.j == null) {
                            za = null;
                        }
                        if (za != null) {
                            RL1 rl1 = za.e;
                            String str4 = rl1 != null ? rl1.b : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            String f = AbstractC3853eZ2.f(str4);
                            StringBuilder sb = new StringBuilder("Dost ke saath carrom: ");
                            int i3 = za.q;
                            if (i3 != 0) {
                                boolean z = i3 == 10;
                                String str5 = rl1 != null ? rl1.b : null;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                sb.append(AbstractC3853eZ2.f(str5) + " ke phone pe Carrom ka " + (z ? "naya" : "purana") + " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo.");
                                sb.append(' ');
                            }
                            int b = za.b();
                            String str6 = rl1 != null ? rl1.b : null;
                            sb.append(AbstractC3853eZ2.l(za.f, b, str6 != null ? str6 : ""));
                            sb.append(' ');
                            YA ya = za.j;
                            if (ya != null) {
                                int C = AbstractC8195vw.C(ya.a);
                                if (C == 0) {
                                    str = "Boss jeet gaye. ";
                                } else if (C != 1) {
                                    String str7 = ya.b;
                                    if (C == 2) {
                                        str2 = "Game ruk gayi (";
                                    } else {
                                        if (C != 3) {
                                            throw new RuntimeException();
                                        }
                                        str2 = "Game khatam (";
                                    }
                                    str = AbstractC1815Rl1.g(str2, str7, "). ");
                                } else {
                                    str = f.concat(" jeet gaye. ");
                                }
                                sb.append(str);
                            }
                            if (za.k) {
                                sb.append(f.concat(" abhi offline hain. "));
                            }
                            if (za.p) {
                                sb.append("Rated game: tum Boss ki jagah shot nahi maar sakti. ");
                            }
                            sb.append("Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
                            return AbstractC8195vw.s("success", "message", sb.toString(), true);
                        }
                    }
                    c0830Hz = (C0830Hz) C2748aA.i.N.getValue();
                    C6758qB c6758qB2 = c0830Hz.b;
                    if (c6758qB2 == null) {
                        StringBuilder sb2 = new StringBuilder("Abhi koi carrom game nahi chal rahi. Record: Boss ");
                        sb2.append(c0830Hz.j);
                        sb2.append(" jeete, ");
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(sb2, c0830Hz.k, " haare. carrom_start se shuru karo."), true);
                    }
                    C1779Rc1 c1779Rc1 = c;
                    ib.Q = this;
                    ib.R = c0830Hz;
                    ib.S = c6758qB2;
                    ib.V = 1;
                    Object H = c1779Rc1.H(this.a, ib);
                    if (H == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6758qB = c6758qB2;
                    obj = H;
                    kb = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6758qB = ib.S;
                    c0830Hz = ib.R;
                    kb = ib.Q;
                    LX2.c(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                EnumC2999bA enumC2999bA = c0830Hz.d;
                kb.getClass();
                ordinal = enumC2999bA.ordinal();
                if (ordinal != 0) {
                    str3 = "aasaan";
                } else if (ordinal == 1) {
                    str3 = "medium";
                } else {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    str3 = "mushkil";
                }
                StringBuilder sb3 = new StringBuilder(AbstractC1815Rl1.g("Carrom, Boss ke saath (tum ", str3, " level pe). "));
                sb3.append(AbstractC3853eZ2.l(c6758qB, c0830Hz.c, null));
                sb3.append(' ');
                if (c0830Hz.e) {
                    sb3.append("(Abhi tum shot soch rahi ho.) ");
                }
                sb3.append(!booleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ");
                sb3.append("Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
                C2748aA.v.d();
                return AbstractC8195vw.s("success", "message", sb3.toString(), true);
            }
        }
        ib = new IB(this, cs);
        Object obj2 = ib.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ib.V;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        EnumC2999bA enumC2999bA2 = c0830Hz.d;
        kb.getClass();
        ordinal = enumC2999bA2.ordinal();
        if (ordinal != 0) {
        }
        StringBuilder sb32 = new StringBuilder(AbstractC1815Rl1.g("Carrom, Boss ke saath (tum ", str3, " level pe). "));
        sb32.append(AbstractC3853eZ2.l(c6758qB, c0830Hz.c, null));
        sb32.append(' ');
        if (c0830Hz.e) {
        }
        sb32.append(!booleanValue2 ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ");
        sb32.append("Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
        C2748aA.v.d();
        return AbstractC8195vw.s("success", "message", sb32.toString(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(CS cs) {
        JB jb;
        int i;
        C0830Hz c0830Hz;
        KB kb;
        ZA za;
        C0310Cz c0310Cz;
        C0310Cz c0310Cz2;
        C0310Cz c0310Cz3;
        KB kb2;
        if (cs instanceof JB) {
            jb = (JB) cs;
            int i2 = jb.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jb.V = i2 - Integer.MIN_VALUE;
                Object obj = jb.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jb.V;
                if (i != 0) {
                    LX2.c(obj);
                    JSONObject e2 = e();
                    if (e2 != null) {
                        return e2;
                    }
                    CA ca = CA.a;
                    if (CA.b()) {
                        ZA za2 = (ZA) CA.h.getValue();
                        int i3 = za2.q;
                        if (i3 != 0) {
                            C5504lA c5504lA = new C5504lA(i3);
                            RL1 rl1 = za2.e;
                            String str = rl1 != null ? rl1.b : null;
                            if (str == null) {
                                str = "";
                            }
                            String obj2 = AbstractC1564Pa2.s0(str).toString();
                            String str2 = "dost";
                            if (obj2.length() != 0) {
                                if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj2).find()) {
                                    obj2 = "dost";
                                }
                                str2 = obj2;
                            }
                            return g(c5504lA, str2);
                        }
                        if (!za2.h) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Abhi Boss ki baari nahi, suggestion nahi.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s.put("_reason", "nothing_to_do");
                            }
                            return s;
                        }
                        jb.Q = za2;
                        jb.V = 1;
                        obj = ca.l(jb);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        za = za2;
                        c0310Cz = (C0310Cz) obj;
                        if (c0310Cz == null) {
                        }
                    } else {
                        C2748aA c2748aA = C2748aA.a;
                        c0830Hz = (C0830Hz) C2748aA.i.N.getValue();
                        if (c0830Hz.b == null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi koi carrom game nahi chal rahi.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s2.put("_reason", "nothing_to_do");
                            }
                            return s2;
                        }
                        if (!c0830Hz.a()) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Abhi Boss ki baari nahi, suggestion nahi.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s3.put("_reason", "nothing_to_do");
                            }
                            return s3;
                        }
                        jb.Q = this;
                        jb.R = c0830Hz;
                        jb.V = 2;
                        obj = c2748aA.l(jb);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        kb = this;
                        c0310Cz2 = (C0310Cz) obj;
                        if (c0310Cz2 != null) {
                        }
                    }
                } else {
                    if (i == 1) {
                        za = (ZA) jb.Q;
                        LX2.c(obj);
                        c0310Cz = (C0310Cz) obj;
                        if (c0310Cz == null) {
                            return AbstractC8195vw.s("success", "message", AbstractC3853eZ2.m(c0310Cz, za.b()).concat(" Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati."), true);
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi suggestion nahi ban paya.", false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s4.put("_reason", "nothing_to_do");
                        }
                        return s4;
                    }
                    if (i == 2) {
                        c0830Hz = jb.R;
                        kb = (KB) jb.Q;
                        LX2.c(obj);
                        c0310Cz2 = (C0310Cz) obj;
                        if (c0310Cz2 != null) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Abhi suggestion nahi ban paya.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s5.put("_reason", "nothing_to_do");
                            }
                            return s5;
                        }
                        C1779Rc1 c1779Rc1 = c;
                        Context context = kb.a;
                        jb.Q = kb;
                        jb.R = c0830Hz;
                        jb.S = c0310Cz2;
                        jb.V = 3;
                        Object H = c1779Rc1.H(context, jb);
                        if (H == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0310Cz3 = c0310Cz2;
                        obj = H;
                        kb2 = kb;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0310Cz3 = jb.S;
                        c0830Hz = jb.R;
                        kb2 = (KB) jb.Q;
                        LX2.c(obj);
                    }
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String m = AbstractC3853eZ2.m(c0310Cz3, c0830Hz.c);
                kb2.getClass();
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(m, " ", !booleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. "), true);
            }
        }
        jb = new JB(this, cs);
        Object obj3 = jb.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jb.V;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
        String m2 = AbstractC3853eZ2.m(c0310Cz3, c0830Hz.c);
        kb2.getClass();
        return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(m2, " ", !booleanValue2 ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. "), true);
    }
}
