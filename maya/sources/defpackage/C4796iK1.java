package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: iK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4796iK1 {
    public final InterfaceC7329sT a;
    public final C9114zb2 b;
    public final YQ1 c;
    public final C0628Ga1 d;
    public final InterfaceC0959Jf0 e;
    public final InterfaceC0543Ff0 f;
    public final InterfaceC1063Kf0 g;
    public F82 h;
    public volatile String i;

    public C4796iK1(AS as, C9114zb2 c9114zb2, YQ1 yq1, C0628Ga1 c0628Ga1, C2969b21 c2969b21, C6343oW0 c6343oW0, I11 i11) {
        this.a = as;
        this.b = c9114zb2;
        this.c = yq1;
        this.d = c0628Ga1;
        this.e = c2969b21;
        this.f = c6343oW0;
        this.g = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4796iK1 c4796iK1, String str, boolean z, CS cs) {
        C3792eK1 c3792eK1;
        int i;
        boolean z2;
        Object f;
        YJ1 yj1;
        String str2;
        List list;
        boolean z3;
        Object d;
        C4796iK1 c4796iK12;
        boolean z4;
        String str3;
        YJ1 yj12;
        ArrayList arrayList;
        YJ1 yj13;
        String str4;
        C4796iK1 c4796iK13;
        List<C3609db0> list2;
        String str5;
        YJ1 yj14;
        List list3;
        Object obj;
        List list4;
        Object d2;
        List list5;
        Object g;
        String str6;
        C4796iK1 c4796iK14 = c4796iK1;
        boolean z5 = z;
        c4796iK1.getClass();
        if (cs instanceof C3792eK1) {
            c3792eK1 = (C3792eK1) cs;
            int i2 = c3792eK1.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3792eK1.Y = i2 - Integer.MIN_VALUE;
                C3792eK1 c3792eK12 = c3792eK1;
                Object obj2 = c3792eK12.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3792eK12.Y;
                if (i != 0) {
                    LX2.c(obj2);
                    C0628Ga1 c0628Ga1 = c4796iK14.d;
                    synchronized (c0628Ga1) {
                        try {
                            try {
                                c0628Ga1.c();
                                String uuid = UUID.randomUUID().toString();
                                H30 h30 = H30.N;
                                YJ1 yj15 = new YJ1(uuid, str, "running", h30, h30, "", System.currentTimeMillis(), null);
                                M92 m92 = c0628Ga1.d;
                                m92.getClass();
                                m92.j(null, yj15);
                                c0628Ga1.h();
                                c4796iK14.i = uuid;
                                c4796iK14.f.l("Research plan bana rahi hoon…");
                                c3792eK12.Q = c4796iK14;
                                c3792eK12.R = str;
                                c3792eK12.S = yj15;
                                c3792eK12.V = z5;
                                z2 = true;
                                c3792eK12.Y = 1;
                                f = c4796iK14.f(c3792eK12, str, z5);
                                if (f == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                yj1 = yj15;
                                str2 = str;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                } else if (i == 1) {
                    boolean z6 = c3792eK12.V;
                    YJ1 yj16 = c3792eK12.S;
                    str2 = c3792eK12.R;
                    C4796iK1 c4796iK15 = c3792eK12.Q;
                    LX2.c(obj2);
                    z5 = z6;
                    c4796iK14 = c4796iK15;
                    yj1 = yj16;
                    f = obj2;
                    z2 = true;
                } else if (i == 2) {
                    z4 = c3792eK12.V;
                    list = c3792eK12.T;
                    yj12 = c3792eK12.S;
                    str3 = c3792eK12.R;
                    C4796iK1 c4796iK16 = c3792eK12.Q;
                    LX2.c(obj2);
                    c4796iK12 = c4796iK16;
                    d = obj2;
                    z2 = true;
                    z3 = false;
                    arrayList = new ArrayList((Collection) d);
                    if (!z4 && AbstractC5815mP0.d(c4796iK12.a) && (arrayList.isEmpty() ^ z2)) {
                        c3792eK12.Q = c4796iK12;
                        c3792eK12.R = str3;
                        c3792eK12.S = yj12;
                        c3792eK12.T = list;
                        c3792eK12.U = arrayList;
                        c3792eK12.Y = 3;
                        Object c = c4796iK12.c(str3, arrayList, c3792eK12);
                        if (c == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str5 = str3;
                        yj14 = yj12;
                        list3 = list;
                        obj = c;
                        list2 = arrayList;
                        list4 = (List) obj;
                        if (list4.isEmpty() ^ z2) {
                        }
                        yj13 = yj14;
                        str4 = str5;
                        c4796iK13 = c4796iK12;
                        if (list2.isEmpty()) {
                        }
                    } else {
                        yj13 = yj12;
                        str4 = str3;
                        c4796iK13 = c4796iK12;
                        list2 = arrayList;
                        if (list2.isEmpty()) {
                        }
                    }
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            list2 = c3792eK12.U;
                            List list6 = c3792eK12.T;
                            YJ1 yj17 = c3792eK12.S;
                            String str7 = c3792eK12.R;
                            C4796iK1 c4796iK17 = c3792eK12.Q;
                            LX2.c(obj2);
                            c4796iK12 = c4796iK17;
                            str5 = str7;
                            yj14 = yj17;
                            list5 = list6;
                            d2 = obj2;
                            z2 = true;
                            z3 = false;
                            YK.w((Iterable) d2, list2);
                            list2 = list5;
                            yj13 = yj14;
                            str4 = str5;
                            c4796iK13 = c4796iK12;
                            if (list2.isEmpty()) {
                                c4796iK13.d(yj13.a, str4, "Is topic pe kuch bhi useful nahi mila — internet check karo ya topic thoda alag likho.", z3);
                                return C0589Fq2.a;
                            }
                            c4796iK13.f.l("Report likh rahi hoon…");
                            c3792eK12.Q = c4796iK13;
                            c3792eK12.R = str4;
                            c3792eK12.S = yj13;
                            c3792eK12.T = list2;
                            c3792eK12.U = null;
                            c3792eK12.Y = 5;
                            g = c4796iK13.g(str4, list2, c3792eK12);
                            if (g == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str6 = (String) g;
                            if (str6 == null) {
                            }
                            c4796iK13.d(yj13.a, str4, str6, z2);
                            return C0589Fq2.a;
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = c3792eK12.T;
                        yj13 = c3792eK12.S;
                        str4 = c3792eK12.R;
                        c4796iK13 = c3792eK12.Q;
                        LX2.c(obj2);
                        g = obj2;
                        z2 = true;
                        str6 = (String) g;
                        if (str6 == null) {
                            c4796iK13.getClass();
                            StringBuilder sb = new StringBuilder();
                            sb.append("# " + str4 + "\n\n");
                            for (C3609db0 c3609db0 : list2) {
                                AbstractC1815Rl1.k("## ", c3609db0.a, "\n", sb);
                                sb.append(c3609db0.b);
                                sb.append("\n\n");
                            }
                            sb.append("## Sources\n");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                YK.w(((C3609db0) it.next()).c, arrayList2);
                            }
                            for (String str8 : SK.E(arrayList2)) {
                                sb.append("- ");
                                sb.append(str8);
                                sb.append("\n");
                            }
                            str6 = sb.toString();
                        }
                        c4796iK13.d(yj13.a, str4, str6, z2);
                        return C0589Fq2.a;
                    }
                    list2 = c3792eK12.U;
                    List list7 = c3792eK12.T;
                    YJ1 yj18 = c3792eK12.S;
                    String str9 = c3792eK12.R;
                    C4796iK1 c4796iK18 = c3792eK12.Q;
                    LX2.c(obj2);
                    c4796iK12 = c4796iK18;
                    str5 = str9;
                    yj14 = yj18;
                    list3 = list7;
                    obj = obj2;
                    z2 = true;
                    z3 = false;
                    list4 = (List) obj;
                    if (list4.isEmpty() ^ z2) {
                        c4796iK12.f.l("Kuch cheezein missing thi — " + list4.size() + " aur dekh rahi hoon…");
                        c4796iK12.d.k(yj14.a, SK.d0(list4, list3));
                        String str10 = yj14.a;
                        c3792eK12.Q = c4796iK12;
                        c3792eK12.R = str5;
                        c3792eK12.S = yj14;
                        c3792eK12.T = list2;
                        c3792eK12.U = list2;
                        c3792eK12.Y = 4;
                        d2 = AbstractC5565lP0.d(new C3041bK1(list4, c4796iK12, str10, null), c3792eK12);
                        if (d2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        list5 = list2;
                        YK.w((Iterable) d2, list2);
                        list2 = list5;
                    }
                    yj13 = yj14;
                    str4 = str5;
                    c4796iK13 = c4796iK12;
                    if (list2.isEmpty()) {
                    }
                }
                list = (List) f;
                if (!list.isEmpty()) {
                    c4796iK14.d(yj1.a, str2, "Is topic ko sawaalon me tod nahi paayi — dobara try karo.", false);
                    return C0589Fq2.a;
                }
                z3 = false;
                c4796iK14.d.k(yj1.a, list);
                File file = W5.a;
                W5.c("==== RESEARCH: " + str2 + "\nQUESTIONS: " + list);
                c4796iK14.f.l(list.size() + " sawaalon pe kaam chalu…");
                String str11 = yj1.a;
                c3792eK12.Q = c4796iK14;
                c3792eK12.R = str2;
                c3792eK12.S = yj1;
                c3792eK12.T = list;
                c3792eK12.V = z5;
                c3792eK12.Y = 2;
                d = AbstractC5565lP0.d(new C3041bK1(list, c4796iK14, str11, null), c3792eK12);
                if (d == enumC7579tT) {
                    return enumC7579tT;
                }
                c4796iK12 = c4796iK14;
                z4 = z5;
                YJ1 yj19 = yj1;
                str3 = str2;
                yj12 = yj19;
                arrayList = new ArrayList((Collection) d);
                if (!z4) {
                }
                yj13 = yj12;
                str4 = str3;
                c4796iK13 = c4796iK12;
                list2 = arrayList;
                if (list2.isEmpty()) {
                }
            }
        }
        c3792eK1 = new C3792eK1(c4796iK14, cs);
        C3792eK1 c3792eK122 = c3792eK1;
        Object obj22 = c3792eK122.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3792eK122.Y;
        if (i != 0) {
        }
        list = (List) f;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e7 -> B:27:0x00ef). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C4796iK1 c4796iK1, String str, CS cs) {
        C4545hK1 c4545hK1;
        int i;
        List list;
        List arrayList;
        C4796iK1 c4796iK12;
        String str2;
        List list2;
        C4545hK1 c4545hK12;
        StringBuilder sb;
        Iterator it;
        Object rk1;
        String str3;
        List list3;
        C4796iK1 c4796iK13 = c4796iK1;
        String str4 = str;
        c4796iK1.getClass();
        if (cs instanceof C4545hK1) {
            c4545hK1 = (C4545hK1) cs;
            int i2 = c4545hK1.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4545hK1.Z = i2 - Integer.MIN_VALUE;
                Object obj = c4545hK1.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4545hK1.Z;
                int i3 = 2;
                if (i != 0) {
                    LX2.c(obj);
                    c4545hK1.Q = c4796iK13;
                    c4545hK1.R = str4;
                    c4545hK1.Z = 1;
                    obj = c4796iK13.c.a(str4, 5, c4545hK1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    String str5 = (String) c4545hK1.R;
                    C4796iK1 c4796iK14 = (C4796iK1) c4545hK1.Q;
                    LX2.c(obj);
                    str4 = str5;
                    c4796iK13 = c4796iK14;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list3 = c4545hK1.S;
                        list2 = (List) c4545hK1.R;
                        String str6 = (String) c4545hK1.Q;
                        LX2.c(obj);
                        str3 = str6;
                        String str7 = (String) obj;
                        String obj2 = str7 != null ? AbstractC1564Pa2.s0(str7).toString() : null;
                        return (obj2 != null || AbstractC2396Xa2.p(obj2)) ? new C3609db0(str3, AbstractC1564Pa2.p0(600, SK.R(list2, " ", null, null, XD1.f0, 30)), list3) : new C3609db0(str3, obj2, list3);
                    }
                    VQ1 vq1 = c4545hK1.W;
                    it = c4545hK1.V;
                    arrayList = c4545hK1.U;
                    sb = c4545hK1.T;
                    List list4 = c4545hK1.S;
                    String str8 = (String) c4545hK1.R;
                    c4796iK12 = (C4796iK1) c4545hK1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (String) obj;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str9 = (String) rk1;
                    if (str9 == null && !AbstractC2396Xa2.p(str9)) {
                        AbstractC1815Rl1.k("SOURCE ", vq1.b, "\n", sb);
                        sb.append(AbstractC1564Pa2.p0(4000, str9));
                        sb.append("\n\n");
                        arrayList.add(vq1.b);
                    } else if (!AbstractC2396Xa2.p(vq1.c)) {
                        StringBuilder sb2 = new StringBuilder("SOURCE ");
                        String str10 = vq1.b;
                        sb2.append(str10);
                        sb2.append("\n");
                        sb2.append(vq1.c);
                        sb2.append("\n\n");
                        sb.append(sb2.toString());
                        arrayList.add(str10);
                    }
                    c4545hK12 = c4545hK1;
                    list2 = list4;
                    str2 = str8;
                    i3 = 2;
                    if (it.hasNext()) {
                        VQ1 vq12 = (VQ1) it.next();
                        try {
                        } catch (Throwable th2) {
                            str8 = str2;
                            c4545hK1 = c4545hK12;
                            list4 = list2;
                            vq1 = vq12;
                            rk1 = new RK1(th2);
                        }
                        InterfaceC0959Jf0 interfaceC0959Jf0 = c4796iK12.e;
                        String str11 = vq12.b;
                        c4545hK12.Q = c4796iK12;
                        c4545hK12.R = str2;
                        c4545hK12.S = list2;
                        c4545hK12.T = sb;
                        c4545hK12.U = arrayList;
                        c4545hK12.V = it;
                        c4545hK12.W = vq12;
                        c4545hK12.Z = i3;
                        Object j = interfaceC0959Jf0.j(str11, c4545hK12);
                        if (j == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str8 = str2;
                        c4545hK1 = c4545hK12;
                        obj = j;
                        list4 = list2;
                        vq1 = vq12;
                        rk1 = (String) obj;
                        if (rk1 instanceof RK1) {
                        }
                        String str92 = (String) rk1;
                        if (str92 == null) {
                        }
                        if (!AbstractC2396Xa2.p(vq1.c)) {
                        }
                        c4545hK12 = c4545hK1;
                        list2 = list4;
                        str2 = str8;
                        i3 = 2;
                        if (it.hasNext()) {
                            if (!arrayList.isEmpty()) {
                                c4545hK12.Q = str2;
                                c4545hK12.R = list2;
                                c4545hK12.S = arrayList;
                                c4545hK12.T = null;
                                c4545hK12.U = null;
                                c4545hK12.V = null;
                                c4545hK12.W = null;
                                c4545hK12.Z = 3;
                                obj = C9114zb2.q(c4796iK12.b, "You are a research worker. Answer ONE question using ONLY the sources given. Rules: (1) 4-8 sentences, dense with specifics — numbers, dates, names. (2) Cite the source URL in brackets after any claim that needs it. (3) If the sources disagree, say so. (4) If they do not actually answer the question, say that plainly instead of padding. Never invent facts. Write in English; the final report gets translated later.", "QUESTION: " + str2 + "\n\nSOURCES:\n" + ((Object) sb), c4545hK12);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str3 = str2;
                                list3 = arrayList;
                                String str72 = (String) obj;
                                if (str72 != null) {
                                }
                                if (obj2 != null) {
                                }
                            }
                            return null;
                        }
                    }
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    File file = W5.a;
                    AbstractC8195vw.v("  RESEARCH '", str4, "' — no search results");
                    return null;
                }
                StringBuilder sb3 = new StringBuilder();
                arrayList = new ArrayList();
                Iterator it2 = SK.l0(list, 3).iterator();
                c4796iK12 = c4796iK13;
                C4545hK1 c4545hK13 = c4545hK1;
                str2 = str4;
                list2 = list;
                c4545hK12 = c4545hK13;
                sb = sb3;
                it = it2;
                if (it.hasNext()) {
                }
            }
        }
        c4545hK1 = new C4545hK1(c4796iK13, cs);
        Object obj3 = c4545hK1.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4545hK1.Z;
        int i32 = 2;
        if (i != 0) {
        }
        list = (List) obj3;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0071 A[LOOP:0: B:11:0x006b->B:13:0x0071, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, ArrayList arrayList, CS cs) {
        C3291cK1 c3291cK1;
        int i;
        Iterator it;
        Iterator it2;
        if (cs instanceof C3291cK1) {
            c3291cK1 = (C3291cK1) cs;
            int i2 = c3291cK1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3291cK1.S = i2 - Integer.MIN_VALUE;
                Object obj = c3291cK1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3291cK1.S;
                if (i != 0) {
                    LX2.c(obj);
                    String i3 = AT0.i("TOPIC: ", str, "\n\nWHAT WE ALREADY KNOW:\n", SK.R(arrayList, "\n", null, null, XD1.d0, 30), "\n\nWhat important angles are still missing? Reply with ONLY a JSON array of at most 2 new questions, or [] if the picture is complete.");
                    c3291cK1.S = 1;
                    obj = C9114zb2.q(this.b, "You review research for gaps. Given what is already known, name only the genuinely important missing angles. Prefer [] over a weak question. Reply with ONLY a JSON array of strings.", i3, c3291cK1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                List b = OZ2.b((String) obj);
                ArrayList arrayList2 = new ArrayList(UK.t(b, 10));
                it = b.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 5) {
                        arrayList3.add(next);
                    }
                }
                return SK.l0(arrayList3, 2);
            }
        }
        c3291cK1 = new C3291cK1(this, cs);
        Object obj2 = c3291cK1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3291cK1.S;
        if (i != 0) {
        }
        List b2 = OZ2.b((String) obj2);
        ArrayList arrayList22 = new ArrayList(UK.t(b2, 10));
        it = b2.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList32 = new ArrayList();
        it2 = arrayList22.iterator();
        while (it2.hasNext()) {
        }
        return SK.l0(arrayList32, 2);
    }

    public final void d(String str, String str2, String str3, boolean z) {
        File file = W5.a;
        W5.c("RESEARCH FINISH success=" + z + ": " + AbstractC1564Pa2.p0(200, str3));
        this.d.d(str, z ? "done" : "failed", str3);
        this.i = null;
        this.g.i(Boolean.valueOf(z), str2, str3);
    }

    public final boolean e() {
        F82 f82 = this.h;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b A[LOOP:0: B:11:0x0065->B:13:0x006b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs, String str, boolean z) {
        C3542dK1 c3542dK1;
        int i;
        Iterator it;
        Iterator it2;
        if (cs instanceof C3542dK1) {
            c3542dK1 = (C3542dK1) cs;
            int i2 = c3542dK1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3542dK1.S = i2 - Integer.MIN_VALUE;
                Object obj = c3542dK1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3542dK1.S;
                if (i != 0) {
                    LX2.c(obj);
                    String i3 = AT0.i("Topic: ", str, "\n\nBreak this into ", z ? "5-6" : "3-4", " independent research questions. Reply with ONLY a JSON array of strings.");
                    c3542dK1.S = 1;
                    obj = C9114zb2.q(this.b, "You plan research. Split a topic into INDEPENDENT questions that can each be answered by its own web search — no question may depend on another's answer. Cover different angles (what/how, current state, numbers, criticism, practical impact). Keep each question short and searchable in English. Reply with ONLY a JSON array of strings, no prose, no markdown.", i3, c3542dK1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                List b = OZ2.b((String) obj);
                ArrayList arrayList = new ArrayList(UK.t(b, 10));
                it = b.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 5) {
                        arrayList2.add(next);
                    }
                }
                return SK.l0(arrayList2, 6);
            }
        }
        c3542dK1 = new C3542dK1(this, cs);
        Object obj2 = c3542dK1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3542dK1.S;
        if (i != 0) {
        }
        List b2 = OZ2.b((String) obj2);
        ArrayList arrayList3 = new ArrayList(UK.t(b2, 10));
        it = b2.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList22 = new ArrayList();
        it2 = arrayList3.iterator();
        while (it2.hasNext()) {
        }
        return SK.l0(arrayList22, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, List list, CS cs) {
        C4294gK1 c4294gK1;
        int i;
        String str2;
        String obj;
        if (cs instanceof C4294gK1) {
            c4294gK1 = (C4294gK1) cs;
            int i2 = c4294gK1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4294gK1.S = i2 - Integer.MIN_VALUE;
                Object obj2 = c4294gK1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4294gK1.S;
                if (i != 0) {
                    LX2.c(obj2);
                    String k = AbstractC3830eU.k("TOPIC: ", str, "\n\nFINDINGS:\n", SK.R(list, "\n\n", null, null, XD1.e0, 30));
                    c4294gK1.S = 1;
                    obj2 = C9114zb2.q(this.b, "You are Maya writing up her research for her user. Produce a report in this exact board-script format, nothing else:\n  '# <topic>' as the first line\n  '## <section>' for each theme\n  '- <point>' for findings, one per line\n  '---' before the final section\n  '## Sources' then '- <url>' lines\nRules: write the POINTS in simple Hinglish (Roman script) like you're explaining to a friend — but keep names, numbers and technical terms in English. Lead with what actually matters. Say honestly where evidence was thin. No LaTeX, no markdown bold, no emoji. Keep it under 40 lines.", k, c4294gK1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                str2 = (String) obj2;
                if (str2 != null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null || AbstractC2396Xa2.p(obj)) {
                    return null;
                }
                return obj;
            }
        }
        c4294gK1 = new C4294gK1(this, cs);
        Object obj22 = c4294gK1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4294gK1.S;
        if (i != 0) {
        }
        str2 = (String) obj22;
        return str2 != null ? null : null;
    }
}
