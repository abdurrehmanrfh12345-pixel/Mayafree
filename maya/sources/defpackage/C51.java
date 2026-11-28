package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class C51 implements InterfaceC6659pm2 {
    public static final List e = TK.m("page", "section", "screen", "setting", "name");
    public static final List f = TK.m("on", "enabled", "state");
    public static final Set g = AbstractC7835uU1.h("maya", "default", "reset", "wapas maya", "original", "purana naam");
    public static final Map h = CP0.f(new C1727Qp1("hinglish", TK.m("hinglish", "hindi english", "mix")), new C1727Qp1("hi", TK.m("hindi", "shuddh hindi")), new C1727Qp1("en", TK.m("english", "angrezi", "angreji")), new C1727Qp1("bn", TK.m("bangla", "bengali", "bangali")), new C1727Qp1("bn_bd", TK.m("bangladesh", "bangladeshi bangla")), new C1727Qp1("raj", TK.m("marwadi", "marwari", "rajasthani")), new C1727Qp1("bgc", TK.m("haryanvi", "hariyanvi")), new C1727Qp1("bho", Collections.singletonList("bhojpuri")), new C1727Qp1("ur", Collections.singletonList("urdu")), new C1727Qp1("fa", TK.m("farsi", "persian", "irani")), new C1727Qp1("fa_af", TK.m("dari", "afghani")), new C1727Qp1("pa", TK.m("punjabi", "panjabi")), new C1727Qp1("as", TK.m("assamese", "asamiya")), new C1727Qp1("ne", Collections.singletonList("nepali")), new C1727Qp1("or", TK.m("odia", "oriya")));
    public static final Map i = CP0.f(new C1727Qp1("clay_navy", TK.m("dark", "dark mode", "kaala", "andhera")), new C1727Qp1("clay_day", TK.m("light", "light mode", "safed", "white", "default")));
    public static final Map j = CP0.f(new C1727Qp1("compact", TK.m("chhota", "small", "chota")), new C1727Qp1("normal", TK.m("normal", "default", "medium")), new C1727Qp1("large", TK.m("bada", "big", "large")), new C1727Qp1("larger", TK.m("aur bada", "bahut bada", "extra large", "sabse bada")));
    public final Context a;
    public final InterfaceC0439Ef0 b;
    public final List c = Collections.singletonList("maya_settings");
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    public C51(Context context, LW0 lw0) {
        this.a = context;
        this.b = lw0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b6, code lost:
    
        if (r4 == null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C51 c51, String str, CS cs) {
        C7735u51 c7735u51;
        int i2;
        String str2;
        String str3;
        JSONObject s;
        String str4;
        C4234g51 c4234g51;
        Object obj;
        C6486p51 c6486p51;
        C4234g51 c4234g512;
        C6486p51 c6486p512;
        C51 c512 = c51;
        c51.getClass();
        if (cs instanceof C7735u51) {
            c7735u51 = (C7735u51) cs;
            int i3 = c7735u51.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7735u51.V = i3 - Integer.MIN_VALUE;
                Object obj2 = c7735u51.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7735u51.V;
                str2 = "";
                if (i2 == 0) {
                    if (i2 == 1) {
                        LX2.c(obj2);
                        return obj2;
                    }
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6486p512 = (C6486p51) c7735u51.R;
                        c4234g512 = (C4234g51) c7735u51.Q;
                        LX2.c(obj2);
                        List list = (List) obj2;
                        str2 = AbstractC1815Rl1.g("\nChoices: ", SK.R(SK.l0(list, 14), ", ", null, null, P31.b0, 30), list.size() > 14 ? " …" : "");
                        c6486p51 = c6486p512;
                        c4234g51 = c4234g512;
                        String str5 = c4234g51.b;
                        String str6 = c6486p51.b;
                        StringBuilder i4 = AbstractC1815Rl1.i(str5, " (");
                        AbstractC3637di0.o(i4, c4234g51.a, ") abhi: ", str6, ".");
                        i4.append(str2);
                        return AbstractC8195vw.s("success", "message", i4.toString(), true);
                    }
                    C4234g51 c4234g513 = c7735u51.S;
                    str4 = (String) c7735u51.R;
                    C51 c513 = (C51) c7735u51.Q;
                    LX2.c(obj2);
                    c4234g51 = c4234g513;
                    c512 = c513;
                    c6486p51 = (C6486p51) obj2;
                    if (c6486p51 != null) {
                        c512.getClass();
                        return m(str4);
                    }
                    if (c4234g51.d == 2) {
                        c7735u51.Q = c4234g51;
                        c7735u51.R = c6486p51;
                        c7735u51.S = null;
                        c7735u51.V = 3;
                        List k = c512.k(c4234g51);
                        if (k == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4234g512 = c4234g51;
                        obj2 = k;
                        c6486p512 = c6486p51;
                        List list2 = (List) obj2;
                        str2 = AbstractC1815Rl1.g("\nChoices: ", SK.R(SK.l0(list2, 14), ", ", null, null, P31.b0, 30), list2.size() > 14 ? " …" : "");
                        c6486p51 = c6486p512;
                        c4234g51 = c4234g512;
                    }
                    String str52 = c4234g51.b;
                    String str62 = c6486p51.b;
                    StringBuilder i42 = AbstractC1815Rl1.i(str52, " (");
                    AbstractC3637di0.o(i42, c4234g51.a, ") abhi: ", str62, ".");
                    i42.append(str2);
                    return AbstractC8195vw.s("success", "message", i42.toString(), true);
                }
                LX2.c(obj2);
                if (str.length() == 0) {
                    c7735u51.V = 1;
                    obj2 = c512.i(c7735u51);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return obj2;
                }
                C4234g51 a = AbstractC6236o51.a(str);
                if (a == null) {
                    JSONObject l = l(str);
                    if (l == null) {
                        l = m(str);
                    }
                    return l;
                }
                String str7 = a.g;
                if (str7 != null) {
                    Iterator it = AbstractC6236o51.p.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((C3231c51) obj).a, str7)) {
                            break;
                        }
                    }
                    C3231c51 c3231c51 = (C3231c51) obj;
                    str3 = c3231c51 != null ? c3231c51.b : null;
                }
                str3 = "Settings";
                X41 x41 = X41.b;
                U03 u03 = a.e;
                if (TX2.b(u03, x41) ? true : u03 instanceof C2730a51) {
                    s = null;
                } else {
                    boolean b = TX2.b(u03, X41.c);
                    String str8 = a.b;
                    if (b) {
                        s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str8, " ", str3, " me dikhti aur badalti hai — awaaz se nahi. User dekhna chahe to action=open se wo page khol do."), true);
                    } else if (u03 instanceof Z41) {
                        s = AbstractC8195vw.s("success", "message", ((Z41) u03).b, true);
                    } else {
                        if (!(u03 instanceof Y41)) {
                            throw new RuntimeException();
                        }
                        s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str8, " `", ((Y41) u03).b, "` tool ki setting hai — wahi tool (run_tool se) dekhta aur badalta hai."), true);
                    }
                }
                if (s != null) {
                    return s;
                }
                c7735u51.Q = c512;
                str4 = str;
                c7735u51.R = str4;
                c7735u51.S = a;
                c7735u51.V = 2;
                Object g2 = c512.g(a, c7735u51);
                if (g2 == enumC7579tT) {
                    return enumC7579tT;
                }
                c4234g51 = a;
                obj2 = g2;
                c6486p51 = (C6486p51) obj2;
                if (c6486p51 != null) {
                }
            }
        }
        c7735u51 = new C7735u51(c512, cs);
        Object obj22 = c7735u51.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7735u51.V;
        str2 = "";
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C51 c51, String str, CS cs) {
        C8235w51 c8235w51;
        EnumC7579tT enumC7579tT;
        int i2;
        long elapsedRealtime;
        C3231c51 c3231c51;
        JSONObject s;
        c51.getClass();
        if (cs instanceof C8235w51) {
            c8235w51 = (C8235w51) cs;
            int i3 = c8235w51.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8235w51.U = i3 - Integer.MIN_VALUE;
                Object obj = c8235w51.S;
                enumC7579tT = EnumC7579tT.N;
                i2 = c8235w51.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    List list = AbstractC6236o51.a;
                    C3231c51 b = AbstractC6236o51.b(str.length() == 0 ? "settings" : str);
                    if (b == null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.i("'", str, "' naam ka Maya ka koi page nahi mila. Kuch pages: ", SK.R(SK.l0(AbstractC6236o51.p, 12), ", ", null, null, P31.d0, 30), "."), false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s2;
                        }
                        s2.put("_reason", "not_found");
                        return s2;
                    }
                    if (!WZ2.a(c51.a)) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Phone abhi locked hai (ya screen band hai), isliye page nahi khola. User phone unlock kare, phir dobara bolo.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s3;
                        }
                        s3.put("_reason", "needs_input");
                        return s3;
                    }
                    MainActivity.m0.i(b.a);
                    if (!MainActivity.l0) {
                        try {
                            c51.a.startActivity(new Intent(c51.a, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("open_route", b.a));
                        } catch (Throwable unused) {
                        }
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime() + 4000;
                    c3231c51 = b;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c8235w51.R;
                    c3231c51 = c8235w51.Q;
                    LX2.c(obj);
                }
                do {
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    if ((!MainActivity.l0 && TX2.b(MainActivity.o0, c3231c51.a)) || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        boolean z = MainActivity.l0 && TX2.b(MainActivity.o0, c3231c51.a);
                        File file = W5.a;
                        W5.c("SETTINGS open route=" + c3231c51.a + " shown=" + z);
                        if (z) {
                            s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(c3231c51.b, " screen pe khul gaya. User wahan dekh sakte hain; badalna ho to batao."), true);
                        } else {
                            String str2 = c3231c51.b;
                            s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2, " screen pe nahi khul paaya (Android ne app ko saamne aane nahi diya). User ko bolo Maya app khole aur ", str2, " me jaaye. 'Khul gaya' mat bolna."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                s.put("_reason", "blocked_by_os");
                            }
                        }
                        return s;
                    }
                    c8235w51.Q = c3231c51;
                    c8235w51.R = elapsedRealtime;
                    c8235w51.U = 1;
                } while (AbstractC4040fJ2.d(100L, c8235w51) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c8235w51 = new C8235w51(c51, cs);
        Object obj2 = c8235w51.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = c8235w51.U;
        if (i2 != 0) {
        }
        do {
            C1310Mp0 c1310Mp02 = MainActivity.k0;
            if (!MainActivity.l0) {
            }
            c8235w51.Q = c3231c51;
            c8235w51.R = elapsedRealtime;
            c8235w51.U = 1;
        } while (AbstractC4040fJ2.d(100L, c8235w51) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|(1:(1:(2:10|(2:12|(2:14|(16:16|17|18|19|20|21|22|23|(1:25)|26|(3:(1:29)(1:111)|30|(5:32|33|(2:35|(2:37|(1:39)(2:107|108))(1:109))(1:110)|40|(3:(1:51)|45|(1:50)(2:47|48))(6:52|53|57|(2:59|(2:61|(1:63)(2:66|67))(1:68))(1:69)|64|65)))|112|33|(0)(0)|40|(0)(0))(2:119|120))(7:121|122|123|124|125|126|127))(14:143|144|(1:146)(1:400)|147|(13:151|(2:152|(5:154|(3:156|(3:162|(3:165|(1:167)(1:168)|163)|169)(1:160)|161)|170|171|161)(1:172))|173|(1:175)(2:355|(1:357)(5:358|(7:361|(2:364|362)|365|366|(1:389)(3:368|(3:371|(1:384)(2:380|381)|369)|388)|382|359)|390|391|(10:394|(1:396)(1:398)|397|177|(1:354)(13:181|(1:183)(1:353)|184|(1:186)(8:300|(3:344|(3:347|(2:350|351)(1:349)|345)|352)|304|(3:335|(3:338|(2:341|342)(1:340)|336)|343)|308|(1:310)(4:(3:327|(3:330|(1:332)(1:333)|328)|334)|314|(3:319|(3:322|(1:324)(1:325)|320)|326)|318)|188|(6:214|(2:216|(1:218))(1:(2:287|(1:291))(2:292|(1:294)(2:295|(2:298|299))))|(3:(1:221)(1:284)|222|(1:224))(1:285)|(1:226)(1:283)|227|(5:229|(1:231)(1:257)|232|233|(2:235|(1:239)(2:237|238))(6:240|(2:242|(2:244|(1:248)(2:246|247)))|249|250|251|252))(2:258|(3:(1:261)(1:267)|262|(1:266)(2:264|265))(2:268|(5:(1:271)|272|(1:274)(1:280)|275|(1:279)(2:277|278))(2:281|282))))(8:192|(4:195|(3:197|198|199)(1:201)|200|193)|202|203|(1:205)(1:213)|(1:207)|208|(1:212)(2:210|211)))|187|188|(1:190)|214|(0)(0)|(0)(0)|(0)(0)|227|(0)(0))|297|(0)(0)|(0)(0)|227|(0)(0))))|176|177|(1:179)|354|297|(0)(0)|(0)(0)|227|(0)(0))(1:399)|393|177|(0)|354|297|(0)(0)|(0)(0)|227|(0)(0)))(4:401|402|403|(2:405|406)(5:407|(2:409|(2:411|(3:(1:414)|415|(2:417|(1:421)(2:419|420))(3:422|(1:429)(1:426)|427))(2:430|431))(2:432|(1:435)(15:434|144|(0)(0)|147|(14:149|151|(3:152|(0)(0)|161)|173|(0)(0)|176|177|(0)|354|297|(0)(0)|(0)(0)|227|(0)(0))|399|393|177|(0)|354|297|(0)(0)|(0)(0)|227|(0)(0))))(1:436)|428|233|(0)(0))))(7:437|438|(1:440)(1:450)|441|(1:443)(1:449)|444|(1:448)(2:446|447)))(2:451|(2:453|(1:457)(2:455|456))(4:458|(2:460|(1:462))(5:465|(1:586)(1:469)|470|(1:472)(1:585)|(17:480|(4:482|(2:483|(2:485|(1:488)(1:487))(2:582|583))|489|(14:491|(1:493)|494|495|496|(1:578)(1:502)|503|504|(1:506)|507|(1:509)(3:550|(1:552)(2:554|(1:556)(14:557|(2:559|(2:(1:565)|566)(1:567))(2:568|(2:(1:574)|566)(2:575|576))|20|21|22|23|(0)|26|(0)|112|33|(0)(0)|40|(0)(0)))|553)|510|(1:512)(2:517|(2:519|(1:521))(2:522|(4:524|(1:526)(4:(1:531)(1:537)|532|(1:534)(1:536)|535)|527|(1:529))(2:538|(2:540|(1:542))(2:543|(2:545|(1:547))(2:548|549)))))|(5:514|(1:516)|402|403|(0)(0))))|584|(0)|494|495|496|(1:498)|578|503|504|(0)|507|(0)(0)|510|(0)(0)|(0))(2:476|(1:479)(7:478|438|(0)(0)|441|(0)(0)|444|(0)(0))))|463|464))|128|129|(13:131|20|21|22|23|(0)|26|(0)|112|33|(0)(0)|40|(0)(0))|132|133))|587|6|(0)(0)|128|129|(0)|132|133|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:480|(4:482|(2:483|(2:485|(1:488)(1:487))(2:582|583))|489|(14:491|(1:493)|494|495|496|(1:578)(1:502)|503|504|(1:506)|507|(1:509)(3:550|(1:552)(2:554|(1:556)(14:557|(2:559|(2:(1:565)|566)(1:567))(2:568|(2:(1:574)|566)(2:575|576))|20|21|22|23|(0)|26|(0)|112|33|(0)(0)|40|(0)(0)))|553)|510|(1:512)(2:517|(2:519|(1:521))(2:522|(4:524|(1:526)(4:(1:531)(1:537)|532|(1:534)(1:536)|535)|527|(1:529))(2:538|(2:540|(1:542))(2:543|(2:545|(1:547))(2:548|549)))))|(5:514|(1:516)|402|403|(0)(0))))|584|(0)|494|495|496|(1:498)|578|503|504|(0)|507|(0)(0)|510|(0)(0)|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x094a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x094b, code lost:
    
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0912, code lost:
    
        if (r0 == r3) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x01e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x01f0, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0986  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04b9 A[EDGE_INSN: B:172:0x04b9->B:173:0x04b9 BREAK  A[LOOP:0: B:152:0x0465->B:161:0x04ae], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:448:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(C51 c51, String str, String str2, CS cs) {
        C8485x51 c8485x51;
        Object obj;
        int i2;
        C4234g51 a;
        Object obj2;
        boolean z;
        String str3;
        Object obj3;
        Boolean bool;
        String str4;
        Object rk1;
        boolean b;
        C4485h51 c4485h51;
        C8485x51 c8485x512;
        Object c5236k51;
        JSONObject s;
        C51 c512;
        String str5;
        String str6;
        Object obj4;
        C4234g51 c4234g51;
        C4234g51 c4234g512;
        C6486p51 c6486p51;
        C8485x51 c8485x513;
        EnumC7579tT enumC7579tT;
        String str7;
        Object obj5;
        Object obj6;
        String str8;
        String str9;
        C51 c513;
        C6486p51 c6486p512;
        C4234g51 c4234g513;
        String str10;
        C6486p51 c6486p513;
        String str11;
        Object obj7;
        C6486p51 c6486p514;
        C51 c514;
        String str12;
        C6486p51 c6486p515;
        String str13;
        String str14;
        Object obj8;
        EnumC7579tT enumC7579tT2;
        List list;
        int length;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        C4234g51 c4234g514;
        C2981b51 c2981b51;
        String str15;
        Object c3732e51;
        Object c5486l51;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        Iterator it;
        boolean hasNext;
        C6486p51 c6486p516;
        Object rk12;
        String str16;
        C51 c515;
        Object rk13;
        boolean z4;
        int i3;
        String str17;
        String str18;
        Object rk14;
        String str19;
        String str20;
        c51.getClass();
        if (cs instanceof C8485x51) {
            c8485x51 = (C8485x51) cs;
            int i4 = c8485x51.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8485x51.Y = i4 - Integer.MIN_VALUE;
                obj = c8485x51.W;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i2 = c8485x51.Y;
                String str21 = "nothing_to_do";
                String str22 = "blocked_by_policy";
                if (i2 != 0) {
                    LX2.c(obj);
                    if (str.length() == 0) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Kaunsi setting badalni hai? Ye badal sakti hoon: ", SK.R(AbstractC6236o51.d(), ", ", null, null, P31.f0, 30), "."), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s2;
                        }
                        s2.put("_reason", "needs_input");
                        return s2;
                    }
                    a = AbstractC6236o51.a(str);
                    if (a == null) {
                        s = l(str);
                        if (s == null) {
                            s = m(str);
                        }
                    } else {
                        X41 x41 = X41.b;
                        U03 u03 = a.e;
                        if (TX2.b(u03, x41) || (u03 instanceof C2730a51)) {
                            obj2 = "voice";
                            z = true;
                        } else {
                            obj2 = "voice";
                            z = false;
                        }
                        int i5 = a.d;
                        str3 = "";
                        if (i5 == 1) {
                            obj3 = "assistant_name";
                            bool = AbstractC6236o51.h(str2);
                        } else {
                            obj3 = "assistant_name";
                            bool = null;
                        }
                        if (z && i5 == 1 && bool == null) {
                            c8485x51.Q = a;
                            c8485x51.Y = 1;
                            obj = c51.g(a, c8485x51);
                            if (obj == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            c4234g51 = a;
                            C6486p51 c6486p517 = (C6486p51) obj;
                            if (c6486p517 == null) {
                            }
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC3830eU.j(c4234g51.b, " on karun ya off?", r0 == null ? AbstractC1815Rl1.g(" (abhi ", r0, " hai)") : str3), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                            }
                        } else {
                            String str23 = a.g;
                            if (str23 != null) {
                                Iterator it2 = AbstractC6236o51.p.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        obj4 = null;
                                        break;
                                    }
                                    obj4 = it2.next();
                                    Iterator it3 = it2;
                                    if (TX2.b(((C3231c51) obj4).a, str23)) {
                                        break;
                                    }
                                    it2 = it3;
                                }
                                C3231c51 c3231c51 = (C3231c51) obj4;
                                if (c3231c51 != null) {
                                    str4 = c3231c51.b;
                                    if (str4 == null) {
                                        str4 = "Settings";
                                    }
                                    String str24 = str4;
                                    List list2 = AbstractC6236o51.a;
                                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                                    rk1 = Boolean.valueOf((C2172Uw2.z() || !C2172Uw2.t() || AbstractC4088fV2.c(c51.a).d) ? false : true);
                                    Object obj13 = Boolean.FALSE;
                                    if (rk1 instanceof RK1) {
                                        rk1 = obj13;
                                    }
                                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                                    b = TX2.b(u03, X41.c);
                                    C4485h51 c4485h512 = C4485h51.b;
                                    c4485h51 = C4485h51.a;
                                    if (b) {
                                        if (u03 instanceof Z41) {
                                            c5236k51 = new C4985j51(((Z41) u03).b);
                                        } else if (u03 instanceof Y41) {
                                            c5236k51 = new C4736i51(((Y41) u03).b);
                                        } else {
                                            boolean z5 = u03 instanceof C2730a51;
                                            c8485x512 = c8485x51;
                                            Boolean bool2 = a.h;
                                            if (!z5) {
                                                if (!TX2.b(u03, x41)) {
                                                    throw new RuntimeException();
                                                }
                                                if (booleanValue && bool != null && TX2.b(bool2, bool)) {
                                                    c5236k51 = new C5236k51(true);
                                                }
                                                c5236k51 = c4485h51;
                                            } else if (TX2.b(bool, Boolean.valueOf(((C2730a51) u03).b))) {
                                                if (booleanValue && bool != null && TX2.b(bool2, bool)) {
                                                    c5236k51 = new C5236k51(true);
                                                }
                                                c5236k51 = c4485h51;
                                            } else {
                                                c5236k51 = new C5236k51(false);
                                            }
                                            rk13 = (C6486p51) obj;
                                            if (rk13 instanceof RK1) {
                                            }
                                            C6486p51 c6486p518 = (C6486p51) rk13;
                                            if (!(rk12 instanceof RK1)) {
                                            }
                                            z4 = false;
                                            File file = W5.a;
                                            String str25 = c4234g513.a;
                                            i3 = c4234g513.f;
                                            if (i3 == 1) {
                                            }
                                            String lowerCase = str17.toLowerCase(Locale.ROOT);
                                            StringBuilder sb = new StringBuilder("SETTINGS set key=");
                                            sb.append(str25);
                                            sb.append(" ok=");
                                            sb.append(z4);
                                            sb.append(" applies=");
                                            AbstractC8195vw.y(sb, lowerCase);
                                            String str26 = c4234g513.b;
                                            if (!z4) {
                                            }
                                        }
                                        c8485x512 = c8485x51;
                                    } else {
                                        c8485x512 = c8485x51;
                                        c5236k51 = c4485h512;
                                    }
                                    if (c5236k51.equals(c4485h51)) {
                                        boolean equals = c5236k51.equals(c4485h512);
                                        String str27 = a.b;
                                        if (equals) {
                                            s = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str27, " awaaz se nahi badalti — ye sirf ", str24, " me, user khud badle. Kuch nahi badla. Screens tap karke badalne ki koshish MAT karo; user chahe to page khol do (action=open)."), false);
                                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                s.put("_reason", "blocked_by_policy");
                                            }
                                        } else if (c5236k51 instanceof C5236k51) {
                                            s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C5236k51) c5236k51).a ? AbstractC1815Rl1.g("Battery saver on karne se Voice Guardian ki awaaz-pehchan band ho jaati hai, isliye awaaz se nahi — user khud ", str24, " me on kare (wahan 'Voice Guardian chalu rakho' bhi hai).") : AbstractC5894mj.k(" karna ho to user khud ", str24, " me kare.", AbstractC8232w42.h(str27, " awaaz se sirf ", j(!(bool != null ? bool.booleanValue() : true)), " ho sakti hai; ", j(bool != null ? bool.booleanValue() : true))), " Kuch nahi badla. Screens tap karke MAT badlo."), false);
                                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                s.put("_reason", "blocked_by_policy");
                                            }
                                        } else if (c5236k51 instanceof C4985j51) {
                                            s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder(), ((C4985j51) c5236k51).a, " Kuch nahi badla."), false);
                                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                                s.put("_reason", "nothing_to_do");
                                            }
                                        } else {
                                            if (!(c5236k51 instanceof C4736i51)) {
                                                throw new RuntimeException();
                                            }
                                            s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC1815Rl1.i(str27, " ke liye alag tool hai: `"), ((C4736i51) c5236k51).a, "` (run_tool se). Wahi chalao — is tool se kuch nahi badla."), false);
                                            if (!AbstractC2396Xa2.p("needs_input")) {
                                                s.put("_reason", "needs_input");
                                            }
                                        }
                                    } else {
                                        s = null;
                                    }
                                    if (s == null) {
                                        c512 = c51;
                                        c8485x51 = c8485x512;
                                        c8485x51.Q = c512;
                                        str5 = str;
                                        c8485x51.R = str5;
                                        str6 = str2;
                                        c8485x51.S = str6;
                                        c8485x51.T = a;
                                        c8485x51.U = bool;
                                        c8485x51.Y = 2;
                                        obj = c512.g(a, c8485x51);
                                        enumC7579tT3 = enumC7579tT3;
                                        if (obj == enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        c4234g512 = a;
                                        c6486p51 = (C6486p51) obj;
                                        if (c6486p51 != null) {
                                        }
                                    }
                                }
                            }
                            str4 = null;
                            if (str4 == null) {
                            }
                            String str242 = str4;
                            List list22 = AbstractC6236o51.a;
                            C2172Uw2 c2172Uw22 = C2172Uw2.a;
                            rk1 = Boolean.valueOf((C2172Uw2.z() || !C2172Uw2.t() || AbstractC4088fV2.c(c51.a).d) ? false : true);
                            Object obj132 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                            }
                            boolean booleanValue2 = ((Boolean) rk1).booleanValue();
                            b = TX2.b(u03, X41.c);
                            C4485h51 c4485h5122 = C4485h51.b;
                            c4485h51 = C4485h51.a;
                            if (b) {
                            }
                            if (c5236k51.equals(c4485h51)) {
                            }
                            if (s == null) {
                            }
                        }
                    }
                    return s;
                }
                if (i2 == 1) {
                    c4234g51 = (C4234g51) c8485x51.Q;
                    LX2.c(obj);
                    str3 = "";
                    C6486p51 c6486p5172 = (C6486p51) obj;
                    String str28 = c6486p5172 == null ? c6486p5172.b : null;
                    JSONObject s32 = AbstractC8195vw.s("success", "message", AbstractC3830eU.j(c4234g51.b, " on karun ya off?", str28 == null ? AbstractC1815Rl1.g(" (abhi ", str28, " hai)") : str3), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        return s32;
                    }
                    s32.put("_reason", "needs_input");
                    return s32;
                }
                if (i2 == 2) {
                    Boolean bool3 = (Boolean) c8485x51.U;
                    a = (C4234g51) c8485x51.T;
                    str6 = (String) c8485x51.S;
                    String str29 = (String) c8485x51.R;
                    c512 = (C51) c8485x51.Q;
                    LX2.c(obj);
                    str3 = "";
                    str5 = str29;
                    obj2 = "voice";
                    obj3 = "assistant_name";
                    bool = bool3;
                    c4234g512 = a;
                    c6486p51 = (C6486p51) obj;
                    if (c6486p51 != null) {
                        c512.getClass();
                        return m(str5);
                    }
                    int C = AbstractC8195vw.C(c4234g512.d);
                    if (C == 0) {
                        c8485x513 = c8485x51;
                        enumC7579tT = enumC7579tT3;
                        str7 = "blocked_by_policy";
                        obj5 = obj2;
                        obj6 = obj3;
                        str8 = str3;
                        str9 = "nothing_to_do";
                        boolean b2 = TX2.b(bool, Boolean.TRUE);
                        c512.getClass();
                        String j2 = j(b2);
                        c513 = c512;
                        c6486p512 = new C6486p51(j2, j2);
                    } else if (C == 1) {
                        str11 = str3;
                        obj7 = obj3;
                        c8485x51.Q = c512;
                        c8485x51.R = str6;
                        c8485x51.S = c4234g512;
                        c8485x51.T = c6486p51;
                        c8485x51.U = null;
                        c8485x51.Y = 3;
                        List k = c512.k(c4234g512);
                        if (k == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        C51 c516 = c512;
                        c6486p514 = c6486p51;
                        obj = k;
                        c514 = c516;
                        list = (List) obj;
                        List list3 = AbstractC6236o51.a;
                        String c = AbstractC6236o51.c(str6 != null ? str11 : str6);
                        length = c.length();
                        str8 = str11;
                        C3482d51 c3482d51 = C3482d51.a;
                        if (length == 0) {
                            enumC7579tT = enumC7579tT3;
                            arrayList = new ArrayList();
                            it = list.iterator();
                            while (true) {
                                hasNext = it.hasNext();
                                List list4 = AbstractC6236o51.a;
                                if (hasNext) {
                                }
                                obj7 = r30;
                                c8485x51 = r26;
                                str22 = r27;
                            }
                            obj6 = obj7;
                            c8485x513 = c8485x51;
                            str7 = str22;
                            if (arrayList.size() != 1) {
                            }
                            str9 = "nothing_to_do";
                            obj10 = obj2;
                            if (TX2.b(c4234g512.a, obj10)) {
                            }
                            obj11 = obj9;
                            obj12 = obj10;
                            c4234g514 = c4234g512;
                            c2981b51 = null;
                            if (c2981b51 != null) {
                            }
                            if (c2981b51 != null) {
                            }
                            if (!(c3732e51 instanceof C3732e51)) {
                            }
                        }
                        obj6 = obj7;
                        c8485x513 = c8485x51;
                        enumC7579tT = enumC7579tT3;
                        str9 = "nothing_to_do";
                        str7 = "blocked_by_policy";
                        obj9 = c3482d51;
                        obj10 = obj2;
                        if (TX2.b(c4234g512.a, obj10)) {
                        }
                        obj11 = obj9;
                        obj12 = obj10;
                        c4234g514 = c4234g512;
                        c2981b51 = null;
                        if (c2981b51 != null) {
                        }
                        if (c2981b51 != null) {
                        }
                        if (!(c3732e51 instanceof C3732e51)) {
                        }
                    } else {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        if (str6 == null) {
                            str6 = str3;
                        }
                        String p0 = AbstractC1564Pa2.p0(30, AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str6).toString(), '\"', '\'')).toString());
                        if (p0.length() == 0) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder(), c4234g512.b, " kya rakhna hai?"), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s4;
                            }
                            s4.put("_reason", "needs_input");
                            return s4;
                        }
                        Object obj14 = obj3;
                        if (TX2.b(c4234g512.a, obj14) && g.contains(AbstractC6236o51.c(p0))) {
                            str12 = str3;
                            c6486p515 = new C6486p51(str12, "Maya (default)");
                        } else {
                            str12 = str3;
                            c6486p515 = new C6486p51(p0, p0);
                        }
                        obj6 = obj14;
                        c8485x513 = c8485x51;
                        enumC7579tT = enumC7579tT3;
                        str9 = "nothing_to_do";
                        str7 = "blocked_by_policy";
                        str8 = str12;
                        obj5 = obj2;
                        c513 = c512;
                        c6486p512 = c6486p515;
                    }
                    c4234g513 = c4234g512;
                    str10 = null;
                    c6486p513 = c6486p51;
                    str13 = c6486p513.a;
                    str14 = c6486p512.a;
                    if (!TX2.b(str14, str13)) {
                    }
                } else if (i2 == 3) {
                    c6486p514 = (C6486p51) c8485x51.T;
                    c4234g512 = (C4234g51) c8485x51.S;
                    String str30 = (String) c8485x51.R;
                    C51 c517 = (C51) c8485x51.Q;
                    LX2.c(obj);
                    obj2 = "voice";
                    str11 = "";
                    c514 = c517;
                    str6 = str30;
                    obj7 = "assistant_name";
                    list = (List) obj;
                    List list32 = AbstractC6236o51.a;
                    String c2 = AbstractC6236o51.c(str6 != null ? str11 : str6);
                    length = c2.length();
                    str8 = str11;
                    C3482d51 c3482d512 = C3482d51.a;
                    if (length == 0 || list.isEmpty()) {
                        obj6 = obj7;
                        c8485x513 = c8485x51;
                        enumC7579tT = enumC7579tT3;
                        str9 = "nothing_to_do";
                        str7 = "blocked_by_policy";
                    } else {
                        enumC7579tT = enumC7579tT3;
                        arrayList = new ArrayList();
                        it = list.iterator();
                        while (true) {
                            hasNext = it.hasNext();
                            List list42 = AbstractC6236o51.a;
                            if (hasNext) {
                                break;
                            }
                            C8485x51 c8485x514 = c8485x51;
                            Object next = it.next();
                            String str31 = str22;
                            C2981b51 c2981b512 = (C2981b51) next;
                            Object obj15 = obj7;
                            if (!TX2.b(AbstractC6236o51.c(c2981b512.a), c2)) {
                                List list5 = c2981b512.b;
                                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                    Iterator it4 = list5.iterator();
                                    while (it4.hasNext()) {
                                        if (TX2.b(AbstractC6236o51.c((String) it4.next()), c2)) {
                                        }
                                    }
                                }
                                obj7 = obj15;
                                c8485x51 = c8485x514;
                                str22 = str31;
                            }
                            arrayList.add(next);
                            obj7 = obj15;
                            c8485x51 = c8485x514;
                            str22 = str31;
                        }
                        obj6 = obj7;
                        c8485x513 = c8485x51;
                        str7 = str22;
                        if (arrayList.size() != 1) {
                            obj9 = new C3732e51((C2981b51) arrayList.get(0));
                        } else if (arrayList.size() > 1) {
                            obj9 = new C3983f51(arrayList);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                C2981b51 c2981b513 = (C2981b51) next2;
                                Iterator it6 = it5;
                                ArrayList d0 = SK.d0(c2981b513.b, Collections.singletonList(c2981b513.a));
                                String str32 = str21;
                                ArrayList arrayList3 = new ArrayList(UK.t(d0, 10));
                                Iterator it7 = d0.iterator();
                                while (it7.hasNext()) {
                                    arrayList3.add(AbstractC6236o51.c((String) it7.next()));
                                }
                                if (!arrayList3.isEmpty()) {
                                    Iterator it8 = arrayList3.iterator();
                                    while (it8.hasNext()) {
                                        String str33 = (String) it8.next();
                                        Iterator it9 = it8;
                                        if (str33.length() >= 3 && (AbstractC6236o51.e(c2, str33) || (c2.length() >= 3 && AbstractC6236o51.e(str33, c2)))) {
                                            arrayList2.add(next2);
                                            break;
                                        }
                                        it8 = it9;
                                    }
                                }
                                it5 = it6;
                                str21 = str32;
                            }
                            str9 = str21;
                            int size = arrayList2.size();
                            if (size != 0) {
                                obj9 = size != 1 ? new C3983f51(arrayList2) : new C3732e51((C2981b51) arrayList2.get(0));
                                obj10 = obj2;
                                if (TX2.b(c4234g512.a, obj10) || (obj9 instanceof C3732e51)) {
                                    obj11 = obj9;
                                    obj12 = obj10;
                                    c4234g514 = c4234g512;
                                } else {
                                    List list6 = AbstractC6236o51.a;
                                    Map map = AbstractC5749m82.a;
                                    String c3 = AbstractC6236o51.c(AbstractC5749m82.e(str6 == null ? str8 : str6));
                                    int length2 = c3.length();
                                    C5986n51 c5986n51 = C5986n51.a;
                                    C5986n51 c5986n512 = C5986n51.b;
                                    if (length2 == 0) {
                                        obj11 = obj9;
                                        obj12 = obj10;
                                        c4234g514 = c4234g512;
                                    } else {
                                        obj11 = obj9;
                                        obj12 = obj10;
                                        Set t0 = SK.t0(AbstractC1564Pa2.d0(c3, new char[]{' '}, 0, 6));
                                        boolean z6 = t0 instanceof Collection;
                                        if (!z6 || !t0.isEmpty()) {
                                            Iterator it10 = t0.iterator();
                                            while (it10.hasNext()) {
                                                Iterator it11 = it10;
                                                c4234g514 = c4234g512;
                                                if (AbstractC6236o51.k.contains((String) it10.next())) {
                                                    c5486l51 = new C5486l51(false);
                                                    break;
                                                }
                                                it10 = it11;
                                                c4234g512 = c4234g514;
                                            }
                                        }
                                        c4234g514 = c4234g512;
                                        if (!z6 || !t0.isEmpty()) {
                                            Iterator it12 = t0.iterator();
                                            while (it12.hasNext()) {
                                                Iterator it13 = it12;
                                                if (AbstractC6236o51.l.contains((String) it12.next())) {
                                                    c5486l51 = new C5486l51(true);
                                                    break;
                                                }
                                                it12 = it13;
                                            }
                                        }
                                        C5736m51 i6 = AbstractC6236o51.i(str6);
                                        if (i6 != null) {
                                            c5486l51 = i6;
                                        } else {
                                            if (!z6 || !t0.isEmpty()) {
                                                Iterator it14 = t0.iterator();
                                                while (it14.hasNext()) {
                                                    if (AbstractC6236o51.m.contains((String) it14.next())) {
                                                        break;
                                                    }
                                                }
                                            }
                                            List list7 = AbstractC6236o51.n;
                                            if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                                                Iterator it15 = list7.iterator();
                                                while (it15.hasNext()) {
                                                    if (AbstractC6236o51.e(c3, (String) it15.next())) {
                                                    }
                                                }
                                            }
                                            c5486l51 = c5986n512;
                                        }
                                        List list8 = AbstractC0600Ft1.a;
                                        boolean b3 = AbstractC0600Ft1.b((EnumC0392Dt1) c514.b.a());
                                        z2 = c5486l51 instanceof C5486l51;
                                        if (!z2 && (z3 = ((C5486l51) c5486l51).a) != b3) {
                                            C7935ut1 a2 = AbstractC0600Ft1.a((EnumC0392Dt1) c514.b.a());
                                            List list9 = AbstractC0600Ft1.a;
                                            ArrayList arrayList4 = new ArrayList();
                                            for (Object obj16 : list9) {
                                                List list10 = AbstractC0600Ft1.a;
                                                if (AbstractC0600Ft1.b(((C7935ut1) obj16).a) == z3) {
                                                    arrayList4.add(obj16);
                                                }
                                            }
                                            String R = SK.R(arrayList4, " ya ", null, null, P31.e0, 30);
                                            String str34 = z3 ? "ladki" : "ladke";
                                            String str35 = z3 ? "ladke" : "ladki";
                                            StringBuilder sb2 = new StringBuilder();
                                            String str36 = a2.b;
                                            AbstractC3637di0.o(sb2, str36, " ki awaaz ", str35, " ki hi rehti hai ('kar rahi hoon' / 'kar raha hoon' isi se chalta hai), isliye ");
                                            AbstractC3637di0.o(sb2, str34, " ki awaaz is setting se nahi lagti. Kuch nahi badla. ", str34, " ki awaaz ke liye persona badalta hai: ");
                                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.n(sb2, R, ". User ko yahi batao aur poochho kise bulana hai; wo naam le tab switch_persona. (", str36, " ki hi koi doosri awaaz chahiye to value='next'.)"), false);
                                            if (AbstractC2396Xa2.p("needs_input")) {
                                                return s5;
                                            }
                                            s5.put("_reason", "needs_input");
                                            return s5;
                                        }
                                        if (!(c5486l51 instanceof C5736m51)) {
                                            List list11 = AbstractC6236o51.a;
                                            c2981b51 = AbstractC6236o51.g(c6486p514.a, list, ((C5736m51) c5486l51).a);
                                            if (c2981b51 == null) {
                                                c2981b51 = AbstractC6236o51.f(c6486p514.a, list);
                                            }
                                        } else if (z2) {
                                            C5736m51 i7 = AbstractC6236o51.i(str6);
                                            if (i7 == null || (c2981b51 = AbstractC6236o51.g(c6486p514.a, list, i7.a)) == null) {
                                                c2981b51 = AbstractC6236o51.f(c6486p514.a, list);
                                            }
                                        } else if (c5486l51.equals(c5986n51)) {
                                            List list12 = AbstractC6236o51.a;
                                            c2981b51 = AbstractC6236o51.f(c6486p514.a, list);
                                        } else if (!c5486l51.equals(c5986n512)) {
                                            throw new RuntimeException();
                                        }
                                        if (c2981b51 != null) {
                                            str15 = str6 == null ? str8 : str6;
                                            if (AbstractC2396Xa2.p(str15)) {
                                                str15 = "next";
                                            }
                                        } else {
                                            str15 = null;
                                        }
                                        c3732e51 = c2981b51 != null ? new C3732e51(c2981b51) : obj11;
                                        if (!(c3732e51 instanceof C3732e51)) {
                                            if (c3732e51 instanceof C3983f51) {
                                                JSONObject s6 = AbstractC8195vw.s("success", "message", AT0.i("'", str6 == null ? str8 : str6, "' se kai milte hain: ", SK.R(SK.l0(((C3983f51) c3732e51).a, 14), ", ", null, null, P31.g0, 30), ". User se poochho kaunsa."), false);
                                                if (AbstractC2396Xa2.p("ambiguous")) {
                                                    return s6;
                                                }
                                                s6.put("_reason", "ambiguous");
                                                return s6;
                                            }
                                            if (!c3732e51.equals(c3482d512)) {
                                                throw new RuntimeException();
                                            }
                                            if (str6 == null) {
                                                str6 = str8;
                                            }
                                            String R2 = SK.R(SK.l0(list, 14), ", ", null, null, P31.h0, 30);
                                            String str37 = c6486p514.b;
                                            C4234g51 c4234g515 = c4234g514;
                                            String str38 = TX2.b(c4234g515.a, obj12) ? " Naam na pata ho to value='next' bhejo: koi doosri awaaz lag jayegi." : str8;
                                            StringBuilder sb3 = new StringBuilder();
                                            AbstractC3637di0.o(sb3, c4234g515.b, " me '", str6, "' nahi hai. Choices: ");
                                            AbstractC3637di0.o(sb3, R2, ". (Abhi: ", str37, ")");
                                            sb3.append(str38);
                                            JSONObject s7 = AbstractC8195vw.s("success", "message", sb3.toString(), false);
                                            if (AbstractC2396Xa2.p("needs_input")) {
                                                return s7;
                                            }
                                            s7.put("_reason", "needs_input");
                                            return s7;
                                        }
                                        C2981b51 c2981b514 = ((C3732e51) c3732e51).a;
                                        String str39 = c2981b514.a;
                                        List list13 = c2981b514.b;
                                        c6486p513 = c6486p514;
                                        c513 = c514;
                                        c6486p512 = new C6486p51(str39, (String) (1 <= TK.l(list13) ? list13.get(1) : c2981b514.a));
                                        str10 = str15;
                                        c4234g513 = c4234g514;
                                        obj5 = obj12;
                                        str13 = c6486p513.a;
                                        str14 = c6486p512.a;
                                        if (!TX2.b(str14, str13)) {
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(c4234g513.b);
                                            sb4.append(" pehle se hi ");
                                            JSONObject s8 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb4, c6486p513.b, " hai — kuch nahi badla."), true);
                                            if (AbstractC2396Xa2.p(str9)) {
                                                return s8;
                                            }
                                            s8.put("_reason", str9);
                                            return s8;
                                        }
                                        obj8 = obj6;
                                        if (TX2.b(c4234g513.a, obj8)) {
                                            EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) C4536hI0.w.r(c513.a).p.N.getValue();
                                            Set set = AbstractC1508Om2.a;
                                            if (!AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.O)) {
                                                JSONObject s9 = AbstractC8195vw.s("success", "message", "Assistant ka naam badalna Pro Max plan me hai — ye phone abhi us plan pe nahi hai, isliye naam save NAHI hua (Settings → Maya me bhi yahi lock hai, wahan bhejne ka fayda nahi). User ko seedha yahi batao; Pro Max lena ho to Maya app ki Licence / Upgrade screen (action=open, key=licence). 'Naam badal diya' ya 'ab se main ...' mat bolna: agli baar naam wahi purana hoga, aur jagane ka shabd 'Hey Maya' hi hai.", false);
                                                if (AbstractC2396Xa2.p(str7)) {
                                                    return s9;
                                                }
                                                s9.put("_reason", str7);
                                                return s9;
                                            }
                                        }
                                        c8485x51 = c8485x513;
                                        try {
                                            c8485x51.Q = c513;
                                            c8485x51.R = c4234g513;
                                            c8485x51.S = c6486p513;
                                            c8485x51.T = str10;
                                            c8485x51.U = c6486p512;
                                            c8485x51.Y = 4;
                                            Object n = c513.n(c4234g513, str14, c8485x51);
                                            enumC7579tT2 = enumC7579tT;
                                        } catch (Throwable th) {
                                            th = th;
                                            enumC7579tT2 = enumC7579tT;
                                            String str40 = str10;
                                            c6486p516 = c6486p512;
                                            rk12 = new RK1(th);
                                            str16 = str40;
                                            c8485x51.Q = c513;
                                            c8485x51.R = c4234g513;
                                            c8485x51.S = c6486p513;
                                            c8485x51.T = str16;
                                            c8485x51.U = c6486p516;
                                            c8485x51.V = rk12;
                                            c8485x51.Y = 5;
                                            obj = c513.g(c4234g513, c8485x51);
                                            if (obj != enumC7579tT2) {
                                            }
                                            return enumC7579tT2;
                                        }
                                    }
                                    c5486l51 = c5986n51;
                                    List list82 = AbstractC0600Ft1.a;
                                    boolean b32 = AbstractC0600Ft1.b((EnumC0392Dt1) c514.b.a());
                                    z2 = c5486l51 instanceof C5486l51;
                                    if (!z2) {
                                    }
                                    if (!(c5486l51 instanceof C5736m51)) {
                                    }
                                    if (c2981b51 != null) {
                                    }
                                    if (c2981b51 != null) {
                                    }
                                    if (!(c3732e51 instanceof C3732e51)) {
                                    }
                                }
                                c2981b51 = null;
                                if (c2981b51 != null) {
                                }
                                if (c2981b51 != null) {
                                }
                                if (!(c3732e51 instanceof C3732e51)) {
                                }
                            }
                        }
                        str9 = "nothing_to_do";
                        obj10 = obj2;
                        if (TX2.b(c4234g512.a, obj10)) {
                        }
                        obj11 = obj9;
                        obj12 = obj10;
                        c4234g514 = c4234g512;
                        c2981b51 = null;
                        if (c2981b51 != null) {
                        }
                        if (c2981b51 != null) {
                        }
                        if (!(c3732e51 instanceof C3732e51)) {
                        }
                    }
                    obj9 = c3482d512;
                    obj10 = obj2;
                    if (TX2.b(c4234g512.a, obj10)) {
                    }
                    obj11 = obj9;
                    obj12 = obj10;
                    c4234g514 = c4234g512;
                    c2981b51 = null;
                    if (c2981b51 != null) {
                    }
                    if (c2981b51 != null) {
                    }
                    if (!(c3732e51 instanceof C3732e51)) {
                    }
                } else if (i2 == 4) {
                    c6486p512 = (C6486p51) c8485x51.U;
                    str10 = (String) c8485x51.T;
                    c6486p513 = (C6486p51) c8485x51.S;
                    c4234g513 = (C4234g51) c8485x51.R;
                    c513 = (C51) c8485x51.Q;
                    try {
                        LX2.c(obj);
                        str8 = "";
                        enumC7579tT2 = enumC7579tT3;
                        obj5 = "voice";
                        obj8 = "assistant_name";
                    } catch (Throwable th2) {
                        th = th2;
                        str8 = "";
                        enumC7579tT2 = enumC7579tT3;
                        obj5 = "voice";
                        obj8 = "assistant_name";
                        String str402 = str10;
                        c6486p516 = c6486p512;
                        rk12 = new RK1(th);
                        str16 = str402;
                        c8485x51.Q = c513;
                        c8485x51.R = c4234g513;
                        c8485x51.S = c6486p513;
                        c8485x51.T = str16;
                        c8485x51.U = c6486p516;
                        c8485x51.V = rk12;
                        c8485x51.Y = 5;
                        obj = c513.g(c4234g513, c8485x51);
                        if (obj != enumC7579tT2) {
                        }
                        return enumC7579tT2;
                    }
                    try {
                        str16 = str10;
                        c6486p516 = c6486p512;
                        rk12 = C0589Fq2.a;
                    } catch (Throwable th3) {
                        th = th3;
                        String str4022 = str10;
                        c6486p516 = c6486p512;
                        rk12 = new RK1(th);
                        str16 = str4022;
                        c8485x51.Q = c513;
                        c8485x51.R = c4234g513;
                        c8485x51.S = c6486p513;
                        c8485x51.T = str16;
                        c8485x51.U = c6486p516;
                        c8485x51.V = rk12;
                        c8485x51.Y = 5;
                        obj = c513.g(c4234g513, c8485x51);
                        if (obj != enumC7579tT2) {
                        }
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    rk12 = c8485x51.V;
                    c6486p516 = (C6486p51) c8485x51.U;
                    str16 = (String) c8485x51.T;
                    c6486p513 = (C6486p51) c8485x51.S;
                    c4234g513 = (C4234g51) c8485x51.R;
                    c515 = (C51) c8485x51.Q;
                    try {
                        LX2.c(obj);
                        str8 = "";
                        obj5 = "voice";
                        obj8 = "assistant_name";
                    } catch (Throwable th4) {
                        th = th4;
                        str8 = "";
                        obj5 = "voice";
                        obj8 = "assistant_name";
                        rk13 = new RK1(th);
                        if (rk13 instanceof RK1) {
                        }
                        C6486p51 c6486p5182 = (C6486p51) rk13;
                        if (!(rk12 instanceof RK1)) {
                        }
                        z4 = false;
                        File file2 = W5.a;
                        String str252 = c4234g513.a;
                        i3 = c4234g513.f;
                        if (i3 == 1) {
                        }
                        String lowerCase2 = str17.toLowerCase(Locale.ROOT);
                        StringBuilder sb5 = new StringBuilder("SETTINGS set key=");
                        sb5.append(str252);
                        sb5.append(" ok=");
                        sb5.append(z4);
                        sb5.append(" applies=");
                        AbstractC8195vw.y(sb5, lowerCase2);
                        String str262 = c4234g513.b;
                        if (!z4) {
                        }
                    }
                    try {
                        rk13 = (C6486p51) obj;
                    } catch (Throwable th5) {
                        th = th5;
                        rk13 = new RK1(th);
                        if (rk13 instanceof RK1) {
                        }
                        C6486p51 c6486p51822 = (C6486p51) rk13;
                        if (!(rk12 instanceof RK1)) {
                        }
                        z4 = false;
                        File file22 = W5.a;
                        String str2522 = c4234g513.a;
                        i3 = c4234g513.f;
                        if (i3 == 1) {
                        }
                        String lowerCase22 = str17.toLowerCase(Locale.ROOT);
                        StringBuilder sb52 = new StringBuilder("SETTINGS set key=");
                        sb52.append(str2522);
                        sb52.append(" ok=");
                        sb52.append(z4);
                        sb52.append(" applies=");
                        AbstractC8195vw.y(sb52, lowerCase22);
                        String str2622 = c4234g513.b;
                        if (!z4) {
                        }
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = null;
                    }
                    C6486p51 c6486p518222 = (C6486p51) rk13;
                    if (!(rk12 instanceof RK1)) {
                        if (TX2.b(c6486p518222 != null ? c6486p518222.a : null, c6486p516.a)) {
                            z4 = true;
                            File file222 = W5.a;
                            String str25222 = c4234g513.a;
                            i3 = c4234g513.f;
                            if (i3 == 1) {
                                str17 = "NOW";
                            } else if (i3 == 2) {
                                str17 = "NEXT_SESSION";
                            } else {
                                if (i3 != 3) {
                                    throw null;
                                }
                                str17 = "NEXT_BOOT";
                            }
                            String lowerCase222 = str17.toLowerCase(Locale.ROOT);
                            StringBuilder sb522 = new StringBuilder("SETTINGS set key=");
                            sb522.append(str25222);
                            sb522.append(" ok=");
                            sb522.append(z4);
                            sb522.append(" applies=");
                            AbstractC8195vw.y(sb522, lowerCase222);
                            String str26222 = c4234g513.b;
                            if (!z4) {
                                if (c6486p518222 == null || (str20 = c6486p518222.b) == null) {
                                    str20 = c6486p513.b;
                                }
                                JSONObject s10 = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str26222, " save NAHI hua (abhi bhi ", str20, "). User ko sach batao; chahe to Settings ka page khol do (action=open)."), false);
                                if (AbstractC2396Xa2.p("error")) {
                                    return s10;
                                }
                                s10.put("_reason", "error");
                                return s10;
                            }
                            String str41 = c4234g513.a;
                            switch (str41.hashCode()) {
                                case -2076339863:
                                    if (str41.equals("battery_saver_wake_word") && !AbstractC4088fV2.c(c515.a).a) {
                                        str18 = " (Ye tabhi kaam karta hai jab Battery saver on ho — abhi saver off hai.)";
                                        break;
                                    }
                                    str18 = str8;
                                    break;
                                case -1613589672:
                                    if (str41.equals("language")) {
                                        Object obj17 = C6425oq2.a;
                                        Context context = c515.a;
                                        C3180bt0 c3180bt0 = EnumC5425kq2.O;
                                        String a3 = C6425oq2.a(context);
                                        c3180bt0.getClass();
                                        if (C3180bt0.h(a3) == null) {
                                            str18 = " App ki screens bhi isi bhasha me ho gayi.";
                                            break;
                                        }
                                    }
                                    str18 = str8;
                                    break;
                                case -1186110119:
                                    if (str41.equals("auto_update") && TX2.b(c6486p516.a, "on")) {
                                        str18 = " Abhi ek baar update check bhi kar rahi hoon.";
                                        break;
                                    }
                                    str18 = str8;
                                    break;
                                case -163871951:
                                    if (str41.equals("recording_mode")) {
                                        str18 = AbstractC1815Rl1.g(" Echo guard bhi saath me ", c6486p516.b, " hua (Settings jaisa).");
                                        break;
                                    }
                                    str18 = str8;
                                    break;
                                case 112386354:
                                    if (str41.equals(obj5)) {
                                        String g2 = str16 != null ? AbstractC6454oy.g(new StringBuilder(" (User ne awaaz ka naam nahi bola tha, isliye '"), c6486p518222.b, "' chuni. Pasand na aaye to dobara value='next' ya koi andaaz - sweet, bhaari, soft, young - bhej ke badal do.)") : str8;
                                        try {
                                            rk14 = Boolean.valueOf(C0767Hj0.s(6, c515.a, false) instanceof Z5);
                                        } catch (Throwable th6) {
                                            rk14 = new RK1(th6);
                                        }
                                        Object obj18 = Boolean.FALSE;
                                        if (rk14 instanceof RK1) {
                                            rk14 = obj18;
                                        }
                                        str18 = AbstractC5894mj.j(g2, ((Boolean) rk14).booleanValue() ? " (Advanced Agentic Mode on hai: usme padhne wali awaaz Settings → Voice engine me alag se chuni jaati hai.)" : str8);
                                        break;
                                    }
                                    str18 = str8;
                                    break;
                                case 253745996:
                                    if (str41.equals(obj8)) {
                                        str18 = " Jagane ka shabd 'Hey Maya' hi rahega - wake word naam ke saath nahi badalta; naya naam baat-cheet ke andar chalega. User ko ye bhi batao.";
                                        break;
                                    }
                                    str18 = str8;
                                    break;
                                default:
                                    str18 = str8;
                                    break;
                            }
                            String str42 = c6486p513.b;
                            String str43 = c6486p518222.b;
                            List list14 = AbstractC6236o51.a;
                            int C2 = AbstractC8195vw.C(i3);
                            if (C2 == 0) {
                                str19 = "Abhi se lagu.";
                            } else if (C2 == 1) {
                                str19 = "Ye agli baar baat shuru hone pe lagu hoga — abhi ki baat-cheet purani setting pe hi chalegi (turant chahiye to user 'so jao' bol ke dobara bulaye).";
                            } else {
                                if (C2 != 2) {
                                    throw new RuntimeException();
                                }
                                str19 = "Ye phone agli baar restart hone pe kaam karega.";
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.o("✓ ", str26222, ": ", str42, " → "), str43, ". ", str19, str18), true);
                        }
                    }
                    z4 = false;
                    File file2222 = W5.a;
                    String str252222 = c4234g513.a;
                    i3 = c4234g513.f;
                    if (i3 == 1) {
                    }
                    String lowerCase2222 = str17.toLowerCase(Locale.ROOT);
                    StringBuilder sb5222 = new StringBuilder("SETTINGS set key=");
                    sb5222.append(str252222);
                    sb5222.append(" ok=");
                    sb5222.append(z4);
                    sb5222.append(" applies=");
                    AbstractC8195vw.y(sb5222, lowerCase2222);
                    String str262222 = c4234g513.b;
                    if (!z4) {
                    }
                }
                c8485x51.Q = c513;
                c8485x51.R = c4234g513;
                c8485x51.S = c6486p513;
                c8485x51.T = str16;
                c8485x51.U = c6486p516;
                c8485x51.V = rk12;
                c8485x51.Y = 5;
                obj = c513.g(c4234g513, c8485x51);
                if (obj != enumC7579tT2) {
                    c515 = c513;
                    rk13 = (C6486p51) obj;
                    if (rk13 instanceof RK1) {
                    }
                    C6486p51 c6486p5182222 = (C6486p51) rk13;
                    if (!(rk12 instanceof RK1)) {
                    }
                    z4 = false;
                    File file22222 = W5.a;
                    String str2522222 = c4234g513.a;
                    i3 = c4234g513.f;
                    if (i3 == 1) {
                    }
                    String lowerCase22222 = str17.toLowerCase(Locale.ROOT);
                    StringBuilder sb52222 = new StringBuilder("SETTINGS set key=");
                    sb52222.append(str2522222);
                    sb52222.append(" ok=");
                    sb52222.append(z4);
                    sb52222.append(" applies=");
                    AbstractC8195vw.y(sb52222, lowerCase22222);
                    String str2622222 = c4234g513.b;
                    if (!z4) {
                    }
                }
                return enumC7579tT2;
            }
        }
        c8485x51 = new C8485x51(c51, cs);
        obj = c8485x51.W;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i2 = c8485x51.Y;
        String str212 = "nothing_to_do";
        String str222 = "blocked_by_policy";
        if (i2 != 0) {
        }
        c8485x51.Q = c513;
        c8485x51.R = c4234g513;
        c8485x51.S = c6486p513;
        c8485x51.T = str16;
        c8485x51.U = c6486p516;
        c8485x51.V = rk12;
        c8485x51.Y = 5;
        obj = c513.g(c4234g513, c8485x51);
        if (obj != enumC7579tT2) {
        }
        return enumC7579tT2;
    }

    public static String j(boolean z) {
        return z ? "on" : "off";
    }

    public static JSONObject l(String str) {
        String c = AbstractC6236o51.c(str);
        if (c.length() > 0) {
            List list = AbstractC6236o51.b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String c2 = AbstractC6236o51.c((String) it.next());
                    if (c.equals(c2) || AbstractC1564Pa2.x(c, c2, false)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Sleep timer ab setting nahi hai: main chup rehne pe khud se nahi soti. Jab user 'so jao' bole ya mic band kare tabhi sleep. Kuch nahi badla.", false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s;
                        }
                        s.put("_reason", "not_found");
                        return s;
                    }
                }
            }
        }
        return null;
    }

    public static JSONObject m(String str) {
        JSONObject s = AbstractC8195vw.s("success", "message", AT0.i("'", str, "' naam ki koi Maya setting nahi mili. Awaaz se ye badal sakti hoon: ", SK.R(AbstractC6236o51.d(), ", ", null, null, P31.i0, 30), ". Phone ki system setting ho to open_settings; volume ho to set_volume."), false);
        if (!AbstractC2396Xa2.p("not_found")) {
            s.put("_reason", "not_found");
        }
        return s;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("maya_settings"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C7485t51(jSONObject, this, null), cs);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0063. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v14, types: [vd2, Jf0] */
    /* JADX WARN: Type inference failed for: r10v20, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(C4234g51 c4234g51, CS cs) {
        C7235s51 c7235s51;
        int i2;
        C51 c51;
        String str;
        String str2;
        String str3;
        String str4;
        if (cs instanceof C7235s51) {
            c7235s51 = (C7235s51) cs;
            int i3 = c7235s51.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7235s51.U = i3 - Integer.MIN_VALUE;
                Object obj = c7235s51.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7235s51.U;
                boolean z = true;
                if (i2 != 0) {
                    LX2.c(obj);
                    IW1 h2 = h();
                    c7235s51.Q = this;
                    c7235s51.R = c4234g51;
                    c7235s51.U = 1;
                    obj = AbstractC7070rQ2.i(h2.f, c7235s51);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c51 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                            return (C6486p51) obj;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return (C6486p51) obj;
                    }
                    c4234g51 = c7235s51.R;
                    c51 = c7235s51.Q;
                    LX2.c(obj);
                }
                V41 v41 = (V41) obj;
                str = c4234g51.a;
                Object obj2 = null;
                switch (str.hashCode()) {
                    case -2129824986:
                        if (!str.equals("floating_orb")) {
                            return null;
                        }
                        boolean z2 = v41.L;
                        c51.getClass();
                        String j2 = j(z2);
                        return new C6486p51(j2, j2);
                    case -2101543925:
                        if (!str.equals("echo_guard")) {
                            return null;
                        }
                        boolean z3 = v41.z;
                        c51.getClass();
                        String j3 = j(z3);
                        return new C6486p51(j3, j3);
                    case -2076339863:
                        if (!str.equals("battery_saver_wake_word")) {
                            return null;
                        }
                        String j4 = j(AbstractC4088fV2.c(c51.a).b);
                        return new C6486p51(j4, j4);
                    case -1613589672:
                        if (!str.equals("language")) {
                            return null;
                        }
                        UU1 uu1 = IW1.g;
                        String str5 = v41.b0;
                        uu1.getClass();
                        C7266sD0 g2 = UU1.g(str5);
                        return new C6486p51(g2.a, g2.d);
                    case -1186110119:
                        if (!str.equals("auto_update")) {
                            return null;
                        }
                        try {
                            z = c51.a.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
                        } catch (Exception unused) {
                        }
                        String j5 = j(z);
                        return new C6486p51(j5, j5);
                    case -1037596717:
                        if (!str.equals("text_size")) {
                            return null;
                        }
                        RV rv = AbstractC7349sY.a;
                        C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                        ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                        c7235s51.Q = null;
                        c7235s51.R = null;
                        c7235s51.U = 3;
                        obj = KX2.h(c2646Zl0, abstractC8122vd2, c7235s51);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return (C6486p51) obj;
                    case -870907421:
                        if (!str.equals("battery_saver")) {
                            return null;
                        }
                        String j6 = j(AbstractC4088fV2.c(c51.a).a);
                        return new C6486p51(j6, j6);
                    case -681739346:
                        if (!str.equals("default_persona")) {
                            return null;
                        }
                        String str6 = v41.n;
                        IW1.g.getClass();
                        Iterator it = UU1.e().iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            str2 = v41.n;
                            if (hasNext) {
                                Object next = it.next();
                                if (TX2.b(((C1727Qp1) next).N, str2)) {
                                    obj2 = next;
                                }
                            }
                        }
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                        if (c1727Qp1 != null && (str3 = (String) c1727Qp1.O) != null) {
                            str2 = str3;
                        }
                        return new C6486p51(str6, str2);
                    case -450947798:
                        if (!str.equals("call_announce")) {
                            return null;
                        }
                        boolean z4 = v41.k;
                        c51.getClass();
                        String j7 = j(z4);
                        return new C6486p51(j7, j7);
                    case -328926129:
                        if (!str.equals("memory_auto_save")) {
                            return null;
                        }
                        boolean z5 = v41.v;
                        c51.getClass();
                        String j8 = j(z5);
                        return new C6486p51(j8, j8);
                    case -163871951:
                        if (!str.equals("recording_mode")) {
                            return null;
                        }
                        boolean z6 = v41.x;
                        c51.getClass();
                        String j9 = j(z6);
                        return new C6486p51(j9, j9);
                    case 110327241:
                        if (!str.equals("theme")) {
                            return null;
                        }
                        RV rv2 = AbstractC7349sY.a;
                        C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
                        ?? abstractC8122vd22 = new AbstractC8122vd2(2, null);
                        c7235s51.Q = null;
                        c7235s51.R = null;
                        c7235s51.U = 2;
                        obj = KX2.h(c2646Zl02, abstractC8122vd22, c7235s51);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return (C6486p51) obj;
                    case 112386354:
                        if (!str.equals("voice")) {
                            return null;
                        }
                        UU1 uu12 = IW1.g;
                        EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) c51.b.a();
                        uu12.getClass();
                        String j10 = UU1.j(v41, enumC0392Dt1);
                        C3702dy2 a = AbstractC2688Zv2.a(j10);
                        if (a != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(a.a);
                            sb.append(" (");
                            str4 = AbstractC6454oy.g(sb, a.b, ")");
                        } else {
                            str4 = j10;
                        }
                        return new C6486p51(j10, str4);
                    case 224120527:
                        if (!str.equals("edge_glow")) {
                            return null;
                        }
                        boolean z7 = v41.a0;
                        c51.getClass();
                        String j11 = j(z7);
                        return new C6486p51(j11, j11);
                    case 253745996:
                        if (!str.equals("assistant_name")) {
                            return null;
                        }
                        String str7 = v41.I;
                        return new C6486p51(str7, AbstractC2396Xa2.p(str7) ? "Maya (default)" : str7);
                    case 353190686:
                        if (!str.equals("call_speaker")) {
                            return null;
                        }
                        C0398Dv c0398Dv = C0398Dv.a;
                        String j12 = j(C0398Dv.h(c51.a));
                        return new C6486p51(j12, j12);
                    case 550695807:
                        if (!str.equals("typing_speed")) {
                            return null;
                        }
                        String str8 = v41.g0;
                        return new C6486p51(str8, str8);
                    case 1092346768:
                        if (!str.equals("realistic_typing")) {
                            return null;
                        }
                        boolean z8 = v41.e0;
                        c51.getClass();
                        String j13 = j(z8);
                        return new C6486p51(j13, j13);
                    case 1094361717:
                        if (!str.equals("start_on_boot")) {
                            return null;
                        }
                        boolean z9 = v41.y;
                        c51.getClass();
                        String j14 = j(z9);
                        return new C6486p51(j14, j14);
                    default:
                        return null;
                }
            }
        }
        c7235s51 = new C7235s51(this, cs);
        Object obj3 = c7235s51.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7235s51.U;
        boolean z10 = true;
        if (i2 != 0) {
        }
        V41 v412 = (V41) obj3;
        str = c4234g51.a;
        Object obj22 = null;
        switch (str.hashCode()) {
            case -2129824986:
                break;
            case -2101543925:
                break;
            case -2076339863:
                break;
            case -1613589672:
                break;
            case -1186110119:
                break;
            case -1037596717:
                break;
            case -870907421:
                break;
            case -681739346:
                break;
            case -450947798:
                break;
            case -328926129:
                break;
            case -163871951:
                break;
            case 110327241:
                break;
            case 112386354:
                break;
            case 224120527:
                break;
            case 253745996:
                break;
            case 353190686:
                break;
            case 550695807:
                break;
            case 1092346768:
                break;
            case 1094361717:
                break;
        }
    }

    public final IW1 h() {
        return IW1.g.d(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0073 -> B:12:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        C7985v51 c7985v51;
        C51 c51;
        int i2;
        Iterator it;
        C51 c512;
        Collection collection;
        Object rk1;
        String g2;
        if (cs instanceof C7985v51) {
            c7985v51 = (C7985v51) cs;
            int i3 = c7985v51.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7985v51.W = i3 - Integer.MIN_VALUE;
                c51 = this;
                Object obj = c7985v51.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7985v51.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    ArrayList d = AbstractC6236o51.d();
                    ArrayList arrayList = new ArrayList();
                    it = d.iterator();
                    c512 = c51;
                    collection = arrayList;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C4234g51 c4234g51 = c7985v51.T;
                    it = c7985v51.S;
                    collection = c7985v51.R;
                    c512 = c7985v51.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (C6486p51) obj;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    C6486p51 c6486p51 = (C6486p51) rk1;
                    if (c6486p51 != null) {
                        g2 = null;
                    } else {
                        String str = c4234g51.a;
                        String str2 = c4234g51.e instanceof C2730a51 ? " [awaaz se sirf off]" : "";
                        StringBuilder g3 = AbstractC8232w42.g("- ", str, " (");
                        g3.append(c4234g51.b);
                        g3.append("): ");
                        g2 = AbstractC6454oy.g(g3, c6486p51.b, str2);
                    }
                    if (g2 != null) {
                        collection.add(g2);
                    }
                    if (it.hasNext()) {
                        c4234g51 = (C4234g51) it.next();
                        c7985v51.Q = c512;
                        c7985v51.R = collection;
                        c7985v51.S = it;
                        c7985v51.T = c4234g51;
                        c7985v51.W = 1;
                        obj = c512.g(c4234g51, c7985v51);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        rk1 = (C6486p51) obj;
                        if (rk1 instanceof RK1) {
                        }
                        C6486p51 c6486p512 = (C6486p51) rk1;
                        if (c6486p512 != null) {
                        }
                        if (g2 != null) {
                        }
                        if (it.hasNext()) {
                            List list = (List) collection;
                            List list2 = AbstractC6236o51.a;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list2) {
                                if (TX2.b(((C4234g51) obj2).e, X41.c)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            String R = SK.R(arrayList2, ", ", null, null, P31.c0, 30);
                            List<C4234g51> list3 = AbstractC6236o51.a;
                            ArrayList arrayList3 = new ArrayList();
                            for (C4234g51 c4234g512 : list3) {
                                U03 u03 = c4234g512.e;
                                Y41 y41 = u03 instanceof Y41 ? (Y41) u03 : null;
                                String str3 = y41 != null ? c4234g512.b + " → " + y41.b : null;
                                if (str3 != null) {
                                    arrayList3.add(str3);
                                }
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Meri settings, abhi (ye sab main awaaz se badal sakti hoon):\n", SK.R(list, "\n", null, null, null, 62), "\n\nSirf Settings me (awaaz se nahi): ", R, ".\nDoosre tools se: "), SK.R(arrayList3, ", ", null, null, null, 62), ".\nUser ko poori list mat padho — jo poocha wahi batao."), true);
                        }
                    }
                }
            }
        }
        c51 = this;
        c7985v51 = new C7985v51(c51, cs);
        Object obj3 = c7985v51.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7985v51.W;
        if (i2 != 0) {
        }
    }

    public final List k(C4234g51 c4234g51) {
        ArrayList arrayList;
        String str = c4234g51.a;
        int hashCode = str.hashCode();
        H30 h30 = H30.N;
        switch (hashCode) {
            case -1613589672:
                if (!str.equals("language")) {
                    return h30;
                }
                IW1.g.getClass();
                List<C7266sD0> list = IW1.T0;
                arrayList = new ArrayList(UK.t(list, 10));
                for (C7266sD0 c7266sD0 : list) {
                    String str2 = c7266sD0.a;
                    List m = TK.m(str2, c7266sD0.d);
                    List list2 = (List) h.get(c7266sD0.a);
                    if (list2 == null) {
                        list2 = h30;
                    }
                    arrayList.add(new C2981b51(str2, SK.d0(list2, m)));
                }
                break;
            case -1037596717:
                if (!str.equals("text_size")) {
                    return h30;
                }
                C2980b50 c2980b50 = Z51.U;
                arrayList = new ArrayList(UK.t(c2980b50, 10));
                C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
                while (c2957b0.hasNext()) {
                    Z51 z51 = (Z51) c2957b0.next();
                    String str3 = z51.N;
                    List m2 = TK.m(str3, z51.O);
                    List list3 = (List) j.get(z51.N);
                    if (list3 == null) {
                        list3 = h30;
                    }
                    arrayList.add(new C2981b51(str3, SK.d0(list3, m2)));
                }
                break;
            case -681739346:
                if (!str.equals("default_persona")) {
                    return h30;
                }
                IW1.g.getClass();
                ArrayList e2 = UU1.e();
                ArrayList arrayList2 = new ArrayList(UK.t(e2, 10));
                Iterator it = e2.iterator();
                while (it.hasNext()) {
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                    String str4 = (String) c1727Qp1.N;
                    arrayList2.add(new C2981b51(str4, TK.m(str4, (String) c1727Qp1.O)));
                }
                return arrayList2;
            case 110327241:
                if (!str.equals("theme")) {
                    return h30;
                }
                List<O31> list4 = AbstractC2985b61.a;
                arrayList = new ArrayList(UK.t(list4, 10));
                for (O31 o31 : list4) {
                    String str5 = o31.a;
                    List m3 = TK.m(str5, o31.b);
                    List list5 = (List) i.get(o31.a);
                    if (list5 == null) {
                        list5 = h30;
                    }
                    arrayList.add(new C2981b51(str5, SK.d0(list5, m3)));
                }
                break;
            case 112386354:
                if (!str.equals("voice")) {
                    return h30;
                }
                List list6 = AbstractC2688Zv2.a;
                ArrayList<C3702dy2> arrayList3 = AbstractC0600Ft1.b((EnumC0392Dt1) this.b.a()) ? AbstractC2688Zv2.b : AbstractC2688Zv2.c;
                ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                for (C3702dy2 c3702dy2 : arrayList3) {
                    String str6 = c3702dy2.a;
                    arrayList4.add(new C2981b51(str6, TK.m(str6, c3702dy2.b)));
                }
                return arrayList4;
            case 550695807:
                return !str.equals("typing_speed") ? h30 : TK.m(new C2981b51("slow", TK.m("slow", "dheere", "dheema", "aaram se")), new C2981b51("normal", TK.m("normal", "medium", "default", "theek")), new C2981b51("fast", TK.m("fast", "tez", "jaldi", "quick")));
            default:
                return h30;
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x0091. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0021. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(C4234g51 c4234g51, String str, CS cs) {
        C8735y51 c8735y51;
        int i2;
        C51 c51;
        boolean z;
        if (cs instanceof C8735y51) {
            c8735y51 = (C8735y51) cs;
            int i3 = c8735y51.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8735y51.U = i3 - Integer.MIN_VALUE;
                Object obj = c8735y51.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8735y51.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                switch (i2) {
                    case 0:
                        LX2.c(obj);
                        boolean b = TX2.b(str, "on");
                        String str2 = c4234g51.a;
                        int hashCode = str2.hashCode();
                        Context context = this.a;
                        switch (hashCode) {
                            case -2129824986:
                                if (str2.equals("floating_orb")) {
                                    IW1 h2 = h();
                                    c8735y51.U = 7;
                                    return DT2.c(UU1.a(IW1.g, h2.a), new TV1(b, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -2101543925:
                                if (str2.equals("echo_guard")) {
                                    IW1 h3 = h();
                                    c8735y51.U = 9;
                                    return h3.J(b, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -2076339863:
                                if (str2.equals("battery_saver_wake_word")) {
                                    AbstractC4088fV2.g(context, "keep_wake_word", b);
                                    return c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -1613589672:
                                if (str2.equals("language")) {
                                    IW1 h4 = h();
                                    c8735y51.U = 2;
                                    return h4.M(str, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -1186110119:
                                if (str2.equals("auto_update")) {
                                    try {
                                        context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putBoolean("auto_download", b).apply();
                                    } catch (Throwable unused) {
                                    }
                                    if (b) {
                                        KX2.d(this.d, null, 0, new C8985z51(this, null), 3);
                                    }
                                    return c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -1037596717:
                                if (str2.equals("text_size")) {
                                    RV rv = AbstractC7349sY.a;
                                    C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                                    B51 b51 = new B51(this, str, null);
                                    c8735y51.U = 16;
                                    return KX2.h(c2646Zl0, b51, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -870907421:
                                if (str2.equals("battery_saver")) {
                                    AbstractC4088fV2.g(context, "enabled", b);
                                    return c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -681739346:
                                if (str2.equals("default_persona")) {
                                    IW1 h5 = h();
                                    c8735y51.U = 3;
                                    return DT2.c(UU1.a(IW1.g, h5.a), new PV1(str, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -450947798:
                                if (str2.equals("call_announce")) {
                                    IW1 h6 = h();
                                    c8735y51.U = 5;
                                    return DT2.c(UU1.a(IW1.g, h6.a), new JV1(b, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -328926129:
                                if (str2.equals("memory_auto_save")) {
                                    IW1 h7 = h();
                                    c8735y51.U = 6;
                                    return h7.O(b, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case -163871951:
                                if (str2.equals("recording_mode")) {
                                    IW1 h8 = h();
                                    c8735y51.Q = this;
                                    c8735y51.R = b;
                                    c8735y51.U = 10;
                                    if (h8.J(b, c8735y51) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c51 = this;
                                    z = b;
                                    IW1 h9 = c51.h();
                                    c8735y51.Q = null;
                                    c8735y51.U = 11;
                                    return DT2.c(UU1.a(IW1.g, h9.a), new C8839yV1(z, null), c8735y51) != enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 110327241:
                                if (str2.equals("theme")) {
                                    RV rv2 = AbstractC7349sY.a;
                                    C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
                                    A51 a51 = new A51(this, str, null);
                                    c8735y51.U = 15;
                                    return KX2.h(c2646Zl02, a51, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 112386354:
                                if (str2.equals("voice")) {
                                    IW1 h10 = h();
                                    EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) this.b.a();
                                    c8735y51.U = 1;
                                    return DT2.c(UU1.a(IW1.g, h10.a), new BW1(enumC0392Dt1, str, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 224120527:
                                if (str2.equals("edge_glow")) {
                                    IW1 h11 = h();
                                    c8735y51.U = 8;
                                    return DT2.c(UU1.a(IW1.g, h11.a), new RV1(b, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 253745996:
                                if (str2.equals("assistant_name")) {
                                    IW1 h12 = h();
                                    c8735y51.U = 4;
                                    return h12.I(str, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 353190686:
                                if (str2.equals("call_speaker")) {
                                    C0398Dv c0398Dv = C0398Dv.a;
                                    C0398Dv.m(context, b);
                                    return c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 550695807:
                                if (str2.equals("typing_speed")) {
                                    IW1 h13 = h();
                                    c8735y51.U = 14;
                                    return DT2.c(UU1.a(IW1.g, h13.a), new C7593tW1(str, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 1092346768:
                                if (str2.equals("realistic_typing")) {
                                    IW1 h14 = h();
                                    c8735y51.U = 13;
                                    return DT2.c(UU1.a(IW1.g, h14.a), new C6594pW1(b, null), c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            case 1094361717:
                                if (str2.equals("start_on_boot")) {
                                    IW1 h15 = h();
                                    c8735y51.U = 12;
                                    return h15.Q(b, c8735y51) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                            default:
                                throw new IllegalStateException(("no writer for " + c4234g51.a).toString());
                        }
                    case 1:
                        LX2.c(obj);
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
                        z = c8735y51.R;
                        c51 = c8735y51.Q;
                        LX2.c(obj);
                        IW1 h92 = c51.h();
                        c8735y51.Q = null;
                        c8735y51.U = 11;
                        if (DT2.c(UU1.a(IW1.g, h92.a), new C8839yV1(z, null), c8735y51) != enumC7579tT) {
                        }
                        break;
                    case 11:
                        LX2.c(obj);
                    case 12:
                        LX2.c(obj);
                    case TYPE_UINT32_VALUE:
                        LX2.c(obj);
                    case TYPE_ENUM_VALUE:
                        LX2.c(obj);
                    case 15:
                        LX2.c(obj);
                    case 16:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8735y51 = new C8735y51(this, cs);
        Object obj2 = c8735y51.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8735y51.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        switch (i2) {
        }
    }
}
