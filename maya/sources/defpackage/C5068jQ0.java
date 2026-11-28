package defpackage;

import java.io.File;
import java.io.Serializable;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: jQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5068jQ0 {
    public static final List d = TK.m("justdial.", "sulekha.", "indiamart.", "facebook.com", "instagram.com", "practo.", "google.com/maps", "yelp.");
    public final C9114zb2 a;
    public final YQ1 b;
    public final InterfaceC0543Ff0 c;

    public C5068jQ0(C9114zb2 c9114zb2, YQ1 yq1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = c9114zb2;
        this.b = yq1;
        this.c = interfaceC0543Ff0;
    }

    public static TP0 b(String str) {
        return new TP0(str, "", false, false);
    }

    public static String d(String str) {
        List S = AbstractC1564Pa2.S(str);
        ArrayList arrayList = new ArrayList(UK.t(S, 10));
        Iterator it = S.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1564Pa2.u0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str2 = (String) next;
            if ((!AbstractC2396Xa2.p(str2)) && !AbstractC2396Xa2.u(AbstractC1564Pa2.w0(str2).toString(), "```", false)) {
                arrayList2.add(next);
            }
        }
        return SK.R(arrayList2, "\n", null, null, YG0.i0, 30).concat("\n");
    }

    public static String f() {
        return new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(new Date());
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f2, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0250 -> B:32:0x0255). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0285 -> B:31:0x028b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, C8683xt c8683xt, CS cs) {
        XP0 xp0;
        C5068jQ0 c5068jQ0;
        int i;
        ArrayList arrayList;
        List list2;
        Iterator it;
        int i2;
        C8683xt c8683xt2;
        ArrayList<C1727Qp1> arrayList2;
        XP0 xp02;
        C5068jQ0 c5068jQ02;
        String str;
        C5068jQ0 c5068jQ03;
        Object obj;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        Iterator it2;
        String str2;
        C6761qB2 c6761qB2;
        C8683xt c8683xt3;
        int i4;
        String str3;
        Iterator it3;
        String str4;
        String str5;
        ArrayList arrayList5;
        ArrayList arrayList6;
        C5615lb2 c5615lb2;
        if (cs instanceof XP0) {
            xp0 = (XP0) cs;
            int i5 = xp0.b0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                xp0.b0 = i5 - Integer.MIN_VALUE;
                c5068jQ0 = this;
                Object obj2 = xp0.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = xp0.b0;
                String str6 = "";
                int i6 = 1;
                if (i != 0) {
                    LX2.c(obj2);
                    ArrayList arrayList7 = new ArrayList(UK.t(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        AbstractC8195vw.w((String) it4.next(), arrayList7);
                    }
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        if (((String) next).length() > 0) {
                            arrayList8.add(next);
                        }
                    }
                    List l0 = SK.l0(SK.E(arrayList8), 5);
                    if (l0.isEmpty()) {
                        return b("Kin competitors ko dekhna hai? Naam ya website do (5 tak).");
                    }
                    ArrayList arrayList9 = new ArrayList();
                    arrayList = new ArrayList();
                    list2 = l0;
                    it = l0.iterator();
                    i2 = 0;
                    c8683xt2 = c8683xt;
                    arrayList2 = arrayList9;
                    xp02 = xp0;
                    c5068jQ02 = c5068jQ0;
                    if (!it.hasNext()) {
                    }
                } else if (i == 1) {
                    i4 = xp0.Y;
                    str2 = (String) xp0.W;
                    it2 = xp0.V;
                    arrayList4 = xp0.U;
                    arrayList3 = (ArrayList) xp0.T;
                    list2 = xp0.S;
                    c8683xt3 = (C8683xt) xp0.R;
                    c5068jQ03 = xp0.Q;
                    LX2.c(obj2);
                    str = "";
                    it3 = ((Iterable) obj2).iterator();
                    loop0: while (it3.hasNext()) {
                    }
                    VQ1 vq1 = null;
                    VQ1 vq12 = vq1;
                    if (vq12 == null) {
                    }
                    if (str3 != null) {
                    }
                } else if (i == 2) {
                    i4 = xp0.Y;
                    str2 = (String) xp0.W;
                    it2 = xp0.V;
                    arrayList4 = xp0.U;
                    arrayList3 = (ArrayList) xp0.T;
                    list2 = xp0.S;
                    c8683xt3 = (C8683xt) xp0.R;
                    c5068jQ03 = xp0.Q;
                    LX2.c(obj2);
                    str = "";
                    obj = (AbstractC7510tB2) obj2;
                    i3 = i4;
                    c8683xt2 = c8683xt3;
                    xp02 = xp0;
                    c5068jQ02 = c5068jQ03;
                    Iterator it6 = it2;
                    String str7 = str2;
                    arrayList = arrayList4;
                    it = it6;
                    if (obj instanceof C6761qB2) {
                    }
                    if (c6761qB2 == null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) xp0.T;
                        arrayList5 = (ArrayList) xp0.S;
                        arrayList6 = (ArrayList) xp0.R;
                        c5068jQ02 = xp0.Q;
                        LX2.c(obj2);
                        str4 = "";
                        c5615lb2 = (C5615lb2) obj2;
                        if (c5615lb2.a()) {
                            return new TP0(AbstractC8195vw.f(arrayList6.size(), " competitor pages padh liye, par analysis nahi ban paaya (AI brain ne jawab nahi diya). Jo dekha wo board pe hai."), str5, true, true);
                        }
                        String str8 = c5615lb2.a;
                        String str9 = str8 == null ? str4 : str8;
                        c5068jQ02.getClass();
                        return new TP0(arrayList6.size() + " competitors ke public pages padh ke gap analysis bana diya" + (arrayList5.isEmpty() ? "." : AbstractC8195vw.i(" (", arrayList5.size(), " nahi khule: ", SK.R(arrayList5, ", ", null, null, null, 62), ").")) + " Board pe hai. Ye unke pages pe likhi baaton se hai - unke prices ya reviews ka koi andaaza nahi lagaya.", AbstractC3830eU.j(str5, "---\n## AI analysis (suggestion - measured nahi)\n", d(str9)), true, !arrayList5.isEmpty());
                    }
                    int i7 = xp0.Y;
                    String str10 = xp0.X;
                    Collection collection = (Collection) xp0.W;
                    Iterator it7 = xp0.V;
                    ArrayList arrayList10 = xp0.U;
                    arrayList3 = (ArrayList) xp0.T;
                    list2 = xp0.S;
                    C8683xt c8683xt4 = (C8683xt) xp0.R;
                    C5068jQ0 c5068jQ04 = xp0.Q;
                    LX2.c(obj2);
                    str = "";
                    i3 = i7;
                    xp02 = xp0;
                    c5068jQ02 = c5068jQ04;
                    arrayList = arrayList10;
                    it = it7;
                    collection.add(new C1727Qp1(str10, obj2));
                    c8683xt2 = c8683xt4;
                    arrayList2 = arrayList3;
                    i6 = 1;
                    i2 = i3;
                    str6 = str;
                    if (!it.hasNext()) {
                        int i8 = i2 + i6;
                        String str11 = (String) it.next();
                        InterfaceC0543Ff0 interfaceC0543Ff0 = c5068jQ02.c;
                        int size = list2.size();
                        String p0 = AbstractC1564Pa2.p0(30, str11);
                        str = str6;
                        StringBuilder p = AbstractC5894mj.p(i8, size, "Competitor ", "/", ": ");
                        p.append(p0);
                        p.append("…");
                        interfaceC0543Ff0.l(p.toString());
                        AB2 ab2 = AB2.a;
                        String c = AB2.c(str11);
                        if (c != null) {
                            c5068jQ03 = c5068jQ02;
                            xp0 = xp02;
                            i4 = i8;
                            arrayList3 = arrayList2;
                            it2 = it;
                            arrayList4 = arrayList;
                            str2 = str11;
                            c8683xt3 = c8683xt2;
                            str3 = c;
                            if (str3 != null) {
                                AB2 ab22 = AB2.a;
                                xp0.Q = c5068jQ03;
                                xp0.R = c8683xt3;
                                xp0.S = list2;
                                xp0.T = arrayList3;
                                xp0.U = arrayList4;
                                xp0.V = it2;
                                xp0.W = str2;
                                xp0.X = null;
                                xp0.Y = i4;
                                xp0.b0 = 2;
                                obj2 = KX2.h(AbstractC7349sY.b, new C8010vB2(str3, null), xp0);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj = (AbstractC7510tB2) obj2;
                                i3 = i4;
                                c8683xt2 = c8683xt3;
                                xp02 = xp0;
                                c5068jQ02 = c5068jQ03;
                                Iterator it62 = it2;
                                String str72 = str2;
                                arrayList = arrayList4;
                                it = it62;
                                c6761qB2 = obj instanceof C6761qB2 ? (C6761qB2) obj : null;
                                if (c6761qB2 == null) {
                                    arrayList.add(str72);
                                    arrayList2 = arrayList3;
                                    i6 = 1;
                                    i2 = i3;
                                    str6 = str;
                                    if (!it.hasNext()) {
                                        str4 = str6;
                                        if (arrayList2.isEmpty()) {
                                            String str12 = "Kisi bhi competitor ka page nahi khula (" + SK.R(arrayList, ", ", null, null, null, 62) + ") - website ka address seedha do.";
                                            c5068jQ02.getClass();
                                            return b(str12);
                                        }
                                        StringBuilder sb = new StringBuilder();
                                        c5068jQ02.getClass();
                                        sb.append("# Competitor research\n## Kya dekha (measured " + f() + " - sirf public home/landing pages)\n");
                                        for (C1727Qp1 c1727Qp1 : arrayList2) {
                                            String str13 = (String) c1727Qp1.N;
                                            C0272Cp1 c0272Cp1 = (C0272Cp1) c1727Qp1.O;
                                            String p02 = AbstractC1564Pa2.p0(90, c0272Cp1.a);
                                            int size2 = c0272Cp1.k.size();
                                            StringBuilder o = AbstractC8195vw.o("- ", str13, ": title \"", p02, "\"; ");
                                            o.append(c0272Cp1.s);
                                            o.append(" words; ");
                                            o.append(size2);
                                            o.append(" sections; ");
                                            sb.append(o.toString());
                                            String R = SK.R(SK.l0(c0272Cp1.q, 3), ", ", null, null, null, 62);
                                            if (AbstractC2396Xa2.p(R)) {
                                                R = "none";
                                            }
                                            sb.append("schema: " + ((Object) R) + "\n");
                                        }
                                        if (!arrayList.isEmpty()) {
                                            AbstractC1815Rl1.k("- Nahi khule: ", SK.R(arrayList, ", ", null, null, null, 62), "\n", sb);
                                        }
                                        String sb2 = sb.toString();
                                        c5068jQ02.c.l("Gaps dhoondh rahi hoon…");
                                        String concat = "You are a marketing strategist for small Indian businesses. You are given what competitors' PUBLIC pages say about themselves (title, headings, opening text), and the user's own business profile. Reply in this exact board-script format, nothing else:\n'## Common services and keywords' - what most of them push\n'## Their messaging angles' - offers, guarantees, tone\n'## Content gaps' - topics they cover that the user's profile does not, and topics NOBODY covers\n'## How to be different' - 4-6 concrete content or offer ideas for the user\nEach section is '- ' lines. Simple Hinglish (Roman script), names and keywords in English. Use ONLY what is in the pages - do not invent a competitor's prices, reviews or market share. No emoji.\n\n".concat(NX2.e(c8683xt2));
                                        String R2 = SK.R(arrayList2, "\n\n", null, null, YG0.f0, 30);
                                        xp02.Q = c5068jQ02;
                                        xp02.R = arrayList2;
                                        xp02.S = arrayList;
                                        xp02.T = sb2;
                                        xp02.U = null;
                                        xp02.V = null;
                                        xp02.W = null;
                                        xp02.X = null;
                                        xp02.b0 = 4;
                                        obj2 = C9114zb2.r(c5068jQ02.a, concat, R2, xp02);
                                        if (obj2 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        str5 = sb2;
                                        arrayList5 = arrayList;
                                        arrayList6 = arrayList2;
                                        c5615lb2 = (C5615lb2) obj2;
                                        if (c5615lb2.a()) {
                                        }
                                    }
                                } else {
                                    str10 = c6761qB2.b.b;
                                    RV rv = AbstractC7349sY.a;
                                    YP0 yp0 = new YP0(c6761qB2, null);
                                    xp02.Q = c5068jQ02;
                                    xp02.R = c8683xt2;
                                    xp02.S = list2;
                                    xp02.T = arrayList3;
                                    xp02.U = arrayList;
                                    xp02.V = it;
                                    xp02.W = arrayList3;
                                    xp02.X = str10;
                                    xp02.Y = i3;
                                    xp02.b0 = 3;
                                    Object h = KX2.h(rv, yp0, xp02);
                                    if (h == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    collection = arrayList3;
                                    c8683xt4 = c8683xt2;
                                    obj2 = h;
                                    collection.add(new C1727Qp1(str10, obj2));
                                    c8683xt2 = c8683xt4;
                                    arrayList2 = arrayList3;
                                    i6 = 1;
                                    i2 = i3;
                                    str6 = str;
                                    if (!it.hasNext()) {
                                    }
                                }
                            } else {
                                i3 = i4;
                                c8683xt2 = c8683xt3;
                                obj = null;
                                xp02 = xp0;
                                c5068jQ02 = c5068jQ03;
                                Iterator it622 = it2;
                                String str722 = str2;
                                arrayList = arrayList4;
                                it = it622;
                                if (obj instanceof C6761qB2) {
                                }
                                if (c6761qB2 == null) {
                                }
                            }
                        } else {
                            String str14 = c8683xt2 != null ? c8683xt2.d : null;
                            if (str14 == null) {
                                str14 = str;
                            }
                            String obj3 = AbstractC1564Pa2.s0(str11 + " " + str14).toString();
                            xp02.Q = c5068jQ02;
                            xp02.R = c8683xt2;
                            xp02.S = list2;
                            xp02.T = arrayList2;
                            xp02.U = arrayList;
                            xp02.V = it;
                            xp02.W = str11;
                            xp02.X = null;
                            xp02.Y = i8;
                            xp02.b0 = 1;
                            Object a = c5068jQ02.b.a(obj3, 5, xp02);
                            if (a == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5068jQ03 = c5068jQ02;
                            xp0 = xp02;
                            i4 = i8;
                            arrayList3 = arrayList2;
                            it2 = it;
                            arrayList4 = arrayList;
                            str2 = str11;
                            c8683xt3 = c8683xt2;
                            obj2 = a;
                            it3 = ((Iterable) obj2).iterator();
                            loop0: while (it3.hasNext()) {
                                VQ1 next2 = it3.next();
                                VQ1 vq13 = (VQ1) next2;
                                List list3 = d;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it8 = list3.iterator();
                                    next2 = next2;
                                    while (it8.hasNext()) {
                                        Object obj4 = next2;
                                        if (AbstractC1564Pa2.x(vq13.b, (String) it8.next(), false)) {
                                            break;
                                        }
                                        next2 = obj4;
                                    }
                                    break loop0;
                                }
                                break;
                            }
                            VQ1 vq14 = null;
                            VQ1 vq122 = vq14;
                            str3 = vq122 == null ? vq122.b : null;
                            if (str3 != null) {
                            }
                        }
                    }
                }
            }
        }
        c5068jQ0 = this;
        xp0 = new XP0(c5068jQ0, cs);
        Object obj22 = xp0.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = xp0.b0;
        String str62 = "";
        int i62 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01ac -> B:30:0x01ae). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, C8683xt c8683xt, CS cs) {
        ZP0 zp0;
        int i;
        List E;
        Iterator it;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        C8683xt c8683xt2;
        C5068jQ0 c5068jQ0;
        String str3;
        String str4;
        List list;
        String str5;
        String str6;
        C5068jQ0 c5068jQ02;
        Map map;
        Iterator it2;
        DC0 dc0;
        C5615lb2 c5615lb2;
        String str7;
        if (cs instanceof ZP0) {
            zp0 = (ZP0) cs;
            int i2 = zp0.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zp0.Z = i2 - Integer.MIN_VALUE;
                Object obj = zp0.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = zp0.Z;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (obj2.length() == 0) {
                        return b("Kis service ya product ke keywords chahiye?");
                    }
                    this.c.l("Log kya search karte hain, dekh rahi hoon…");
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    Set set = EC0.a;
                    String obj3 = AbstractC1564Pa2.s0(obj2).toString();
                    Locale locale = Locale.ROOT;
                    String lowerCase = obj3.toLowerCase(locale);
                    String lowerCase2 = AbstractC1564Pa2.s0(str2).toString().toLowerCase(locale);
                    if (lowerCase.length() == 0) {
                        E = H30.N;
                    } else {
                        C5040jJ0 c5040jJ0 = new C5040jJ0();
                        c5040jJ0.add(lowerCase);
                        if (lowerCase2.length() > 0) {
                            c5040jJ0.add(lowerCase + " " + lowerCase2);
                            c5040jJ0.add(lowerCase + " in " + lowerCase2);
                            c5040jJ0.add("best " + lowerCase + " " + lowerCase2);
                            c5040jJ0.add(AbstractC5894mj.n(new StringBuilder(), lowerCase, " ", lowerCase2, " price"));
                        }
                        c5040jJ0.add(lowerCase.concat(" near me"));
                        c5040jJ0.add(lowerCase.concat(" price"));
                        c5040jJ0.add(lowerCase.concat(" cost"));
                        c5040jJ0.add("best ".concat(lowerCase));
                        c5040jJ0.add("how to ".concat(lowerCase));
                        c5040jJ0.add(lowerCase.concat(" kaise"));
                        c5040jJ0.add(lowerCase.concat(" vs"));
                        c5040jJ0.add("why ".concat(lowerCase));
                        c5040jJ0.add(lowerCase.concat(" for"));
                        E = SK.E(AbstractC4716i03.e(c5040jJ0));
                    }
                    it = E.iterator();
                    arrayList = arrayList2;
                    linkedHashSet = linkedHashSet2;
                    c8683xt2 = c8683xt;
                    c5068jQ0 = this;
                    str3 = obj2;
                    str4 = str2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str6 = (String) zp0.V;
                        map = (Map) zp0.U;
                        list = (List) zp0.T;
                        str3 = (String) zp0.S;
                        str5 = zp0.R;
                        c5068jQ02 = zp0.Q;
                        LX2.c(obj);
                        c5615lb2 = (C5615lb2) obj;
                        if (c5615lb2.a()) {
                            str7 = "";
                        } else {
                            String str8 = c5615lb2.a;
                            if (str8 == null) {
                                str8 = "";
                            }
                            c5068jQ02.getClass();
                            str7 = AbstractC5894mj.s("---\n## AI suggestions (measured nahi)\n", d(str8));
                        }
                        String j = AbstractC5894mj.j(str6, str7);
                        int size = list.size();
                        String g = AbstractC2396Xa2.p(str5) ? "" : AbstractC1815Rl1.g(" (", str5, ")");
                        String str9 = size + " real search queries mile \"" + str3 + "\"" + g + " ke liye, " + map.size() + " groups me. " + SK.R(SK.l0(map.entrySet(), 3), " ", null, null, YG0.h0, 30) + " Ye autocomplete suggestions hain - search volume ka data nahi hai, koi number andaaze se nahi diya.";
                        return !c5615lb2.a() ? new TP0(str9, j, true, false) : new TP0(AbstractC5894mj.j(str9, " Keyword plan nahi ban paaya (AI brain ne jawab nahi diya) - list poori hai."), j, true, true);
                    }
                    Iterator it3 = zp0.W;
                    LinkedHashSet linkedHashSet3 = (LinkedHashSet) zp0.V;
                    arrayList = (ArrayList) zp0.U;
                    String str10 = (String) zp0.T;
                    C8683xt c8683xt3 = (C8683xt) zp0.S;
                    String str11 = zp0.R;
                    C5068jQ0 c5068jQ03 = zp0.Q;
                    LX2.c(obj);
                    it = it3;
                    linkedHashSet = linkedHashSet3;
                    str3 = str10;
                    c8683xt2 = c8683xt3;
                    c5068jQ0 = c5068jQ03;
                    C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                    List list2 = (List) c1727Qp1.N;
                    Set set2 = (Set) c1727Qp1.O;
                    YK.w(list2, arrayList);
                    YK.w(set2, linkedHashSet);
                    str4 = str11;
                    if (it.hasNext()) {
                        String str12 = (String) it.next();
                        AB2 ab2 = AB2.a;
                        zp0.Q = c5068jQ0;
                        zp0.R = str4;
                        zp0.S = c8683xt2;
                        zp0.T = str3;
                        zp0.U = arrayList;
                        zp0.V = linkedHashSet;
                        zp0.W = it;
                        zp0.Z = 1;
                        Object h = KX2.h(AbstractC7349sY.b, new C8760yB2(str12, null), zp0);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str11 = str4;
                        obj = h;
                        C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                        List list22 = (List) c1727Qp12.N;
                        Set set22 = (Set) c1727Qp12.O;
                        YK.w(list22, arrayList);
                        YK.w(set22, linkedHashSet);
                        str4 = str11;
                        if (it.hasNext()) {
                            ArrayList a = EC0.a(str3);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it4 = a.iterator();
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                String str13 = (String) next;
                                if (str13.length() >= 3 && !EC0.a.contains(str13)) {
                                    arrayList3.add(next);
                                }
                            }
                            Set t0 = SK.t0(arrayList3);
                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0((String) it5.next()).toString().toLowerCase(Locale.ROOT), new char[]{' '}, 0, 6);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj4 : d0) {
                                    if (((String) obj4).length() > 0) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                String R = SK.R(arrayList4, " ", null, null, null, 62);
                                if (R.length() >= 3 && R.length() <= 80) {
                                    if (!t0.isEmpty()) {
                                        ArrayList a2 = EC0.a(R);
                                        if (!a2.isEmpty()) {
                                            Iterator it6 = a2.iterator();
                                            while (it6.hasNext()) {
                                                if (t0.contains((String) it6.next())) {
                                                }
                                            }
                                        }
                                    }
                                    linkedHashSet4.add(R);
                                    break;
                                }
                            }
                            List q0 = SK.q0(linkedHashSet4);
                            if (q0.size() < 6) {
                                String str14 = "Autocomplete se sirf " + q0.size() + " suggestions mile - itne me research nahi banti. Service ka naam thoda common shabdon me do (jaise 'cctv installation'), ya internet check karo.";
                                c5068jQ0.getClass();
                                return b(str14);
                            }
                            Set set3 = EC0.a;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it7 = DC0.U.iterator();
                            while (it7.hasNext()) {
                                linkedHashMap.put((DC0) it7.next(), new ArrayList());
                            }
                            Iterator it8 = q0.iterator();
                            while (it8.hasNext()) {
                                String str15 = (String) it8.next();
                                ArrayList a3 = EC0.a(str15);
                                Set t02 = SK.t0(EC0.a(str4));
                                if (SK.D(EC0.b, SK.M(a3))) {
                                    it2 = it8;
                                } else {
                                    if (!a3.isEmpty()) {
                                        Iterator it9 = a3.iterator();
                                        while (it9.hasNext()) {
                                            it2 = it8;
                                            if (!EC0.c.contains((String) it9.next())) {
                                                it8 = it2;
                                            }
                                        }
                                    }
                                    it2 = it8;
                                    if (!a3.isEmpty()) {
                                        Iterator it10 = a3.iterator();
                                        while (it10.hasNext()) {
                                            if (EC0.d.contains((String) it10.next())) {
                                                dc0 = DC0.R;
                                                break;
                                            }
                                        }
                                    }
                                    if (!a3.isEmpty()) {
                                        Iterator it11 = a3.iterator();
                                        while (it11.hasNext()) {
                                            if (EC0.e.contains((String) it11.next())) {
                                                dc0 = DC0.O;
                                                break;
                                            }
                                        }
                                    }
                                    if (!a3.contains("near") && !a3.contains("nearby")) {
                                        if (!a3.isEmpty()) {
                                            Iterator it12 = a3.iterator();
                                            while (it12.hasNext()) {
                                                if (t02.contains((String) it12.next())) {
                                                }
                                            }
                                        }
                                        dc0 = DC0.S;
                                        ((Collection) CP0.c(dc0, linkedHashMap)).add(str15);
                                        it8 = it2;
                                    }
                                    dc0 = DC0.P;
                                    ((Collection) CP0.c(dc0, linkedHashMap)).add(str15);
                                    it8 = it2;
                                }
                                dc0 = DC0.Q;
                                ((Collection) CP0.c(dc0, linkedHashMap)).add(str15);
                                it8 = it2;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                if (!((List) entry.getValue()).isEmpty()) {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Set set4 = EC0.a;
                            String R2 = SK.R(linkedHashSet, " + ", null, null, null, 62);
                            if (AbstractC2396Xa2.p(R2)) {
                                R2 = "autocomplete";
                            }
                            c5068jQ0.getClass();
                            String f = f();
                            StringBuilder sb = new StringBuilder();
                            sb.append("# Keyword research: " + str3 + (AbstractC2396Xa2.p(str4) ? "" : " - ".concat(str4)) + "\n");
                            StringBuilder sb2 = new StringBuilder("## Kya hai ye (measured ");
                            sb2.append(f);
                            sb2.append(")\n");
                            sb.append(sb2.toString());
                            sb.append("- Ye " + R2 + " ke REAL autocomplete suggestions hain - log sach me ye type karte hain.\n");
                            sb.append("- Search volume ka data NAHI hai (koi free source nahi) - isliye koi number nahi likha.\n");
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                DC0 dc02 = (DC0) entry2.getKey();
                                List list3 = (List) entry2.getValue();
                                AbstractC1815Rl1.k("## ", dc02.N, "\n", sb);
                                Iterator it13 = SK.l0(list3, 14).iterator();
                                while (it13.hasNext()) {
                                    AbstractC1815Rl1.k("- ", (String) it13.next(), "\n", sb);
                                }
                            }
                            String sb3 = sb.toString();
                            c5068jQ0.c.l(AbstractC8195vw.f(q0.size(), " keywords mile - plan bana rahi hoon…"));
                            String concat = "You are an SEO strategist for small Indian businesses. You are given REAL autocomplete queries, already grouped by intent. There is NO search-volume data - never state or imply a volume, a difficulty score or a ranking guarantee. Reply in this exact board-script format, nothing else:\n'## Primary keyword' then one '- ' line naming it and why\n'## Supporting keywords' then 5-8 '- ' lines\n'## Service page outline' then '- ' lines: suggested title (<=60 chars), meta description (<=155), H1, and 4-6 H2 sections\n'## Local FAQ' then 4-6 '- ' lines, each a question a customer would ask, taken from the queries\n'## Content ideas' then 3-5 '- ' lines (reel / blog / GBP post) mapped to a keyword\nPoints in simple Hinglish (Roman script); the keywords themselves stay exactly as given. No emoji.\n\n".concat(NX2.e(c8683xt2));
                            String str16 = AbstractC2396Xa2.p(str4) ? "not given" : str4;
                            String str17 = "SERVICE: " + str3 + "\nLOCATION: " + ((Object) str16) + "\n\nQUERIES BY INTENT:\n" + SK.R(linkedHashMap2.entrySet(), "\n", null, null, YG0.g0, 30);
                            zp0.Q = c5068jQ0;
                            zp0.R = str4;
                            zp0.S = str3;
                            zp0.T = q0;
                            zp0.U = linkedHashMap2;
                            zp0.V = sb3;
                            zp0.W = null;
                            zp0.Z = 2;
                            Object r = C9114zb2.r(c5068jQ0.a, concat, str17, zp0);
                            if (r == enumC7579tT) {
                                return enumC7579tT;
                            }
                            list = q0;
                            str5 = str4;
                            str6 = sb3;
                            obj = r;
                            c5068jQ02 = c5068jQ0;
                            map = linkedHashMap2;
                            c5615lb2 = (C5615lb2) obj;
                            if (c5615lb2.a()) {
                            }
                            String j2 = AbstractC5894mj.j(str6, str7);
                            int size2 = list.size();
                            if (AbstractC2396Xa2.p(str5)) {
                            }
                            String str92 = size2 + " real search queries mile \"" + str3 + "\"" + g + " ke liye, " + map.size() + " groups me. " + SK.R(SK.l0(map.entrySet(), 3), " ", null, null, YG0.h0, 30) + " Ye autocomplete suggestions hain - search volume ka data nahi hai, koi number andaaze se nahi diya.";
                            if (!c5615lb2.a()) {
                            }
                        }
                    }
                }
            }
        }
        zp0 = new ZP0(this, cs);
        Object obj5 = zp0.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = zp0.Z;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0304 A[LOOP:8: B:133:0x02fe->B:135:0x0304, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x054c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, C8683xt c8683xt, CS cs) {
        C2813aQ0 c2813aQ0;
        int i;
        C8683xt c8683xt2;
        C5068jQ0 c5068jQ0;
        AbstractC7510tB2 abstractC7510tB2;
        C6761qB2 c6761qB2;
        Object rk1;
        Object rk12;
        C0272Cp1 c0272Cp1;
        C8683xt c8683xt3;
        C5068jQ0 c5068jQ02;
        Object h;
        C5249k82 c5249k82;
        C6761qB2 c6761qB22;
        C8683xt c8683xt4;
        List list;
        String str2;
        String R;
        Iterator it;
        Iterator it2;
        UT1 ut1;
        C6761qB2 c6761qB23;
        String str3;
        Iterator it3;
        Iterator it4;
        C5249k82 c5249k822;
        String str4;
        if (cs instanceof C2813aQ0) {
            c2813aQ0 = (C2813aQ0) cs;
            int i2 = c2813aQ0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2813aQ0.X = i2 - Integer.MIN_VALUE;
                Object obj = c2813aQ0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2813aQ0.X;
                if (i != 0) {
                    LX2.c(obj);
                    AB2 ab2 = AB2.a;
                    String c = AB2.c(str);
                    if (c == null) {
                        return b("\"" + str + "\" URL jaisa nahi lag raha - poora address do, jaise sharmadental.in");
                    }
                    this.c.l("Page khol rahi hoon…");
                    c2813aQ0.Q = this;
                    c8683xt2 = c8683xt;
                    c2813aQ0.R = c8683xt2;
                    c2813aQ0.X = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C8010vB2(c, null), c2813aQ0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5068jQ0 = this;
                } else if (i == 1) {
                    c8683xt2 = (C8683xt) c2813aQ0.R;
                    C5068jQ0 c5068jQ03 = (C5068jQ0) c2813aQ0.Q;
                    LX2.c(obj);
                    c5068jQ0 = c5068jQ03;
                } else if (i == 2) {
                    C6761qB2 c6761qB24 = (C6761qB2) c2813aQ0.S;
                    C8683xt c8683xt5 = (C8683xt) c2813aQ0.R;
                    c5068jQ0 = (C5068jQ0) c2813aQ0.Q;
                    LX2.c(obj);
                    c6761qB2 = c6761qB24;
                    c8683xt2 = c8683xt5;
                    C0272Cp1 c0272Cp12 = (C0272Cp1) obj;
                    String str5 = c6761qB2.b.b;
                    c5068jQ0.getClass();
                    try {
                        URI uri = new URI(str5);
                        rk1 = uri.getScheme() + "://" + uri.getAuthority();
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object v0 = AbstractC1564Pa2.v0(str5, '/');
                    if (rk1 instanceof RK1) {
                        rk1 = v0;
                    }
                    String str6 = (String) rk1;
                    try {
                        rk12 = new URI(c6761qB2.b.b).getPath();
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str7 = (String) rk12;
                    String str8 = str7 != null ? "" : str7;
                    c5068jQ0.c.l("robots.txt, sitemap aur links check kar rahi hoon…");
                    C4066fQ0 c4066fQ0 = new C4066fQ0(str6, str8, c5068jQ0, c0272Cp12, c6761qB2, null);
                    c2813aQ0.Q = c5068jQ0;
                    c2813aQ0.R = c8683xt2;
                    c2813aQ0.S = c6761qB2;
                    c2813aQ0.T = c0272Cp12;
                    c2813aQ0.X = 3;
                    obj = AbstractC5815mP0.c(c4066fQ0, c2813aQ0);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0272Cp1 = c0272Cp12;
                    C5068jQ0 c5068jQ04 = c5068jQ0;
                    c8683xt3 = c8683xt2;
                    c5068jQ02 = c5068jQ04;
                    SP0 sp0 = (SP0) obj;
                    IL1 il1 = sp0.a;
                    RV rv = AbstractC7349sY.a;
                    C4568hQ0 c4568hQ0 = new C4568hQ0(c6761qB2, c0272Cp1, il1, sp0.b, sp0.c, null);
                    c2813aQ0.Q = c5068jQ02;
                    c2813aQ0.R = c8683xt3;
                    c2813aQ0.S = c6761qB2;
                    c2813aQ0.T = c0272Cp1;
                    C5249k82 c5249k823 = sp0.d;
                    c2813aQ0.U = c5249k823;
                    c2813aQ0.X = 4;
                    h = KX2.h(rv, c4568hQ0, c2813aQ0);
                    if (h != enumC7579tT) {
                    }
                } else if (i == 3) {
                    C0272Cp1 c0272Cp13 = (C0272Cp1) c2813aQ0.T;
                    c6761qB2 = (C6761qB2) c2813aQ0.S;
                    c8683xt3 = (C8683xt) c2813aQ0.R;
                    C5068jQ0 c5068jQ05 = (C5068jQ0) c2813aQ0.Q;
                    LX2.c(obj);
                    c0272Cp1 = c0272Cp13;
                    c5068jQ02 = c5068jQ05;
                    SP0 sp02 = (SP0) obj;
                    IL1 il12 = sp02.a;
                    RV rv2 = AbstractC7349sY.a;
                    C4568hQ0 c4568hQ02 = new C4568hQ0(c6761qB2, c0272Cp1, il12, sp02.b, sp02.c, null);
                    c2813aQ0.Q = c5068jQ02;
                    c2813aQ0.R = c8683xt3;
                    c2813aQ0.S = c6761qB2;
                    c2813aQ0.T = c0272Cp1;
                    C5249k82 c5249k8232 = sp02.d;
                    c2813aQ0.U = c5249k8232;
                    c2813aQ0.X = 4;
                    h = KX2.h(rv2, c4568hQ02, c2813aQ0);
                    if (h != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5249k82 = c5249k8232;
                    obj = h;
                    c6761qB22 = c6761qB2;
                    c8683xt4 = c8683xt3;
                    list = (List) obj;
                    C3855ea0 c3855ea0 = c6761qB22.b;
                    c5068jQ02.getClass();
                    UT1 ut12 = new UT1(c3855ea0, c0272Cp1, list, c5249k82, f());
                    File file = W5.a;
                    C3855ea0 c3855ea02 = c6761qB22.b;
                    String str9 = c3855ea02.b;
                    int b = ut12.b();
                    str2 = "";
                    int c2 = ut12.c();
                    StringBuilder q = AbstractC5894mj.q("SEO audit ", b, str9, ": ", " problems, ");
                    q.append(c2);
                    q.append(" warnings");
                    W5.c(q.toString());
                    c5068jQ02.c.l("Fixes soch rahi hoon…");
                    String concat = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(NX2.e(c8683xt4));
                    StringBuilder sb = new StringBuilder();
                    sb.append("URL: " + c3855ea02.b + "\nTITLE: " + c0272Cp1.a + "\nMETA DESCRIPTION: " + c0272Cp1.b + "\n");
                    sb.append(AT0.i("H1: ", SK.R(c0272Cp1.j, " | ", null, null, null, 62), "\nH2: ", SK.R(SK.l0(c0272Cp1.k, 12), " | ", null, null, null, 62), "\n"));
                    R = SK.R(c0272Cp1.q, ", ", null, null, null, 62);
                    if (AbstractC2396Xa2.p(R)) {
                    }
                    sb.append("WORDS: " + c0272Cp1.s + "\nSCHEMA: " + ((Object) R) + "\n\nFINDINGS:\n");
                    ArrayList arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                    }
                    sb.append("\nPAGE TEXT (start):\n".concat(AbstractC1564Pa2.p0(1500, c0272Cp1.t)));
                    String sb2 = sb.toString();
                    c2813aQ0.Q = c6761qB22;
                    c2813aQ0.R = c5249k82;
                    c2813aQ0.S = list;
                    c2813aQ0.T = ut12;
                    c2813aQ0.U = null;
                    c2813aQ0.X = 5;
                    obj = C9114zb2.r(c5068jQ02.a, concat, sb2, c2813aQ0);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ut1 = (UT1) c2813aQ0.T;
                        list = (List) c2813aQ0.S;
                        c5249k82 = (C5249k82) c2813aQ0.R;
                        c6761qB23 = (C6761qB2) c2813aQ0.Q;
                        LX2.c(obj);
                        str2 = "";
                        C5615lb2 c5615lb2 = (C5615lb2) obj;
                        String str10 = c5615lb2.a;
                        str3 = str10 != null ? str2 : str10;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("# SEO audit: ");
                        C3855ea0 c3855ea03 = ut1.a;
                        sb3.append(AbstractC1564Pa2.p0(80, c3855ea03.b));
                        sb3.append("\n## Summary (measured ");
                        String str11 = ut1.e;
                        sb3.append(str11);
                        sb3.append(")\n");
                        int b2 = ut1.b();
                        int c3 = ut1.c();
                        int a = ut1.a();
                        StringBuilder p = AbstractC5894mj.p(b2, c3, "- ", " problems, ", " warnings, ");
                        p.append(a);
                        p.append(" theek\n");
                        sb3.append(p.toString());
                        int i3 = c3855ea03.d / 1024;
                        StringBuilder sb4 = new StringBuilder("- HTTP ");
                        AbstractC8195vw.x(sb4, c3855ea03.c, ", ", i3, " KB, ");
                        sb4.append(c3855ea03.e);
                        sb4.append(" ms (is phone ke network se)\n");
                        sb3.append(sb4.toString());
                        ArrayList arrayList2 = new ArrayList();
                        List list2 = ut1.c;
                        it3 = list2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Iterator it5 = it3;
                            if (((C3358cb0) next).a == 3) {
                                arrayList2.add(next);
                            }
                            it3 = it5;
                        }
                        AbstractC4104fZ2.b("Problems - pehle ye theek karo", sb3, arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            Object next2 = it4.next();
                            Iterator it6 = it4;
                            if (((C3358cb0) next2).a == 2) {
                                arrayList3.add(next2);
                            }
                            it4 = it6;
                        }
                        AbstractC4104fZ2.b("Warnings", sb3, arrayList3);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((C3358cb0) obj2).a == 1) {
                                arrayList4.add(obj2);
                            }
                        }
                        AbstractC4104fZ2.b("Theek hai", sb3, arrayList4);
                        c5249k822 = ut1.d;
                        if (c5249k822 == null) {
                            sb3.append(AbstractC5894mj.n(new StringBuilder("## Speed (measured: "), c5249k822.e, ", ", str11, ")\n"));
                            Integer num = c5249k822.a;
                            if (num != null) {
                                AbstractC8232w42.m("- Performance score: ", num.intValue(), "/100\n", sb3);
                            }
                            String str12 = c5249k822.b;
                            if (!AbstractC2396Xa2.p(str12)) {
                                AbstractC1815Rl1.k("- Largest Contentful Paint: ", str12, "\n", sb3);
                            }
                            String str13 = c5249k822.c;
                            if (!AbstractC2396Xa2.p(str13)) {
                                AbstractC1815Rl1.k("- Cumulative Layout Shift: ", str13, "\n", sb3);
                            }
                            String str14 = c5249k822.d;
                            if (!AbstractC2396Xa2.p(str14)) {
                                AbstractC1815Rl1.k("- Total Blocking Time: ", str14, "\n", sb3);
                            }
                        } else {
                            sb3.append("## Speed\n- Core Web Vitals measure nahi ho paaye (PageSpeed ne jawab nahi diya) - koi number andaaze se nahi likha.\n");
                        }
                        if (!AbstractC2396Xa2.p(str3)) {
                            sb3.append("---\n## AI suggestions (measured nahi - approve tum karoge)\n");
                            List S = AbstractC1564Pa2.S(str3);
                            ArrayList arrayList5 = new ArrayList(UK.t(S, 10));
                            Iterator it7 = S.iterator();
                            while (it7.hasNext()) {
                                arrayList5.add(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0((String) it7.next()).toString(), '-', '*', ' '));
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it8 = arrayList5.iterator();
                            while (it8.hasNext()) {
                                Object next3 = it8.next();
                                String str15 = (String) next3;
                                if (str15.length() > 0 && !AbstractC2396Xa2.u(str15, "#", false)) {
                                    arrayList6.add(next3);
                                }
                            }
                            for (String str16 : SK.l0(arrayList6, 14)) {
                                sb3.append("- ");
                                sb3.append(str16);
                                sb3.append('\n');
                            }
                        }
                        String sb5 = sb3.toString();
                        String p0 = AbstractC1564Pa2.p0(60, c6761qB23.b.b);
                        int b3 = ut1.b();
                        int c4 = ut1.c();
                        int a2 = ut1.a();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj3 : list) {
                            if (((C3358cb0) obj3).a == 3) {
                                arrayList7.add(obj3);
                            }
                        }
                        String R2 = SK.R(SK.l0(arrayList7, 3), " ", null, null, YG0.j0, 30);
                        if (c5249k82 != null) {
                            str4 = " Speed (Core Web Vitals) measure nahi ho paayi.";
                        } else {
                            Object obj4 = c5249k82.a;
                            if (obj4 == null) {
                                obj4 = "?";
                            }
                            str4 = " Mobile performance score " + obj4 + "/100 (PageSpeed).";
                        }
                        StringBuilder q2 = AbstractC5894mj.q("SEO audit ho gaya (", b3, p0, "): ", " problems, ");
                        AbstractC8195vw.x(q2, c4, " warnings, ", a2, " cheezein theek. ");
                        AbstractC3637di0.o(q2, R2, str4, " Findings measured hain (", str11);
                        q2.append("); fixes AI suggestions hain.");
                        String sb6 = q2.toString();
                        return !c5615lb2.a() ? new TP0(sb6, sb5, true, false) : new TP0(AbstractC5894mj.j(sb6, " Fix suggestions nahi ban paaye (AI brain ne jawab nahi diya) - measured report poori hai."), sb5, true, true);
                    }
                    C5249k82 c5249k824 = c2813aQ0.U;
                    c0272Cp1 = (C0272Cp1) c2813aQ0.T;
                    c6761qB22 = (C6761qB2) c2813aQ0.S;
                    c8683xt4 = (C8683xt) c2813aQ0.R;
                    c5068jQ02 = (C5068jQ0) c2813aQ0.Q;
                    LX2.c(obj);
                    c5249k82 = c5249k824;
                    list = (List) obj;
                    C3855ea0 c3855ea04 = c6761qB22.b;
                    c5068jQ02.getClass();
                    UT1 ut122 = new UT1(c3855ea04, c0272Cp1, list, c5249k82, f());
                    File file2 = W5.a;
                    C3855ea0 c3855ea022 = c6761qB22.b;
                    String str92 = c3855ea022.b;
                    int b4 = ut122.b();
                    str2 = "";
                    int c22 = ut122.c();
                    StringBuilder q3 = AbstractC5894mj.q("SEO audit ", b4, str92, ": ", " problems, ");
                    q3.append(c22);
                    q3.append(" warnings");
                    W5.c(q3.toString());
                    c5068jQ02.c.l("Fixes soch rahi hoon…");
                    String concat2 = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(NX2.e(c8683xt4));
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("URL: " + c3855ea022.b + "\nTITLE: " + c0272Cp1.a + "\nMETA DESCRIPTION: " + c0272Cp1.b + "\n");
                    sb7.append(AT0.i("H1: ", SK.R(c0272Cp1.j, " | ", null, null, null, 62), "\nH2: ", SK.R(SK.l0(c0272Cp1.k, 12), " | ", null, null, null, 62), "\n"));
                    R = SK.R(c0272Cp1.q, ", ", null, null, null, 62);
                    if (AbstractC2396Xa2.p(R)) {
                        R = "none";
                    }
                    sb7.append("WORDS: " + c0272Cp1.s + "\nSCHEMA: " + ((Object) R) + "\n\nFINDINGS:\n");
                    ArrayList arrayList8 = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        Object next4 = it.next();
                        Iterator it9 = it;
                        if (((C3358cb0) next4).a != 1) {
                            arrayList8.add(next4);
                        }
                        it = it9;
                    }
                    it2 = arrayList8.iterator();
                    while (it2.hasNext()) {
                        C3358cb0 c3358cb0 = (C3358cb0) it2.next();
                        StringBuilder g = AbstractC8232w42.g("- ", c3358cb0.b, ": ");
                        g.append(c3358cb0.c);
                        g.append("\n");
                        sb7.append(g.toString());
                    }
                    sb7.append("\nPAGE TEXT (start):\n".concat(AbstractC1564Pa2.p0(1500, c0272Cp1.t)));
                    String sb22 = sb7.toString();
                    c2813aQ0.Q = c6761qB22;
                    c2813aQ0.R = c5249k82;
                    c2813aQ0.S = list;
                    c2813aQ0.T = ut122;
                    c2813aQ0.U = null;
                    c2813aQ0.X = 5;
                    obj = C9114zb2.r(c5068jQ02.a, concat2, sb22, c2813aQ0);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    ut1 = ut122;
                    c6761qB23 = c6761qB22;
                    C5615lb2 c5615lb22 = (C5615lb2) obj;
                    String str102 = c5615lb22.a;
                    if (str102 != null) {
                    }
                    StringBuilder sb32 = new StringBuilder();
                    sb32.append("# SEO audit: ");
                    C3855ea0 c3855ea032 = ut1.a;
                    sb32.append(AbstractC1564Pa2.p0(80, c3855ea032.b));
                    sb32.append("\n## Summary (measured ");
                    String str112 = ut1.e;
                    sb32.append(str112);
                    sb32.append(")\n");
                    int b22 = ut1.b();
                    int c32 = ut1.c();
                    int a3 = ut1.a();
                    StringBuilder p2 = AbstractC5894mj.p(b22, c32, "- ", " problems, ", " warnings, ");
                    p2.append(a3);
                    p2.append(" theek\n");
                    sb32.append(p2.toString());
                    int i32 = c3855ea032.d / 1024;
                    StringBuilder sb42 = new StringBuilder("- HTTP ");
                    AbstractC8195vw.x(sb42, c3855ea032.c, ", ", i32, " KB, ");
                    sb42.append(c3855ea032.e);
                    sb42.append(" ms (is phone ke network se)\n");
                    sb32.append(sb42.toString());
                    ArrayList arrayList22 = new ArrayList();
                    List list22 = ut1.c;
                    it3 = list22.iterator();
                    while (it3.hasNext()) {
                    }
                    AbstractC4104fZ2.b("Problems - pehle ye theek karo", sb32, arrayList22);
                    ArrayList arrayList32 = new ArrayList();
                    it4 = list22.iterator();
                    while (it4.hasNext()) {
                    }
                    AbstractC4104fZ2.b("Warnings", sb32, arrayList32);
                    ArrayList arrayList42 = new ArrayList();
                    while (r9.hasNext()) {
                    }
                    AbstractC4104fZ2.b("Theek hai", sb32, arrayList42);
                    c5249k822 = ut1.d;
                    if (c5249k822 == null) {
                    }
                    if (!AbstractC2396Xa2.p(str3)) {
                    }
                    String sb52 = sb32.toString();
                    String p02 = AbstractC1564Pa2.p0(60, c6761qB23.b.b);
                    int b32 = ut1.b();
                    int c42 = ut1.c();
                    int a22 = ut1.a();
                    ArrayList arrayList72 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    String R22 = SK.R(SK.l0(arrayList72, 3), " ", null, null, YG0.j0, 30);
                    if (c5249k82 != null) {
                    }
                    StringBuilder q22 = AbstractC5894mj.q("SEO audit ho gaya (", b32, p02, "): ", " problems, ");
                    AbstractC8195vw.x(q22, c42, " warnings, ", a22, " cheezein theek. ");
                    AbstractC3637di0.o(q22, R22, str4, " Findings measured hain (", str112);
                    q22.append("); fixes AI suggestions hain.");
                    String sb62 = q22.toString();
                    if (!c5615lb22.a()) {
                    }
                }
                abstractC7510tB2 = (AbstractC7510tB2) obj;
                if (abstractC7510tB2 instanceof C6761qB2) {
                    if (abstractC7510tB2 instanceof C6261oB2) {
                        int i4 = ((C6261oB2) abstractC7510tB2).a;
                        String str17 = "Site ne HTTP " + i4 + " diya - page khula nahi." + (i4 == 403 ? " (403 = site bots ko rok rahi hai; browser me khul raha ho to bhi audit nahi ho sakta.)" : "");
                        c5068jQ0.getClass();
                        return b(str17);
                    }
                    if (abstractC7510tB2 instanceof C6511pB2) {
                        String str18 = "Ye web page nahi hai (" + ((C6511pB2) abstractC7510tB2).a + ") - kisi page ka URL do, file ka nahi.";
                        c5068jQ0.getClass();
                        return b(str18);
                    }
                    if (TX2.b(abstractC7510tB2, C7010rB2.a)) {
                        c5068jQ0.getClass();
                        return b("Page 3 MB se bada hai - audit nahi kiya.");
                    }
                    if (abstractC7510tB2 instanceof C7260sB2) {
                        String str19 = "Site tak pahunch nahi paayi (" + AbstractC1564Pa2.p0(80, ((C7260sB2) abstractC7510tB2).a) + ") - URL aur internet check karo.";
                        c5068jQ0.getClass();
                        return b(str19);
                    }
                    if (!(abstractC7510tB2 instanceof C6011nB2)) {
                        throw new RuntimeException();
                    }
                    String str20 = "Ye address main nahi khol sakti: " + AbstractC1564Pa2.p0(100, ((C6011nB2) abstractC7510tB2).a) + ". Public website ka URL do.";
                    c5068jQ0.getClass();
                    return b(str20);
                }
                C6761qB2 c6761qB25 = (C6761qB2) abstractC7510tB2;
                RV rv3 = AbstractC7349sY.a;
                C4317gQ0 c4317gQ0 = new C4317gQ0(c6761qB25, null);
                c2813aQ0.Q = c5068jQ0;
                c2813aQ0.R = c8683xt2;
                c2813aQ0.S = c6761qB25;
                c2813aQ0.X = 2;
                Object h2 = KX2.h(rv3, c4317gQ0, c2813aQ0);
                if (h2 == enumC7579tT) {
                    return enumC7579tT;
                }
                c6761qB2 = c6761qB25;
                obj = h2;
                C0272Cp1 c0272Cp122 = (C0272Cp1) obj;
                String str52 = c6761qB2.b.b;
                c5068jQ0.getClass();
                URI uri2 = new URI(str52);
                rk1 = uri2.getScheme() + "://" + uri2.getAuthority();
                Object v02 = AbstractC1564Pa2.v0(str52, '/');
                if (rk1 instanceof RK1) {
                }
                String str62 = (String) rk1;
                rk12 = new URI(c6761qB2.b.b).getPath();
                if (rk12 instanceof RK1) {
                }
                String str72 = (String) rk12;
                if (str72 != null) {
                }
                c5068jQ0.c.l("robots.txt, sitemap aur links check kar rahi hoon…");
                C4066fQ0 c4066fQ02 = new C4066fQ0(str62, str8, c5068jQ0, c0272Cp122, c6761qB2, null);
                c2813aQ0.Q = c5068jQ0;
                c2813aQ0.R = c8683xt2;
                c2813aQ0.S = c6761qB2;
                c2813aQ0.T = c0272Cp122;
                c2813aQ0.X = 3;
                obj = AbstractC5815mP0.c(c4066fQ02, c2813aQ0);
                if (obj != enumC7579tT) {
                }
            }
        }
        c2813aQ0 = new C2813aQ0(this, cs);
        Object obj5 = c2813aQ0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2813aQ0.X;
        if (i != 0) {
        }
        abstractC7510tB2 = (AbstractC7510tB2) obj5;
        if (abstractC7510tB2 instanceof C6761qB2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v35, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x00d4 -> B:116:0x00db). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable g(C8683xt c8683xt, CS cs) {
        C4819iQ0 c4819iQ0;
        int i;
        Iterator it;
        ArrayList arrayList;
        C5068jQ0 c5068jQ0;
        C4819iQ0 c4819iQ02;
        String str;
        C8683xt c8683xt2;
        Object rk1;
        String str2;
        C5068jQ0 c5068jQ02;
        C5615lb2 c5615lb2;
        C4168fp2 c4168fp2;
        int i2;
        int i3 = 2;
        if (cs instanceof C4819iQ0) {
            c4819iQ0 = (C4819iQ0) cs;
            int i4 = c4819iQ0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4819iQ0.X = i4 - Integer.MIN_VALUE;
                Object obj = c4819iQ0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4819iQ0.X;
                Object obj2 = H30.N;
                if (i != 0) {
                    LX2.c(obj);
                    String str3 = c8683xt.c;
                    if (AbstractC2396Xa2.p(str3)) {
                        str3 = c8683xt.b;
                    }
                    this.c.l(AbstractC5894mj.j(str3, " ke trends dekh rahi hoon…"));
                    List m = TK.m(AbstractC2628Zg2.l(str3, " trends ", new SimpleDateFormat("MMMM yyyy", Locale.ENGLISH).format(new Date()), " India"), AbstractC5894mj.j(str3, " latest news"), AbstractC5894mj.j(str3, " customers common questions"));
                    ArrayList arrayList2 = new ArrayList();
                    it = m.iterator();
                    arrayList = arrayList2;
                    c5068jQ0 = this;
                    c4819iQ02 = c4819iQ0;
                    str = str3;
                    c8683xt2 = c8683xt;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = (String) c4819iQ0.R;
                        c5068jQ02 = c4819iQ0.Q;
                        LX2.c(obj);
                        c5615lb2 = (C5615lb2) obj;
                        if (c5615lb2.a()) {
                            c5068jQ02.getClass();
                            return new C1727Qp1(b("Trend ideas nahi ban paaye - AI brain ne jawab nahi diya."), obj2);
                        }
                        Set set = AbstractC3917ep2.a;
                        String str4 = c5615lb2.a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String obj3 = AbstractC1564Pa2.s0(str4).toString();
                        boolean z = false;
                        if (AbstractC2396Xa2.u(obj3, "```", false)) {
                            String X = AbstractC1564Pa2.X("```", obj3);
                            String l0 = AbstractC1564Pa2.l0(X, '\n', "");
                            if (l0.length() > 0 && !AbstractC1564Pa2.y(l0, ' ') && l0.length() <= 12) {
                                X = AbstractC1564Pa2.h0(X, '\n', "");
                            }
                            obj3 = AbstractC1564Pa2.o0(X, "```");
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = AbstractC1564Pa2.S(obj3).iterator();
                        LinkedHashMap linkedHashMap = null;
                        String str5 = null;
                        while (it2.hasNext()) {
                            String x0 = AbstractC1564Pa2.x0(AbstractC1564Pa2.s0((String) it2.next()).toString(), '-', '*', '#', ' ');
                            char[] cArr = new char[i3];
                            // fill-array-data instruction
                            cArr[0] = '*';
                            cArr[1] = ' ';
                            String t0 = AbstractC1564Pa2.t0(x0, cArr);
                            Locale locale = Locale.ROOT;
                            if (AbstractC2396Xa2.u(t0.toUpperCase(locale), "@@", z)) {
                                char[] cArr2 = new char[i3];
                                // fill-array-data instruction
                                cArr2[0] = '*';
                                cArr2[1] = ' ';
                                if (AbstractC2396Xa2.u(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("@@", AbstractC1564Pa2.t0(x0, cArr2))).toString().toUpperCase(locale), "TREND".toUpperCase(locale), z)) {
                                    linkedHashMap = new LinkedHashMap();
                                    arrayList3.add(linkedHashMap);
                                    str5 = null;
                                }
                            }
                            if (linkedHashMap == null) {
                                i2 = i3;
                            } else {
                                int K = AbstractC1564Pa2.K(x0, ':', z ? 1 : 0, z, 6);
                                String upperCase = (1 > K || K >= 25) ? "" : AbstractC1564Pa2.t0(x0.substring(z ? 1 : 0, K), '*', '_', ' ').toUpperCase(locale);
                                if (AbstractC3917ep2.a.contains(upperCase)) {
                                    i2 = 2;
                                    linkedHashMap.put(upperCase, AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(x0.substring(K + 1)).toString(), '*', '\"')).toString());
                                    str5 = upperCase;
                                } else {
                                    i2 = 2;
                                    if ((!AbstractC2396Xa2.p(x0)) && str5 != null) {
                                        String str6 = (String) linkedHashMap.get(str5);
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        linkedHashMap.put(str5, AbstractC1564Pa2.s0(str6 + " " + x0).toString());
                                    }
                                }
                            }
                            i3 = i2;
                            z = false;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (!((Map) next).isEmpty()) {
                                arrayList4.add(next);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            Map map = (Map) it4.next();
                            String str7 = (String) map.get("TOPIC");
                            if (str7 == null) {
                                str7 = "";
                            }
                            String p0 = AbstractC1564Pa2.p0(140, str7);
                            String str8 = (String) map.get("HOOK");
                            if (str8 == null) {
                                str8 = "";
                            }
                            String p02 = AbstractC1564Pa2.p0(200, str8);
                            if (AbstractC2396Xa2.p(p0) || AbstractC2396Xa2.p(p02)) {
                                c4168fp2 = null;
                            } else {
                                String str9 = (String) map.get("WHY");
                                if (str9 == null) {
                                    str9 = "";
                                }
                                String p03 = AbstractC1564Pa2.p0(240, str9);
                                String str10 = (String) map.get("FORMAT");
                                if (str10 == null) {
                                    str10 = "";
                                }
                                String p04 = AbstractC1564Pa2.p0(40, str10);
                                String str11 = (String) map.get("SOURCE");
                                if (str11 == null) {
                                    str11 = "";
                                }
                                c4168fp2 = new C4168fp2(0L, 0L, p0, p03, p02, p04, AbstractC1564Pa2.p0(200, str11), 0L);
                            }
                            if (c4168fp2 != null) {
                                arrayList5.add(c4168fp2);
                            }
                        }
                        List l02 = SK.l0(arrayList5, 8);
                        if (l02.isEmpty()) {
                            c5068jQ02.getClass();
                            return new C1727Qp1(b("Aaj ke search results se koi kaam ka trend idea nahi nikla."), obj2);
                        }
                        c5068jQ02.getClass();
                        String f = f();
                        StringBuilder sb = new StringBuilder();
                        sb.append(AT0.i("# Trend ideas: ", str2, " (", f, ")\n"));
                        int i5 = 0;
                        for (Object obj4 : l02) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                TK.s();
                                throw null;
                            }
                            C4168fp2 c4168fp22 = (C4168fp2) obj4;
                            sb.append(AbstractC8195vw.i("## ", i6, ". ", c4168fp22.c, "\n"));
                            String str12 = c4168fp22.d;
                            if (!AbstractC2396Xa2.p(str12)) {
                                AbstractC1815Rl1.k("- Kyun: ", str12, "\n", sb);
                            }
                            sb.append("- Hook: " + c4168fp22.e + "\n");
                            String str13 = c4168fp22.f;
                            if (!AbstractC2396Xa2.p(str13)) {
                                AbstractC1815Rl1.k("- Format: ", str13, "\n", sb);
                            }
                            String str14 = c4168fp22.g;
                            if (!AbstractC2396Xa2.p(str14)) {
                                AbstractC1815Rl1.k("- Source: ", str14, "\n", sb);
                            }
                            i5 = i6;
                        }
                        sb.append("---\n## Note\n- Search results " + f + " ke hain (measured); ideas AI suggestions hain.\n");
                        return new C1727Qp1(new TP0(AbstractC8195vw.i("Aaj ke ", l02.size(), " content ideas mil gaye: ", SK.R(SK.l0(l02, 3), "; ", null, null, YG0.l0, 30), ". Marketing → Trends me hain, date ke saath. Jis pe content chahiye wo bolo."), sb.toString(), true, false), l02);
                    }
                    Iterator it5 = c4819iQ0.U;
                    Collection collection = c4819iQ0.T;
                    String str15 = c4819iQ0.S;
                    C8683xt c8683xt3 = (C8683xt) c4819iQ0.R;
                    C5068jQ0 c5068jQ03 = c4819iQ0.Q;
                    try {
                        LX2.c(obj);
                        collection = collection;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (List) obj;
                    ArrayList arrayList6 = collection;
                    c4819iQ02 = c4819iQ0;
                    str = str15;
                    it = it5;
                    c5068jQ0 = c5068jQ03;
                    boolean z2 = rk1 instanceof RK1;
                    Object obj5 = rk1;
                    if (z2) {
                        obj5 = obj2;
                    }
                    YK.w((List) obj5, arrayList6);
                    c8683xt2 = c8683xt3;
                    arrayList = arrayList6;
                    if (it.hasNext()) {
                        String str16 = (String) it.next();
                        try {
                        } catch (Throwable th2) {
                            c5068jQ03 = c5068jQ0;
                            it5 = it;
                            str15 = str;
                            c4819iQ0 = c4819iQ02;
                            collection = arrayList;
                            c8683xt3 = c8683xt2;
                            rk1 = new RK1(th2);
                        }
                        YQ1 yq1 = c5068jQ0.b;
                        c4819iQ02.Q = c5068jQ0;
                        c4819iQ02.R = c8683xt2;
                        c4819iQ02.S = str;
                        c4819iQ02.T = arrayList;
                        c4819iQ02.U = it;
                        c4819iQ02.X = 1;
                        Object a = yq1.a(str16, 5, c4819iQ02);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5068jQ03 = c5068jQ0;
                        it5 = it;
                        str15 = str;
                        c4819iQ0 = c4819iQ02;
                        collection = arrayList;
                        c8683xt3 = c8683xt2;
                        obj = a;
                        rk1 = (List) obj;
                        ArrayList arrayList62 = collection;
                        c4819iQ02 = c4819iQ0;
                        str = str15;
                        it = it5;
                        c5068jQ0 = c5068jQ03;
                        boolean z22 = rk1 instanceof RK1;
                        Object obj52 = rk1;
                        if (z22) {
                        }
                        YK.w((List) obj52, arrayList62);
                        c8683xt2 = c8683xt3;
                        arrayList = arrayList62;
                        if (it.hasNext()) {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj6 : arrayList) {
                                if (hashSet.add(((VQ1) obj6).b)) {
                                    arrayList7.add(obj6);
                                }
                            }
                            List l03 = SK.l0(arrayList7, 14);
                            if (l03.isEmpty()) {
                                c5068jQ0.getClass();
                                return new C1727Qp1(b("Trends ke liye search results hi nahi mile - internet ya search provider check karo."), obj2);
                            }
                            C9114zb2 c9114zb2 = c5068jQ0.a;
                            String concat = "You find content ideas for a small Indian business from TODAY's search results.\n\nOUTPUT FORMAT - plain text, nothing else. For each idea:\n@@TREND\nTOPIC: the trend or question, in a few words\nWHY: why it matters to THIS business's customers right now (one sentence)\nHOOK: the first line of a reel or post about it, written for this business\nFORMAT: reel | carousel | post | story\nSOURCE: the URL or headline it came from\nGive 5 ideas. Use ONLY what is in the SEARCH RESULTS below - do not invent a trend, a\nstatistic or a date. If the results are thin, give fewer ideas rather than padding.\nWrite TOPIC, WHY and HOOK in simple Hinglish (Roman script).\n\n".concat(NX2.e(c8683xt2));
                            String concat2 = "SEARCH RESULTS:\n".concat(SK.R(l03, "\n", null, null, YG0.k0, 30));
                            c4819iQ02.Q = c5068jQ0;
                            c4819iQ02.R = str;
                            c4819iQ02.S = null;
                            c4819iQ02.T = null;
                            c4819iQ02.U = null;
                            c4819iQ02.X = 2;
                            obj = C9114zb2.r(c9114zb2, concat, concat2, c4819iQ02);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str2 = str;
                            c5068jQ02 = c5068jQ0;
                            c5615lb2 = (C5615lb2) obj;
                            if (c5615lb2.a()) {
                            }
                        }
                    }
                }
            }
        }
        c4819iQ0 = new C4819iQ0(this, cs);
        Object obj7 = c4819iQ0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4819iQ0.X;
        Object obj22 = H30.N;
        if (i != 0) {
        }
    }
}
