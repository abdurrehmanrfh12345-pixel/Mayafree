package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WO0 implements InterfaceC6659pm2 {
    public static final List c = TK.m("record_macro", "save_macro", "undo_last_step", "cancel_recording", "play_macro", "list_macros", "show_macro", "delete_macro");
    public final WW0 a;
    public final List b = c;

    public WO0(WW0 ww0) {
        this.a = ww0;
    }

    public static Map d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return I30.N;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = (AbstractC1564Pa2.y(obj, '=') ? AbstractC1564Pa2.d0(obj, new char[]{';'}, 0, 6) : Collections.singletonList(obj)).iterator();
        while (it.hasNext()) {
            String obj2 = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (obj2.length() != 0) {
                int K = AbstractC1564Pa2.K(obj2, '=', 0, false, 6);
                if (K > 0) {
                    String obj3 = AbstractC1564Pa2.s0(obj2.substring(0, K)).toString();
                    String obj4 = AbstractC1564Pa2.s0(obj2.substring(K + 1)).toString();
                    if (obj3.length() > 0 && obj4.length() > 0) {
                        linkedHashMap.put(obj3, obj4);
                    }
                } else {
                    linkedHashMap.put("*", obj2);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("record_macro"), C0573Fm2.a("save_macro"), C0573Fm2.a("undo_last_step"), C0573Fm2.a("cancel_recording"), C0573Fm2.a("play_macro"), C0573Fm2.a("list_macros"), C0573Fm2.a("show_macro"), C0573Fm2.a("delete_macro"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        String str2;
        String k;
        C1727Qp1 c1727Qp1;
        int i = 0;
        String str3 = null;
        UO0 uo0 = null;
        switch (str.hashCode()) {
            case -2115491234:
                if (str.equals("record_macro")) {
                    String k2 = AbstractC8195vw.k("name", jSONObject);
                    if (k2.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Task ka naam bata do — kis naam se yaad rakhun?", false);
                    }
                    String k3 = AbstractC8195vw.k("intent", jSONObject);
                    List d0 = AbstractC1564Pa2.d0(jSONObject.optString("param_name"), new char[]{',', ';'}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = d0.iterator();
                    while (it.hasNext()) {
                        String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
                        if (obj.length() == 0) {
                            obj = null;
                        }
                        if (obj != null) {
                            arrayList.add(obj);
                        }
                    }
                    String y = this.a.y(k2, k3, arrayList);
                    return y == null ? AbstractC8195vw.s("success", "message", "Theek hai, dekh rahi hoon 👀 — ab kar ke dikhao, main seekh rahi hoon.", true) : AbstractC8195vw.s("success", "message", y, false);
                }
                break;
            case -423471048:
                if (str.equals("delete_macro")) {
                    String k4 = AbstractC8195vw.k("name", jSONObject);
                    MayaForegroundService mayaForegroundService = this.a.a;
                    TO0 to0 = mayaForegroundService.q1;
                    if (to0 == null) {
                        to0 = null;
                    }
                    QO0 e = to0.e(k4);
                    if (e == null) {
                        str3 = AbstractC1815Rl1.g("'", k4, "' naam ka task mila hi nahi.");
                    } else if (e.i) {
                        str3 = AbstractC6454oy.g(new StringBuilder("'"), e.b, "' built-in task hai — ye app ke saath aata hai aur delete nahi hota. Badalna ho to isi naam se dobara sikha do.");
                    } else {
                        TO0 to02 = mayaForegroundService.q1;
                        if (to02 == null) {
                            to02 = null;
                        }
                        to02.d(e.a);
                    }
                    return str3 == null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k4, "' wala task hata diya."), true) : AbstractC8195vw.s("success", "message", str3, false);
                }
                break;
            case 274128104:
                if (str.equals("list_macros")) {
                    TO0 to03 = this.a.a.q1;
                    List a = (to03 != null ? to03 : null).a();
                    return AbstractC8195vw.s("success", "message", a.isEmpty() ? "Abhi tak koi task nahi sikhaya hai. Bolo 'ye task seekho' kuch sikhane ke liye." : AbstractC1815Rl1.g("Ye tasks aate hain mujhe: ", SK.R(a, ", ", null, null, ZR0.l0, 30), "."), true);
                }
                break;
            case 1119676426:
                if (str.equals("show_macro")) {
                    WW0 ww0 = this.a;
                    String k5 = AbstractC8195vw.k("name", jSONObject);
                    TO0 to04 = ww0.a.q1;
                    if (to04 == null) {
                        to04 = null;
                    }
                    QO0 e2 = to04.e(k5);
                    if (e2 == null) {
                        k = AbstractC1815Rl1.g("'", k5, "' naam ka task mila nahi — list_macros se dekho kya kya sikhaya hai.");
                    } else {
                        List list = e2.e;
                        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                        for (Object obj2 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                TK.s();
                                throw null;
                            }
                            arrayList2.add(i2 + ") " + MayaForegroundService.M1((UO0) obj2));
                            i = i2;
                        }
                        String R = SK.R(arrayList2, "; ", null, null, null, 62);
                        List b = e2.b();
                        List list2 = b.isEmpty() ^ true ? b : null;
                        if (list2 == null || (str2 = AbstractC1815Rl1.g(" Har baar poochhne wali cheezein: ", SK.R(list2, ", ", null, null, null, 62), ".")) == null) {
                            str2 = "";
                        }
                        int size = list.size();
                        StringBuilder sb = new StringBuilder("'");
                        AbstractC6454oy.h(size, e2.b, "' (", " steps): ", sb);
                        k = AbstractC5894mj.k(R, ".", str2, sb);
                    }
                    return AbstractC8195vw.s("success", "message", k, true);
                }
                break;
            case 1301239404:
                if (str.equals("cancel_recording")) {
                    C1727Qp1 b2 = this.a.b();
                    return AbstractC8195vw.s("success", "message", (String) b2.O, ((Boolean) b2.N).booleanValue());
                }
                break;
            case 1406529162:
                if (str.equals("save_macro")) {
                    return KX2.h(C0652Gg1.O, new VO0(this, jSONObject, null), cs);
                }
                break;
            case 1719230778:
                if (str.equals("undo_last_step")) {
                    MayaForegroundService mayaForegroundService2 = this.a.a;
                    synchronized (mayaForegroundService2.s1) {
                        if (mayaForegroundService2.t1) {
                            synchronized (mayaForegroundService2.x1) {
                                if (!mayaForegroundService2.x1.isEmpty()) {
                                    List list3 = mayaForegroundService2.x1;
                                    uo0 = (UO0) list3.remove(list3.size() - 1);
                                }
                            }
                            if (uo0 == null) {
                                c1727Qp1 = new C1727Qp1(Boolean.FALSE, "Abhi tak koi step record hi nahi hua — seedha sahi wala action karo.");
                            } else {
                                MayaForegroundService.k0(mayaForegroundService2);
                                mayaForegroundService2.G2();
                                MayaForegroundService.o2("undo → " + MayaForegroundService.M1(uo0));
                                c1727Qp1 = new C1727Qp1(Boolean.TRUE, "Aakhri step (" + MayaForegroundService.M1(uo0) + ") hata diya — ab wo step sahi se karke dikhao.");
                            }
                        } else {
                            c1727Qp1 = new C1727Qp1(Boolean.FALSE, "Abhi koi task record nahi ho raha.");
                        }
                    }
                    return AbstractC8195vw.s("success", "message", (String) c1727Qp1.O, ((Boolean) c1727Qp1.N).booleanValue());
                }
                break;
            case 1919832833:
                if (str.equals("play_macro")) {
                    String k6 = AbstractC8195vw.k("name", jSONObject);
                    C0469Em2 p = this.a.p(k6, d(jSONObject.optString("param")));
                    if (p == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Chalu kar rahi hoon '", k6, "' ✨"), true);
                    }
                    String str4 = p.a;
                    String str5 = p.b;
                    JSONObject s = AbstractC8195vw.s("success", "message", str4, false);
                    if (str5 == null || AbstractC2396Xa2.p(str5)) {
                        return s;
                    }
                    s.put("_reason", str5);
                    return s;
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }
}
