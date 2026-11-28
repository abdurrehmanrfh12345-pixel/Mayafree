package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: gg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4380gg implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("remember_app_name", "list_installed_apps", "forget_app_name");

    public C4380gg(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("remember_app_name"), C0573Fm2.a("list_installed_apps"), C0573Fm2.a("forget_app_name"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int hashCode = str.hashCode();
        if (hashCode != -1697235109) {
            if (hashCode != -1177446952) {
                if (hashCode == -974581765 && str.equals("forget_app_name")) {
                    return d(AbstractC1564Pa2.s0(jSONObject.optString("spoken_name")).toString(), cs);
                }
            } else if (str.equals("list_installed_apps")) {
                return h(AbstractC1564Pa2.s0(jSONObject.optString("filter")).toString(), cs);
            }
        } else if (str.equals("remember_app_name")) {
            return i(AbstractC8195vw.k("spoken_name", jSONObject), AbstractC1564Pa2.s0(jSONObject.optString("app")).toString(), cs);
        }
        return AbstractC8195vw.s("success", "message", "Unknown app tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        C3127bg c3127bg;
        int i;
        if (cs instanceof C3127bg) {
            c3127bg = (C3127bg) cs;
            int i2 = c3127bg.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3127bg.T = i2 - Integer.MIN_VALUE;
                Object obj = c3127bg.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3127bg.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kaunsa naam bhoolna hai?", false);
                    }
                    C2876ag g = g();
                    c3127bg.Q = str;
                    c3127bg.T = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C1893Sf(g, null, str), c3127bg);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3127bg.Q;
                    LX2.c(obj);
                }
                return !((Boolean) obj).booleanValue() ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' wala naam hata diya. Ab dobara sikha sakte ho."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' naam se kuch yaad hi nahi tha."), false);
            }
        }
        c3127bg = new C3127bg(this, cs);
        Object obj2 = c3127bg.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3127bg.T;
        if (i != 0) {
        }
        if (!((Boolean) obj2).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, CS cs) {
        C3377cg c3377cg;
        int i;
        AbstractC0550Fh abstractC0550Fh;
        if (cs instanceof C3377cg) {
            c3377cg = (C3377cg) cs;
            int i2 = c3377cg.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3377cg.T = i2 - Integer.MIN_VALUE;
                Object obj = c3377cg.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3377cg.T;
                if (i != 0) {
                    LX2.c(obj);
                    C2876ag g = g();
                    c3377cg.Q = str;
                    c3377cg.T = 1;
                    obj = g.f(str, c3377cg);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3377cg.Q;
                    LX2.c(obj);
                }
                abstractC0550Fh = (AbstractC0550Fh) obj;
                if (!(abstractC0550Fh instanceof C0238Ch)) {
                    return ((C0238Ch) abstractC0550Fh).a;
                }
                if (abstractC0550Fh instanceof C0134Bh) {
                    return new RK1(new IllegalStateException(AT0.i("'", str, "' se ek se zyada app match ho rahe hain: ", SK.R(((C0134Bh) abstractC0550Fh).a, ", ", null, null, C2085Ub.X, 30), ". User se poora naam pucho, phir dobara chalao.")));
                }
                if (abstractC0550Fh instanceof C0446Eh) {
                    return new RK1(new IllegalStateException(AbstractC1815Rl1.g("'", str, "' naam ka koi installed app nahi mila, isliye kuch yaad nahi rakha. list_installed_apps se dekho ki asli naam kya hai, ya user se app khol ke dikhane bolo aur bina app wale form me remember_app_name chalao.")));
                }
                throw new RuntimeException();
            }
        }
        c3377cg = new C3377cg(this, cs);
        Object obj2 = c3377cg.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3377cg.T;
        if (i != 0) {
        }
        abstractC0550Fh = (AbstractC0550Fh) obj2;
        if (!(abstractC0550Fh instanceof C0238Ch)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x018f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018b A[EDGE_INSN: B:27:0x018b->B:20:0x018b BREAK  A[LOOP:0: B:14:0x0175->B:26:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C3628dg c3628dg;
        int i;
        C4380gg c4380gg;
        MayaAccessibilityService mayaAccessibilityService;
        String str;
        String str2;
        ResolveInfo resolveActivity;
        ActivityInfo activityInfo;
        String str3;
        C4380gg c4380gg2;
        Iterator it;
        Object obj;
        C9127zf c9127zf;
        C4380gg c4380gg3;
        String str4;
        Iterator it2;
        if (cs instanceof C3628dg) {
            c3628dg = (C3628dg) cs;
            int i2 = c3628dg.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3628dg.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c3628dg.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3628dg.U;
                Object obj3 = null;
                if (i != 0) {
                    LX2.c(obj2);
                    C3707e c3707e = C3707e.a;
                    c3628dg.Q = this;
                    c3628dg.U = 1;
                    obj2 = C3707e.a.a(2500L, c3628dg);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4380gg = this;
                } else if (i == 1) {
                    c4380gg = (C4380gg) c3628dg.Q;
                    LX2.c(obj2);
                } else if (i == 2) {
                    str3 = c3628dg.R;
                    c4380gg2 = (C4380gg) c3628dg.Q;
                    LX2.c(obj2);
                    it = ((Iterable) obj2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((C9127zf) obj).a, str3)) {
                            break;
                        }
                    }
                    c9127zf = (C9127zf) obj;
                    if (c9127zf == null) {
                        return c9127zf;
                    }
                    C2876ag g = c4380gg2.g();
                    c3628dg.Q = c4380gg2;
                    c3628dg.R = str3;
                    c3628dg.U = 3;
                    if (KX2.h(AbstractC7349sY.b, new C2413Xf(g, null), c3628dg) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4380gg3 = c4380gg2;
                    C2876ag g2 = c4380gg3.g();
                    c3628dg.Q = str3;
                    c3628dg.R = null;
                    c3628dg.U = 4;
                    obj2 = g2.b(c3628dg);
                    if (obj2 != enumC7579tT) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = (String) c3628dg.Q;
                        LX2.c(obj2);
                        it2 = ((Iterable) obj2).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (TX2.b(((C9127zf) next).a, str4)) {
                                obj3 = next;
                                break;
                            }
                        }
                        C9127zf c9127zf2 = (C9127zf) obj3;
                        return c9127zf2 == null ? c9127zf2 : new RK1(new IllegalStateException(AbstractC1815Rl1.g("Jo screen pe hai (", str4, ") usko alag se khola nahi ja sakta. Wo app kholo jise naam dena hai, phir bolo.")));
                    }
                    str3 = c3628dg.R;
                    c4380gg3 = (C4380gg) c3628dg.Q;
                    LX2.c(obj2);
                    C2876ag g22 = c4380gg3.g();
                    c3628dg.Q = str3;
                    c3628dg.R = null;
                    c3628dg.U = 4;
                    obj2 = g22.b(c3628dg);
                    if (obj2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str3;
                    it2 = ((Iterable) obj2).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                        }
                    }
                    C9127zf c9127zf22 = (C9127zf) obj3;
                    if (c9127zf22 == null) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj2;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    return new RK1(new IllegalStateException(C3707e.e(c4380gg.a)));
                }
                if (!WZ2.a(c4380gg.a)) {
                    return new RK1(new IllegalStateException("Phone lock/band hai, to screen pe app dikh hi nahi rahi. Phone unlock karke wo app kholo, phir bolo."));
                }
                String k = mayaAccessibilityService.k();
                String obj4 = k != null ? AbstractC1564Pa2.s0(k).toString() : null;
                if (obj4 == null || AbstractC2396Xa2.p(obj4)) {
                    return new RK1(new IllegalStateException("Screen pe kaunsi app hai ye pata nahi chala. Ek baar app kholo aur phir bolo."));
                }
                Context context = c4380gg.a;
                if (obj4.equals(context.getPackageName())) {
                    str = "Abhi Maya hi screen pe hai. Pehle wo app kholo jise naam dena hai, phir bolo.";
                } else if (obj4.equals("com.android.systemui") || obj4.equals("android")) {
                    str = "Screen pe koi app nahi, system ka apna screen hai. App kholo phir bolo.";
                } else {
                    try {
                        resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 0);
                    } catch (Exception unused) {
                    }
                    if (resolveActivity != null && (activityInfo = resolveActivity.activityInfo) != null) {
                        str2 = activityInfo.packageName;
                        str = !obj4.equals(str2) ? "Ye to home screen hai. Wo app khol ke usme rehte hue bolo." : null;
                    }
                    str2 = null;
                    if (!obj4.equals(str2)) {
                    }
                }
                if (str != null) {
                    return new RK1(new IllegalStateException(str));
                }
                C2876ag g3 = c4380gg.g();
                c3628dg.Q = c4380gg;
                c3628dg.R = obj4;
                c3628dg.U = 2;
                Object b = g3.b(c3628dg);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                C4380gg c4380gg4 = c4380gg;
                str3 = obj4;
                obj2 = b;
                c4380gg2 = c4380gg4;
                it = ((Iterable) obj2).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                c9127zf = (C9127zf) obj;
                if (c9127zf == null) {
                }
            }
        }
        c3628dg = new C3628dg(this, cs);
        Object obj22 = c3628dg.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3628dg.U;
        Object obj32 = null;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj22;
        if (mayaAccessibilityService != null) {
        }
    }

    public final C2876ag g() {
        return C2876ag.i.q(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        C3878eg c3878eg;
        int i;
        String str2;
        C4380gg c4380gg;
        List list;
        ?? arrayList;
        List list2;
        String str3;
        String str4;
        List list3;
        if (cs instanceof C3878eg) {
            c3878eg = (C3878eg) cs;
            int i2 = c3878eg.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3878eg.W = i2 - Integer.MIN_VALUE;
                Object obj = c3878eg.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3878eg.W;
                if (i != 0) {
                    LX2.c(obj);
                    C2876ag g = g();
                    c3878eg.Q = this;
                    str2 = str;
                    c3878eg.R = str2;
                    c3878eg.W = 1;
                    obj = g.b(c3878eg);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4380gg = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list3 = c3878eg.T;
                        str4 = c3878eg.S;
                        list2 = (List) c3878eg.R;
                        str3 = (String) c3878eg.Q;
                        LX2.c(obj);
                        List list4 = (List) obj;
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.l(str4.length() != 0 ? AbstractC8195vw.f(list2.size(), " apps installed hain") : AbstractC8195vw.j("'", str3, "' se milte ", list3.size(), " app"), ":\n", SK.R(SK.l0(list3, 60), "\n", null, null, C2085Ub.Y, 30), list3.size() <= 60 ? AbstractC5894mj.i("\n… aur ", list3.size() - 60, " aur.") : "", list4.isEmpty() ? "" : "\n\nTumhare sikhaye naam: ".concat(SK.R(list4, ", ", null, null, C2085Ub.Z, 30))), true);
                    }
                    str2 = (String) c3878eg.R;
                    c4380gg = (C4380gg) c3878eg.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "App list abhi bani nahi hai. Thodi der baad try karo.", false);
                }
                String a = AbstractC0862Ih.a(str2);
                if (a.length() == 0) {
                    arrayList = list;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        C9127zf c9127zf = (C9127zf) obj2;
                        Map map = AbstractC0862Ih.a;
                        if (AbstractC1564Pa2.x(AbstractC0862Ih.a(c9127zf.b), a, false) || AbstractC1564Pa2.x(c9127zf.a, a, false)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' se milta koi app is phone pe nahi hai."), false);
                }
                C2876ag g2 = c4380gg.g();
                c3878eg.Q = str2;
                c3878eg.R = list;
                c3878eg.S = a;
                c3878eg.T = arrayList;
                c3878eg.W = 2;
                Object g3 = g2.g(c3878eg);
                if (g3 == enumC7579tT) {
                    return enumC7579tT;
                }
                list2 = list;
                obj = g3;
                str3 = str2;
                str4 = a;
                list3 = arrayList;
                List list42 = (List) obj;
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.l(str4.length() != 0 ? AbstractC8195vw.f(list2.size(), " apps installed hain") : AbstractC8195vw.j("'", str3, "' se milte ", list3.size(), " app"), ":\n", SK.R(SK.l0(list3, 60), "\n", null, null, C2085Ub.Y, 30), list3.size() <= 60 ? AbstractC5894mj.i("\n… aur ", list3.size() - 60, " aur.") : "", list42.isEmpty() ? "" : "\n\nTumhare sikhaye naam: ".concat(SK.R(list42, ", ", null, null, C2085Ub.Z, 30))), true);
            }
        }
        c3878eg = new C3878eg(this, cs);
        Object obj3 = c3878eg.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3878eg.W;
        if (i != 0) {
        }
        list = (List) obj3;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, CS cs) {
        C4129fg c4129fg;
        int i;
        Object f;
        C4380gg c4380gg;
        Throwable a;
        String str3;
        C9127zf c9127zf;
        String str4 = str;
        if (cs instanceof C4129fg) {
            c4129fg = (C4129fg) cs;
            int i2 = c4129fg.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4129fg.U = i2 - Integer.MIN_VALUE;
                Object obj = c4129fg.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4129fg.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kaunsa naam yaad rakhna hai? spoken_name khaali hai.", false);
                    }
                    boolean z = !AbstractC2396Xa2.p(str2);
                    c4129fg.Q = this;
                    c4129fg.R = str4;
                    if (z) {
                        c4129fg.U = 1;
                        f = e(str2, c4129fg);
                        if (f == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        c4129fg.U = 2;
                        f = f(c4129fg);
                        if (f == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    c4380gg = this;
                } else {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c9127zf = (C9127zf) c4129fg.R;
                        str3 = (String) c4129fg.Q;
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", AT0.i("Yaad rakh liya: '", str3, "' matlab ", c9127zf.b, ". Ab jab bhi bologe, seedha khol dungi."), true);
                    }
                    str4 = (String) c4129fg.R;
                    c4380gg = (C4380gg) c4129fg.Q;
                    LX2.c(obj);
                    f = ((SK1) obj).N;
                }
                a = SK1.a(f);
                if (a == null) {
                    String message = a.getMessage();
                    if (message == null) {
                        message = "App pehchan nahi paayi.";
                    }
                    return AbstractC8195vw.s("success", "message", message, false);
                }
                C9127zf c9127zf2 = (C9127zf) f;
                C2876ag g = c4380gg.g();
                String str5 = c9127zf2.a;
                c4129fg.Q = str4;
                c4129fg.R = c9127zf2;
                c4129fg.U = 3;
                if (KX2.h(AbstractC7349sY.b, new C2205Vf(str4, str5, g, c9127zf2.b, null), c4129fg) == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str4;
                c9127zf = c9127zf2;
                return AbstractC8195vw.s("success", "message", AT0.i("Yaad rakh liya: '", str3, "' matlab ", c9127zf.b, ". Ab jab bhi bologe, seedha khol dungi."), true);
            }
        }
        c4129fg = new C4129fg(this, cs);
        Object obj2 = c4129fg.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4129fg.U;
        if (i != 0) {
        }
        a = SK1.a(f);
        if (a == null) {
        }
    }
}
