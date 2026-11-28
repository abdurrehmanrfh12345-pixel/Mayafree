package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GF implements InterfaceC6659pm2 {
    public static final C8356wZ2 c = new C8356wZ2(22);
    public static final Set d = AbstractC7835uU1.h("chess", "chess board", "chessboard", "chess game", "shatranj", "shatranj board", "chess with maya");
    public static final List e = TK.m("chess_move", "chess_status");
    public final Context a;
    public final List b = TK.m("chess_start", "chess_move", "chess_status", "chess_hint", "chess_undo", "chess_resign", "chess_set_level", "chess_analyze", "chess_lesson");

    public GF(Context context) {
        this.a = context;
    }

    public static String e(boolean z) {
        return (z ? "Chess board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein, bina dekhe bhi bol ke khel sakte hain. ").concat("Chess ke liye koi doosri app KABHI mat kholna; board saamne lana ho to chess_status.");
    }

    public static ArrayList f() {
        ArrayList d0 = SK.d0(AbstractC6140ni.v(new String[]{C8266wD0.c(2, 30000L), C8266wD0.e(2, 30000L)}), C8266wD0.b(3, 0L));
        if (d0.isEmpty()) {
            return null;
        }
        return d0;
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
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x012b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0022. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C8273wF c8273wF;
        String str2;
        JSONObject jSONObject2;
        GF gf;
        JSONObject s;
        JSONObject jSONObject3;
        RL1 rl1;
        if (cs instanceof C8273wF) {
            c8273wF = (C8273wF) cs;
            int i = c8273wF.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8273wF.V = i - Integer.MIN_VALUE;
                Object obj = c8273wF.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c8273wF.V) {
                    case 0:
                        LX2.c(obj);
                        C5520lE c5520lE = C5520lE.a;
                        c8273wF.Q = this;
                        str2 = str;
                        c8273wF.R = str2;
                        jSONObject2 = jSONObject;
                        c8273wF.S = jSONObject2;
                        c8273wF.V = 1;
                        if (c5520lE.f(this.a, c8273wF) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        gf = this;
                        KE ke = KE.a;
                        if (KE.c()) {
                            jSONObject3 = null;
                        } else {
                            PE pe = (PE) KE.j.getValue();
                            String str3 = (pe == null || (rl1 = pe.f) == null) ? null : rl1.b;
                            if (str3 == null) {
                                str3 = "";
                            }
                            String d2 = FZ2.d(str3);
                            int hashCode = str2.hashCode();
                            if (hashCode == -2043162481) {
                                if (str2.equals("chess_resign")) {
                                    s = AbstractC8195vw.s("success", "message", d2.concat(" ke saath game chal rahi hai: resign Boss khud screen ke Resign button se karein (wahan poochha jayega). Awaaz se resign nahi hota."), false);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s.put("_reason", "needs_input");
                                    }
                                    jSONObject3 = s;
                                }
                                s = null;
                                jSONObject3 = s;
                            } else if (hashCode != 1025903299) {
                                if (hashCode == 1736560227 && str2.equals("chess_start")) {
                                    s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi ", d2, " ke saath chess game chal rahi hai. Nayi game ke liye pehle ye khatam ho (ya Boss screen se resign karein). Is game ki chaal chess_move se."), false);
                                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                        s.put("_reason", "nothing_to_do");
                                    }
                                    jSONObject3 = s;
                                }
                                s = null;
                                jSONObject3 = s;
                            } else {
                                if (str2.equals("chess_undo")) {
                                    s = AbstractC8195vw.s("success", "message", "Dost ke saath game me chaal wapas nahi hoti: jo chal di so chal di.", false);
                                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                        s.put("_reason", "nothing_to_do");
                                    }
                                    jSONObject3 = s;
                                }
                                s = null;
                                jSONObject3 = s;
                            }
                        }
                        if (jSONObject3 == null) {
                            return jSONObject3;
                        }
                        switch (str2.hashCode()) {
                            case -2043162481:
                                if (str2.equals("chess_resign")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 7;
                                    obj = gf.j(c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case -2001205743:
                                if (str2.equals("chess_status")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 4;
                                    obj = gf.m(c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case -875042035:
                                if (str2.equals("chess_analyze")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 9;
                                    obj = gf.d(c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case -778728728:
                                if (str2.equals("chess_set_level")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 8;
                                    obj = gf.k(jSONObject2, c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case 1025511526:
                                if (str2.equals("chess_hint")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 5;
                                    obj = gf.g(c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case 1025666480:
                                if (str2.equals("chess_move")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 3;
                                    obj = gf.i(jSONObject2, c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case 1025903299:
                                if (str2.equals("chess_undo")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 6;
                                    obj = gf.o(c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case 1736560227:
                                if (str2.equals("chess_start")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 2;
                                    obj = gf.l(jSONObject2, c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            case 2080039767:
                                if (str2.equals("chess_lesson")) {
                                    c8273wF.Q = null;
                                    c8273wF.R = null;
                                    c8273wF.S = null;
                                    c8273wF.V = 10;
                                    obj = gf.h(jSONObject2, c8273wF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
                        }
                    case 1:
                        JSONObject jSONObject4 = c8273wF.S;
                        String str4 = c8273wF.R;
                        gf = c8273wF.Q;
                        LX2.c(obj);
                        jSONObject2 = jSONObject4;
                        str2 = str4;
                        KE ke2 = KE.a;
                        if (KE.c()) {
                        }
                        if (jSONObject3 == null) {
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
                    case 9:
                        LX2.c(obj);
                    case 10:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8273wF = new C8273wF(this, cs);
        Object obj2 = c8273wF.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c8273wF.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        C8023vF c8023vF;
        int i;
        GF gf;
        C1727Qp1 c1727Qp1;
        String str;
        int i2 = 1;
        if (cs instanceof C8023vF) {
            c8023vF = (C8023vF) cs;
            int i3 = c8023vF.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8023vF.T = i3 - Integer.MIN_VALUE;
                Object obj = c8023vF.R;
                Object obj2 = EnumC7579tT.N;
                i = c8023vF.T;
                if (i != 0) {
                    LX2.c(obj);
                    C5520lE c5520lE = C5520lE.a;
                    c8023vF.Q = this;
                    c8023vF.T = 1;
                    obj = c5520lE.c(c8023vF);
                    if (obj == obj2) {
                        return obj2;
                    }
                    gf = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    gf = c8023vF.Q;
                    LX2.c(obj);
                }
                c1727Qp1 = (C1727Qp1) obj;
                if (c1727Qp1 != null) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Analyse karne ko koi game nahi hai.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s.put("_reason", "nothing_to_do");
                    }
                    return s;
                }
                Z8 z8 = (Z8) c1727Qp1.N;
                int intValue = ((Number) c1727Qp1.O).intValue();
                int[] iArr = z8.d[intValue];
                StringBuilder sb = new StringBuilder("ANALYSIS (engine ki, sach): ");
                C3180bt0 c3180bt0 = EnumC0636Gc1.N;
                AbstractC8232w42.m("Boss ki chaalein — best/achhi ", iArr[0] + iArr[1], ", ", sb);
                int i4 = 2;
                int i5 = iArr[2];
                int i6 = iArr[3];
                int i7 = iArr[4];
                StringBuilder p = AbstractC5894mj.p(i5, i6, "kamzor ", ", galti ", ", blunder ");
                p.append(i7);
                p.append(". ");
                sb.append(p.toString());
                AbstractC8232w42.m("Average nuksaan ", z8.c[intValue], " centipawn. ", sb);
                List list = z8.b;
                if (list.isEmpty()) {
                    sb.append("Koi bada turning point nahi. ");
                } else {
                    sb.append("Turning points: ");
                    int i8 = 0;
                    for (Object obj3 : list) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            TK.s();
                            throw null;
                        }
                        C0844Ic1 c0844Ic1 = (C0844Ic1) obj3;
                        String str2 = c0844Ic1.b == intValue ? "Boss" : "tum";
                        int i10 = (c0844Ic1.a / i4) + i2;
                        gf.getClass();
                        int ordinal = c0844Ic1.d.ordinal();
                        if (ordinal == 0) {
                            str = "best";
                        } else if (ordinal == i2) {
                            str = "achhi";
                        } else if (ordinal == 2) {
                            str = "kamzor";
                        } else if (ordinal == 3) {
                            str = "galti";
                        } else {
                            if (ordinal != 4) {
                                throw new RuntimeException();
                            }
                            str = "blunder";
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i9);
                        sb2.append(") chaal ");
                        sb2.append(i10);
                        sb2.append(", ");
                        sb2.append(str2);
                        sb2.append(" ne ");
                        AbstractC3637di0.o(sb2, c0844Ic1.c, " chala (", str, "), behtar tha ");
                        sb2.append(c0844Ic1.f);
                        sb2.append(". ");
                        sb.append(sb2.toString());
                        i8 = i9;
                        i2 = 1;
                        i4 = 2;
                    }
                }
                if (!z8.e) {
                    sb.append("(Analysis beech me ruk gayi.) ");
                }
                sb.append("Screen pe poori list hai. Teen points simple bhasha me samjhao.");
                return AbstractC8195vw.s("success", "message", sb.toString(), true);
            }
        }
        c8023vF = new C8023vF(this, cs);
        Object obj4 = c8023vF.R;
        Object obj22 = EnumC7579tT.N;
        i = c8023vF.T;
        if (i != 0) {
        }
        c1727Qp1 = (C1727Qp1) obj4;
        if (c1727Qp1 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C8523xF c8523xF;
        int i;
        JSONObject jSONObject;
        int intValue;
        if (cs instanceof C8523xF) {
            c8523xF = (C8523xF) cs;
            int i2 = c8523xF.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8523xF.S = i2 - Integer.MIN_VALUE;
                Object obj = c8523xF.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8523xF.S;
                if (i != 0) {
                    LX2.c(obj);
                    q13 q13Var = q13.V;
                    c8523xF.S = 1;
                    KE ke = KE.a;
                    if (KE.c()) {
                        obj = q13Var.O(c8523xF);
                        if (obj != enumC7579tT) {
                            obj = (JSONObject) obj;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                        intValue = ((Number) c1727Qp1.N).intValue();
                        C3778eH c3778eH = (C3778eH) c1727Qp1.O;
                        if (intValue == 0 && c3778eH != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("HINT (engine ki sabse achhi chaal, CHALI NAHI gayi): ", IZ2.g(c3778eH), ". Board pe teer se dikha di. Boss ko seedha jawab mat do agar wo seekh rahe hain: pehle ishaara do (kaunsa mohra, kis cheez pe nazar), phir chaahen to chaal."), true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", ((CD) C5520lE.e.N.getValue()).b ? "Koi game nahi chal rahi." : "Abhi Boss ki baari nahi, hint nahi.", false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                        }
                        return s;
                    }
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject == null) {
                    return jSONObject;
                }
                C5520lE c5520lE = C5520lE.a;
                c8523xF.S = 2;
                obj = c5520lE.h(c8523xF);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                intValue = ((Number) c1727Qp12.N).intValue();
                C3778eH c3778eH2 = (C3778eH) c1727Qp12.O;
                if (intValue == 0) {
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", ((CD) C5520lE.e.N.getValue()).b ? "Koi game nahi chal rahi." : "Abhi Boss ki baari nahi, hint nahi.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                }
                return s2;
            }
        }
        c8523xF = new C8523xF(this, cs);
        Object obj2 = c8523xF.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8523xF.S;
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj2;
        if (jSONObject == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00b2, code lost:
    
        if (r2.equals("close") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00cd, code lost:
    
        r1 = defpackage.C5520lE.a;
        r3.T = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00d6, code lost:
    
        if (r1.e(r3) != r4) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00d8, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x00c9, code lost:
    
        if (r2.equals("stop") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x00e8, code lost:
    
        if (r2.equals("show") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00f2, code lost:
    
        if (r2.equals("open") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01f7, code lost:
    
        if (r2.equals("answer") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00a8, code lost:
    
        if (r2.equals("start") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00f6, code lost:
    
        r1 = defpackage.C5520lE.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00f8, code lost:
    
        if (r6 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00fa, code lost:
    
        r2 = defpackage.C6782qH.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0100, code lost:
    
        if (defpackage.C6782qH.f(r6) == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0104, code lost:
    
        r3.Q = r22;
        r3.T = 1;
        r1 = defpackage.C5520lE.t(r1, r6, null, r3, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x010f, code lost:
    
        if (r1 != r4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0111, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0112, code lost:
    
        r2 = r1;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0103, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0030. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:88:0x009f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, CS cs) {
        C8773yF c8773yF;
        C4531hH c4531hH;
        String str;
        String g;
        GF gf;
        C4531hH c4531hH2;
        C1727Qp1 c1727Qp1;
        String str2;
        C4531hH c4531hH3;
        if (cs instanceof C8773yF) {
            c8773yF = (C8773yF) cs;
            int i = c8773yF.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8773yF.T = i - Integer.MIN_VALUE;
                Object obj = c8773yF.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                String str3 = "";
                switch (c8773yF.T) {
                    case 0:
                        LX2.c(obj);
                        String obj2 = AbstractC1564Pa2.s0(jSONObject.optString("action", "start")).toString();
                        Locale locale = Locale.ROOT;
                        String lowerCase = obj2.toLowerCase(locale);
                        String lowerCase2 = AbstractC1564Pa2.s0(jSONObject.optString("lesson")).toString().toLowerCase(locale);
                        if (AbstractC2396Xa2.p(lowerCase2)) {
                            lowerCase2 = null;
                        }
                        C0261Cm2 c0261Cm2 = C0261Cm2.a;
                        C0261Cm2.a(e);
                        switch (lowerCase.hashCode()) {
                            case -1412808770:
                                c4531hH = null;
                                break;
                            case -892481550:
                                if (lowerCase.equals("status")) {
                                    CD cd = (CD) C5520lE.e.N.getValue();
                                    Set set = cd.p.f;
                                    Iterator it = C6782qH.b.iterator();
                                    int i2 = 0;
                                    while (it.hasNext()) {
                                        i2 += ((C4029fH) it.next()).c.size();
                                    }
                                    int size = set.size();
                                    AD ad = cd.s;
                                    if (ad != null && (g = AbstractC1815Rl1.g("Khula: ", ad.a.a, ". ")) != null) {
                                        str3 = g;
                                    }
                                    List list = C6782qH.a;
                                    C4531hH d2 = C6782qH.d(set);
                                    if (d2 == null || (str = d2.a) == null) {
                                        str = "sab ho gaye";
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC5894mj.p(i2, size, "Lessons: ", " me se ", " step ho gaye. "), str3, "Agla khula step: ", str, "."), true);
                                }
                                JSONObject s = AbstractC8195vw.s("success", "message", "action: start, next, check, status ya close.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    return s;
                                }
                                s.put("_reason", "needs_input");
                                return s;
                            case 3377907:
                                if (lowerCase.equals("next")) {
                                    C5520lE c5520lE = C5520lE.a;
                                    c8773yF.Q = this;
                                    c8773yF.T = 3;
                                    obj = c5520lE.r(c8773yF);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    gf = this;
                                    c4531hH2 = (C4531hH) obj;
                                    if (c4531hH2 != null) {
                                        return AbstractC8195vw.s("success", "message", "Poora beginner path khatam! Ab Boss ke saath ek asli game khelo (chess_start), coach mode ON karke.", true);
                                    }
                                    c8773yF.Q = null;
                                    c8773yF.T = 4;
                                    obj = gf.n(c4531hH2, "Agla step.", c8773yF);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "action: start, next, check, status ya close.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                }
                                break;
                            case 3417674:
                                break;
                            case 3529469:
                                break;
                            case 3540994:
                                break;
                            case 94627080:
                                if (lowerCase.equals("check")) {
                                    c4531hH = null;
                                    String optString = jSONObject.optString("answer");
                                    if (AbstractC2396Xa2.p(optString)) {
                                        optString = jSONObject.optString("move");
                                    }
                                    String obj3 = AbstractC1564Pa2.s0(optString).toString();
                                    if (obj3.length() == 0) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Boss ka jawab chahiye (jo unhone bola).", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s3.put("_reason", "needs_input");
                                        }
                                        return s3;
                                    }
                                    C5520lE c5520lE2 = C5520lE.a;
                                    c8773yF.T = 5;
                                    obj = c5520lE2.m(obj3, c8773yF);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c1727Qp1 = (C1727Qp1) obj;
                                    if (c1727Qp1 != null) {
                                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Koi lesson khula nahi. chess_lesson action=start.", false);
                                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                            s4.put("_reason", "nothing_to_do");
                                        }
                                        return s4;
                                    }
                                    AbstractC6532pH abstractC6532pH = (AbstractC6532pH) c1727Qp1.N;
                                    AbstractC6998r82 abstractC6998r82 = (AbstractC6998r82) c1727Qp1.O;
                                    AD ad2 = ((CD) C5520lE.e.N.getValue()).s;
                                    C4531hH c4531hH4 = ad2 != null ? ad2.a : c4531hH;
                                    if (TX2.b(abstractC6532pH, C6282oH.a)) {
                                        if (c4531hH4 != null) {
                                            List list2 = C6782qH.a;
                                            c4531hH3 = C6782qH.h(c4531hH4.a);
                                        } else {
                                            c4531hH3 = c4531hH;
                                        }
                                        if (abstractC6998r82 != null) {
                                            String g2 = abstractC6998r82 instanceof C6749q82 ? AbstractC6454oy.g(new StringBuilder("Chaal: "), ((C6749q82) abstractC6998r82).b, ". ") : "";
                                            if (g2 != null) {
                                                str3 = g2;
                                            }
                                        }
                                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("SAHI (niyam se check hua). ", str3, "Tareef karo, ek line me kyun sahi tha. ", c4531hH3 != null ? "Phir chess_lesson action=next." : "Ye aakhri step tha."), true);
                                    }
                                    C6032nH c6032nH = (C6032nH) abstractC6532pH;
                                    if (abstractC6998r82 != null && !(abstractC6998r82 instanceof C6749q82)) {
                                        str3 = AbstractC1815Rl1.g(" (", IZ2.k(abstractC6998r82), ")");
                                    }
                                    switch (AbstractC8195vw.C(c6032nH.a)) {
                                        case 0:
                                            str2 = "ye chaal niyam se possible hi nahi.";
                                            break;
                                        case 1:
                                            str2 = "galat mohra chala.";
                                            break;
                                        case 2:
                                            str2 = "sahi mohra, par ye wo chaal nahi jo is step me chahiye.";
                                            break;
                                        case 3:
                                            str2 = "isse check nahi laga.";
                                            break;
                                        case 4:
                                            str2 = "check to hai ya chaal achhi hai, par raja abhi bhaag sakta hai: mate nahi hua.";
                                            break;
                                        case 5:
                                            str2 = "ye STALEMATE hai: raja ke paas chaal nahi par check bhi nahi, to game draw ho jaata. Mate chahiye.";
                                            break;
                                        case 6:
                                            str2 = "wahan bhi mohra kat sakta hai.";
                                            break;
                                        case 7:
                                            str2 = "ye ghar nahi.";
                                            break;
                                        case 8:
                                            str2 = "is step me ghar ka naam chahiye, chaal nahi (ya ulta).";
                                            break;
                                        default:
                                            throw new RuntimeException();
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("GALAT (niyam se check hua): ", str2, str3, " Board wapas wahi hai. Hint do, jawab mat batao, aur dobara try karne bolo."), true);
                                }
                                JSONObject s22 = AbstractC8195vw.s("success", "message", "action: start, next, check, status ya close.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                }
                                break;
                            case 94756344:
                                break;
                            case 109757538:
                                break;
                            default:
                                JSONObject s222 = AbstractC8195vw.s("success", "message", "action: start, next, check, status ya close.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                }
                                break;
                        }
                    case 1:
                        GF gf2 = c8773yF.Q;
                        LX2.c(obj);
                        C4531hH c4531hH5 = (C4531hH) obj;
                        if (c4531hH5 == null) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Wo lesson nahi mila. Lessons: ", SK.R(C6782qH.b, ", ", null, null, C2908ao.q0, 30), "."), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s5.put("_reason", "not_found");
                            }
                            return s5;
                        }
                        c8773yF.Q = null;
                        c8773yF.T = 2;
                        obj = gf2.n(c4531hH5, "Lesson khula.", c8773yF);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    case 2:
                        LX2.c(obj);
                    case 3:
                        gf = c8773yF.Q;
                        LX2.c(obj);
                        c4531hH2 = (C4531hH) obj;
                        if (c4531hH2 != null) {
                        }
                        break;
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                        c4531hH = null;
                        c1727Qp1 = (C1727Qp1) obj;
                        if (c1727Qp1 != null) {
                        }
                        break;
                    case 6:
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", "Lesson band.", true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8773yF = new C8773yF(this, cs);
        Object obj4 = c8773yF.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        String str32 = "";
        switch (c8773yF.T) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(JSONObject jSONObject, CS cs) {
        C9023zF c9023zF;
        int i;
        String obj;
        GF gf;
        JSONObject jSONObject2;
        GF gf2;
        int i2;
        GF gf3;
        int i3;
        String str;
        C0573Fm2 c0573Fm2;
        if (cs instanceof C9023zF) {
            c9023zF = (C9023zF) cs;
            int i4 = c9023zF.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c9023zF.W = i4 - Integer.MIN_VALUE;
                Object obj2 = c9023zF.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9023zF.W;
                if (i != 0) {
                    LX2.c(obj2);
                    String optString = jSONObject.optString("move");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = jSONObject.optString("text");
                    }
                    obj = AbstractC1564Pa2.s0(optString).toString();
                    if (obj.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Boss ki chaal ka text chahiye (jo unhone bola).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    q13 q13Var = q13.V;
                    c9023zF.Q = this;
                    c9023zF.R = obj;
                    c9023zF.W = 1;
                    obj2 = q13Var.p(c9023zF, this.a, obj);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    gf = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i3 = c9023zF.T;
                            gf3 = c9023zF.S;
                            str = c9023zF.R;
                            c0573Fm2 = (C0573Fm2) c9023zF.Q;
                            LX2.c(obj2);
                            boolean z = i3 != 0;
                            boolean booleanValue = ((Boolean) obj2).booleanValue();
                            gf3.getClass();
                            return C0573Fm2.c(c0573Fm2, z, str + " " + e(booleanValue));
                        }
                        gf2 = (GF) c9023zF.Q;
                        LX2.c(obj2);
                        BD bd = (BD) obj2;
                        int i5 = bd.a;
                        i2 = i5 != 0 ? -1 : AbstractC7773uF.a[AbstractC8195vw.C(i5)];
                        if (i2 != 1) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Abhi koi game nahi chal rahi. chess_start se shuru karo.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s2.put("_reason", "nothing_to_do");
                            }
                            return s2;
                        }
                        if (i2 == 2) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Game khatam ho chuki hai. Nayi game ke liye chess_start. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s3.put("_reason", "nothing_to_do");
                            }
                            return s3;
                        }
                        if (i2 == 3) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi Boss ki baari nahi hai (engine soch raha hai ya chal chuka). chess_status dekho.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s4.put("_reason", "needs_input");
                            }
                            return s4;
                        }
                        if (i2 == 4 || i2 == 5) {
                            AbstractC6998r82 abstractC6998r82 = bd.b;
                            if (abstractC6998r82 == null) {
                                abstractC6998r82 = C6499p82.a;
                            }
                            JSONObject s5 = AbstractC8195vw.s("success", "message", IZ2.k(abstractC6998r82), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s5.put("_reason", "needs_input");
                            }
                            return s5;
                        }
                        C0573Fm2 c0573Fm22 = C0573Fm2.a;
                        gf2.getClass();
                        StringBuilder sb = new StringBuilder();
                        C3778eH c3778eH = bd.d;
                        if (c3778eH != null) {
                            AbstractC1815Rl1.k("Boss ki chaal chal di: ", IZ2.g(c3778eH), ". ", sb);
                        }
                        C8765yD c8765yD = bd.l;
                        if (c8765yD != null) {
                            sb.append(IZ2.c(c8765yD));
                            sb.append(' ');
                        }
                        C3778eH c3778eH2 = bd.f;
                        if (c3778eH2 != null) {
                            AbstractC1815Rl1.k("Tumhari jawabi chaal (engine ne chuni, board pe chal di gayi hai): ", IZ2.g(c3778eH2), ". ", sb);
                        }
                        sb.append(IZ2.l(bd.i, bd.g, bd.h, bd.k, bd.j));
                        sb.append(' ');
                        C9015zD c9015zD = bd.m;
                        if (c9015zD != null) {
                            sb.append(IZ2.j(c9015zD.d, c9015zD.e));
                            sb.append(" Analysis chahiye to chess_analyze. ");
                        }
                        if (c9015zD == null && c8765yD == null) {
                            sb.append("JAWAB BAHUT CHHOTA rakho: bas apni chaal, ek chhoti line, 8-10 shabd (jaise 'maine ghoda f6 pe rakha'). Boss ki chaal mat dohrao, salah, taareef, taana ya sawaal mat jodo: wo agli chaal bolne ka intezaar kar rahe hain. Sirf check, checkmate ya mohra kaatne pe ek baat aur bol sakti ho. Ye niyam sirf chaal ke jawab ka hai: Boss kuch poochhen, samjhane ko kahen ya baat karna chahen to khul ke poora jawab do. ");
                        }
                        sb.append("Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                        String sb2 = sb.toString();
                        c9023zF.Q = c0573Fm22;
                        c9023zF.R = sb2;
                        c9023zF.S = gf2;
                        c9023zF.T = 1;
                        c9023zF.W = 3;
                        Object J = c.J(gf2.a, 1, c9023zF);
                        if (J == enumC7579tT) {
                            return enumC7579tT;
                        }
                        gf3 = gf2;
                        i3 = 1;
                        str = sb2;
                        obj2 = J;
                        c0573Fm2 = c0573Fm22;
                        if (i3 != 0) {
                        }
                        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                        gf3.getClass();
                        return C0573Fm2.c(c0573Fm2, z, str + " " + e(booleanValue2));
                    }
                    obj = c9023zF.R;
                    gf = (GF) c9023zF.Q;
                    LX2.c(obj2);
                }
                jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 == null) {
                    return jSONObject2;
                }
                gf.getClass();
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(e);
                C5520lE c5520lE = C5520lE.a;
                c9023zF.Q = gf;
                c9023zF.R = null;
                c9023zF.W = 2;
                obj2 = c5520lE.H(obj, c9023zF);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                gf2 = gf;
                BD bd2 = (BD) obj2;
                int i52 = bd2.a;
                if (i52 != 0) {
                }
                if (i2 != 1) {
                }
            }
        }
        c9023zF = new C9023zF(this, cs);
        Object obj22 = c9023zF.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9023zF.W;
        if (i != 0) {
        }
        jSONObject2 = (JSONObject) obj22;
        if (jSONObject2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(CS cs) {
        AF af;
        int i;
        int i2;
        if (cs instanceof AF) {
            af = (AF) cs;
            int i3 = af.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                af.S = i3 - Integer.MIN_VALUE;
                Object obj = af.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = af.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5520lE c5520lE = C5520lE.a;
                    af.S = 1;
                    obj = c5520lE.A(af);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                BD bd = (BD) obj;
                int i4 = bd.a;
                i2 = i4 != 0 ? -1 : AbstractC7773uF.a[AbstractC8195vw.C(i4)];
                if (i2 != 1) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Koi game nahi chal rahi.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s;
                    }
                    s.put("_reason", "nothing_to_do");
                    return s;
                }
                if (i2 == 2) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Game pehle hi khatam ho chuki.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s2;
                    }
                    s2.put("_reason", "nothing_to_do");
                    return s2;
                }
                String str = "";
                C9015zD c9015zD = bd.m;
                if (c9015zD != null) {
                    int i5 = c9015zD.e;
                    int i6 = c9015zD.d;
                    int i7 = i5 - i6;
                    String str2 = i7 >= 0 ? "+" : "";
                    StringBuilder p = AbstractC5894mj.p(i6, i5, "Boss ki rating ", " se ", " (");
                    p.append(str2);
                    p.append(i7);
                    p.append(").");
                    String sb = p.toString();
                    if (sb != null) {
                        str = sb;
                    }
                }
                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Boss ne resign kiya, tum jeet gayi. ", str, " Pyaar se lo, aur poochho analysis chahiye ya nayi game."), true);
            }
        }
        af = new AF(this, cs);
        Object obj2 = af.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = af.S;
        if (i != 0) {
        }
        BD bd2 = (BD) obj2;
        int i42 = bd2.a;
        if (i42 != 0) {
        }
        if (i2 != 1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125 A[EDGE_INSN: B:82:0x0125->B:83:0x0125 BREAK  A[LOOP:0: B:75:0x0112->B:81:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0135 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(JSONObject jSONObject, CS cs) {
        BF bf;
        int i;
        Integer num;
        Boolean valueOf;
        boolean z;
        C8782yH0 a;
        Integer num2;
        C4808iN1 c4808iN1;
        Object C;
        Boolean bool;
        Integer num3;
        boolean z2;
        C6633pg0 c6633pg0;
        ArrayList arrayList;
        Iterator it;
        if (cs instanceof BF) {
            bf = (BF) cs;
            int i2 = bf.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bf.V = i2 - Integer.MIN_VALUE;
                Object obj = bf.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = bf.V;
                if (i != 0) {
                    LX2.c(obj);
                    String lowerCase = AbstractC1564Pa2.s0(jSONObject.optString("mode", jSONObject.optString("rating_mode"))).toString().toLowerCase(Locale.ROOT);
                    Boolean bool2 = lowerCase.equals("auto") ? Boolean.TRUE : lowerCase.equals("manual") ? Boolean.FALSE : null;
                    if (jSONObject.has("rating")) {
                        Double d2 = new Double(jSONObject.optDouble("rating"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            num = new Integer((int) d2.doubleValue());
                            valueOf = !jSONObject.has("coach") ? Boolean.valueOf(jSONObject.optBoolean("coach")) : null;
                            z = false;
                            if (bool2 != null && num == null && valueOf == null) {
                                JSONObject s = AbstractC8195vw.s("success", "message", "Kya badalna hai: mode (auto/manual), rating (200-2000) ya coach (on/off)?", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s.put("_reason", "needs_input");
                                }
                                return s;
                            }
                            List list = AbstractC9032zH0.a;
                            a = AbstractC9032zH0.a(f());
                            if (!a.b) {
                                bool2 = null;
                            }
                            num2 = a.a ? num : null;
                            if (bool2 != null && num2 == null && valueOf == null) {
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "Boss ne rating ka number nahi bola, isliye kuch nahi badla. Unse poochho kitni rating chahiye (200 se 2000), khud mat chuno.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                                return s2;
                            }
                            c4808iN1 = C5520lE.i.b;
                            if (c4808iN1 != null && (c6633pg0 = C5520lE.j) != null) {
                                arrayList = c6633pg0.c;
                                if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        if (((C5256kA1) it.next()).e == c4808iN1.c) {
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            C5520lE c5520lE = C5520lE.a;
                            bf.Q = bool2;
                            bf.R = num2;
                            bf.S = z;
                            bf.V = 1;
                            C = c5520lE.C(bool2, num2, valueOf, bf);
                            if (C != enumC7579tT) {
                                return enumC7579tT;
                            }
                            bool = bool2;
                            num3 = num2;
                            obj = C;
                            z2 = z;
                        }
                    }
                    num = null;
                    if (!jSONObject.has("coach")) {
                    }
                    z = false;
                    if (bool2 != null) {
                    }
                    List list2 = AbstractC9032zH0.a;
                    a = AbstractC9032zH0.a(f());
                    if (!a.b) {
                    }
                    if (a.a) {
                    }
                    if (bool2 != null) {
                    }
                    c4808iN1 = C5520lE.i.b;
                    if (c4808iN1 != null) {
                        arrayList = c6633pg0.c;
                        if (arrayList instanceof Collection) {
                        }
                        it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    C5520lE c5520lE2 = C5520lE.a;
                    bf.Q = bool2;
                    bf.R = num2;
                    bf.S = z;
                    bf.V = 1;
                    C = c5520lE2.C(bool2, num2, valueOf, bf);
                    if (C != enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = bf.S;
                    num3 = bf.R;
                    bool = bf.Q;
                    LX2.c(obj);
                }
                C5770mE c5770mE = (C5770mE) obj;
                boolean z3 = c5770mE.c;
                List list3 = F40.k;
                int i3 = c5770mE.a;
                String i4 = !c5770mE.c ? AbstractC5894mj.i("AUTO (Boss ki rating ", i3, " pe)") : AbstractC4244g8.j("MANUAL ", PO2.a(!z3 ? i3 : c5770mE.d));
                String str = !c5770mE.e ? "ON" : "OFF";
                String str2 = (z2 || (bool == null && num3 == null)) ? "Abhi se laagu." : "Rating wala badlaav agli game se lagega (is game me Boss chal chuke hain).";
                StringBuilder o = AbstractC8195vw.o("Set: ", i4, ", coach ", str, ". ");
                o.append(str2);
                return AbstractC8195vw.s("success", "message", o.toString(), true);
            }
        }
        bf = new BF(this, cs);
        Object obj2 = bf.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = bf.V;
        if (i != 0) {
        }
        C5770mE c5770mE2 = (C5770mE) obj2;
        boolean z32 = c5770mE2.c;
        List list32 = F40.k;
        int i32 = c5770mE2.a;
        if (!c5770mE2.c) {
        }
        if (!c5770mE2.e) {
        }
        if (z2) {
        }
        StringBuilder o2 = AbstractC8195vw.o("Set: ", i4, ", coach ", str, ". ");
        o2.append(str2);
        return AbstractC8195vw.s("success", "message", o2.toString(), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x00c2, code lost:
    
        if (r2.equals("safed") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x00c9, code lost:
    
        if (r2.equals("kaala") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x00f8, code lost:
    
        r2 = new java.lang.Integer(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x00d2, code lost:
    
        if (r2.equals("black") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00db, code lost:
    
        if (r2.equals("kala") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x00e4, code lost:
    
        if (r2.equals("w") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00f3, code lost:
    
        if (r2.equals("b") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bb, code lost:
    
        if (r2.equals("white") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e7, code lost:
    
        r2 = new java.lang.Integer(0);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0257 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0284 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(JSONObject jSONObject, CS cs) {
        CF cf;
        int i;
        Integer num;
        String str;
        Integer num2;
        CD cd;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        String str6;
        String str7;
        String str8;
        Object q;
        GF gf;
        GF gf2;
        CD cd2;
        Object J;
        BD bd;
        CD cd3;
        C3778eH c3778eH;
        if (cs instanceof CF) {
            cf = (CF) cs;
            int i3 = cf.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cf.W = i3 - Integer.MIN_VALUE;
                Object obj = cf.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = cf.W;
                C8356wZ2 c8356wZ2 = c;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(jSONObject.optString("colour", jSONObject.optString("color"))).toString();
                    Locale locale = Locale.ROOT;
                    String lowerCase = obj2.toLowerCase(locale);
                    switch (lowerCase.hashCode()) {
                        case 98:
                            break;
                        case 119:
                            break;
                        case 3284299:
                            break;
                        case 93818879:
                            break;
                        case 101803136:
                            break;
                        case 109195895:
                            break;
                        case 113101865:
                            break;
                        default:
                            num = null;
                            break;
                    }
                    String lowerCase2 = AbstractC1564Pa2.s0(jSONObject.optString("rating_mode")).toString().toLowerCase(locale);
                    Boolean bool = lowerCase2.equals("auto") ? Boolean.TRUE : lowerCase2.equals("manual") ? Boolean.FALSE : null;
                    if (jSONObject.has("rating")) {
                        str = " hain, tum ";
                        Double d2 = new Double(jSONObject.optDouble("rating"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            num2 = new Integer((int) d2.doubleValue());
                            Boolean valueOf = !jSONObject.has("coach") ? Boolean.valueOf(jSONObject.optBoolean("coach")) : null;
                            List list = AbstractC9032zH0.a;
                            C8782yH0 a = AbstractC9032zH0.a(f());
                            Boolean bool2 = !a.b ? bool : null;
                            Integer num3 = a.a ? num2 : null;
                            int i4 = (!(num2 == null && num3 == null) && (bool == null || bool2 != null)) ? 0 : 1;
                            C5520lE c5520lE = C5520lE.a;
                            cd = (CD) C5520lE.e.N.getValue();
                            str2 = "kaala";
                            if (cd.b || AbstractC3830eU.b(cd.h)) {
                                str3 = "safed";
                            } else {
                                str3 = "safed";
                                if (cd.g.size() <= 2 && num3 == null && bool2 == null && num == null && C5520lE.B != 0 && System.currentTimeMillis() - C5520lE.B <= 90000) {
                                    C0261Cm2 c0261Cm2 = C0261Cm2.a;
                                    C0261Cm2.a(e);
                                    cf.Q = this;
                                    cf.R = cd;
                                    cf.W = 1;
                                    obj = c8356wZ2.J(this.a, 1, cf);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    gf2 = this;
                                    cd2 = cd;
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    int i5 = cd2.e;
                                    if (i5 != 0) {
                                    }
                                    int i6 = cd2.f;
                                    if (!cd2.p.c) {
                                    }
                                    String l = IZ2.l(cd2.j, cd2.h, cd2.i, i5, cd2.d);
                                    gf2.getClass();
                                    String e2 = e(booleanValue);
                                    StringBuilder q2 = AbstractC5894mj.q("Boss ne abhi khud board se nayi game lagayi hai, wahi chal rahi hai; doosri mat lagao. Boss ", i6, r14, str, " rating pe khel rahi ho (");
                                    AbstractC3637di0.o(q2, r6, "). ", l, " ");
                                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(q2, e2, "Boss jo chaal bole wahi chess_move me bhejo. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
                                }
                            }
                            String str9 = str;
                            cf.Q = this;
                            cf.T = i4;
                            cf.W = 2;
                            Integer num4 = num;
                            str4 = str9;
                            i2 = i4;
                            Boolean bool3 = bool2;
                            str5 = " rating pe khel rahi ho (";
                            str6 = "). ";
                            Boolean bool4 = valueOf;
                            str7 = "success";
                            str8 = "message";
                            q = c5520lE.q(num4, bool3, num3, bool4, false, cf);
                            if (q != enumC7579tT) {
                                return enumC7579tT;
                            }
                            gf = this;
                            BD bd2 = (BD) q;
                            gf.getClass();
                            C0261Cm2 c0261Cm22 = C0261Cm2.a;
                            C0261Cm2.a(e);
                            CD cd4 = (CD) C5520lE.e.N.getValue();
                            cf.Q = gf;
                            cf.R = bd2;
                            cf.S = cd4;
                            cf.T = i2;
                            cf.W = 3;
                            J = c8356wZ2.J(gf.a, 1, cf);
                            if (J != enumC7579tT) {
                            }
                        }
                    } else {
                        str = " hain, tum ";
                    }
                    num2 = null;
                    if (!jSONObject.has("coach")) {
                    }
                    List list2 = AbstractC9032zH0.a;
                    C8782yH0 a2 = AbstractC9032zH0.a(f());
                    if (!a2.b) {
                    }
                    if (a2.a) {
                    }
                    if (num2 == null) {
                    }
                    C5520lE c5520lE2 = C5520lE.a;
                    cd = (CD) C5520lE.e.N.getValue();
                    str2 = "kaala";
                    if (cd.b) {
                    }
                    str3 = "safed";
                    String str92 = str;
                    cf.Q = this;
                    cf.T = i4;
                    cf.W = 2;
                    Integer num42 = num;
                    str4 = str92;
                    i2 = i4;
                    Boolean bool32 = bool2;
                    str5 = " rating pe khel rahi ho (";
                    str6 = "). ";
                    Boolean bool42 = valueOf;
                    str7 = "success";
                    str8 = "message";
                    q = c5520lE2.q(num42, bool32, num3, bool42, false, cf);
                    if (q != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        cd2 = (CD) cf.R;
                        gf2 = cf.Q;
                        LX2.c(obj);
                        str = " hain, tum ";
                        str2 = "kaala";
                        str3 = "safed";
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        int i52 = cd2.e;
                        String str10 = i52 != 0 ? str3 : str2;
                        int i62 = cd2.f;
                        String str11 = !cd2.p.c ? "AUTO" : "MANUAL, Boss ne khud set ki";
                        String l2 = IZ2.l(cd2.j, cd2.h, cd2.i, i52, cd2.d);
                        gf2.getClass();
                        String e22 = e(booleanValue2);
                        StringBuilder q22 = AbstractC5894mj.q("Boss ne abhi khud board se nayi game lagayi hai, wahi chal rahi hai; doosri mat lagao. Boss ", i62, str10, str, " rating pe khel rahi ho (");
                        AbstractC3637di0.o(q22, str11, "). ", l2, " ");
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(q22, e22, "Boss jo chaal bole wahi chess_move me bhejo. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
                    }
                    if (i == 2) {
                        int i7 = cf.T;
                        gf = cf.Q;
                        LX2.c(obj);
                        str5 = " rating pe khel rahi ho (";
                        str6 = "). ";
                        str7 = "success";
                        str2 = "kaala";
                        str3 = "safed";
                        i2 = i7;
                        str8 = "message";
                        q = obj;
                        str4 = " hain, tum ";
                        BD bd22 = (BD) q;
                        gf.getClass();
                        C0261Cm2 c0261Cm222 = C0261Cm2.a;
                        C0261Cm2.a(e);
                        CD cd42 = (CD) C5520lE.e.N.getValue();
                        cf.Q = gf;
                        cf.R = bd22;
                        cf.S = cd42;
                        cf.T = i2;
                        cf.W = 3;
                        J = c8356wZ2.J(gf.a, 1, cf);
                        if (J != enumC7579tT) {
                            return enumC7579tT;
                        }
                        bd = bd22;
                        cd3 = cd42;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i8 = cf.T;
                        cd3 = cf.S;
                        BD bd3 = (BD) cf.R;
                        GF gf3 = cf.Q;
                        LX2.c(obj);
                        str5 = " rating pe khel rahi ho (";
                        str6 = "). ";
                        str2 = "kaala";
                        str3 = "safed";
                        i2 = i8;
                        str7 = "success";
                        str8 = "message";
                        J = obj;
                        str4 = " hain, tum ";
                        bd = bd3;
                        gf = gf3;
                    }
                }
                boolean booleanValue3 = ((Boolean) J).booleanValue();
                StringBuilder sb = new StringBuilder();
                int i9 = bd.k;
                sb.append(AT0.i("Nayi game shuru. Boss ", i9 != 0 ? str3 : str2, str4, (i9 ^ 1) != 0 ? str3 : str2, ". "));
                int i10 = cd3.f;
                C5770mE c5770mE = cd3.p;
                sb.append(AbstractC8195vw.i("Tum ", i10, str5, !c5770mE.c ? AbstractC4244g8.j("AUTO: Boss ki rating ", c5770mE.a) : "MANUAL", str6));
                if (i2 != 0) {
                    sb.append("Rating wahi rahi jo pehle se set thi: Boss ne koi number nahi bola. Rating khud KABHI mat chuno; Boss ko sach batao ki tum kis rating pe khel rahi ho, aur badalni ho to unse number poochho. ");
                }
                if (cd3.p.e) {
                    sb.append("Coach mode ON. ");
                }
                c3778eH = bd.f;
                if (c3778eH != null) {
                    AbstractC1815Rl1.k("Tumhari pehli chaal (engine ne chuni, board pe chal di): ", IZ2.g(c3778eH), ". ", sb);
                }
                sb.append(IZ2.l(bd.i, bd.g, bd.h, bd.k, bd.j));
                sb.append(' ');
                gf.getClass();
                sb.append(e(booleanValue3));
                sb.append("Boss jo chaal bole wahi chess_move me bhejo, apni chaal kabhi khud mat bolna.");
                return AbstractC8195vw.s(str7, str8, sb.toString(), true);
            }
        }
        cf = new CF(this, cs);
        Object obj3 = cf.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = cf.W;
        C8356wZ2 c8356wZ22 = c;
        if (i != 0) {
        }
        boolean booleanValue32 = ((Boolean) J).booleanValue();
        StringBuilder sb2 = new StringBuilder();
        int i92 = bd.k;
        sb2.append(AT0.i("Nayi game shuru. Boss ", i92 != 0 ? str3 : str2, str4, (i92 ^ 1) != 0 ? str3 : str2, ". "));
        int i102 = cd3.f;
        C5770mE c5770mE2 = cd3.p;
        sb2.append(AbstractC8195vw.i("Tum ", i102, str5, !c5770mE2.c ? AbstractC4244g8.j("AUTO: Boss ki rating ", c5770mE2.a) : "MANUAL", str6));
        if (i2 != 0) {
        }
        if (cd3.p.e) {
        }
        c3778eH = bd.f;
        if (c3778eH != null) {
        }
        sb2.append(IZ2.l(bd.i, bd.g, bd.h, bd.k, bd.j));
        sb2.append(' ');
        gf.getClass();
        sb2.append(e(booleanValue32));
        sb2.append("Boss jo chaal bole wahi chess_move me bhejo, apni chaal kabhi khud mat bolna.");
        return AbstractC8195vw.s(str7, str8, sb2.toString(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        DF df;
        int i;
        GF gf;
        JSONObject jSONObject;
        CD cd;
        C5770mE c5770mE;
        StringBuilder sb;
        boolean z;
        Object J;
        GF gf2;
        StringBuilder sb2;
        StringBuilder sb3;
        CD cd2;
        String str;
        if (cs instanceof DF) {
            df = (DF) cs;
            int i2 = df.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                df.X = i2 - Integer.MIN_VALUE;
                Object obj = df.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = df.X;
                if (i != 0) {
                    LX2.c(obj);
                    q13 q13Var = q13.V;
                    df.Q = this;
                    df.X = 1;
                    obj = q13Var.q(this.a, df);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    gf = this;
                } else if (i == 1) {
                    gf = (GF) df.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        gf2 = df.U;
                        sb2 = df.T;
                        sb3 = df.S;
                        c5770mE = df.R;
                        cd2 = (CD) df.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        gf2.getClass();
                        sb2.append(e(booleanValue));
                        cd = cd2;
                        sb = sb3;
                        int i3 = c5770mE.a;
                        if (c5770mE.c) {
                            str = "MANUAL " + c5770mE.d;
                        } else {
                            str = "AUTO";
                        }
                        String str2 = !c5770mE.e ? "ON" : "OFF";
                        StringBuilder h = AbstractC1815Rl1.h("Boss ki rating ", i3, " (");
                        AbstractC8195vw.t(c5770mE.b, " games). Level: ", str, ". Coach ", h);
                        h.append(str2);
                        h.append(". ");
                        sb.append(h.toString());
                        if (cd.b) {
                            C9015zD c9015zD = cd.o;
                            if (c9015zD != null) {
                                int i4 = c9015zD.e;
                                int i5 = c9015zD.d;
                                int i6 = i4 - i5;
                                String str3 = i6 >= 0 ? "+" : "";
                                StringBuilder p = AbstractC5894mj.p(i5, i4, "Boss ki rating ", " se ", " (");
                                p.append(str3);
                                p.append(i6);
                                p.append(").");
                                sb.append(AbstractC5894mj.n(new StringBuilder("Pichhli game: "), c9015zD.f, ", ", p.toString(), " "));
                            }
                            sb.append("Abhi koi game nahi chal rahi.");
                            AD ad = cd.s;
                            if (ad != null) {
                                AbstractC1815Rl1.k(" Lesson khula hai: ", ad.a.a, ".", sb);
                            }
                            return AbstractC8195vw.s("success", "message", sb.toString(), true);
                        }
                        int i7 = cd.e;
                        StringBuilder g = AbstractC8232w42.g("Boss ", i7 == 0 ? "safed" : "kaala", ", tum ");
                        g.append(cd.f);
                        g.append(" rating pe. Chaalein: ");
                        sb.append(g.toString());
                        ArrayList u0 = SK.u0(cd.g, 2, 2, true);
                        ArrayList arrayList = new ArrayList(UK.t(u0, 10));
                        Iterator it = u0.iterator();
                        int i8 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                TK.s();
                                throw null;
                            }
                            arrayList.add(i9 + ". " + SK.R((List) next, " ", null, null, C2908ao.r0, 30));
                            i8 = i9;
                        }
                        sb.append(arrayList.isEmpty() ? "abhi koi nahi" : SK.R(SK.m0(6, arrayList), " ", null, null, null, 62));
                        sb.append(". ");
                        sb.append(IZ2.l(cd.j, cd.h, cd.i, i7, cd.d));
                        sb.append(' ');
                        sb.append(IZ2.f(cd.c));
                        sb.append(" Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                        return AbstractC8195vw.s("success", "message", sb.toString(), true);
                    }
                    gf = (GF) df.Q;
                    LX2.c(obj);
                    cd = (CD) obj;
                    c5770mE = cd.p;
                    sb = new StringBuilder();
                    z = cd.b;
                    if (!z || cd.s != null) {
                        int i10 = !z ? 1 : 2;
                        df.Q = cd;
                        df.R = c5770mE;
                        df.S = sb;
                        df.T = sb;
                        df.U = gf;
                        df.X = 3;
                        J = c.J(gf.a, i10, df);
                        if (J != enumC7579tT) {
                            return enumC7579tT;
                        }
                        gf2 = gf;
                        sb2 = sb;
                        sb3 = sb2;
                        cd2 = cd;
                        obj = J;
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        gf2.getClass();
                        sb2.append(e(booleanValue2));
                        cd = cd2;
                        sb = sb3;
                    }
                    int i32 = c5770mE.a;
                    if (c5770mE.c) {
                    }
                    if (!c5770mE.e) {
                    }
                    StringBuilder h2 = AbstractC1815Rl1.h("Boss ki rating ", i32, " (");
                    AbstractC8195vw.t(c5770mE.b, " games). Level: ", str, ". Coach ", h2);
                    h2.append(str2);
                    h2.append(". ");
                    sb.append(h2.toString());
                    if (cd.b) {
                    }
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject == null) {
                    return jSONObject;
                }
                C5520lE c5520lE = C5520lE.a;
                df.Q = gf;
                df.X = 2;
                obj = c5520lE.D(df);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                cd = (CD) obj;
                c5770mE = cd.p;
                sb = new StringBuilder();
                z = cd.b;
                if (!z) {
                }
                if (!z) {
                }
                df.Q = cd;
                df.R = c5770mE;
                df.S = sb;
                df.T = sb;
                df.U = gf;
                df.X = 3;
                J = c.J(gf.a, i10, df);
                if (J != enumC7579tT) {
                }
            }
        }
        df = new DF(this, cs);
        Object obj2 = df.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = df.X;
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj2;
        if (jSONObject == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ca, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r8) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00cc A[EDGE_INSN: B:88:0x00cc->B:89:0x00cc BREAK  A[LOOP:0: B:15:0x008c->B:86:0x008c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(C4531hH c4531hH, String str, CS cs) {
        EF ef;
        int i;
        C4531hH c4531hH2;
        Object J;
        String str2;
        String c2;
        String str3;
        SZ2 sz2;
        String l;
        int[] iArr;
        Collection collection;
        String str4;
        int[] iArr2;
        Iterator it;
        if (cs instanceof EF) {
            ef = (EF) cs;
            int i2 = ef.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ef.U = i2 - Integer.MIN_VALUE;
                Object obj = ef.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ef.U;
                if (i != 0) {
                    LX2.c(obj);
                    c4531hH2 = c4531hH;
                    ef.Q = c4531hH2;
                    ef.R = str;
                    ef.U = 1;
                    J = c.J(this.a, 2, ef);
                    if (J == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = ef.R;
                    C4531hH c4531hH3 = ef.Q;
                    LX2.c(obj);
                    J = obj;
                    c4531hH2 = c4531hH3;
                }
                boolean booleanValue = ((Boolean) J).booleanValue();
                List list = C6782qH.a;
                C4029fH g = C6782qH.g(c4531hH2.a);
                List list2 = g.c;
                int indexOf = list2.indexOf(c4531hH2) + 1;
                C6909qm2 c6909qm2 = C6909qm2.a;
                c2 = C6909qm2.c("chessLessons", new C1727Qp1[0]);
                String str5 = c4531hH2.a;
                if (c2 != null && !AbstractC2396Xa2.p(c2)) {
                    C0893Io2 R = AbstractC1564Pa2.R(c2);
                    it = R.a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            break;
                        }
                        String str6 = (String) R.b.l(it.next());
                        int K = AbstractC1564Pa2.K(str6, '|', 0, false, 6);
                        if (K > 0 && TX2.b(AbstractC1564Pa2.s0(str6.substring(0, K)).toString(), str5)) {
                            str3 = AbstractC1564Pa2.s0(str6.substring(K + 1)).toString();
                        }
                    }
                }
                str3 = null;
                int size = list2.size();
                StringBuilder i3 = AbstractC1815Rl1.i(str2, " Lesson '");
                AbstractC6454oy.h(indexOf, g.a, "', step ", "/", i3);
                i3.append(size);
                i3.append(" (");
                i3.append(str5);
                i3.append("). ");
                StringBuilder sb = new StringBuilder(i3.toString());
                sb.append("Board pe position lag gayi. ");
                C4007fB1 g2 = AbstractC7582tT2.g(c4531hH2.b);
                sz2 = c4531hH2.c;
                if (sz2 instanceof C5782mH) {
                    String str7 = "mohra";
                    if (sz2 instanceof C5031jH) {
                        C5031jH c5031jH = (C5031jH) sz2;
                        int i4 = c5031jH.c;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((char) ((i4 & 7) + 97));
                        sb2.append((char) ((i4 >> 3) + 49));
                        String sb3 = sb2.toString();
                        if (g2 != null && (iArr2 = g2.a) != null) {
                            str7 = IZ2.i(iArr2[c5031jH.c] & 7);
                        }
                        l = AT0.i("Boss ko ", sb3, " wala ", str7, " koi bhi sahi ghar pe chalana hai.");
                    } else if (sz2 instanceof C5282kH) {
                        C5282kH c5282kH = (C5282kH) sz2;
                        if (g2 == null) {
                            collection = SK.q0(c5282kH.c);
                        } else {
                            Set set = c5282kH.c;
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                int i5 = g2.i((String) it2.next());
                                Integer valueOf = Integer.valueOf(i5);
                                if (i5 == 0) {
                                    valueOf = null;
                                }
                                if (valueOf != null) {
                                    int intValue = valueOf.intValue();
                                    List list3 = C6782qH.a;
                                    str4 = IZ2.g(C6782qH.c(g2, intValue));
                                } else {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    arrayList.add(str4);
                                }
                            }
                            collection = arrayList;
                        }
                        l = AbstractC1815Rl1.g("Sahi jawab (Boss ko mat batana, sirf ishaara dena): ", SK.R(collection, " ya ", null, null, null, 62), ".");
                    } else if (TX2.b(sz2, C4782iH.c)) {
                        l = "Boss ko aisi chaal chalni hai jisse kaale raja ko check lage.";
                    } else if (TX2.b(sz2, C4782iH.d)) {
                        l = "Boss ko ek chaal me checkmate karna hai (stalemate nahi).";
                    } else {
                        if (!(sz2 instanceof C5532lH)) {
                            throw new RuntimeException();
                        }
                        C5532lH c5532lH = (C5532lH) sz2;
                        int i6 = c5532lH.c;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append((char) ((i6 & 7) + 97));
                        sb4.append((char) ((i6 >> 3) + 49));
                        String sb5 = sb4.toString();
                        if (g2 != null && (iArr = g2.a) != null) {
                            str7 = IZ2.i(iArr[c5532lH.c] & 7);
                        }
                        l = AbstractC2628Zg2.l(sb5, " wala ", str7, " khatre me hai: Boss ko use aise ghar pe le jaana hai jahan koi use kaat na sake.");
                    }
                } else {
                    int i7 = ((C5782mH) sz2).c;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append((char) ((i7 & 7) + 97));
                    sb6.append((char) ((i7 >> 3) + 49));
                    l = AbstractC1815Rl1.g("Boss ko ", sb6.toString(), " ghar pe tap karna hai (ya uska naam bolna hai).");
                }
                AbstractC1815Rl1.k("KAAM (app check karega): ", l, " ", sb);
                if (str3 == null) {
                    AbstractC1815Rl1.k("Samjhane ke notes: ", str3, " ", sb);
                } else {
                    sb.append("(Lesson notes abhi nahi mile: kaam ko apne andaaz me simple samjhao.) ");
                }
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, !booleanValue ? "Board screen pe dikh raha hai. " : "Board dekhne ke liye menu me 'Chess with Maya' > Lessons. ", "Apne andaaz me 2-3 chhoti lines me samjhao, phir Boss se karne ko bolo. Jo wo bolein wo chess_lesson action=check answer me bhejo; sahi/galat khud mat decide karna."), true);
            }
        }
        ef = new EF(this, cs);
        Object obj2 = ef.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ef.U;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) J).booleanValue();
        List list4 = C6782qH.a;
        C4029fH g3 = C6782qH.g(c4531hH2.a);
        List list22 = g3.c;
        int indexOf2 = list22.indexOf(c4531hH2) + 1;
        C6909qm2 c6909qm22 = C6909qm2.a;
        c2 = C6909qm2.c("chessLessons", new C1727Qp1[0]);
        String str52 = c4531hH2.a;
        if (c2 != null) {
            C0893Io2 R2 = AbstractC1564Pa2.R(c2);
            it = R2.a.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
        }
        str3 = null;
        int size2 = list22.size();
        StringBuilder i32 = AbstractC1815Rl1.i(str2, " Lesson '");
        AbstractC6454oy.h(indexOf2, g3.a, "', step ", "/", i32);
        i32.append(size2);
        i32.append(" (");
        i32.append(str52);
        i32.append("). ");
        StringBuilder sb7 = new StringBuilder(i32.toString());
        sb7.append("Board pe position lag gayi. ");
        C4007fB1 g22 = AbstractC7582tT2.g(c4531hH2.b);
        sz2 = c4531hH2.c;
        if (sz2 instanceof C5782mH) {
        }
        AbstractC1815Rl1.k("KAAM (app check karega): ", l, " ", sb7);
        if (str3 == null) {
        }
        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb7, !booleanValue2 ? "Board screen pe dikh raha hai. " : "Board dekhne ke liye menu me 'Chess with Maya' > Lessons. ", "Apne andaaz me 2-3 chhoti lines me samjhao, phir Boss se karne ko bolo. Jo wo bolein wo chess_lesson action=check answer me bhejo; sahi/galat khud mat decide karna."), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        FF ff;
        int i;
        int i2;
        String str;
        if (cs instanceof FF) {
            ff = (FF) cs;
            int i3 = ff.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ff.S = i3 - Integer.MIN_VALUE;
                Object obj = ff.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ff.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5520lE c5520lE = C5520lE.a;
                    ff.S = 1;
                    obj = c5520lE.F(ff);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                int i4 = ((BD) obj).a;
                i2 = i4 != 0 ? -1 : AbstractC7773uF.a[AbstractC8195vw.C(i4)];
                if (i2 != 1) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Koi game nahi chal rahi.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s;
                    }
                    s.put("_reason", "nothing_to_do");
                    return s;
                }
                if (i2 == 2) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Game khatam ho chuki, ab chaal wapas nahi hogi (rating lag chuki). Nayi game kar lo.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s2;
                    }
                    s2.put("_reason", "nothing_to_do");
                    return s2;
                }
                if (i2 == 5) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Wapas lene ko Boss ki koi chaal hi nahi hai.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s3;
                    }
                    s3.put("_reason", "nothing_to_do");
                    return s3;
                }
                if (i2 == 6) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Rating wali game me chaal wapas nahi hoti: jo chal di so chal di. Chaal wapas sirf coach mode me hoti hai (chess_set_level coach=true), jo seekhne ke liye hai.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s4;
                    }
                    s4.put("_reason", "nothing_to_do");
                    return s4;
                }
                CD cd = (CD) C5520lE.e.N.getValue();
                C5256kA1 c5256kA1 = (C5256kA1) SK.T(cd.g);
                if (c5256kA1 == null || (str = c5256kA1.b) == null) {
                    str = "kuch nahi (shuruaat)";
                }
                return AbstractC8195vw.s("success", "message", AT0.i("Boss ki pichhli chaal (aur tumhari jawabi chaal) wapas le li. Board pe aakhri chaal ab: ", str, ". ", IZ2.l(cd.j, cd.h, cd.i, cd.e, cd.d), " Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
            }
        }
        ff = new FF(this, cs);
        Object obj2 = ff.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ff.S;
        if (i != 0) {
        }
        int i42 = ((BD) obj2).a;
        if (i42 != 0) {
        }
        if (i2 != 1) {
        }
    }
}
