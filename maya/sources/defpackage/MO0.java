package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* loaded from: classes.dex */
public final class MO0 implements InterfaceC6659pm2 {
    public static final C0779Hm0 c = new Object();
    public static final List d = TK.m("chhod", "chod", "band", "quit", "khatam", "resign", "stop", "exit", "bas kar", "haar");
    public static final List e = TK.m("ludo_roll", "ludo_move", "ludo_status", "ludo_play_for_me");
    public final Context a;
    public final List b = TK.m("ludo_start", "ludo_roll", "ludo_move", "ludo_play_for_me", "ludo_status", "ludo_quit");

    public MO0(Context context) {
        this.a = context;
    }

    public static void d() {
        C0261Cm2 c0261Cm2 = C0261Cm2.a;
        C0261Cm2.a(e);
    }

    public static String g(SM0 sm0) {
        int i;
        TM0 tm0 = (TM0) C5056jN0.e.N.getValue();
        C8060vO0 c8060vO0 = sm0.e;
        if (c8060vO0 == null && (c8060vO0 = tm0.b) == null) {
            return "";
        }
        int i2 = c8060vO0.a;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (true) {
            i = sm0.f;
            if (i3 >= i2) {
                break;
            }
            arrayList.add(i3 == i ? new NO0(1) : new NO0(2));
            i3++;
        }
        OO0 oo0 = new OO0(arrayList);
        StringBuilder sb = new StringBuilder();
        Iterator it = sm0.d.iterator();
        while (it.hasNext()) {
            sb.append(AbstractC6717q03.h((C5807mN0) it.next(), c8060vO0, oo0));
        }
        if (c8060vO0.e()) {
            sb.append(c8060vO0.e == i ? "Boss jeet gaye! " : "Tum jeet gayi. ");
        } else if (c8060vO0.c == i) {
            sb.append("Boss ki phir se baari: dice phenkna hai. ");
        } else {
            sb.append("Ab tumhari gotiyon ki baari: app unhe khud chalayega aur kuch khaas hua to tumhe bataya jayega. Tum koi dice ya chaal mat bolna. ");
        }
        return sb.toString();
    }

    public static OO0 h(TM0 tm0) {
        C8060vO0 c8060vO0 = tm0.b;
        int i = c8060vO0 != null ? c8060vO0.a : 2;
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        while (i2 < i) {
            arrayList.add(i2 == tm0.d ? new NO0(1) : new NO0(2));
            i2++;
        }
        return new OO0(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static JSONObject j(SM0 sm0) {
        int i = sm0.a;
        int i2 = i == 0 ? -1 : CO0.a[AbstractC8195vw.C(i)];
        JSONObject jSONObject = null;
        int i3 = sm0.b;
        int i4 = sm0.f;
        C8060vO0 c8060vO0 = sm0.e;
        switch (i2) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return jSONObject;
            case 0:
            default:
                throw new RuntimeException();
            case 1:
                jSONObject = AbstractC8195vw.s("success", "message", "Koi Ludo game nahi chal rahi. ludo_start se shuru karo.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    jSONObject.put("_reason", "nothing_to_do");
                }
                return jSONObject;
            case 2:
                jSONObject = AbstractC8195vw.s("success", "message", "Game khatam ho chuki. Nayi ke liye ludo_start.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    jSONObject.put("_reason", "nothing_to_do");
                }
                return jSONObject;
            case 3:
                jSONObject = AbstractC8195vw.s("success", "message", "Abhi Boss ki baari nahi: tumhari gotiyan chal rahi hain (app khud chalata hai). Thoda ruko.", false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    jSONObject.put("_reason", "needs_input");
                }
                return jSONObject;
            case 4:
                jSONObject = AbstractC8195vw.s("success", "message", "Pehle dice phenkna hai (ludo_roll).", false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    jSONObject.put("_reason", "needs_input");
                }
                return jSONObject;
            case 5:
                PM0 c2 = c8060vO0 != null ? c8060vO0.c(i4) : null;
                jSONObject = AbstractC8195vw.s("success", "message", AbstractC8195vw.i("Dice pehle hi phenka ja chuka: ", i3, " aaya hai. Ab goti chunni hai: ", c2 != null ? SK.R(sm0.c, ", ", null, null, new HO0(c2, 0), 30) : "", ". Dobara dice nahi phenkte."), false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    jSONObject.put("_reason", "needs_input");
                }
                return jSONObject;
            case 6:
                PM0 c3 = c8060vO0 != null ? c8060vO0.c(i4) : null;
                jSONObject = AbstractC8195vw.s("success", "message", AbstractC8195vw.i("Ye goti ", i3, " pe nahi chal sakti. Chal sakti hain: ", c3 != null ? SK.R(sm0.c, ", ", null, null, new HO0(c3, 1), 30) : "", "."), false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    jSONObject.put("_reason", "needs_input");
                }
                return jSONObject;
        }
    }

    public static String m(AbstractC4716i03 abstractC4716i03, String str) {
        if (abstractC4716i03 instanceof C6307oN0) {
            switch (AbstractC8195vw.C(((C6307oN0) abstractC4716i03).a)) {
                case 0:
                case 2:
                    return "Game khatam ho chuki hai.";
                case 1:
                    return "Boss is game me nahi hain.";
                case 3:
                    return AbstractC1815Rl1.g("Abhi Boss ki baari nahi, ", str, " ki hai.");
                case 4:
                    return "Pehle dice phenkna hai (ludo_roll).";
                case 5:
                    return "Ye goti is dice pe nahi chal sakti.";
                case 6:
                    return "Is game ki chaalein padh nahi paaye, chaal nahi bheji.";
                case 7:
                    return "Rated game me tum Boss ki jagah nahi chal sakti.";
                default:
                    throw new RuntimeException();
            }
        }
        if (abstractC4716i03 instanceof C6557pN0) {
            return AbstractC1815Rl1.g("Server ne mana kiya (", ((C6557pN0) abstractC4716i03).a, "). Kuch nahi chala.");
        }
        if (TX2.b(abstractC4716i03, C6057nN0.b)) {
            return "Games server se connection nahi hai. Kuch nahi chala.";
        }
        if (TX2.b(abstractC4716i03, C6057nN0.c)) {
            return "Server ka jawab time pe nahi aaya: shayad gaya, board dekh ke batao.";
        }
        if (TX2.b(abstractC4716i03, C6057nN0.a)) {
            return "Server se dice ka number nahi aaya. Dobara phenko.";
        }
        throw new RuntimeException();
    }

    public static String n(C6807qN0 c6807qN0, String str) {
        KN0 kn0 = KN0.a;
        C3306cO0 c3306cO0 = (C3306cO0) KN0.g.getValue();
        if (c3306cO0 == null) {
            return "";
        }
        OO0 d2 = c3306cO0.d();
        StringBuilder sb = new StringBuilder();
        List list = c6807qN0.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(AbstractC6717q03.h((C5807mN0) it.next(), c3306cO0.h, d2));
        }
        C5807mN0 c5807mN0 = (C5807mN0) SK.T(list);
        sb.append((c5807mN0 != null && c5807mN0.f == c3306cO0.d && c3306cO0.c()) ? "Boss ki phir se baari. " : AbstractC1815Rl1.g("Ab ", str, " ki baari: unki chaal aate hi bataya jayega, tum kuch mat chalo. "));
        return sb.toString();
    }

    public static String o(AbstractC6217o03 abstractC6217o03, SM0 sm0) {
        C8060vO0 c8060vO0 = sm0.e;
        PM0 c2 = c8060vO0 != null ? c8060vO0.c(sm0.f) : null;
        String R = c2 != null ? SK.R(sm0.c, ", ", null, null, new HO0(c2, 4), 30) : "";
        boolean z = abstractC6217o03 instanceof C7060rO0;
        int i = sm0.b;
        if (z) {
            return AbstractC6454oy.g(AbstractC5894mj.p(((C7060rO0) abstractC6217o03).a + 1, i, "Goti ", " ", " pe nahi chal sakti. Chal sakti hain: "), R, ". Kuch nahi chala; Boss se poochho.");
        }
        if (!(abstractC6217o03 instanceof C6811qO0)) {
            return AbstractC1815Rl1.g("Samajh nahi aaya kaunsi goti. Chal sakti hain: ", R, ". Boss se number poochho.");
        }
        return i + " pe kai gotiyan chal sakti hain (" + R + "): Boss se poochho kaunsi (number bolein, jaise 'pehli goti'). Khud mat chuno.";
    }

    public static String r(TM0 tm0) {
        String str;
        C8060vO0 c8060vO0 = tm0.b;
        if (c8060vO0 == null || c8060vO0.e()) {
            return "";
        }
        int i = c8060vO0.c;
        int i2 = tm0.d;
        if (i == i2 && tm0.h) {
            return AbstractC5894mj.m(new StringBuilder("Boss ke paas "), tm0.e, " hai: goti chunni hai. ");
        }
        if (i == i2) {
            return "Boss ki baari: dice phenkna hai. ";
        }
        int ordinal = c8060vO0.c(i).ordinal();
        if (ordinal == 0) {
            str = "laal";
        } else if (ordinal == 1) {
            str = "hari";
        } else if (ordinal == 2) {
            str = "peeli";
        } else {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            str = "neeli";
        }
        return AbstractC1815Rl1.g("Abhi tumhari ", str, " goti ki baari (app chala raha hai). ");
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
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0092. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        DO0 do0;
        MO0 mo0;
        if (cs instanceof DO0) {
            do0 = (DO0) cs;
            int i = do0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                do0.V = i - Integer.MIN_VALUE;
                Object obj = do0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (do0.V) {
                    case 0:
                        LX2.c(obj);
                        C5056jN0 c5056jN0 = C5056jN0.a;
                        do0.Q = this;
                        do0.R = str;
                        do0.S = jSONObject;
                        do0.V = 1;
                        if (c5056jN0.c(this.a, do0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mo0 = this;
                        try {
                            KN0.a.f(mo0.a);
                        } catch (Throwable unused) {
                        }
                        KN0 kn0 = KN0.a;
                        if (!KN0.b()) {
                            do0.Q = null;
                            do0.R = null;
                            do0.S = null;
                            do0.V = 2;
                            obj = mo0.l(str, jSONObject, do0);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        switch (str.hashCode()) {
                            case -1956245426:
                                if (str.equals("ludo_play_for_me")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 6;
                                    obj = mo0.e(do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -676873539:
                                if (str.equals("ludo_status")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 7;
                                    obj = mo0.q(do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -21834697:
                                if (str.equals("ludo_start")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 3;
                                    obj = mo0.p(jSONObject, do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1938775388:
                                if (str.equals("ludo_move")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 5;
                                    obj = mo0.f(jSONObject, do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1938899930:
                                if (str.equals("ludo_quit")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 8;
                                    obj = mo0.i(do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1938924040:
                                if (str.equals("ludo_roll")) {
                                    do0.Q = null;
                                    do0.R = null;
                                    do0.S = null;
                                    do0.V = 4;
                                    obj = mo0.k(do0);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        jSONObject = do0.S;
                        str = do0.R;
                        mo0 = do0.Q;
                        LX2.c(obj);
                        KN0.a.f(mo0.a);
                        KN0 kn02 = KN0.a;
                        if (!KN0.b()) {
                        }
                        break;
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
                    case 7:
                        LX2.c(obj);
                    case 8:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        do0 = new DO0(this, cs);
        Object obj2 = do0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (do0.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        EO0 eo0;
        int i;
        MO0 mo0;
        JSONObject j;
        if (cs instanceof EO0) {
            eo0 = (EO0) cs;
            int i2 = eo0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eo0.T = i2 - Integer.MIN_VALUE;
                Object obj = eo0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = eo0.T;
                if (i != 0) {
                    LX2.c(obj);
                    d();
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    eo0.Q = this;
                    eo0.T = 1;
                    obj = c5056jN0.i(eo0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mo0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mo0 = eo0.Q;
                    LX2.c(obj);
                }
                SM0 sm0 = (SM0) obj;
                mo0.getClass();
                j = j(sm0);
                if (j == null) {
                    return j;
                }
                C5056jN0 c5056jN02 = C5056jN0.a;
                C5056jN0.u.b();
                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Boss ne kaha tum chalo, tumne unki jagah chala (app ki chuni chaal). ", g(sm0), " Ek chhoti line me batao kya kiya. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
            }
        }
        eo0 = new EO0(this, cs);
        Object obj2 = eo0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = eo0.T;
        if (i != 0) {
        }
        SM0 sm02 = (SM0) obj2;
        mo0.getClass();
        j = j(sm02);
        if (j == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(JSONObject jSONObject, CS cs) {
        FO0 fo0;
        int i;
        MO0 mo0;
        SM0 sm0;
        JSONObject j;
        AbstractC6217o03 abstractC6217o03;
        if (cs instanceof FO0) {
            fo0 = (FO0) cs;
            int i2 = fo0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fo0.T = i2 - Integer.MIN_VALUE;
                Object obj = fo0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = fo0.T;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("goti");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = jSONObject.optString("token_words");
                    }
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = jSONObject.optString("text");
                    }
                    String obj2 = AbstractC1564Pa2.s0(optString).toString();
                    Integer num = null;
                    if (jSONObject.has("token")) {
                        Double d2 = new Double(jSONObject.optDouble("token"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            num = new Integer((int) d2.doubleValue());
                        }
                    }
                    d();
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    fo0.Q = this;
                    fo0.T = 1;
                    obj = c5056jN0.n(fo0, num, obj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mo0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mo0 = fo0.Q;
                    LX2.c(obj);
                }
                sm0 = (SM0) obj;
                if (sm0.a != 6 && (abstractC6217o03 = sm0.g) != null) {
                    mo0.getClass();
                    JSONObject s = AbstractC8195vw.s("success", "message", o(abstractC6217o03, sm0), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                mo0.getClass();
                j = j(sm0);
                if (j == null) {
                    return j;
                }
                C5056jN0 c5056jN02 = C5056jN0.a;
                C5056jN0.u.b();
                return AbstractC8195vw.s("success", "message", g(sm0).concat(" Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
            }
        }
        fo0 = new FO0(this, cs);
        Object obj3 = fo0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fo0.T;
        if (i != 0) {
        }
        sm0 = (SM0) obj3;
        if (sm0.a != 6) {
        }
        mo0.getClass();
        j = j(sm0);
        if (j == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        GO0 go0;
        Object obj;
        int i;
        if (cs instanceof GO0) {
            go0 = (GO0) cs;
            int i2 = go0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                go0.S = i2 - Integer.MIN_VALUE;
                obj = go0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = go0.S;
                if (i != 0) {
                    LX2.c(obj);
                    ArrayList d0 = SK.d0(AbstractC6140ni.v(new String[]{C8266wD0.c(2, 30000L), C8266wD0.e(2, 30000L)}), C8266wD0.b(3, 0L));
                    if (!d0.isEmpty()) {
                        if (!d0.isEmpty()) {
                            Iterator it = d0.iterator();
                            while (it.hasNext()) {
                                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                List list = d;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), false)) {
                                        }
                                    }
                                }
                            }
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Boss ne game chhodne ki baat nahi kahi, isliye game chal rahi hai. Chhodni ho to unse poochho.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    go0.S = 1;
                    obj = c5056jN0.k(go0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                if (((SM0) obj).a == 1) {
                    return AbstractC8195vw.s("success", "message", "Ludo game chhod di (haar mani gayi). Pyaar se lo, aur poochho nayi game chahiye.", true);
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", "Koi Ludo game chal hi nahi rahi.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s2.put("_reason", "nothing_to_do");
                }
                return s2;
            }
        }
        go0 = new GO0(this, cs);
        obj = go0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = go0.S;
        if (i != 0) {
        }
        if (((SM0) obj).a == 1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(CS cs) {
        IO0 io0;
        int i;
        MO0 mo0;
        JSONObject j;
        String sb;
        if (cs instanceof IO0) {
            io0 = (IO0) cs;
            int i2 = io0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                io0.T = i2 - Integer.MIN_VALUE;
                Object obj = io0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = io0.T;
                if (i != 0) {
                    LX2.c(obj);
                    d();
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    io0.Q = this;
                    io0.T = 1;
                    obj = c5056jN0.l(io0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mo0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mo0 = io0.Q;
                    LX2.c(obj);
                }
                SM0 sm0 = (SM0) obj;
                mo0.getClass();
                j = j(sm0);
                if (j == null) {
                    return j;
                }
                C5056jN0 c5056jN02 = C5056jN0.a;
                C5056jN0.u.b();
                C8060vO0 c8060vO0 = sm0.e;
                int i3 = sm0.b;
                if (c8060vO0 == null) {
                    sb = AbstractC5894mj.i("Dice: ", i3, ".");
                } else {
                    PM0 c2 = c8060vO0.c(sm0.f);
                    StringBuilder sb2 = new StringBuilder(AbstractC5894mj.i("Boss ne dice phenka (app ka dice): ", i3, " aaya. "));
                    if (!sm0.d.isEmpty()) {
                        sb2.append(sm0.c.isEmpty() ? "Koi goti chal nahi sakti thi. " : "Sirf ek goti chal sakti thi, app ne chal di. ");
                        sb2.append(g(sm0));
                    } else {
                        sb2.append("Chal sakti gotiyan: " + SK.R(sm0.c, ", ", null, null, new HO0(c2, 2), 30) + ". ");
                        sb2.append("Boss se poochho kaunsi chalani hai (screen pe chamak rahi hain, wo tap bhi kar sakte hain), ya 'tu chal de' bolein to ludo_play_for_me. Khud mat chuno.");
                    }
                    sb = sb2.toString();
                }
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(sb, " Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
            }
        }
        io0 = new IO0(this, cs);
        Object obj2 = io0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = io0.T;
        if (i != 0) {
        }
        SM0 sm02 = (SM0) obj2;
        mo0.getClass();
        j = j(sm02);
        if (j == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:109:0x0118. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0245 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, JSONObject jSONObject, CS cs) {
        JO0 jo0;
        int i;
        String str2;
        Context context;
        CharSequence charSequence;
        String str3;
        MO0 mo0;
        String str4;
        String str5;
        String str6;
        C3306cO0 c3306cO0;
        String str7;
        String str8;
        String str9;
        Integer num;
        MO0 mo02;
        C3306cO0 c3306cO02;
        String str10;
        String str11;
        MO0 mo03;
        C3306cO0 c3306cO03;
        String str12;
        String str13;
        String g;
        AbstractC4716i03 abstractC4716i03;
        String i2;
        AbstractC7806uN0 abstractC7806uN0;
        AbstractC4716i03 abstractC4716i032;
        if (cs instanceof JO0) {
            jo0 = (JO0) cs;
            int i3 = jo0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jo0.W = i3 - Integer.MIN_VALUE;
                Object obj = jo0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jo0.W;
                if (i == 0) {
                    if (i == 1) {
                        str8 = jo0.S;
                        str7 = (String) jo0.R;
                        c3306cO0 = (C3306cO0) jo0.Q;
                        LX2.c(obj);
                        str2 = "";
                        str6 = " ";
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        String b = AbstractC6717q03.b(c3306cO0.h, c3306cO0.d());
                        String j = AbstractC6717q03.j(c3306cO0.h, c3306cO0.d);
                        if (c3306cO0.j) {
                            g = AbstractC1815Rl1.g("Abhi ", str7, " ki baari. ");
                        } else {
                            KN0 kn0 = KN0.a;
                            int i4 = KN0.i();
                            g = i4 != 0 ? AbstractC5894mj.i("Boss ke paas ", i4, " hai: goti chunni hai. ") : "Boss ki baari: dice phenkna hai. ";
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8232w42.h(str7, " ke saath Ludo. ", b, "Boss ki gotiyan: ", j), str6, g, !booleanValue ? "Board screen pe hai. " : str2, str8), true);
                    }
                    if (i == 2) {
                        str13 = jo0.T;
                        str12 = jo0.S;
                        c3306cO03 = (C3306cO0) jo0.R;
                        mo03 = (MO0) jo0.Q;
                        LX2.c(obj);
                        str2 = "";
                        C6807qN0 c6807qN0 = (C6807qN0) obj;
                        abstractC4716i03 = c6807qN0.a;
                        if (abstractC4716i03 == null) {
                            mo03.getClass();
                            JSONObject s = AbstractC8195vw.s("success", "message", m(abstractC4716i03, str12), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        mo03.getClass();
                        boolean z = !c6807qN0.d.isEmpty();
                        int i5 = c6807qN0.b;
                        if (z) {
                            RL1 rl1 = c3306cO03.f;
                            String str14 = rl1 != null ? rl1.b : null;
                            i2 = AT0.d(i5, "Boss ka dice (server ne phenka): ", ". ", n(c6807qN0, AbstractC6717q03.e(str14 == null ? str2 : str14)));
                        } else {
                            i2 = AbstractC8195vw.i("Boss ka dice (server ne phenka): ", i5, ". Chal sakti gotiyan: ", SK.R(c6807qN0.c, ", ", null, null, new HO0(c3306cO03.h.c(c3306cO03.d), 3), 30), ". Boss se poochho kaunsi chalani hai (ludo_move), ya wo 'tu chal de' bolein. Khud mat chuno.");
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(i2, " ", str13), true);
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = jo0.S;
                        str4 = (String) jo0.R;
                        mo0 = (MO0) jo0.Q;
                        LX2.c(obj);
                        str3 = " ";
                        C6807qN0 c6807qN02 = (C6807qN0) obj;
                        abstractC4716i032 = c6807qN02.a;
                        if (abstractC4716i032 != null) {
                            mo0.getClass();
                            StringBuilder o = AbstractC8195vw.o("Boss ki jagah tumne chala (app ki chuni chaal, ", str4, " ko dikhega ki ye tumne chali). ", n(c6807qN02, str4), str3);
                            o.append(str5);
                            return AbstractC8195vw.s("success", "message", o.toString(), true);
                        }
                        mo0.getClass();
                        JSONObject s2 = AbstractC8195vw.s("success", "message", m(abstractC4716i032, str4), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    str11 = jo0.T;
                    str10 = jo0.S;
                    c3306cO02 = (C3306cO0) jo0.R;
                    mo02 = (MO0) jo0.Q;
                    LX2.c(obj);
                    str9 = " ";
                    abstractC7806uN0 = (AbstractC7806uN0) obj;
                    if (!(abstractC7806uN0 instanceof C7556tN0)) {
                        C6307oN0 c6307oN0 = new C6307oN0(((C7556tN0) abstractC7806uN0).a);
                        mo02.getClass();
                        JSONObject s3 = AbstractC8195vw.s("success", "message", m(c6307oN0, str10), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s3;
                        }
                        s3.put("_reason", "needs_input");
                        return s3;
                    }
                    if (abstractC7806uN0 instanceof C7306sN0) {
                        C7306sN0 c7306sN0 = (C7306sN0) abstractC7806uN0;
                        AbstractC6217o03 abstractC6217o03 = c7306sN0.a;
                        SM0 sm0 = new SM0(0, c7306sN0.b, c7306sN0.c, null, c3306cO02.h, c3306cO02.d, null, 73);
                        mo02.getClass();
                        JSONObject s4 = AbstractC8195vw.s("success", "message", o(abstractC6217o03, sm0), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s4;
                        }
                        s4.put("_reason", "needs_input");
                        return s4;
                    }
                    if (!(abstractC7806uN0 instanceof C7056rN0)) {
                        throw new RuntimeException();
                    }
                    C6807qN0 c6807qN03 = ((C7056rN0) abstractC7806uN0).a;
                    AbstractC4716i03 abstractC4716i033 = c6807qN03.a;
                    if (abstractC4716i033 == null) {
                        mo02.getClass();
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(n(c6807qN03, str10), str9, str11), true);
                    }
                    mo02.getClass();
                    JSONObject s5 = AbstractC8195vw.s("success", "message", m(abstractC4716i033, str10), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s5.put("_reason", "error");
                    }
                    return s5;
                }
                LX2.c(obj);
                KN0 kn02 = KN0.a;
                C3306cO0 c3306cO04 = (C3306cO0) KN0.g.getValue();
                if (c3306cO04 == null) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", "Dost wali Ludo game nahi mili.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s6.put("_reason", "nothing_to_do");
                    }
                    return s6;
                }
                RL1 rl12 = c3306cO04.f;
                String str15 = rl12 != null ? rl12.b : null;
                if (str15 == null) {
                    str15 = "";
                }
                String e2 = AbstractC6717q03.e(str15);
                str2 = "";
                boolean b2 = TX2.b(str, "ludo_play_for_me");
                Context context2 = this.a;
                if (b2) {
                    charSequence = "nothing_to_do";
                    C3299cM1 c3299cM1 = (C3299cM1) C0204By1.Y.n(context2).i.N.getValue();
                    if (c3299cM1 == null || !c3299cM1.c()) {
                        context = context2;
                    } else {
                        context = context2;
                        if (c3299cM1.h == EnumC3550dM1.P) {
                            JSONObject s7 = AbstractC8195vw.s("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s7.put("_reason", "blocked_by_policy");
                            }
                            return s7;
                        }
                    }
                } else {
                    context = context2;
                    charSequence = "nothing_to_do";
                }
                switch (str.hashCode()) {
                    case -1956245426:
                        str3 = " ";
                        if (str.equals("ludo_play_for_me")) {
                            jo0.Q = this;
                            jo0.R = e2;
                            jo0.S = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            jo0.W = 4;
                            obj = kn02.h(true, jo0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            mo0 = this;
                            str4 = e2;
                            str5 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            C6807qN0 c6807qN022 = (C6807qN0) obj;
                            abstractC4716i032 = c6807qN022.a;
                            if (abstractC4716i032 != null) {
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case -676873539:
                        str6 = " ";
                        if (str.equals("ludo_status")) {
                            q13 q13Var = q13.V;
                            jo0.Q = c3306cO04;
                            jo0.R = e2;
                            jo0.S = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            jo0.W = 1;
                            obj = q13Var.L(context, jo0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3306cO0 = c3306cO04;
                            str7 = e2;
                            str8 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            boolean booleanValue2 = ((Boolean) obj).booleanValue();
                            String b3 = AbstractC6717q03.b(c3306cO0.h, c3306cO0.d());
                            String j2 = AbstractC6717q03.j(c3306cO0.h, c3306cO0.d);
                            if (c3306cO0.j) {
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8232w42.h(str7, " ke saath Ludo. ", b3, "Boss ki gotiyan: ", j2), str6, g, !booleanValue2 ? "Board screen pe hai. " : str2, str8), true);
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case -21834697:
                        if (str.equals("ludo_start")) {
                            JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ", e2, " ke saath Ludo chal rahi hai. Nayi game pehle ye khatam hone pe."), false);
                            if (AbstractC2396Xa2.p(charSequence)) {
                                return s8;
                            }
                            s8.put("_reason", charSequence);
                            return s8;
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938775388:
                        if (str.equals("ludo_move")) {
                            String optString = jSONObject.optString("goti");
                            if (AbstractC2396Xa2.p(optString)) {
                                optString = jSONObject.optString("text");
                            }
                            String obj2 = AbstractC1564Pa2.s0(optString).toString();
                            str9 = " ";
                            if (jSONObject.has("token")) {
                                Double d2 = new Double(jSONObject.optDouble("token"));
                                if (!(!Double.isNaN(d2.doubleValue()))) {
                                    d2 = null;
                                }
                                if (d2 != null) {
                                    num = new Integer((int) d2.doubleValue());
                                    jo0.Q = this;
                                    jo0.R = c3306cO04;
                                    jo0.S = e2;
                                    jo0.T = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                                    jo0.W = 3;
                                    obj = kn02.n(jo0, num, obj2);
                                    if (obj != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mo02 = this;
                                    c3306cO02 = c3306cO04;
                                    str10 = e2;
                                    str11 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                                    abstractC7806uN0 = (AbstractC7806uN0) obj;
                                    if (!(abstractC7806uN0 instanceof C7556tN0)) {
                                    }
                                }
                            }
                            num = null;
                            jo0.Q = this;
                            jo0.R = c3306cO04;
                            jo0.S = e2;
                            jo0.T = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            jo0.W = 3;
                            obj = kn02.n(jo0, num, obj2);
                            if (obj != enumC7579tT) {
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938899930:
                        if (str.equals("ludo_quit")) {
                            JSONObject s9 = AbstractC8195vw.s("success", "message", e2.concat(" ke saath game hai: chhodna ho to Boss screen ke Resign button se karein (wahan poochha jayega). Awaaz se nahi."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s9;
                            }
                            s9.put("_reason", "needs_input");
                            return s9;
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938924040:
                        if (str.equals("ludo_roll")) {
                            jo0.Q = this;
                            jo0.R = c3306cO04;
                            jo0.S = e2;
                            jo0.T = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            jo0.W = 2;
                            obj = kn02.j(true, jo0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            mo03 = this;
                            c3306cO03 = c3306cO04;
                            str12 = e2;
                            str13 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                            C6807qN0 c6807qN04 = (C6807qN0) obj;
                            abstractC4716i03 = c6807qN04.a;
                            if (abstractC4716i03 == null) {
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                }
            }
        }
        jo0 = new JO0(this, cs);
        Object obj3 = jo0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jo0.W;
        if (i == 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0157, code lost:
    
        if (r1.equals("neela") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0161, code lost:
    
        if (r1.equals("green") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a1, code lost:
    
        r8 = defpackage.PM0.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x016b, code lost:
    
        if (r1.equals("pili") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0175, code lost:
    
        if (r1.equals("pila") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017e, code lost:
    
        if (r1.equals("nili") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0187, code lost:
    
        if (r1.equals("nila") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x018e, code lost:
    
        if (r1.equals("laal") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c2, code lost:
    
        r8 = defpackage.PM0.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0195, code lost:
    
        if (r1.equals(r7) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x019e, code lost:
    
        if (r1.equals("hara") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01aa, code lost:
    
        if (r1.equals("blue") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01b6, code lost:
    
        if (r1.equals("red") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01bf, code lost:
    
        if (r1.equals("lal") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01cb, code lost:
    
        if (r1.equals("yellow") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x013b, code lost:
    
        if (r1.equals("peeli") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cf, code lost:
    
        r8 = defpackage.PM0.S;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0145, code lost:
    
        if (r1.equals("peela") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014d, code lost:
    
        if (r1.equals("neeli") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ad, code lost:
    
        r8 = defpackage.PM0.T;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(JSONObject jSONObject, CS cs) {
        KO0 ko0;
        int i;
        String str;
        String str2;
        int i2;
        PM0 pm0;
        int i3;
        MO0 mo0;
        MO0 mo02;
        TM0 tm0;
        Object o;
        SM0 sm0;
        MO0 mo03;
        int ordinal;
        String str3;
        if (cs instanceof KO0) {
            ko0 = (KO0) cs;
            int i4 = ko0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ko0.V = i4 - Integer.MIN_VALUE;
                Object obj = ko0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ko0.V;
                C0779Hm0 c0779Hm0 = c;
                if (i != 0) {
                    LX2.c(obj);
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    TM0 tm02 = (TM0) C5056jN0.e.N.getValue();
                    str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
                    boolean optBoolean = jSONObject.optBoolean("restart", false);
                    if (tm02.c && !optBoolean) {
                        d();
                        ko0.Q = this;
                        ko0.R = tm02;
                        ko0.V = 1;
                        obj = c0779Hm0.o(this.a, ko0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mo02 = this;
                        tm0 = tm02;
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        C8060vO0 c8060vO0 = tm0.b;
                        String c2 = AbstractC6717q03.c(c8060vO0.c(tm0.d));
                        mo02.getClass();
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Ek Ludo game pehle se chal rahi hai, wahi jaari hai (nayi tabhi jab Boss saaf bolein). Boss ", c2, " hain. ", AbstractC6717q03.b(c8060vO0, h(tm0)), r(tm0)), !booleanValue ? str : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ", "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
                    }
                    if (jSONObject.has("players")) {
                        str2 = "hari";
                        Double d2 = new Double(jSONObject.optDouble("players"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            i2 = (int) d2.doubleValue();
                            if (2 <= i2 || i2 >= 5) {
                                JSONObject s = AbstractC8195vw.s("success", "message", "Ludo 2 se 4 khiladi me hota hai. Boss se poochho kitne.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s.put("_reason", "needs_input");
                                }
                                return s;
                            }
                            String lowerCase = AbstractC1564Pa2.s0(jSONObject.optString("colour", jSONObject.optString("color"))).toString().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -734239628:
                                    break;
                                case 106903:
                                    break;
                                case 112785:
                                    break;
                                case 3027034:
                                    break;
                                case 3195112:
                                    break;
                                case 3195120:
                                    break;
                                case 3313760:
                                    break;
                                case 3381360:
                                    break;
                                case 3381368:
                                    break;
                                case 3440942:
                                    break;
                                case 3440950:
                                    break;
                                case 98619139:
                                    break;
                                case 104696707:
                                    break;
                                case 104696715:
                                    break;
                                case 106543749:
                                    break;
                                case 106543757:
                                    break;
                                default:
                                    pm0 = null;
                                    break;
                            }
                            ko0.Q = this;
                            ko0.S = i2;
                            ko0.V = 2;
                            obj = c5056jN0.g(i2, pm0, ko0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i3 = i2;
                            mo0 = this;
                            SM0 sm02 = (SM0) obj;
                            mo0.getClass();
                            d();
                            ko0.Q = mo0;
                            ko0.R = sm02;
                            ko0.S = i3;
                            ko0.V = 3;
                            o = c0779Hm0.o(mo0.a, ko0);
                            if (o != enumC7579tT) {
                            }
                        }
                    } else {
                        str2 = "hari";
                    }
                    i2 = 2;
                    if (2 <= i2) {
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Ludo 2 se 4 khiladi me hota hai. Boss se poochho kitne.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    return s2;
                }
                if (i == 1) {
                    tm0 = (TM0) ko0.R;
                    mo02 = ko0.Q;
                    LX2.c(obj);
                    str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
                    boolean booleanValue2 = ((Boolean) obj).booleanValue();
                    C8060vO0 c8060vO02 = tm0.b;
                    String c22 = AbstractC6717q03.c(c8060vO02.c(tm0.d));
                    mo02.getClass();
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Ek Ludo game pehle se chal rahi hai, wahi jaari hai (nayi tabhi jab Boss saaf bolein). Boss ", c22, " hain. ", AbstractC6717q03.b(c8060vO02, h(tm0)), r(tm0)), !booleanValue2 ? str : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ", "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
                }
                if (i == 2) {
                    i3 = ko0.S;
                    mo0 = ko0.Q;
                    LX2.c(obj);
                    str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
                    str2 = "hari";
                    SM0 sm022 = (SM0) obj;
                    mo0.getClass();
                    d();
                    ko0.Q = mo0;
                    ko0.R = sm022;
                    ko0.S = i3;
                    ko0.V = 3;
                    o = c0779Hm0.o(mo0.a, ko0);
                    if (o != enumC7579tT) {
                        return enumC7579tT;
                    }
                    sm0 = sm022;
                    obj = o;
                    mo03 = mo0;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = ko0.S;
                    sm0 = (SM0) ko0.R;
                    mo03 = ko0.Q;
                    LX2.c(obj);
                    str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
                    str2 = "hari";
                }
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                C8060vO0 c8060vO03 = sm0.e;
                StringBuilder sb = new StringBuilder(AbstractC5894mj.i("Nayi Ludo game shuru: ", i3, " khiladi. "));
                int i5 = sm0.f;
                ordinal = c8060vO03.c(i5).ordinal();
                if (ordinal != 0) {
                    str3 = "laal";
                } else if (ordinal == 1) {
                    str3 = str2;
                } else if (ordinal == 2) {
                    str3 = "peeli";
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    str3 = "neeli";
                }
                AbstractC1815Rl1.k("Boss ", str3, " hain", sb);
                if (i3 > 1) {
                    C9204zy0 v = BU2.v(0, i3);
                    ArrayList arrayList = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        Object next = it.next();
                        if (((Number) next).intValue() != i5) {
                            arrayList.add(next);
                        }
                    }
                    AbstractC1815Rl1.k(", baaki rang (", SK.R(arrayList, ", ", null, null, new C2893ak0(c8060vO03, 16), 30), ") tum khel rahi ho", sb);
                }
                sb.append(". Pehli baari " + (c8060vO03.c != i5 ? "Boss ki: unse kaho dice phenko (ludo_roll)" : "laal ki: app tumhari chaalein khud chalegi") + ". ");
                sb.append("Niyam: goti bahar 6 pe, 6 pe ek aur dice, teen 6 lagataar pe baari khatam, kaatne pe aur ghar pahunchne pe ek aur dice, ghar exact ginti se. ");
                mo03.getClass();
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, !booleanValue3 ? str : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ", "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
            }
        }
        ko0 = new KO0(this, cs);
        Object obj2 = ko0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ko0.V;
        C0779Hm0 c0779Hm02 = c;
        if (i != 0) {
        }
        boolean booleanValue32 = ((Boolean) obj2).booleanValue();
        C8060vO0 c8060vO032 = sm0.e;
        StringBuilder sb2 = new StringBuilder(AbstractC5894mj.i("Nayi Ludo game shuru: ", i3, " khiladi. "));
        int i52 = sm0.f;
        ordinal = c8060vO032.c(i52).ordinal();
        if (ordinal != 0) {
        }
        AbstractC1815Rl1.k("Boss ", str3, " hain", sb2);
        if (i3 > 1) {
        }
        if (c8060vO032.c != i52) {
        }
        sb2.append(". Pehli baari " + (c8060vO032.c != i52 ? "Boss ki: unse kaho dice phenko (ludo_roll)" : "laal ki: app tumhari chaalein khud chalegi") + ". ");
        sb2.append("Niyam: goti bahar 6 pe, 6 pe ek aur dice, teen 6 lagataar pe baari khatam, kaatne pe aur ghar pahunchne pe ek aur dice, ghar exact ginti se. ");
        mo03.getClass();
        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb2, !booleanValue32 ? str : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ", "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(CS cs) {
        LO0 lo0;
        int i;
        MO0 mo0;
        C8060vO0 c8060vO0;
        TM0 tm0;
        boolean z;
        MO0 mo02;
        C8060vO0 c8060vO02;
        boolean z2;
        if (cs instanceof LO0) {
            lo0 = (LO0) cs;
            int i2 = lo0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lo0.V = i2 - Integer.MIN_VALUE;
                Object obj = lo0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lo0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C5056jN0 c5056jN0 = C5056jN0.a;
                    lo0.Q = this;
                    lo0.V = 1;
                    obj = c5056jN0.o(lo0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mo0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8060vO02 = lo0.S;
                        tm0 = lo0.R;
                        mo02 = lo0.Q;
                        LX2.c(obj);
                        z = ((Boolean) obj).booleanValue();
                        c8060vO0 = c8060vO02;
                        StringBuilder sb = new StringBuilder();
                        if (!tm0.c) {
                            sb.append("Pichhli game khatam ho chuki. ");
                        }
                        mo02.getClass();
                        sb.append(AbstractC6717q03.b(c8060vO0, h(tm0)));
                        sb.append("Boss ki gotiyan: ");
                        sb.append(AbstractC6717q03.j(c8060vO0, tm0.d));
                        sb.append(' ');
                        z2 = tm0.c;
                        if (z2) {
                            sb.append(r(tm0));
                        }
                        C8310wO0 c8310wO0 = tm0.m;
                        StringBuilder h = AbstractC1815Rl1.h("Boss ne ab tak ", c8310wO0.a, " game khele, ");
                        h.append(c8310wO0.b);
                        h.append(" jeete. ");
                        sb.append(h.toString());
                        if (z2) {
                            sb.append(z ? "Ludo board Boss ke saamne screen pe khula hai (isi app me). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ");
                        }
                        sb.append("Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
                        return AbstractC8195vw.s("success", "message", sb.toString(), true);
                    }
                    mo0 = lo0.Q;
                    LX2.c(obj);
                }
                TM0 tm02 = (TM0) obj;
                c8060vO0 = tm02.b;
                if (c8060vO0 != null) {
                    return AbstractC8195vw.s("success", "message", "Abhi koi Ludo game nahi chal rahi. ludo_start se shuru karo.", true);
                }
                if (!tm02.c) {
                    MO0 mo03 = mo0;
                    tm0 = tm02;
                    z = false;
                    mo02 = mo03;
                    StringBuilder sb2 = new StringBuilder();
                    if (!tm0.c) {
                    }
                    mo02.getClass();
                    sb2.append(AbstractC6717q03.b(c8060vO0, h(tm0)));
                    sb2.append("Boss ki gotiyan: ");
                    sb2.append(AbstractC6717q03.j(c8060vO0, tm0.d));
                    sb2.append(' ');
                    z2 = tm0.c;
                    if (z2) {
                    }
                    C8310wO0 c8310wO02 = tm0.m;
                    StringBuilder h2 = AbstractC1815Rl1.h("Boss ne ab tak ", c8310wO02.a, " game khele, ");
                    h2.append(c8310wO02.b);
                    h2.append(" jeete. ");
                    sb2.append(h2.toString());
                    if (z2) {
                    }
                    sb2.append("Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
                    return AbstractC8195vw.s("success", "message", sb2.toString(), true);
                }
                C0779Hm0 c0779Hm0 = c;
                Context context = mo0.a;
                lo0.Q = mo0;
                lo0.R = tm02;
                lo0.S = c8060vO0;
                lo0.V = 2;
                Object o = c0779Hm0.o(context, lo0);
                if (o == enumC7579tT) {
                    return enumC7579tT;
                }
                c8060vO02 = c8060vO0;
                MO0 mo04 = mo0;
                tm0 = tm02;
                obj = o;
                mo02 = mo04;
                z = ((Boolean) obj).booleanValue();
                c8060vO0 = c8060vO02;
                StringBuilder sb22 = new StringBuilder();
                if (!tm0.c) {
                }
                mo02.getClass();
                sb22.append(AbstractC6717q03.b(c8060vO0, h(tm0)));
                sb22.append("Boss ki gotiyan: ");
                sb22.append(AbstractC6717q03.j(c8060vO0, tm0.d));
                sb22.append(' ');
                z2 = tm0.c;
                if (z2) {
                }
                C8310wO0 c8310wO022 = tm0.m;
                StringBuilder h22 = AbstractC1815Rl1.h("Boss ne ab tak ", c8310wO022.a, " game khele, ");
                h22.append(c8310wO022.b);
                h22.append(" jeete. ");
                sb22.append(h22.toString());
                if (z2) {
                }
                sb22.append("Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
                return AbstractC8195vw.s("success", "message", sb22.toString(), true);
            }
        }
        lo0 = new LO0(this, cs);
        Object obj2 = lo0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lo0.V;
        if (i != 0) {
        }
        TM0 tm022 = (TM0) obj2;
        c8060vO0 = tm022.b;
        if (c8060vO0 != null) {
        }
    }
}
