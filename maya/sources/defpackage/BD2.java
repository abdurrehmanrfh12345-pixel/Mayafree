package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BD2 {
    public static final Set b = AbstractC7835uU1.h(ED2.U, ED2.V, ED2.W, ED2.X, ED2.Y);
    public static final SimpleDateFormat c = new SimpleDateFormat("EEE HH:mm", Locale.US);
    public final Context a;

    public BD2(Context context) {
        this.a = context;
    }

    public static String b(C3731e50 c3731e50) {
        String format = c.format(new Date(c3731e50.b));
        EnumC2447Xn1 enumC2447Xn1 = c3731e50.h;
        String g = enumC2447Xn1 != null ? AbstractC1815Rl1.g(" [", enumC2447Xn1.name().toLowerCase(Locale.ROOT), "]") : null;
        if (g == null) {
            g = "";
        }
        String str = c3731e50.g.h;
        String concat = str != null ? " in ".concat(str) : null;
        return AbstractC5894mj.k(c3731e50.d, g, concat != null ? concat : "", AbstractC1815Rl1.i(format, " "));
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C9114zb2 c9114zb2, C4526hF2 c4526hF2, CD2 cd2, String str, List list, CS cs) {
        C9018zD2 c9018zD2;
        int i;
        ED2 ed2;
        List list2;
        String str2;
        Object obj;
        Object q;
        Throwable th;
        String obj2;
        String str3;
        FD2 fd2;
        String str4;
        Object rk1;
        C4526hF2 c4526hF22 = c4526hF2;
        if (cs instanceof C9018zD2) {
            c9018zD2 = (C9018zD2) cs;
            int i2 = c9018zD2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9018zD2.U = i2 - Integer.MIN_VALUE;
                Object obj3 = c9018zD2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9018zD2.U;
                if (i != 0) {
                    LX2.c(obj3);
                    ed2 = cd2.a;
                    try {
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        String c2 = C6909qm2.c("wikiSystem", new C1727Qp1("maxChars", "2400"));
                        String J = c4526hF22.J(ed2);
                        List list3 = cd2.b;
                        ArrayList arrayList = new ArrayList(UK.t(list3, 10));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(b((C3731e50) it.next()));
                        }
                        if (b.contains(ed2)) {
                            str2 = str;
                            list2 = list;
                        } else {
                            list2 = H30.N;
                            str2 = str;
                        }
                        String e = RT2.e(ed2, str2, J, arrayList, list2);
                        if (c2 != null && e != null) {
                            c9018zD2.Q = c4526hF22;
                            c9018zD2.R = ed2;
                            c9018zD2.U = 1;
                            q = C9114zb2.q(c9114zb2, c2, e, c9018zD2);
                            if (q == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        obj = null;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = new RK1(th);
                        if (obj instanceof RK1) {
                        }
                        String str5 = (String) obj;
                        if (str5 != null) {
                        }
                        if (obj2 == null) {
                        }
                        boolean z = false;
                        if (obj2.length() == 0) {
                        }
                        if (!(!AbstractC2396Xa2.p(fd2.b))) {
                        }
                    }
                    if (obj instanceof RK1) {
                        obj = null;
                    }
                    String str52 = (String) obj;
                    obj2 = str52 != null ? AbstractC1564Pa2.s0(str52).toString() : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    boolean z2 = false;
                    if (obj2.length() == 0) {
                        fd2 = new FD2("", "");
                    } else {
                        String d = RT2.d(obj2);
                        C3577dT0 a = YV2.a(Pattern.compile("(?im)^\\s*summary\\s*[:\\-]\\s*(.+)$").matcher(d), 0, d);
                        if (a != null) {
                            str3 = AbstractC1564Pa2.s0((String) ((C3076bT0) a.a()).get(1)).toString();
                            C9204zy0 b2 = a.b();
                            d = AbstractC1564Pa2.s0(AbstractC1564Pa2.Y(b2.N, d, b2.O + 1).toString()).toString();
                        } else {
                            str3 = "";
                        }
                        String obj4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("---", d)).toString();
                        List S = AbstractC1564Pa2.S(obj4);
                        String str6 = (String) SK.M(S);
                        String obj5 = str6 != null ? AbstractC1564Pa2.s0(str6).toString() : null;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        if (obj5.length() < 80 && AbstractC2396Xa2.m(obj5, ":", false) && !AbstractC2396Xa2.u(obj5, "#", false) && !AbstractC2396Xa2.u(obj5, "-", false) && !AbstractC2396Xa2.u(obj5, "*", false)) {
                            obj4 = AbstractC1564Pa2.s0(SK.R(SK.F(S, 1), "\n", null, null, null, 62)).toString();
                        }
                        String obj6 = AbstractC1564Pa2.s0(RT2.d(obj4)).toString();
                        if (str3.length() == 0) {
                            C0893Io2 R = AbstractC1564Pa2.R(obj6);
                            Iterator it2 = R.a.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    str4 = null;
                                    break;
                                }
                                str4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0((String) R.b.l(it2.next())).toString(), '#', '-', '*', '>')).toString();
                                if (str4.length() > 12) {
                                    break;
                                }
                            }
                            str3 = str4 != null ? str4 : "";
                        }
                        fd2 = new FD2(AbstractC1564Pa2.p0(110, AbstractC1564Pa2.s0(AbstractC1564Pa2.X("-", AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(str3.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString()), AbstractC1564Pa2.s0(AbstractC1564Pa2.p0(2400, obj6)).toString());
                    }
                    if (!(!AbstractC2396Xa2.p(fd2.b))) {
                        File file = W5.a;
                        AbstractC8195vw.v("WIKI ", ed2.N, " — no usable answer, keeping previous page");
                        return Boolean.FALSE;
                    }
                    String str7 = fd2.b;
                    String str8 = fd2.a;
                    synchronized (c4526hF22.Q) {
                        if (!AbstractC2396Xa2.p(str7)) {
                            try {
                                if (!((File) c4526hF22.O).exists()) {
                                    ((File) c4526hF22.O).mkdirs();
                                }
                                File file2 = new File((File) c4526hF22.O, ed2.a() + ".tmp");
                                AbstractC1250Ma0.o(file2, str7);
                                File file3 = new File((File) c4526hF22.O, ed2.a());
                                if (!file2.renameTo(file3)) {
                                    AbstractC1250Ma0.o(file3, str7);
                                    file2.delete();
                                }
                                JSONObject K = c4526hF22.K();
                                K.put(ed2.N, new JSONObject().put("s", AbstractC1564Pa2.p0(110, AbstractC1564Pa2.s0(AbstractC1564Pa2.X("-", AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(str8.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString())).put("at", System.currentTimeMillis()));
                                AbstractC1250Ma0.o((File) c4526hF22.P, K.toString());
                                rk1 = Boolean.TRUE;
                            } catch (Throwable th3) {
                                rk1 = new RK1(th3);
                            }
                            Throwable a2 = SK1.a(rk1);
                            if (a2 != null) {
                                a2.getMessage();
                                rk1 = Boolean.FALSE;
                            }
                            z2 = ((Boolean) rk1).booleanValue();
                        }
                    }
                    return Boolean.valueOf(z2);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ED2 ed22 = c9018zD2.R;
                C4526hF2 c4526hF23 = c9018zD2.Q;
                try {
                    LX2.c(obj3);
                    q = obj3;
                    ed2 = ed22;
                    c4526hF22 = c4526hF23;
                } catch (Throwable th4) {
                    th = th4;
                    ed2 = ed22;
                    c4526hF22 = c4526hF23;
                    obj = new RK1(th);
                    if (obj instanceof RK1) {
                    }
                    String str522 = (String) obj;
                    if (str522 != null) {
                    }
                    if (obj2 == null) {
                    }
                    boolean z22 = false;
                    if (obj2.length() == 0) {
                    }
                    if (!(!AbstractC2396Xa2.p(fd2.b))) {
                    }
                }
                obj = (String) q;
                if (obj instanceof RK1) {
                }
                String str5222 = (String) obj;
                if (str5222 != null) {
                }
                if (obj2 == null) {
                }
                boolean z222 = false;
                if (obj2.length() == 0) {
                }
                if (!(!AbstractC2396Xa2.p(fd2.b))) {
                }
            }
        }
        c9018zD2 = new C9018zD2(this, cs);
        Object obj32 = c9018zD2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9018zD2.U;
        if (i != 0) {
        }
        obj = (String) q;
        if (obj instanceof RK1) {
        }
        String str52222 = (String) obj;
        if (str52222 != null) {
        }
        if (obj2 == null) {
        }
        boolean z2222 = false;
        if (obj2.length() == 0) {
        }
        if (!(!AbstractC2396Xa2.p(fd2.b))) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|(1:(1:(1:(1:(5:12|13|(1:15)(1:69)|16|(2:18|(1:20)(5:22|13|(0)(0)|16|(6:23|(1:25)(9:34|(2:37|35)|38|39|(6:42|(3:50|(3:53|(1:60)|51)|62)(1:46)|47|48|49|40)|63|64|(2:67|65)|68)|26|(2:30|31)|28|29)(0)))(0))(2:70|71))(18:72|73|74|75|76|(1:78)|79|(1:81)|82|83|84|(2:87|85)|88|89|(1:91)|92|16|(0)(0)))(9:99|100|101|102|103|104|(1:106)|107|(2:109|110)(3:111|112|(1:114)(16:115|75|76|(0)|79|(0)|82|83|84|(1:85)|88|89|(0)|92|16|(0)(0)))))(1:122))(2:134|(2:136|137)(7:138|139|140|141|(1:143)|144|(2:146|147)(6:148|105|168|(1:170)(4:182|(10:185|(4:188|(2:190|191)(1:193)|192|186)|194|195|(1:197)(1:207)|198|(1:200)(1:206)|(2:202|203)(1:205)|204|183)|208|209)|171|(2:173|174)(2:175|(2:177|(1:179)(1:180))(6:181|124|125|126|127|(1:129)(7:130|102|103|104|(0)|107|(0)(0)))))))|123|124|125|126|127|(0)(0)))|217|6|(0)(0)|123|124|125|126|127|(0)(0)|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:72|(3:73|74|75)|76|(1:78)|79|(1:81)|82|83|84|(2:87|85)|88|89|(1:91)|92|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0229, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0226, code lost:
    
        r9 = r24;
        r2 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02d8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02d9, code lost:
    
        r12 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0218 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cc A[Catch: all -> 0x02d8, LOOP:4: B:85:0x02c6->B:87:0x02cc, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x02d8, blocks: (B:84:0x029a, B:85:0x02c6, B:87:0x02cc), top: B:83:0x029a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e4  */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [m50] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r12v17, types: [RK1] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v44, types: [H30] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x033d -> B:13:0x0342). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        AD2 ad2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C5735m50 E;
        C4526hF2 n;
        Object rk1;
        List list;
        HashSet hashSet;
        List list2;
        BD2 bd2;
        BD2 bd22;
        C5735m50 c5735m50;
        List list3;
        List list4;
        IW1 d;
        C4526hF2 c4526hF2;
        List list5;
        Object rk12;
        C5735m50 c5735m502;
        List list6;
        C9114zb2 c9114zb2;
        List list7;
        C4526hF2 c4526hF22;
        C9114zb2 c9114zb22;
        BD2 bd23;
        Object rk13;
        CharSequence charSequence;
        boolean z;
        H30 h30;
        C9114zb2 c9114zb23;
        List list8;
        BD2 bd24;
        Iterator it;
        String str;
        ?? r11;
        ArrayList arrayList;
        int i2;
        List list9;
        C4526hF2 c4526hF23;
        Iterator it2;
        ?? arrayList2;
        if (cs instanceof AD2) {
            ad2 = (AD2) cs;
            int i3 = ad2.e0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ad2.e0 = i3 - Integer.MIN_VALUE;
                obj = ad2.c0;
                enumC7579tT = EnumC7579tT.N;
                i = ad2.e0;
                if (i != 0) {
                    LX2.c(obj);
                    if (!((SharedPreferences) C4804iM1.S.H(this.a).O).getBoolean("enabled", true)) {
                        return new C8768yD2(0, 0, 0, "episodic logging off");
                    }
                    E = C5735m50.h.E(this.a);
                    n = C4526hF2.W.n(this.a);
                    try {
                        rk1 = XT1.m(XT1.l(XT1.f(new C6390oi(E.i(), 1), C4718i10.e0), 600));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = H30.N;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    list = (List) rk1;
                    if (list.isEmpty()) {
                        return new C8768yD2(0, 0, 0, "nothing new");
                    }
                    synchronized (n.Q) {
                        try {
                            C2980b50 c2980b50 = ED2.a0;
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = c2980b50.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                if (new File((File) n.O, ((ED2) next).a()).exists()) {
                                    arrayList3.add(next);
                                }
                            }
                            hashSet = new HashSet();
                            Iterator it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                hashSet.add(((ED2) it4.next()).N);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (list.isEmpty()) {
                        list2 = H30.N;
                    } else {
                        C2980b50 c2980b502 = ED2.a0;
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it5 = c2980b502.iterator();
                        while (it5.hasNext()) {
                            ED2 ed2 = (ED2) it5.next();
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj3 : list) {
                                if (ed2.b((C3731e50) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            CD2 cd2 = arrayList5.size() >= (hashSet.contains(ed2.N) ? 5 : 2) ? new CD2(ed2, arrayList5) : null;
                            if (cd2 != null) {
                                arrayList4.add(cd2);
                            }
                        }
                        list2 = arrayList4;
                    }
                    if (list2.isEmpty()) {
                        return new C8768yD2(0, 0, 0, "below evidence threshold");
                    }
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    if (C6909qm2.a()) {
                        bd2 = this;
                        c5735m50 = E;
                        list3 = list;
                        C4526hF2 c4526hF24 = n;
                        list4 = list2;
                        d = IW1.g.d(bd2.a);
                        ArrayList e = d.e();
                        ad2.Q = bd2;
                        ad2.R = c5735m50;
                        ad2.S = c4526hF24;
                        ad2.T = list3;
                        ad2.U = list4;
                        ad2.V = d;
                        ad2.W = e;
                        ad2.e0 = 2;
                        obj = AbstractC7070rQ2.i(d.f, ad2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4526hF2 = c4526hF24;
                        list5 = e;
                        rk12 = ((V41) obj).a;
                        c5735m502 = c5735m50;
                        List list10 = list4;
                        IW1 iw1 = d;
                        list6 = list10;
                        if (rk12 instanceof RK1) {
                        }
                        c9114zb2 = new C9114zb2((String) rk12, list5);
                        if (c9114zb2.l()) {
                        }
                    } else {
                        C4536hI0 r = C4536hI0.w.r(this.a);
                        ad2.Q = this;
                        ad2.R = E;
                        ad2.S = n;
                        ad2.T = list;
                        ad2.U = list2;
                        ad2.e0 = 1;
                        if (r.n(ad2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bd22 = this;
                    }
                } else if (i == 1) {
                    list2 = ad2.U;
                    list = ad2.T;
                    n = ad2.S;
                    E = ad2.R;
                    bd22 = ad2.Q;
                    LX2.c(obj);
                } else if (i == 2) {
                    list5 = (List) ad2.W;
                    d = (IW1) ad2.V;
                    list4 = ad2.U;
                    list3 = ad2.T;
                    c4526hF2 = ad2.S;
                    c5735m50 = ad2.R;
                    bd2 = ad2.Q;
                    try {
                        LX2.c(obj);
                        rk12 = ((V41) obj).a;
                    } catch (Throwable th3) {
                        th = th3;
                        rk12 = new RK1(th);
                        c5735m502 = c5735m50;
                        List list102 = list4;
                        IW1 iw12 = d;
                        list6 = list102;
                        if (rk12 instanceof RK1) {
                        }
                        c9114zb2 = new C9114zb2((String) rk12, list5);
                        if (c9114zb2.l()) {
                        }
                    }
                    c5735m502 = c5735m50;
                    List list1022 = list4;
                    IW1 iw122 = d;
                    list6 = list1022;
                    if (rk12 instanceof RK1) {
                        rk12 = "";
                    }
                    c9114zb2 = new C9114zb2((String) rk12, list5);
                    if (c9114zb2.l()) {
                        return new C8768yD2(list6.size(), 0, 0, "no provider configured");
                    }
                    try {
                        ad2.Q = bd2;
                        ad2.R = c5735m502;
                        ad2.S = c4526hF2;
                        ad2.T = list3;
                        ad2.U = list6;
                        ad2.V = c9114zb2;
                        ad2.W = null;
                        ad2.e0 = 3;
                        obj = AbstractC7070rQ2.i(iw122.f, ad2);
                    } catch (Throwable th4) {
                        th = th4;
                        list7 = list3;
                        c4526hF22 = c4526hF2;
                        c9114zb22 = c9114zb2;
                        bd23 = bd2;
                        rk13 = new RK1(th);
                        if (rk13 instanceof RK1) {
                        }
                        charSequence = (CharSequence) rk13;
                        if (AbstractC2396Xa2.p(charSequence)) {
                        }
                        String str2 = (String) charSequence;
                        bd23.getClass();
                        List l0 = SK.l0(SK.k0(Z71.r.l(bd23.a).v(), new Z52(22)), 60);
                        ?? rk14 = new ArrayList(UK.t(l0, 10));
                        it2 = l0.iterator();
                        while (it2.hasNext()) {
                        }
                        H30 h302 = H30.N;
                        z = rk14 instanceof RK1;
                        H30 h303 = rk14;
                        if (z) {
                        }
                        h30 = h303;
                        ArrayList arrayList6 = new ArrayList();
                        c9114zb23 = c9114zb22;
                        list8 = list6;
                        bd24 = bd23;
                        it = list6.iterator();
                        str = str2;
                        r11 = c5735m502;
                        arrayList = arrayList6;
                        i2 = 0;
                        C4526hF2 c4526hF25 = c4526hF22;
                        list9 = list7;
                        c4526hF23 = c4526hF25;
                        if (!it.hasNext()) {
                        }
                    }
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    list7 = list3;
                    c4526hF22 = c4526hF2;
                    c9114zb22 = c9114zb2;
                    bd23 = bd2;
                    rk13 = ((V41) obj).h;
                    if (rk13 instanceof RK1) {
                    }
                    charSequence = (CharSequence) rk13;
                    if (AbstractC2396Xa2.p(charSequence)) {
                    }
                    String str22 = (String) charSequence;
                    bd23.getClass();
                    List l02 = SK.l0(SK.k0(Z71.r.l(bd23.a).v(), new Z52(22)), 60);
                    ?? rk142 = new ArrayList(UK.t(l02, 10));
                    it2 = l02.iterator();
                    while (it2.hasNext()) {
                    }
                    H30 h3022 = H30.N;
                    z = rk142 instanceof RK1;
                    H30 h3032 = rk142;
                    if (z) {
                    }
                    h30 = h3032;
                    ArrayList arrayList62 = new ArrayList();
                    c9114zb23 = c9114zb22;
                    list8 = list6;
                    bd24 = bd23;
                    it = list6.iterator();
                    str = str22;
                    r11 = c5735m502;
                    arrayList = arrayList62;
                    i2 = 0;
                    C4526hF2 c4526hF252 = c4526hF22;
                    list9 = list7;
                    c4526hF23 = c4526hF252;
                    if (!it.hasNext()) {
                    }
                } else if (i == 3) {
                    c9114zb22 = (C9114zb2) ad2.V;
                    list6 = ad2.U;
                    list7 = ad2.T;
                    c4526hF22 = ad2.S;
                    c5735m502 = ad2.R;
                    bd23 = ad2.Q;
                    try {
                        LX2.c(obj);
                        rk13 = ((V41) obj).h;
                    } catch (Throwable th5) {
                        th = th5;
                        rk13 = new RK1(th);
                        if (rk13 instanceof RK1) {
                        }
                        charSequence = (CharSequence) rk13;
                        if (AbstractC2396Xa2.p(charSequence)) {
                        }
                        String str222 = (String) charSequence;
                        bd23.getClass();
                        List l022 = SK.l0(SK.k0(Z71.r.l(bd23.a).v(), new Z52(22)), 60);
                        ?? rk1422 = new ArrayList(UK.t(l022, 10));
                        it2 = l022.iterator();
                        while (it2.hasNext()) {
                        }
                        H30 h30222 = H30.N;
                        z = rk1422 instanceof RK1;
                        H30 h30322 = rk1422;
                        if (z) {
                        }
                        h30 = h30322;
                        ArrayList arrayList622 = new ArrayList();
                        c9114zb23 = c9114zb22;
                        list8 = list6;
                        bd24 = bd23;
                        it = list6.iterator();
                        str = str222;
                        r11 = c5735m502;
                        arrayList = arrayList622;
                        i2 = 0;
                        C4526hF2 c4526hF2522 = c4526hF22;
                        list9 = list7;
                        c4526hF23 = c4526hF2522;
                        if (!it.hasNext()) {
                        }
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = "";
                    }
                    charSequence = (CharSequence) rk13;
                    if (AbstractC2396Xa2.p(charSequence)) {
                        charSequence = "Boss";
                    }
                    String str2222 = (String) charSequence;
                    bd23.getClass();
                    List l0222 = SK.l0(SK.k0(Z71.r.l(bd23.a).v(), new Z52(22)), 60);
                    ?? rk14222 = new ArrayList(UK.t(l0222, 10));
                    it2 = l0222.iterator();
                    while (it2.hasNext()) {
                        rk14222.add(((O71) it2.next()).b);
                    }
                    H30 h302222 = H30.N;
                    z = rk14222 instanceof RK1;
                    H30 h303222 = rk14222;
                    if (z) {
                        h303222 = h302222;
                    }
                    h30 = h303222;
                    ArrayList arrayList6222 = new ArrayList();
                    c9114zb23 = c9114zb22;
                    list8 = list6;
                    bd24 = bd23;
                    it = list6.iterator();
                    str = str2222;
                    r11 = c5735m502;
                    arrayList = arrayList6222;
                    i2 = 0;
                    C4526hF2 c4526hF25222 = c4526hF22;
                    list9 = list7;
                    c4526hF23 = c4526hF25222;
                    if (!it.hasNext()) {
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = ad2.b0;
                    CD2 cd22 = ad2.a0;
                    it = ad2.Z;
                    arrayList = ad2.Y;
                    h30 = ad2.X;
                    str = (String) ad2.W;
                    c9114zb23 = (C9114zb2) ad2.V;
                    list8 = ad2.U;
                    list9 = ad2.T;
                    c4526hF23 = ad2.S;
                    C5735m50 c5735m503 = ad2.R;
                    bd24 = ad2.Q;
                    LX2.c(obj);
                    C5735m50 c5735m504 = c5735m503;
                    if (((Boolean) obj).booleanValue()) {
                        i2 = i4;
                        r11 = c5735m504;
                    } else {
                        i2 = i4 + 1;
                        arrayList.add(cd22);
                        r11 = c5735m504;
                    }
                    if (!it.hasNext()) {
                        cd22 = (CD2) it.next();
                        ad2.Q = bd24;
                        ad2.R = r11;
                        ad2.S = c4526hF23;
                        ad2.T = list9;
                        ad2.U = list8;
                        ad2.V = c9114zb23;
                        ad2.W = str;
                        ad2.X = h30;
                        ad2.Y = arrayList;
                        ad2.Z = it;
                        ad2.a0 = cd22;
                        ad2.b0 = i2;
                        ad2.e0 = 4;
                        Object a = bd24.a(c9114zb23, c4526hF23, cd22, str, h30, ad2);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4 = i2;
                        obj = a;
                        c5735m504 = r11;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        if (!it.hasNext()) {
                            if (arrayList.isEmpty()) {
                                arrayList2 = H30.N;
                            } else {
                                HashSet hashSet2 = new HashSet();
                                Iterator it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    hashSet2.add(((CD2) it6.next()).a);
                                }
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj4 : list9) {
                                    C3731e50 c3731e50 = (C3731e50) obj4;
                                    C2980b50 c2980b503 = ED2.a0;
                                    if (!(c2980b503 instanceof Collection) || !c2980b503.isEmpty()) {
                                        Iterator it7 = c2980b503.iterator();
                                        while (it7.hasNext()) {
                                            ED2 ed22 = (ED2) it7.next();
                                            if (!ed22.b(c3731e50) || hashSet2.contains(ed22)) {
                                            }
                                        }
                                    }
                                    arrayList7.add(obj4);
                                }
                                arrayList2 = new ArrayList(UK.t(arrayList7, 10));
                                Iterator it8 = arrayList7.iterator();
                                while (it8.hasNext()) {
                                    arrayList2.add(Long.valueOf(((C3731e50) it8.next()).a));
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                try {
                                    r11.f(arrayList2);
                                } catch (Throwable unused) {
                                }
                            }
                            File file = W5.a;
                            int size = list8.size();
                            int size2 = arrayList2.size();
                            StringBuilder p = AbstractC5894mj.p(i2, size, "WIKI compiled ", "/", " pages, consumed ");
                            p.append(size2);
                            p.append(" episodes");
                            W5.c(p.toString());
                            return new C8768yD2(list8.size(), i2, arrayList2.size(), null);
                        }
                    }
                }
                bd2 = bd22;
                c5735m50 = E;
                list3 = list;
                C4526hF2 c4526hF242 = n;
                list4 = list2;
                d = IW1.g.d(bd2.a);
                ArrayList e2 = d.e();
                ad2.Q = bd2;
                ad2.R = c5735m50;
                ad2.S = c4526hF242;
                ad2.T = list3;
                ad2.U = list4;
                ad2.V = d;
                ad2.W = e2;
                ad2.e0 = 2;
                obj = AbstractC7070rQ2.i(d.f, ad2);
                if (obj == enumC7579tT) {
                }
            }
        }
        ad2 = new AD2(this, cs);
        obj = ad2.c0;
        enumC7579tT = EnumC7579tT.N;
        i = ad2.e0;
        if (i != 0) {
        }
        bd2 = bd22;
        c5735m50 = E;
        list3 = list;
        C4526hF2 c4526hF2422 = n;
        list4 = list2;
        d = IW1.g.d(bd2.a);
        ArrayList e22 = d.e();
        ad2.Q = bd2;
        ad2.R = c5735m50;
        ad2.S = c4526hF2422;
        ad2.T = list3;
        ad2.U = list4;
        ad2.V = d;
        ad2.W = e22;
        ad2.e0 = 2;
        obj = AbstractC7070rQ2.i(d.f, ad2);
        if (obj == enumC7579tT) {
        }
    }
}
