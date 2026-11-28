package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Cs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0285Cs2 implements InterfaceC6659pm2 {
    public final Context a;
    public final long b = 2000;
    public final List c = Collections.singletonList("set_user_name");

    public C0285Cs2(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x015a, code lost:
    
        if (r5.contains("u") != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015c, code lost:
    
        if (r2 != false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0144 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0124Be1 e(String str) {
        String str2;
        String str3;
        String str4;
        boolean z;
        int size;
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        C8266wD0 c8266wD0 = C8266wD0.a;
        ArrayList a = C8266wD0.a(60000L, currentTimeMillis);
        String str5 = C8266wD0.b;
        Object obj = null;
        if (str5 == null || currentTimeMillis - C8266wD0.c > 60000) {
            str5 = null;
        }
        ArrayList d0 = SK.d0(TK.n(str5), a);
        String str6 = C8266wD0.e;
        if (str6 == null || currentTimeMillis - C8266wD0.f > 60000) {
            str6 = null;
        }
        C0228Ce1 c0228Ce1 = C0228Ce1.a;
        boolean z2 = str6 != null && C8266wD0.f >= C8266wD0.c;
        String F = C3841eW2.F(1, currentTimeMillis);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            String str7 = (String) it.next();
            C0228Ce1 c0228Ce12 = C0228Ce1.a;
            arrayList.add(C0228Ce1.b(str7));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((List) next).isEmpty()) {
                arrayList2.add(next);
            }
        }
        if (z2) {
            return new C0124Be1(2);
        }
        if (arrayList2.isEmpty()) {
            return new C0124Be1(1);
        }
        String obj2 = F != null ? AbstractC1564Pa2.s0(F).toString() : null;
        String str8 = "";
        if (obj2 == null) {
            obj2 = "";
        }
        int length = obj2.length();
        Set set = C0228Ce1.b;
        if (length != 0) {
            ArrayList b = C0228Ce1.b(obj2);
            if (!AbstractC1564Pa2.y(obj2, '?')) {
                if (!b.isEmpty()) {
                    Iterator it3 = b.iterator();
                    while (it3.hasNext()) {
                        if (C0228Ce1.f.contains((String) it3.next())) {
                        }
                    }
                }
                z = false;
                size = b.size();
                i = 0;
                loop3: while (true) {
                    if (i >= size) {
                        if (set.contains(b.get(i)) && z && !SK.D(C0228Ce1.e, SK.N(i - 1, b))) {
                            break;
                        }
                        if (AbstractC2396Xa2.u((String) b.get(i), "bula", false) && !b.isEmpty()) {
                            Iterator it4 = b.iterator();
                            while (it4.hasNext()) {
                                if (C0228Ce1.g.contains((String) it4.next())) {
                                    break loop3;
                                }
                            }
                        }
                        i++;
                    } else if (b.contains("call")) {
                        if (!b.contains("you")) {
                        }
                    }
                }
                if (((List) SK.S(arrayList2)).size() <= 8) {
                    return new C0124Be1(3);
                }
            }
            z = true;
            size = b.size();
            i = 0;
            loop3: while (true) {
                if (i >= size) {
                }
                i++;
            }
            if (((List) SK.S(arrayList2)).size() <= 8) {
            }
        }
        ArrayList u = UK.u(arrayList2);
        C6534pH1 c6534pH1 = AbstractC5160jn0.a;
        if (!AbstractC5160jn0.d.a(AbstractC5749m82.h(AbstractC5749m82.e(SK.R(d0, " . ", null, null, null, 62))))) {
            int size2 = u.size();
            int i2 = 0;
            loop5: while (true) {
                Set set2 = C0228Ce1.d;
                Set set3 = C0228Ce1.c;
                if (i2 >= size2) {
                    ArrayList b2 = C0228Ce1.b(str);
                    Iterator it5 = b2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next2 = it5.next();
                        if (!C0228Ce1.n.contains((String) next2)) {
                            obj = next2;
                            break;
                        }
                    }
                    String str9 = (String) obj;
                    if (str9 == null) {
                        String str10 = (String) SK.M(b2);
                        if (str10 != null) {
                            str8 = str10;
                        }
                    } else {
                        str8 = str9;
                    }
                    int i3 = 7;
                    if (str8.length() == 0) {
                        return new C0124Be1(7);
                    }
                    Iterator it6 = arrayList2.iterator();
                    boolean z3 = false;
                    boolean z4 = false;
                    while (it6.hasNext()) {
                        List list = (List) it6.next();
                        int size3 = list.size();
                        for (int i4 = 0; i4 < size3; i4++) {
                            Map map = AbstractC5749m82.a;
                            if (AbstractC5749m82.d(str8, Collections.singletonList(list.get(i4)))) {
                                int i5 = i4 + 1;
                                while (SK.D(C0228Ce1.l, SK.N(i5, list))) {
                                    i5++;
                                }
                                if (!SK.D(C0228Ce1.k, SK.N(i5, list)) && !SK.D(C0228Ce1.m, SK.N(i4 - 1, list))) {
                                    Iterable k = TK.k(list);
                                    if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                                        C8954yy0 it7 = k.iterator();
                                        while (it7.P) {
                                            int a2 = it7.a();
                                            if (set.contains(list.get(a2))) {
                                                int i6 = a2 - 1;
                                                if (!SK.D(set3, SK.N(i6, list)) && !SK.D(set2, SK.N(i6, list))) {
                                                }
                                            }
                                        }
                                    }
                                    return new C0124Be1(5);
                                }
                                z3 = true;
                                z4 = true;
                            }
                        }
                    }
                    if (z3 && z4) {
                        i3 = 6;
                    }
                    return new C0124Be1(i3);
                }
                String str11 = (String) u.get(i2);
                if (set.contains(str11) && ((str4 = (String) SK.N(i2 - 1, u)) == null || (!set3.contains(str4) && !set2.contains(str4)))) {
                    break;
                }
                boolean b3 = TX2.b(str11, "main");
                Set set4 = C0228Ce1.j;
                if (b3 || TX2.b(str11, "mai")) {
                    for (int i7 = 1; i7 < 3; i7++) {
                        if (SK.D(C0228Ce1.h, SK.N(i2 + i7 + 1, u))) {
                            Iterable c8704xy0 = new C8704xy0(1, i7, 1);
                            if (!(c8704xy0 instanceof Collection) || !((Collection) c8704xy0).isEmpty()) {
                                C8954yy0 it8 = c8704xy0.iterator();
                                while (it8.P) {
                                    if (set4.contains(u.get(it8.a() + i2))) {
                                        break;
                                    }
                                }
                                break loop5;
                            }
                            break loop5;
                        }
                    }
                }
                if (TX2.b(str11, "i")) {
                    int i8 = i2 + 1;
                    if ((TX2.b(SK.N(i8, u), "am") || TX2.b(SK.N(i8, u), "m")) && (str3 = (String) SK.N(i2 + 2, u)) != null && !set4.contains(str3)) {
                        break;
                    }
                }
                if (TX2.b(str11, "bol") && SK.D(C0228Ce1.i, SK.N(i2 + 1, u)) && (str2 = (String) SK.N(i2 - 1, u)) != null && !set4.contains(str2)) {
                    break;
                }
                i2++;
            }
        }
        return new C0124Be1(4);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("set_user_name"));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C0181Bs2 c0181Bs2;
        Object obj;
        int i;
        String k;
        C0285Cs2 c0285Cs2;
        AbstractC8932ys2 abstractC8932ys2;
        if (cs instanceof C0181Bs2) {
            c0181Bs2 = (C0181Bs2) cs;
            int i2 = c0181Bs2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0181Bs2.U = i2 - Integer.MIN_VALUE;
                obj = c0181Bs2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0181Bs2.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "set_user_name")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    k = AbstractC8195vw.k("name", jSONObject);
                    if (k.length() == 0 || k.length() > 30) {
                        return AbstractC8195vw.s("success", "message", "Naam khaali ya bahut lamba hai — user se seedha ek naam pucho.", false);
                    }
                    String c = C8266wD0.c(3, 0L);
                    if (AbstractC5160jn0.a(c)) {
                        Map map = AbstractC5749m82.a;
                        if (c == null) {
                            c = "";
                        }
                        if (!AbstractC5160jn0.d.a(AbstractC5749m82.h(AbstractC5749m82.e(c)))) {
                            W5.c("NAME set_user_name refused: the user's words name the assistant");
                            JSONObject s = AbstractC8195vw.s("success", "message", "Ye naam ('" + k + "') user ne TUMHARA rakha hai, apna nahi - isliye user ka naam NAHI badla, kuch save nahi hua. Tumhara naam badalne ka tool alag hai: run_tool(tool=\"maya_settings\", args_json='{\"action\":\"set\",\"key\":\"assistant_name\",\"value\":\"" + k + "\"}'). ABHI wahi chalao aur uska result batao. (User ne sach me apna naam bataya tha to ek baar pooch lo 'aapka naam?' aur phir ye tool chalao.)", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                    }
                    c0181Bs2.Q = this;
                    c0181Bs2.R = k;
                    c0181Bs2.U = 1;
                    obj = d(k, c0181Bs2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0285Cs2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC8932ys2 = (AbstractC8932ys2) c0181Bs2.Q;
                        LX2.c(obj);
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Naam save ho gaya: ", ((C8432ws2) abstractC8932ys2).a, ". Ab se isi naam se bulao."), true);
                    }
                    k = c0181Bs2.R;
                    c0285Cs2 = (C0285Cs2) c0181Bs2.Q;
                    LX2.c(obj);
                }
                if (AT0.a(((C0124Be1) obj).a)) {
                    C0228Ce1 c0228Ce1 = C0228Ce1.a;
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Naam save NAHI hua: user ne ye naam ('", k, "') bola hi nahi, isliye user ka naam waisa hi hai jaisa tha. User ko ye mat batao ki naam badla ya badal rahi ho. Agar sach me naam chahiye to ek baar pooch lo 'aapka naam?' aur jawab milne par hi ye tool dobara chalao; warna baat wahin se jaari rakho."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                    }
                    return s2;
                }
                IW1 d = IW1.g.d(c0285Cs2.a);
                Map map2 = AbstractC9182zs2.a;
                AbstractC8932ys2 a = AbstractC9182zs2.a(k, GD1.a("ownerMode"));
                if (a.equals(C8682xs2.a)) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k, "' naam reserved hai — ye Maya ke creator ka naam hai aur sirf unke apne phone pe set ho sakta hai. Pyaar se bolo ki ye naam nahi rakh sakti, aur koi aur naam ya nickname pucho. Isko yaad me bhi mat likho."), false);
                }
                if (!(a instanceof C8432ws2)) {
                    throw new RuntimeException();
                }
                c0181Bs2.Q = a;
                c0181Bs2.R = null;
                c0181Bs2.U = 2;
                if (d.S(((C8432ws2) a).a, c0181Bs2) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC8932ys2 = a;
                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Naam save ho gaya: ", ((C8432ws2) abstractC8932ys2).a, ". Ab se isi naam se bulao."), true);
            }
        }
        c0181Bs2 = new C0181Bs2(this, cs);
        obj = c0181Bs2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0181Bs2.U;
        if (i != 0) {
        }
        if (AT0.a(((C0124Be1) obj).a)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x009a -> B:10:0x009c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        C0077As2 c0077As2;
        C0285Cs2 c0285Cs2;
        int i;
        C0077As2 c0077As22;
        C0285Cs2 c0285Cs22;
        long currentTimeMillis;
        C0124Be1 e;
        String str2;
        int i2;
        long currentTimeMillis2;
        long j;
        int i3;
        C0124Be1 c0124Be1;
        long j2;
        C0124Be1 c0124Be12;
        String str3;
        if (cs instanceof C0077As2) {
            c0077As2 = (C0077As2) cs;
            int i4 = c0077As2.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0077As2.V = i4 - Integer.MIN_VALUE;
                c0285Cs2 = this;
                Object obj = c0077As2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0077As2.V;
                int i5 = 1;
                if (i != 0) {
                    LX2.c(obj);
                    c0077As22 = c0077As2;
                    c0285Cs22 = c0285Cs2;
                    currentTimeMillis = System.currentTimeMillis();
                    e = e(str);
                    str2 = str;
                    i2 = e.a;
                    if (AT0.a(i2)) {
                    }
                    C0228Ce1 c0228Ce1 = C0228Ce1.a;
                    currentTimeMillis2 = System.currentTimeMillis();
                    C8266wD0 c8266wD0 = C8266wD0.a;
                    j = C8266wD0.c;
                    if (e.a != i5) {
                    }
                    C0285Cs2 c0285Cs23 = c0285Cs22;
                    c0124Be1 = e;
                    j2 = currentTimeMillis;
                    if (C0228Ce1.a(currentTimeMillis2, currentTimeMillis, j, c0285Cs22.b, i3)) {
                    }
                    File file = W5.a;
                    c0124Be12 = c0124Be1;
                    switch (c0124Be12.a) {
                    }
                    W5.c("NAME gate " + str3 + " waited_ms=" + (System.currentTimeMillis() - j2));
                    return c0124Be12;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = c0077As2.S;
                String str4 = c0077As2.R;
                C0285Cs2 c0285Cs24 = c0077As2.Q;
                LX2.c(obj);
                str2 = str4;
                currentTimeMillis = j3;
                c0285Cs22 = c0285Cs24;
                c0077As22 = c0077As2;
                int i6 = 1;
                c0285Cs22.getClass();
                e = e(str2);
                i5 = i6;
                i2 = e.a;
                if (AT0.a(i2) || i2 == i5) {
                    C0228Ce1 c0228Ce12 = C0228Ce1.a;
                    currentTimeMillis2 = System.currentTimeMillis();
                    C8266wD0 c8266wD02 = C8266wD0.a;
                    j = C8266wD0.c;
                    i3 = e.a != i5 ? i5 : 0;
                    C0285Cs2 c0285Cs232 = c0285Cs22;
                    c0124Be1 = e;
                    j2 = currentTimeMillis;
                    if (C0228Ce1.a(currentTimeMillis2, currentTimeMillis, j, c0285Cs22.b, i3)) {
                        c0077As22.Q = c0285Cs232;
                        c0077As22.R = str2;
                        c0077As22.S = j2;
                        i6 = 1;
                        c0077As22.V = 1;
                        if (AbstractC4040fJ2.d(100L, c0077As22) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        currentTimeMillis = j2;
                        c0285Cs22 = c0285Cs232;
                        c0285Cs22.getClass();
                        e = e(str2);
                        i5 = i6;
                        i2 = e.a;
                        if (AT0.a(i2)) {
                        }
                        C0228Ce1 c0228Ce122 = C0228Ce1.a;
                        currentTimeMillis2 = System.currentTimeMillis();
                        C8266wD0 c8266wD022 = C8266wD0.a;
                        j = C8266wD0.c;
                        if (e.a != i5) {
                        }
                        C0285Cs2 c0285Cs2322 = c0285Cs22;
                        c0124Be1 = e;
                        j2 = currentTimeMillis;
                        if (C0228Ce1.a(currentTimeMillis2, currentTimeMillis, j, c0285Cs22.b, i3)) {
                        }
                    }
                } else {
                    c0124Be1 = e;
                    j2 = currentTimeMillis;
                }
                File file2 = W5.a;
                c0124Be12 = c0124Be1;
                switch (c0124Be12.a) {
                    case 1:
                        str3 = "no_words";
                        break;
                    case 2:
                        str3 = "typed";
                        break;
                    case 3:
                        str3 = "answered_her";
                        break;
                    case 4:
                        str3 = "naming";
                        break;
                    case 5:
                        str3 = "said_name";
                        break;
                    case 6:
                        str3 = "other_person";
                        break;
                    case 7:
                        str3 = "not_said";
                        break;
                    default:
                        throw null;
                }
                W5.c("NAME gate " + str3 + " waited_ms=" + (System.currentTimeMillis() - j2));
                return c0124Be12;
            }
        }
        c0285Cs2 = this;
        c0077As2 = new C0077As2(c0285Cs2, cs);
        Object obj2 = c0077As2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0077As2.V;
        int i52 = 1;
        if (i != 0) {
        }
    }
}
