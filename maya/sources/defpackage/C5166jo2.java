package defpackage;

import java.io.File;
import java.io.Serializable;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* renamed from: jo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5166jo2 {
    public final InterfaceC7329sT a;
    public final C9114zb2 b;
    public final YQ1 c;
    public final C2344Wn2 d;
    public final IQ0 e;
    public final QP0 f;
    public final InterfaceC0959Jf0 g;
    public final InterfaceC0543Ff0 h;
    public final InterfaceC1063Kf0 i;
    public F82 j;
    public volatile String k;

    /* JADX WARN: Type inference failed for: r0v0, types: [QP0, java.lang.Object] */
    public C5166jo2(AS as, C9114zb2 c9114zb2, YQ1 yq1, C2344Wn2 c2344Wn2, IQ0 iq0, C4222g21 c4222g21, C6343oW0 c6343oW0, I11 i11) {
        ?? obj = new Object();
        this.a = as;
        this.b = c9114zb2;
        this.c = yq1;
        this.d = c2344Wn2;
        this.e = iq0;
        this.f = obj;
        this.g = c4222g21;
        this.h = c6343oW0;
        this.i = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x02c1, code lost:
    
        if (r9 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x03fd, code lost:
    
        if ((r3.size() * 2) >= (r0.e.size() + r0.d.size())) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C5166jo2 c5166jo2, EnumC2995b9 enumC2995b9, CS cs) {
        C3412co2 c3412co2;
        int i;
        List list;
        ArrayList arrayList;
        C5166jo2 c5166jo22;
        String str;
        EnumC2995b9 enumC2995b92;
        Y8 y8;
        List list2;
        C0589Fq2 c0589Fq2;
        Y8 y82;
        H30 h30;
        C5166jo2 c5166jo23;
        String str2;
        String str3;
        Iterator it;
        String str4;
        char c;
        Object obj;
        List list3;
        Y8 y83;
        EnumC2995b9 enumC2995b93;
        C5166jo2 c5166jo24;
        String str5;
        EnumC7579tT enumC7579tT;
        C0589Fq2 c0589Fq22;
        Object obj2;
        String str6;
        Y8 y84;
        Double d;
        C1727Qp1 c1727Qp1;
        U42 u42;
        String str7;
        c5166jo2.getClass();
        if (cs instanceof C3412co2) {
            c3412co2 = (C3412co2) cs;
            int i2 = c3412co2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3412co2.X = i2 - Integer.MIN_VALUE;
                C3412co2 c3412co22 = c3412co2;
                Object obj3 = c3412co22.V;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c3412co22.X;
                H30 h302 = H30.N;
                C0589Fq2 c0589Fq23 = C0589Fq2.a;
                EnumC2995b9 enumC2995b94 = EnumC2995b9.R;
                String str8 = "";
                if (i != 0) {
                    LX2.c(obj3);
                    IQ0 iq0 = c5166jo2.e;
                    iq0.e();
                    list = (List) iq0.e.getValue();
                    if (AbstractC2552Yn2.a[enumC2995b9.ordinal()] == 1) {
                        arrayList = new ArrayList(UK.t(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((C8660xn0) it2.next()).a);
                        }
                    } else {
                        IQ0 iq02 = c5166jo2.e;
                        iq02.e();
                        Iterable iterable = (Iterable) iq02.c.getValue();
                        ArrayList arrayList2 = new ArrayList(UK.t(iterable, 10));
                        Iterator it3 = iterable.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((C4757iA2) it3.next()).a);
                        }
                        arrayList = arrayList2;
                    }
                    if (arrayList.isEmpty()) {
                        c5166jo2.i.i(Boolean.FALSE, enumC2995b9.O, AbstractC1815Rl1.g("Tumhara ", enumC2995b9 == enumC2995b94 ? "portfolio" : "watchlist", " khali hai — pehle kuch symbol add karo (bol do 'Reliance ko watchlist me daal do')."));
                        return c0589Fq23;
                    }
                    String str9 = enumC2995b9 == enumC2995b94 ? "Portfolio review" : "Watchlist scan";
                    Y8 c2 = c5166jo2.d.c(enumC2995b9, "", str9);
                    c5166jo2.k = c2.a;
                    c5166jo2.d.g(c2.a, arrayList);
                    c5166jo2.h.l(arrayList.size() + " symbol ka data le rahi hoon…");
                    C3913eo2 c3913eo2 = new C3913eo2(arrayList, c5166jo2, null);
                    c3412co22.Q = c5166jo2;
                    c3412co22.R = enumC2995b9;
                    c3412co22.S = list;
                    c3412co22.T = str9;
                    c3412co22.U = c2;
                    c3412co22.X = 1;
                    obj3 = AbstractC5565lP0.d(c3913eo2, c3412co22);
                    if (obj3 == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    c5166jo22 = c5166jo2;
                    str = str9;
                    enumC2995b92 = enumC2995b9;
                    y8 = c2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = c3412co22.T;
                        Y8 y85 = (Y8) c3412co22.S;
                        str2 = (String) c3412co22.R;
                        c5166jo23 = c3412co22.Q;
                        LX2.c(obj3);
                        y82 = y85;
                        h30 = h302;
                        c0589Fq2 = c0589Fq23;
                        str7 = (String) obj3;
                        if (str7 == null) {
                            c5166jo23.getClass();
                            str7 = d(str2, str3, h30);
                        }
                        c5166jo23.e(y82.a, str2, str7, true);
                        return c0589Fq2;
                    }
                    Y8 y86 = c3412co22.U;
                    String str10 = c3412co22.T;
                    list = (List) c3412co22.S;
                    enumC2995b92 = (EnumC2995b9) c3412co22.R;
                    c5166jo22 = c3412co22.Q;
                    LX2.c(obj3);
                    y8 = y86;
                    str = str10;
                }
                list2 = (List) obj3;
                if (!list2.isEmpty()) {
                    c5166jo22.e(y8.a, str, "Kisi bhi symbol ka data nahi aaya — internet check karo.", false);
                    return c0589Fq23;
                }
                ArrayList arrayList3 = new ArrayList(UK.t(list, 10));
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    C8660xn0 c8660xn0 = (C8660xn0) it4.next();
                    String str11 = c8660xn0.a;
                    String str12 = str8;
                    Iterator it5 = it4;
                    double d2 = c8660xn0.c;
                    C3412co2 c3412co23 = c3412co22;
                    H30 h303 = h302;
                    double d3 = c8660xn0.d;
                    Iterator it6 = list2.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            enumC7579tT = enumC7579tT2;
                            c0589Fq22 = c0589Fq23;
                            obj2 = null;
                            break;
                        }
                        obj2 = it6.next();
                        c0589Fq22 = c0589Fq23;
                        enumC7579tT = enumC7579tT2;
                        if (TX2.b(((C1727Qp1) obj2).N, c8660xn0.a)) {
                            break;
                        }
                        c0589Fq23 = c0589Fq22;
                        enumC7579tT2 = enumC7579tT;
                    }
                    C1727Qp1 c1727Qp12 = (C1727Qp1) obj2;
                    if (c1727Qp12 == null || (c1727Qp1 = (C1727Qp1) c1727Qp12.O) == null || (u42 = (U42) c1727Qp1.N) == null) {
                        str6 = str;
                        y84 = y8;
                        d = null;
                    } else {
                        str6 = str;
                        y84 = y8;
                        d = new Double(u42.d);
                    }
                    arrayList3.add(new C3506dB1(str11, d2, d3, d));
                    it4 = it5;
                    str = str6;
                    y8 = y84;
                    str8 = str12;
                    c3412co22 = c3412co23;
                    h302 = h303;
                    c0589Fq23 = c0589Fq22;
                    enumC7579tT2 = enumC7579tT;
                }
                Y8 y87 = y8;
                EnumC7579tT enumC7579tT3 = enumC7579tT2;
                String str13 = str8;
                C3412co2 c3412co24 = c3412co22;
                H30 h304 = h302;
                c0589Fq2 = c0589Fq23;
                String str14 = str;
                C3756eB1 p = C6035nH2.p(arrayList3);
                StringBuilder sb = new StringBuilder();
                Iterator it7 = list2.iterator();
                while (it7.hasNext()) {
                    C1727Qp1 c1727Qp13 = (C1727Qp1) it7.next();
                    String str15 = (String) c1727Qp13.N;
                    C1727Qp1 c1727Qp14 = (C1727Qp1) c1727Qp13.O;
                    U42 u422 = (U42) c1727Qp14.N;
                    C7634tg2 c7634tg2 = (C7634tg2) c1727Qp14.O;
                    Iterator it8 = it7;
                    sb.append("### " + str15 + " — " + u422.b);
                    sb.append('\n');
                    sb.append(u422.b());
                    sb.append('\n');
                    Iterator it9 = list.iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it9.next();
                        if (TX2.b(((C8660xn0) obj).a, str15)) {
                            break;
                        }
                    }
                    C8660xn0 c8660xn02 = (C8660xn0) obj;
                    if (c8660xn02 != null) {
                        double d4 = c8660xn02.c;
                        list3 = list;
                        double d5 = c8660xn02.d * d4;
                        y83 = y87;
                        double d6 = d4 * u422.d;
                        double d7 = d6 - d5;
                        Double b = AbstractC7098rX2.b(d5, d6);
                        enumC2995b93 = enumC2995b92;
                        c5166jo24 = c5166jo22;
                        String d8 = AbstractC7098rX2.d(c8660xn02.c);
                        String d9 = AbstractC7098rX2.d(c8660xn02.d);
                        String d10 = AbstractC7098rX2.d(d5);
                        String d11 = AbstractC7098rX2.d(d6);
                        String d12 = AbstractC7098rX2.d(d7);
                        if (b != null) {
                            double doubleValue = b.doubleValue();
                            str5 = AbstractC3830eU.k(" (", doubleValue < 0.0d ? str13 : "+", AbstractC7098rX2.d(doubleValue), "%)");
                        }
                        str5 = str13;
                        StringBuilder o = AbstractC8195vw.o("position: ", d8, " @ avg ", d9, " — invested ");
                        AbstractC3637di0.o(o, d10, ", now ", d11, ", P&L ");
                        o.append(d12);
                        o.append(str5);
                        sb.append(o.toString());
                        sb.append('\n');
                    } else {
                        list3 = list;
                        y83 = y87;
                        enumC2995b93 = enumC2995b92;
                        c5166jo24 = c5166jo22;
                    }
                    sb.append(c7634tg2.c());
                    sb.append("\n\n");
                    it7 = it8;
                    list = list3;
                    y87 = y83;
                    c5166jo22 = c5166jo24;
                    enumC2995b92 = enumC2995b93;
                }
                Y8 y88 = y87;
                C5166jo2 c5166jo25 = c5166jo22;
                if (enumC2995b92 == enumC2995b94) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(AbstractC6454oy.e(p.d.size(), p.e.size() + p.d.size(), "### PORTFOLIO TOTAL (", " of ", " positions - only the ones with a live price)"));
                    sb2.append('\n');
                    sb2.append("invested (priced positions): ".concat(AbstractC7098rX2.d(p.a)));
                    sb2.append('\n');
                    sb2.append("current value (priced positions): ".concat(AbstractC7098rX2.d(p.b)));
                    sb2.append('\n');
                    Double d13 = p.c;
                    if (d13 != null) {
                        double doubleValue2 = d13.doubleValue();
                        String str16 = doubleValue2 < 0.0d ? str13 : "+";
                        sb2.append("overall P&L: " + str16 + AbstractC7098rX2.d(doubleValue2) + "%");
                        sb2.append('\n');
                    }
                    if (!p.e.isEmpty()) {
                        sb2.append(AT0.i("NOT PRICED (excluded from every total above): ", SK.R(p.e, ", ", null, null, null, 62), " - invested ", AbstractC7098rX2.d(p.f), ", no quote came back. Do not treat these as flat and do not add them in at cost."));
                        c = '\n';
                        sb2.append('\n');
                    } else {
                        c = '\n';
                    }
                    sb.append(AbstractC1564Pa2.s0(sb2.toString()).toString());
                    sb.append(c);
                }
                String sb3 = sb.toString();
                if (enumC2995b92 == enumC2995b94) {
                    List list4 = p.d;
                    if (!list4.isEmpty()) {
                    }
                    c5166jo25.e(y88.a, str14, AbstractC6454oy.g(AbstractC5894mj.p(p.e.size() + p.d.size(), p.d.size(), "Portfolio ka hisaab nahi bana paayi: ", " me se sirf ", " positions ka price aaya ("), SK.R(SK.l0(p.e, 6), ", ", null, null, null, 62), " ka nahi). Aadhe se kam price ke saath total nikalna andaaza hoga - internet ya symbol check karke dobara bolo."), false);
                    return c0589Fq2;
                }
                y82 = y88;
                Iterator it10 = list2.iterator();
                while (it10.hasNext()) {
                    C1727Qp1 c1727Qp15 = (C1727Qp1) it10.next();
                    String str17 = (String) c1727Qp15.N;
                    C1727Qp1 c1727Qp16 = (C1727Qp1) c1727Qp15.O;
                    C2344Wn2 c2344Wn2 = c5166jo25.d;
                    String str18 = y82.a;
                    C7634tg2 c7634tg22 = (C7634tg2) c1727Qp16.O;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(c7634tg22.s.N);
                    Double d14 = c7634tg22.e;
                    if (d14 != null) {
                        sb4.append(" · RSI ".concat(C7634tg2.a(d14.doubleValue())));
                    }
                    Double d15 = c7634tg22.c;
                    if (d15 != null) {
                        it = it10;
                        str4 = sb3;
                        AbstractC1815Rl1.k(" · ", C7634tg2.d(C7634tg2.b(c7634tg22.a, d15.doubleValue())), " vs SMA50", sb4);
                    } else {
                        it = it10;
                        str4 = sb3;
                    }
                    H30 h305 = h304;
                    c2344Wn2.b(str18, new C2744a9(str17, sb4.toString(), h305));
                    it10 = it;
                    h304 = h305;
                    sb3 = str4;
                }
                String str19 = sb3;
                h30 = h304;
                c5166jo25.h.l("Report likh rahi hoon…");
                String str20 = enumC2995b92 == enumC2995b94 ? "This is a PORTFOLIO review of positions the user typed in themselves (there is no broker connection). Lead with the overall P&L, then which positions are carrying it and which are dragging, then concentration or risk observations. Quote the P&L numbers exactly as given. Do NOT suggest buying, selling, averaging down, or booking profit — describe the state of the book only." : "This is a WATCHLIST scan, so organise the report by what stands out: which symbols are moving, which are quiet, which look stretched, which are near a level. Use one '## ' section per theme (not per symbol) and name symbols inside the points. End with a 'Kis pe nazar rakhni hai' section listing symbols worth watching and the specific reason for each.";
                c3412co24.Q = c5166jo25;
                c3412co24.R = str14;
                c3412co24.S = y82;
                c3412co24.T = str19;
                c3412co24.U = null;
                c3412co24.X = 2;
                Object g = c5166jo25.g(str14, str19, h30, str20, c3412co24);
                if (g == enumC7579tT3) {
                    return enumC7579tT3;
                }
                c5166jo23 = c5166jo25;
                str2 = str14;
                obj3 = g;
                str3 = str19;
                str7 = (String) obj3;
                if (str7 == null) {
                }
                c5166jo23.e(y82.a, str2, str7, true);
                return c0589Fq2;
            }
        }
        c3412co2 = new C3412co2(c5166jo2, cs);
        C3412co2 c3412co222 = c3412co2;
        Object obj32 = c3412co222.V;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c3412co222.X;
        H30 h3022 = H30.N;
        C0589Fq2 c0589Fq232 = C0589Fq2.a;
        EnumC2995b9 enumC2995b942 = EnumC2995b9.R;
        String str82 = "";
        if (i != 0) {
        }
        list2 = (List) obj32;
        if (!list2.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C5166jo2 c5166jo2, String str, boolean z, CS cs) {
        C4164fo2 c4164fo2;
        int i;
        boolean z2;
        String str2;
        C5166jo2 c5166jo22;
        boolean z3;
        String str3;
        String str4;
        Object g;
        C5166jo2 c5166jo23;
        String str5;
        U42 u42;
        U42 u422;
        String str6;
        String str7;
        Y8 y8;
        C5166jo2 c5166jo24;
        String str8;
        ArrayList arrayList;
        Y8 y82;
        String str9;
        C5166jo2 c5166jo25;
        List list;
        String str10;
        C5166jo2 c5166jo26 = c5166jo2;
        String str11 = str;
        c5166jo2.getClass();
        if (cs instanceof C4164fo2) {
            c4164fo2 = (C4164fo2) cs;
            int i2 = c4164fo2.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4164fo2.Y = i2 - Integer.MIN_VALUE;
                C4164fo2 c4164fo22 = c4164fo2;
                Object obj = c4164fo22.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4164fo22.Y;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c5166jo26.h.l("Symbol dhoondh rahi hoon…");
                    QP0 qp0 = c5166jo26.f;
                    c4164fo22.Q = c5166jo26;
                    c4164fo22.R = str11;
                    z2 = z;
                    c4164fo22.V = z2;
                    c4164fo22.Y = 1;
                    obj = qp0.h(str11, c4164fo22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    boolean z4 = c4164fo22.V;
                    str11 = c4164fo22.R;
                    C5166jo2 c5166jo27 = c4164fo22.Q;
                    LX2.c(obj);
                    z2 = z4;
                    c5166jo26 = c5166jo27;
                } else {
                    if (i == 2) {
                        z3 = c4164fo22.V;
                        str4 = (String) c4164fo22.S;
                        String str12 = c4164fo22.R;
                        C5166jo2 c5166jo28 = c4164fo22.Q;
                        LX2.c(obj);
                        c5166jo22 = c5166jo28;
                        str3 = str12;
                        U42 u423 = (U42) obj;
                        QP0 qp02 = c5166jo22.f;
                        c4164fo22.Q = c5166jo22;
                        c4164fo22.R = str3;
                        c4164fo22.S = str4;
                        c4164fo22.T = u423;
                        c4164fo22.V = z3;
                        c4164fo22.Y = 3;
                        g = qp02.g(str4, c4164fo22);
                        if (g != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5166jo23 = c5166jo22;
                        str5 = str4;
                        u42 = u423;
                        obj = g;
                        u422 = (U42) obj;
                        if (u422 == null) {
                        }
                        if (u42 != null) {
                        }
                        c5166jo23.i.i(Boolean.FALSE, str3, str5 + " ka price data nahi mila (ya bahut kam bars hain) — thodi der baad try karo.");
                        return c0589Fq2;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            list = (List) c4164fo22.U;
                            str6 = (String) c4164fo22.T;
                            y82 = (Y8) c4164fo22.S;
                            str9 = c4164fo22.R;
                            c5166jo25 = c4164fo22.Q;
                            LX2.c(obj);
                            str10 = (String) obj;
                            if (str10 == null) {
                                c5166jo25.getClass();
                                str10 = d(str9, str6, list);
                            }
                            c5166jo25.e(y82.a, str9, str10, true);
                            return c0589Fq2;
                        }
                        String str13 = (String) c4164fo22.U;
                        Y8 y83 = (Y8) c4164fo22.T;
                        String str14 = (String) c4164fo22.S;
                        str7 = c4164fo22.R;
                        C5166jo2 c5166jo29 = c4164fo22.Q;
                        LX2.c(obj);
                        str8 = str14;
                        c5166jo24 = c5166jo29;
                        str6 = str13;
                        y8 = y83;
                        arrayList = new ArrayList((Collection) obj);
                        if (!arrayList.isEmpty()) {
                            c5166jo24.e(y8.a, str8, AbstractC5894mj.j(str7, " pe kuch useful nahi mila — internet check karo ya thodi der baad try karo."), false);
                            return c0589Fq2;
                        }
                        c5166jo24.h.l("Report likh rahi hoon…");
                        c4164fo22.Q = c5166jo24;
                        c4164fo22.R = str8;
                        c4164fo22.S = y8;
                        c4164fo22.T = str6;
                        c4164fo22.U = arrayList;
                        c4164fo22.Y = 5;
                        obj = c5166jo24.g(str8, str6, arrayList, "", c4164fo22);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        y82 = y8;
                        str9 = str8;
                        c5166jo25 = c5166jo24;
                        list = arrayList;
                        str10 = (String) obj;
                        if (str10 == null) {
                        }
                        c5166jo25.e(y82.a, str9, str10, true);
                        return c0589Fq2;
                    }
                    z3 = c4164fo22.V;
                    u42 = (U42) c4164fo22.T;
                    str5 = (String) c4164fo22.S;
                    str3 = c4164fo22.R;
                    C5166jo2 c5166jo210 = c4164fo22.Q;
                    LX2.c(obj);
                    c5166jo23 = c5166jo210;
                    u422 = (U42) obj;
                    if (u422 == null) {
                        u422 = u42;
                    }
                    if (u42 != null || u422 == null || u42.j.size() < 20) {
                        c5166jo23.i.i(Boolean.FALSE, str3, str5 + " ka price data nahi mila (ya bahut kam bars hain) — thodi der baad try karo.");
                        return c0589Fq2;
                    }
                    C7634tg2 e = AbstractC7098rX2.e((C5040jJ0) u42.j, u422.f, u422.g);
                    String l = AbstractC2628Zg2.l(u422.b, " (", str5, ")");
                    Y8 c = c5166jo23.d.c(EnumC2995b9.P, str5, l);
                    c5166jo23.k = c.a;
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    c5040jJ0.add(new C2448Xn2("Price action & technicals", null));
                    c5040jJ0.add(new C2448Xn2("Recent news & what moved it", AbstractC2628Zg2.l(u422.b, " ", str5, " share price news latest")));
                    c5040jJ0.add(new C2448Xn2("Business & latest results", AbstractC5894mj.j(u422.b, " latest quarterly results revenue profit margin")));
                    c5040jJ0.add(new C2448Xn2("Risks & the bear case", AbstractC5894mj.j(u422.b, " stock risks concerns downgrade overvalued")));
                    if (z3) {
                        c5040jJ0.add(new C2448Xn2("Peers & valuation", AbstractC5894mj.j(u422.b, " vs peers valuation PE comparison sector")));
                    }
                    C5040jJ0 e2 = AbstractC4716i03.e(c5040jJ0);
                    C2344Wn2 c2344Wn2 = c5166jo23.d;
                    String str15 = c.a;
                    ArrayList arrayList2 = new ArrayList(UK.t(e2, 10));
                    ListIterator listIterator = e2.listIterator(0);
                    while (true) {
                        C7910un0 c7910un0 = (C7910un0) listIterator;
                        if (!c7910un0.hasNext()) {
                            break;
                        }
                        arrayList2.add(((C2448Xn2) c7910un0.next()).a);
                    }
                    c2344Wn2.g(str15, arrayList2);
                    File file = W5.a;
                    ArrayList arrayList3 = new ArrayList(UK.t(e2, 10));
                    ListIterator listIterator2 = e2.listIterator(0);
                    while (true) {
                        C7910un0 c7910un02 = (C7910un0) listIterator2;
                        if (!c7910un02.hasNext()) {
                            break;
                        }
                        arrayList3.add(((C2448Xn2) c7910un02.next()).a);
                    }
                    W5.c("==== ANALYSIS " + str5 + " (deep=" + z3 + ") angles=" + arrayList3);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c5166jo23.h;
                    int d = e2.d();
                    StringBuilder sb = new StringBuilder();
                    sb.append(d);
                    sb.append(" angle pe kaam chalu…");
                    interfaceC0543Ff0.l(sb.toString());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(u422.b());
                    sb2.append('\n');
                    ZoneId zoneId = RP0.a;
                    sb2.append("session: " + RP0.d(u422.a, u422.i));
                    sb2.append('\n');
                    Long l2 = u422.h;
                    if (l2 != null) {
                        sb2.append("today's volume: " + l2.longValue());
                        sb2.append('\n');
                    }
                    if (e != null) {
                        sb2.append(e.c());
                        sb2.append('\n');
                    }
                    List m0 = SK.m0(10, u422.j);
                    ArrayList arrayList4 = new ArrayList(UK.t(m0, 10));
                    Iterator it = m0.iterator();
                    while (it.hasNext()) {
                        double d2 = ((C2281Vy) it.next()).e;
                        arrayList4.add((Double.isNaN(d2) || Double.isInfinite(d2)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
                    }
                    if (arrayList4.size() >= 3) {
                        sb2.append("last " + arrayList4.size() + " closes: " + SK.R(arrayList4, ", ", null, null, null, 62));
                        sb2.append('\n');
                    }
                    String l3 = AbstractC4244g8.l(sb2);
                    String str16 = c.a;
                    c4164fo22.Q = c5166jo23;
                    c4164fo22.R = str5;
                    c4164fo22.S = l;
                    c4164fo22.T = c;
                    c4164fo22.U = l3;
                    c4164fo22.Y = 4;
                    C5166jo2 c5166jo211 = c5166jo23;
                    obj = AbstractC5565lP0.d(new C3162bo2(e2, c5166jo23, l3, str16, null), c4164fo22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str6 = l3;
                    str7 = str5;
                    y8 = c;
                    c5166jo24 = c5166jo211;
                    str8 = l;
                    arrayList = new ArrayList((Collection) obj);
                    if (!arrayList.isEmpty()) {
                    }
                }
                str2 = (String) obj;
                if (str2 != null) {
                    c5166jo26.i.i(Boolean.FALSE, str11, AbstractC1815Rl1.g("'", str11, "' ka symbol nahi mila — company ka poora naam ya ticker batao."));
                    return c0589Fq2;
                }
                QP0 qp03 = c5166jo26.f;
                c4164fo22.Q = c5166jo26;
                c4164fo22.R = str11;
                c4164fo22.S = str2;
                c4164fo22.V = z2;
                c4164fo22.Y = 2;
                Object d3 = qp03.d(str2, "1y", c4164fo22);
                if (d3 == enumC7579tT) {
                    return enumC7579tT;
                }
                c5166jo22 = c5166jo26;
                z3 = z2;
                str3 = str11;
                str4 = str2;
                obj = d3;
                U42 u4232 = (U42) obj;
                QP0 qp022 = c5166jo22.f;
                c4164fo22.Q = c5166jo22;
                c4164fo22.R = str3;
                c4164fo22.S = str4;
                c4164fo22.T = u4232;
                c4164fo22.V = z3;
                c4164fo22.Y = 3;
                g = qp022.g(str4, c4164fo22);
                if (g != enumC7579tT) {
                }
            }
        }
        c4164fo2 = new C4164fo2(c5166jo26, cs);
        C4164fo2 c4164fo222 = c4164fo2;
        Object obj2 = c4164fo222.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4164fo222.Y;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:28|(3:29|30|31)|32|33) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:46|47|48|49|50|51|(1:54)(3:53|32|33)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x021b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x021c, code lost:
    
        r15 = r6;
        r6 = r3;
        r19 = r9;
        r9 = r1;
        r1 = r10;
        r10 = r4;
        r4 = r7;
        r7 = r8;
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0219, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Type inference failed for: r3v12, types: [RK1] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0206 -> B:31:0x0212). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x022b -> B:33:0x0214). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(C5166jo2 c5166jo2, C2448Xn2 c2448Xn2, String str, CS cs) {
        C4916io2 c4916io2;
        int i;
        C5166jo2 c5166jo22;
        Object obj;
        String str2;
        C2448Xn2 c2448Xn22;
        String obj2;
        List list;
        C5166jo2 c5166jo23;
        String str3;
        C2448Xn2 c2448Xn23;
        List list2;
        Serializable f;
        H30 h30;
        H30<C6384og1> h302;
        ArrayList arrayList;
        String str4;
        Iterator it;
        StringBuilder sb;
        List list3;
        List list4;
        C4916io2 c4916io22;
        C2448Xn2 c2448Xn24;
        List list5;
        List list6;
        C5166jo2 c5166jo24;
        StringBuilder sb2;
        ?? r6;
        VQ1 vq1;
        Throwable th;
        Object rk1;
        String str5;
        List list7;
        C2448Xn2 c2448Xn25;
        List list8;
        ArrayList arrayList2;
        String str6;
        String obj3;
        C2448Xn2 c2448Xn26 = c2448Xn2;
        c5166jo2.getClass();
        if (cs instanceof C4916io2) {
            c4916io2 = (C4916io2) cs;
            int i2 = c4916io2.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4916io2.b0 = i2 - Integer.MIN_VALUE;
                Object obj4 = c4916io2.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4916io2.b0;
                H30 h303 = H30.N;
                if (i != 0) {
                    LX2.c(obj4);
                    String str7 = c2448Xn26.b;
                    if (str7 == null) {
                        String s = AbstractC5894mj.s("MEASURED DATA (all of it computed on-device, treat as fact):\n", str);
                        c4916io2.Q = c2448Xn26;
                        c4916io2.b0 = 1;
                        obj4 = C9114zb2.q(c5166jo2.b, "You read chart indicators for a retail trader. Every number you are given was computed on-device and is exact — quote it, never recompute it, never invent one that isn't there. Rules: (1) 4-7 sentences. (2) Say what the trend, RSI, MACD, moving-average stack and volume together suggest about the CURRENT state. (3) Name the specific levels (support, resistance, 52-week range position) that matter. (4) If the indicators disagree with each other, say so plainly — that is useful information, not a problem to smooth over. (5) Never say buy, sell, hold, or give a price target. Describe, don't advise. Write in English; it gets translated at the end.", s, c4916io2);
                        if (obj4 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2448Xn22 = c2448Xn26;
                        String str8 = (String) obj4;
                        if (str8 == null) {
                        }
                        if (obj2 != null) {
                        }
                        return null;
                    }
                    c4916io2.Q = c5166jo2;
                    c4916io2.R = c2448Xn26;
                    c4916io2.S = str;
                    c4916io2.b0 = 2;
                    Object a = c5166jo2.c.a(str7, 5, c4916io2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5166jo22 = c5166jo2;
                    obj = a;
                    str2 = str;
                    list = (List) obj;
                    QP0 qp0 = c5166jo22.f;
                    String str9 = c2448Xn26.b;
                    c4916io2.Q = c5166jo22;
                    c4916io2.R = c2448Xn26;
                    c4916io2.S = str2;
                    c4916io2.T = list;
                    c4916io2.b0 = 3;
                    f = qp0.f(5, c4916io2, str9);
                    if (f != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        c2448Xn22 = (C2448Xn2) c4916io2.Q;
                        LX2.c(obj4);
                        String str82 = (String) obj4;
                        obj2 = str82 == null ? AbstractC1564Pa2.s0(str82).toString() : null;
                        if (obj2 != null) {
                            if (!(!AbstractC2396Xa2.p(obj2))) {
                                obj2 = null;
                            }
                            if (obj2 != null) {
                                return new C2744a9(c2448Xn22.a, obj2, h303);
                            }
                        }
                        return null;
                    }
                    if (i == 2) {
                        String str10 = (String) c4916io2.S;
                        c2448Xn26 = (C2448Xn2) c4916io2.R;
                        c5166jo22 = (C5166jo2) c4916io2.Q;
                        LX2.c(obj4);
                        str2 = str10;
                        obj = obj4;
                        list = (List) obj;
                        try {
                            QP0 qp02 = c5166jo22.f;
                            String str92 = c2448Xn26.b;
                            c4916io2.Q = c5166jo22;
                            c4916io2.R = c2448Xn26;
                            c4916io2.S = str2;
                            c4916io2.T = list;
                            c4916io2.b0 = 3;
                            f = qp02.f(5, c4916io2, str92);
                        } catch (Throwable th2) {
                            th = th2;
                            c5166jo23 = c5166jo22;
                            str3 = str2;
                            c2448Xn23 = c2448Xn26;
                            list2 = list;
                            h30 = new RK1(th);
                            if (SK1.a(h30) == null) {
                            }
                            h302 = h303;
                            if (!list2.isEmpty()) {
                            }
                            StringBuilder sb3 = new StringBuilder();
                            arrayList = new ArrayList();
                            if (!h302.isEmpty()) {
                            }
                            str4 = str3;
                            it = SK.l0(list2, 2).iterator();
                            sb = sb3;
                            C4916io2 c4916io23 = c4916io2;
                            list3 = list2;
                            list4 = h302;
                            c4916io22 = c4916io23;
                            if (!it.hasNext()) {
                            }
                        }
                        if (f != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5166jo23 = c5166jo22;
                        str3 = str2;
                        obj4 = f;
                        c2448Xn23 = c2448Xn26;
                        list2 = list;
                        h30 = (List) obj4;
                        if (SK1.a(h30) == null) {
                        }
                        h302 = h303;
                        if (!list2.isEmpty()) {
                        }
                        StringBuilder sb32 = new StringBuilder();
                        arrayList = new ArrayList();
                        if (!h302.isEmpty()) {
                        }
                        str4 = str3;
                        it = SK.l0(list2, 2).iterator();
                        sb = sb32;
                        C4916io2 c4916io232 = c4916io2;
                        list3 = list2;
                        list4 = h302;
                        c4916io22 = c4916io232;
                        if (!it.hasNext()) {
                        }
                    } else if (i == 3) {
                        list2 = c4916io2.T;
                        str3 = (String) c4916io2.S;
                        c2448Xn23 = (C2448Xn2) c4916io2.R;
                        c5166jo23 = (C5166jo2) c4916io2.Q;
                        try {
                            LX2.c(obj4);
                            h30 = (List) obj4;
                        } catch (Throwable th3) {
                            th = th3;
                            h30 = new RK1(th);
                            if (SK1.a(h30) == null) {
                            }
                            h302 = h303;
                            if (!list2.isEmpty()) {
                            }
                            StringBuilder sb322 = new StringBuilder();
                            arrayList = new ArrayList();
                            if (!h302.isEmpty()) {
                            }
                            str4 = str3;
                            it = SK.l0(list2, 2).iterator();
                            sb = sb322;
                            C4916io2 c4916io2322 = c4916io2;
                            list3 = list2;
                            list4 = h302;
                            c4916io22 = c4916io2322;
                            if (!it.hasNext()) {
                            }
                        }
                        if (SK1.a(h30) == null) {
                            h303 = h30;
                        }
                        h302 = h303;
                        if (!list2.isEmpty() && h302.isEmpty()) {
                            File file = W5.a;
                            AbstractC8195vw.v("  ANALYSIS '", c2448Xn23.a, "' — no sources");
                            return null;
                        }
                        StringBuilder sb3222 = new StringBuilder();
                        arrayList = new ArrayList();
                        if (!h302.isEmpty()) {
                            sb3222.append("HEADLINES (with dates):\n");
                            for (C6384og1 c6384og1 : h302) {
                                sb3222.append("- ");
                                sb3222.append(c6384og1.a);
                                String str11 = c6384og1.b;
                                if (!AbstractC2396Xa2.p(str11)) {
                                    sb3222.append(" (");
                                    sb3222.append(str11);
                                    sb3222.append(')');
                                }
                                sb3222.append('\n');
                                String str12 = c6384og1.c;
                                if (!AbstractC2396Xa2.p(str12)) {
                                    arrayList.add(str12);
                                }
                            }
                            sb3222.append('\n');
                        }
                        str4 = str3;
                        it = SK.l0(list2, 2).iterator();
                        sb = sb3222;
                        C4916io2 c4916io23222 = c4916io2;
                        list3 = list2;
                        list4 = h302;
                        c4916io22 = c4916io23222;
                        if (!it.hasNext()) {
                            if (!arrayList.isEmpty()) {
                                C9114zb2 c9114zb2 = c5166jo23.b;
                                StringBuilder o = AbstractC8195vw.o("ANGLE: ", c2448Xn23.a, "\n\nMEASURED DATA (computed on-device, treat as fact — do NOT recompute):\n", str4, "\n\nSOURCES:\n");
                                o.append((Object) sb);
                                String sb4 = o.toString();
                                c4916io22.Q = c2448Xn23;
                                c4916io22.R = list3;
                                c4916io22.S = list4;
                                c4916io22.T = arrayList;
                                str5 = null;
                                c4916io22.U = null;
                                c4916io22.V = null;
                                c4916io22.W = null;
                                c4916io22.X = null;
                                c4916io22.Y = null;
                                c4916io22.b0 = 5;
                                Object q = C9114zb2.q(c9114zb2, "You are a market-research worker for a retail trader. Answer ONE angle using ONLY the sources and measured data given. Rules: (1) 4-8 sentences, dense with specifics — numbers, dates, names, quarters. (2) Cite the source URL in brackets after any claim that needs it. (3) Prefer recent information and say how old a claim is when the date matters. (4) If the sources don't actually answer the angle, say that plainly instead of padding. (5) Never invent a number, a result or a quote. (6) Never say buy, sell, hold, or give a price target. Write in English.", sb4, c4916io22);
                                if (q == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                list7 = list3;
                                c2448Xn25 = c2448Xn23;
                                ArrayList arrayList3 = arrayList;
                                obj4 = q;
                                list8 = arrayList3;
                                String str13 = (String) obj4;
                                if (str13 == null) {
                                }
                                if (obj3 == null) {
                                }
                                return new C2744a9(c2448Xn25.a, AbstractC1564Pa2.p0(600, SK.R(list4, "; ", null, null, C3893ej2.q0, 30) + " " + SK.R(list7, " ", null, null, C3893ej2.r0, 30)), SK.E(list8));
                            }
                            return null;
                        }
                        VQ1 vq12 = (VQ1) it.next();
                        try {
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        InterfaceC0959Jf0 interfaceC0959Jf0 = c5166jo23.g;
                        String str14 = vq12.b;
                        c4916io22.Q = c5166jo23;
                        c4916io22.R = c2448Xn23;
                        c4916io22.S = str4;
                        c4916io22.T = list3;
                        c4916io22.U = list4;
                        c4916io22.V = sb;
                        c4916io22.W = arrayList;
                        c4916io22.X = it;
                        c4916io22.Y = vq12;
                        c4916io22.b0 = 4;
                        Object j = interfaceC0959Jf0.j(str14, c4916io22);
                        if (j == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2448Xn24 = c2448Xn23;
                        r6 = arrayList;
                        obj4 = j;
                        C5166jo2 c5166jo25 = c5166jo23;
                        list6 = list4;
                        vq1 = vq12;
                        list5 = list3;
                        c4916io2 = c4916io22;
                        sb2 = sb;
                        c5166jo24 = c5166jo25;
                        rk1 = (String) obj4;
                        arrayList2 = r6;
                    } else {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            list8 = c4916io2.T;
                            list4 = (List) c4916io2.S;
                            List list9 = (List) c4916io2.R;
                            c2448Xn25 = (C2448Xn2) c4916io2.Q;
                            LX2.c(obj4);
                            list7 = list9;
                            str5 = null;
                            String str132 = (String) obj4;
                            obj3 = str132 == null ? AbstractC1564Pa2.s0(str132).toString() : str5;
                            if (obj3 == null && !AbstractC2396Xa2.p(obj3)) {
                                return new C2744a9(c2448Xn25.a, obj3, SK.E(list8));
                            }
                            return new C2744a9(c2448Xn25.a, AbstractC1564Pa2.p0(600, SK.R(list4, "; ", null, null, C3893ej2.q0, 30) + " " + SK.R(list7, " ", null, null, C3893ej2.r0, 30)), SK.E(list8));
                        }
                        vq1 = c4916io2.Y;
                        it = c4916io2.X;
                        r6 = c4916io2.W;
                        sb2 = c4916io2.V;
                        list6 = c4916io2.U;
                        list5 = c4916io2.T;
                        str4 = (String) c4916io2.S;
                        c2448Xn24 = (C2448Xn2) c4916io2.R;
                        C5166jo2 c5166jo26 = (C5166jo2) c4916io2.Q;
                        try {
                            LX2.c(obj4);
                            c5166jo24 = c5166jo26;
                            r6 = r6;
                        } catch (Throwable th5) {
                            th = th5;
                            c5166jo24 = c5166jo26;
                            rk1 = new RK1(th);
                            arrayList2 = r6;
                            C5166jo2 c5166jo27 = c5166jo24;
                            sb = sb2;
                            c4916io22 = c4916io2;
                            list3 = list5;
                            if (rk1 instanceof RK1) {
                            }
                            str6 = (String) rk1;
                            if (str6 == null) {
                            }
                            if (!AbstractC2396Xa2.p(vq1.c)) {
                            }
                            arrayList = arrayList2;
                            list4 = list6;
                            c2448Xn23 = c2448Xn24;
                            c5166jo23 = c5166jo27;
                            if (!it.hasNext()) {
                            }
                        }
                        rk1 = (String) obj4;
                        arrayList2 = r6;
                    }
                }
                C5166jo2 c5166jo272 = c5166jo24;
                sb = sb2;
                c4916io22 = c4916io2;
                list3 = list5;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                str6 = (String) rk1;
                if (str6 == null && !AbstractC2396Xa2.p(str6)) {
                    AbstractC1815Rl1.k("SOURCE ", vq1.b, "\n", sb);
                    sb.append(AbstractC1564Pa2.p0(4000, str6));
                    sb.append("\n\n");
                    arrayList2.add(vq1.b);
                } else if (!AbstractC2396Xa2.p(vq1.c)) {
                    StringBuilder sb5 = new StringBuilder("SOURCE ");
                    String str15 = vq1.b;
                    sb5.append(str15);
                    sb5.append("\n");
                    sb5.append(vq1.c);
                    sb5.append("\n\n");
                    sb.append(sb5.toString());
                    arrayList2.add(str15);
                }
                arrayList = arrayList2;
                list4 = list6;
                c2448Xn23 = c2448Xn24;
                c5166jo23 = c5166jo272;
                if (!it.hasNext()) {
                }
            }
        }
        c4916io2 = new C4916io2(c5166jo2, cs);
        Object obj42 = c4916io2.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4916io2.b0;
        H30 h3032 = H30.N;
        if (i != 0) {
        }
        C5166jo2 c5166jo2722 = c5166jo24;
        sb = sb2;
        c4916io22 = c4916io2;
        list3 = list5;
        if (rk1 instanceof RK1) {
        }
        str6 = (String) rk1;
        if (str6 == null) {
        }
        if (!AbstractC2396Xa2.p(vq1.c)) {
        }
        arrayList = arrayList2;
        list4 = list6;
        c2448Xn23 = c2448Xn24;
        c5166jo23 = c5166jo2722;
        if (!it.hasNext()) {
        }
    }

    public static String d(String str, String str2, List list) {
        StringBuilder g = AbstractC8232w42.g("# ", str, "\n\n## Numbers\n");
        C2394Xa0 c2394Xa0 = new C2394Xa0(XT1.f(AbstractC1564Pa2.R(str2), C3893ej2.p0));
        while (c2394Xa0.hasNext()) {
            String str3 = (String) c2394Xa0.next();
            if (!AbstractC2396Xa2.u(str3, "#", false)) {
                str3 = "- ".concat(str3);
            }
            g.append(str3);
            g.append('\n');
        }
        g.append('\n');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2744a9 c2744a9 = (C2744a9) it.next();
            g.append("## ");
            g.append(c2744a9.a);
            g.append('\n');
            g.append(c2744a9.b);
            g.append("\n\n");
        }
        g.append("---\n## Ye advice nahi hai\n- Ye sirf information hai, investment advice nahi — market me risk hota hai, apna research zaroor karo.\n");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            YK.w(((C2744a9) it2.next()).c, arrayList);
        }
        List<String> E = SK.E(arrayList);
        if (!E.isEmpty()) {
            g.append("\n## Sources\n");
            for (String str4 : E) {
                g.append("- ");
                g.append(str4);
                g.append('\n');
            }
        }
        return g.toString();
    }

    public final void e(String str, String str2, String str3, boolean z) {
        File file = W5.a;
        W5.c("ANALYSIS FINISH success=" + z + ": " + AbstractC1564Pa2.p0(200, str3));
        this.d.e(str, z ? "done" : "failed", str3);
        this.k = null;
        if (AbstractC5815mP0.d(this.a)) {
            this.i.i(Boolean.valueOf(z), str2, str3);
        }
    }

    public final boolean f() {
        F82 f82 = this.j;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, String str2, List list, String str3, CS cs) {
        C4666ho2 c4666ho2;
        int i;
        String str4;
        String obj;
        if (cs instanceof C4666ho2) {
            c4666ho2 = (C4666ho2) cs;
            int i2 = c4666ho2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4666ho2.S = i2 - Integer.MIN_VALUE;
                Object obj2 = c4666ho2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4666ho2.S;
                if (i != 0) {
                    LX2.c(obj2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("HEADING: " + str);
                    sb.append("\n\nMEASURED DATA (computed on-device — quote these numbers, never recompute):\n");
                    sb.append(str2);
                    sb.append('\n');
                    if (!list.isEmpty()) {
                        sb.append("\nWHAT THE WORKERS FOUND:\n");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C2744a9 c2744a9 = (C2744a9) it.next();
                            sb.append("## " + c2744a9.a);
                            sb.append('\n');
                            sb.append(c2744a9.b);
                            sb.append('\n');
                            if (!c2744a9.c.isEmpty()) {
                                sb.append("Sources: ".concat(SK.R(c2744a9.c, ", ", null, null, null, 62)));
                                sb.append('\n');
                            }
                            sb.append('\n');
                        }
                    }
                    if (!AbstractC2396Xa2.p(str3)) {
                        sb.append('\n');
                        sb.append(str3);
                        sb.append('\n');
                    }
                    String sb2 = sb.toString();
                    c4666ho2.S = 1;
                    obj2 = C9114zb2.q(this.b, "You are Maya writing up a market read for her user. Produce a report in this exact board-script format, nothing else:\n  '# <heading>' as the first line\n  '## <section>' for each section\n  '- <point>' for points, one per line\n  '---' before the final sections\n  '## Ye advice nahi hai' with one '- ' line\n  '## Sources' then '- <url>' lines (skip the section if there are none)\nSections to use, in this order, skipping any you have nothing real for: 'Ab kya haal hai', 'Chart kya keh raha hai', 'Khabrein', 'Business', 'Risk aur bear case', 'Levels jo dekhne layak hain'.\nRules: write the POINTS in simple Hinglish (Roman script) like you're explaining to a friend, but keep every symbol, number, date and technical term in English. Quote the measured numbers exactly as given — never recompute or round them differently. Lead with what actually matters. Say honestly where evidence was thin or missing.\nHARD BANS: never write buy, sell, hold, kharido, becho, 'target', 'guaranteed', or any recommendation. Never predict a price. You describe what the data shows and what would change the picture — nothing more. No LaTeX, no markdown bold, no emoji. Keep it under 40 lines.", sb2, c4666ho2);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                str4 = (String) obj2;
                if (str4 != null || (obj = AbstractC1564Pa2.s0(str4).toString()) == null || AbstractC2396Xa2.p(obj)) {
                    return null;
                }
                return obj;
            }
        }
        c4666ho2 = new C4666ho2(this, cs);
        Object obj22 = c4666ho2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4666ho2.S;
        if (i != 0) {
        }
        str4 = (String) obj22;
        return str4 != null ? null : null;
    }
}
