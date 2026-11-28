package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class DH {
    public final InterfaceC7329sT a;
    public final C9114zb2 b;
    public final JK c;
    public final YQ1 d;
    public final InterfaceC0959Jf0 e;
    public final InterfaceC0959Jf0 f;
    public final InterfaceC0439Ef0 g;
    public final C6536pI h;
    public final InterfaceC1063Kf0 i;
    public volatile F82 j;
    public final C0021Ae2 k = new C0021Ae2(new C8461x(this, 13));
    public volatile String l = "";

    public DH(InterfaceC7329sT interfaceC7329sT, C9114zb2 c9114zb2, JK jk, YQ1 yq1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, E0 e0, C6536pI c6536pI, InterfaceC1063Kf0 interfaceC1063Kf0) {
        this.a = interfaceC7329sT;
        this.b = c9114zb2;
        this.c = jk;
        this.d = yq1;
        this.e = interfaceC0959Jf0;
        this.f = interfaceC0959Jf02;
        this.g = e0;
        this.h = c6536pI;
        this.i = interfaceC1063Kf0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [H30] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static CI a(CI ci, List list, String str) {
        ?? r2;
        List list2;
        if (ci == null || (list2 = ci.b) == null) {
            r2 = 0;
        } else {
            r2 = new ArrayList();
            for (Object obj : list2) {
                if (((C4446gw1) obj).d == EnumC3944ew1.P) {
                    r2.add(obj);
                }
            }
        }
        if (r2 == 0) {
            r2 = H30.N;
        }
        List list3 = CI.e;
        List list4 = q13.D(str, list).b;
        ArrayList arrayList = new ArrayList(UK.t(list4, 10));
        int i = 0;
        for (Object obj2 : list4) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            arrayList.add(C4446gw1.a((C4446gw1) obj2, r2.size() + i + 1, null, null, 62));
            i = i2;
        }
        return new CI((ci != null ? ci.d : 0) + 1, ci != null ? ci.c : System.currentTimeMillis(), AbstractC1564Pa2.s0(str).toString(), SK.l0(SK.d0(arrayList, r2), 20));
    }

    public static String f(LinkedHashSet linkedHashSet) {
        return linkedHashSet.isEmpty() ? "Kaam ho gaya." : "Ho gaya. Files: ".concat(SK.R(linkedHashSet, ", ", null, null, null, 62));
    }

    public static void j(C6790qJ c6790qJ, CI ci) {
        synchronized (C7539tJ.a) {
            C7539tJ.k = ci;
        }
        c6790qJ.e(ci);
    }

    public static String k(String str, String str2) {
        return AbstractC1564Pa2.q0(ModuleDescriptor.MODULE_VERSION, str + "\n" + str2);
    }

    public final C8543xK b(FI fi, C7543tK c7543tK) {
        JK jk;
        boolean z;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = c7543tK.k.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            jk = this.c;
            if (!hasNext) {
                break;
            }
            C7293sK c7293sK = (C7293sK) it2.next();
            Set set = BI.a;
            String f = BI.f(c7293sK.a);
            if (f == null) {
                arrayList2.add(c7293sK.a + ": path allowed nahi hai");
            } else if (jk.u(fi.a, f, c7293sK.b)) {
                arrayList.add(f);
            } else {
                arrayList2.add(f.concat(": save nahi hui (bahut badi, ya path issue)"));
            }
        }
        List list = c7543tK.a;
        if (!list.isEmpty()) {
            String str = fi.a;
            jk.getClass();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C7233s5 c7233s5 = (C7233s5) it3.next();
                Set set2 = BI.a;
                String f2 = BI.f(c7233s5.a);
                if (f2 == null) {
                    arrayList5.add(c7233s5.a + ": ye path allowed nahi hai (project ke andar simple relative path do)");
                } else {
                    String str2 = c7233s5.b;
                    int length = str2.length();
                    String str3 = c7233s5.c;
                    if (length != 0) {
                        String q = jk.q(str, f2);
                        if (q != null) {
                            File file = W5.a;
                            it = it3;
                            W5.c("  CODE repaired ".concat(q));
                            arrayList6.add(q);
                        } else {
                            it = it3;
                        }
                        HK m = jk.m(str, f2);
                        if (m instanceof EK) {
                            PN2 e = C7562tO2.e(((EK) m).a, str2, str3, false);
                            if (e instanceof C8722y20) {
                                String str4 = ((C8722y20) e).c;
                                if (jk.u(str, f2, str4)) {
                                    arrayList4.add(f2);
                                } else {
                                    arrayList5.add(jk.o(str, f2, str4));
                                }
                            } else if (e instanceof C8472x20) {
                                StringBuilder i = AbstractC1815Rl1.i(f2, ": ye snippet file me ");
                                i.append(((C8472x20) e).c);
                                i.append(" baar hai - aur upar-neeche ki lines bhi quote karo");
                                arrayList5.add(i.toString());
                            } else if (e.equals(C8972z20.c)) {
                                arrayList5.add(f2 + ": quote kiya hua snippet file me mila hi nahi - pehle READ " + f2 + " karo");
                            } else if (e.equals(A20.c)) {
                                arrayList5.add(f2.concat(": purana aur naya text same hai"));
                            }
                        } else if (m.equals(CK.a)) {
                            arrayList5.add(f2.concat(": file exist hi nahi karti - naye file ke liye SEARCH section me (new file) likho"));
                        } else if (m instanceof FK) {
                            StringBuilder i2 = AbstractC1815Rl1.i(f2, ": file bahut badi hai (");
                            i2.append(((FK) m).a);
                            i2.append(" characters) - itni badi file edit nahi ho sakti, chhoti files me todo");
                            arrayList5.add(i2.toString());
                        } else if (m.equals(DK.a)) {
                            arrayList5.add(f2.concat(": ye text/code file nahi hai - ise edit nahi kiya ja sakta"));
                        } else {
                            if (!(m instanceof GK)) {
                                throw new RuntimeException();
                            }
                            StringBuilder i3 = AbstractC1815Rl1.i(f2, ": padhi nahi ja saki (");
                            i3.append(((GK) m).a);
                            i3.append(")");
                            arrayList5.add(i3.toString());
                        }
                        it3 = it;
                    } else if (jk.u(str, f2, str3)) {
                        arrayList4.add(f2);
                    } else {
                        arrayList5.add(jk.o(str, f2, str3));
                    }
                }
            }
            z = false;
            arrayList.addAll(arrayList4);
            arrayList2.addAll(arrayList5);
            arrayList3.addAll(arrayList6);
        } else {
            z = false;
        }
        for (String str5 : c7543tK.d) {
            String str6 = fi.a;
            jk.getClass();
            String f3 = BI.f(str5);
            if (f3 == null ? z : new File(jk.d(str6), f3).delete()) {
                C3031bI.a.k("delete ".concat(str5));
            }
        }
        return new C8543xK(SK.E(arrayList), arrayList2, SK.E(arrayList3));
    }

    public final C6510pB1 c(FI fi, CI ci, C4446gw1 c4446gw1, String str, String str2, String str3, C8035vI c8035vI) {
        String c = C6909qm2.c("codeAgentSystem", new C1727Qp1[0]);
        if (c == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        String str4 = (String) this.g.a();
        if (str4 != null) {
            if (!(!AbstractC2396Xa2.p(str4))) {
                str4 = null;
            }
            if (str4 != null) {
                C6909qm2 c6909qm2 = C6909qm2.a;
                String c2 = C6909qm2.c("codeAgentPlaybook", new C1727Qp1("playbook", AbstractC1564Pa2.p0(8000, str4)));
                if (c2 == null) {
                    c2 = "";
                }
                sb.append(c2);
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        C6536pI c6536pI = this.h;
        if (c6536pI != null) {
            String a = c6536pI.b().a();
            String str5 = AbstractC2396Xa2.p(a) ^ true ? a : null;
            if (str5 != null) {
                sb3.append(str5);
                sb3.append('\n');
            }
        }
        sb3.append("PROJECT: ");
        sb3.append(fi.b);
        String str6 = fi.c;
        if (!AbstractC2396Xa2.p(str6)) {
            sb3.append(" — ");
            sb3.append(AbstractC1564Pa2.p0(200, str6));
        }
        sb3.append("\nFILES ABHI: ");
        String R = SK.R(JK.h(this.c, fi.a), ", ", null, null, null, 62);
        if (R.length() == 0) {
            R = "(khaali — naya project)";
        }
        sb3.append(R);
        if (!AbstractC2396Xa2.p(str2)) {
            C6909qm2 c6909qm22 = C6909qm2.a;
            String c3 = C6909qm2.c("codeAgentSource", new C1727Qp1("source", str2));
            if (c3 == null) {
                c3 = "";
            }
            sb3.append(c3);
        }
        if (ci == null) {
            C6909qm2 c6909qm23 = C6909qm2.a;
            String c4 = C6909qm2.c("codeAgentNoPlan", new C1727Qp1("request", str));
            if (c4 == null) {
                c4 = "";
            }
            sb3.append(c4);
        } else {
            sb3.append("\n\nPLAN:\n");
            sb3.append(ci.h());
            if (c4446gw1 != null) {
                sb3.append("\n\nABHI YE STEP: ");
                sb3.append(c4446gw1.a);
                sb3.append(". ");
                sb3.append(c4446gw1.b);
            }
            sb3.append("\n\nMOOL KAAM: ");
            sb3.append(str);
        }
        if (!AbstractC2396Xa2.p(str3)) {
            sb3.append("\n\nAB TAK:\n");
            sb3.append(AbstractC1564Pa2.q0(ModuleDescriptor.MODULE_VERSION, str3));
        }
        if (c8035vI != null) {
            C6909qm2 c6909qm24 = C6909qm2.a;
            C1727Qp1 c1727Qp1 = new C1727Qp1("path", c8035vI.a);
            C1727Qp1 c1727Qp12 = new C1727Qp1("parts", String.valueOf(c8035vI.c));
            String str7 = c8035vI.b;
            C1727Qp1 c1727Qp13 = new C1727Qp1("lines", String.valueOf(AbstractC1564Pa2.e0(AbstractC1564Pa2.Z(str7, "\n"), new String[]{"\n"}).size()));
            List e0 = AbstractC1564Pa2.e0(AbstractC1564Pa2.Z(str7, "\n"), new String[]{"\n"});
            int size = e0.size() - 40;
            String c5 = C6909qm2.c("codeAgentPending", c1727Qp1, c1727Qp12, c1727Qp13, new C1727Qp1("tail", SK.R(e0.subList(size >= 0 ? size : 0, e0.size()), "\n", null, null, null, 62)));
            sb3.append(c5 != null ? c5 : "");
        } else {
            C6909qm2 c6909qm25 = C6909qm2.a;
            String c6 = C6909qm2.c("codeAgentNextStep", new C1727Qp1[0]);
            sb3.append(c6 != null ? c6 : "");
        }
        return new C6510pB1(5, sb2, sb3.toString());
    }

    public final synchronized void d() {
        try {
            C7539tJ c7539tJ = C7539tJ.a;
            String str = C7539tJ.c;
            if (!(!AbstractC2396Xa2.p(str))) {
                str = null;
            }
            if (str != null) {
                JK jk = this.c;
                jk.getClass();
                C6790qJ c6790qJ = new C6790qJ(new File(jk.j(str), "session.json"));
                synchronized (c6790qJ.b) {
                    c6790qJ.h(C6540pJ.a(c6790qJ.d(), null, null, null, null, 0, null, null, "user", 127));
                }
            }
        } catch (Throwable unused) {
        }
        C3031bI.a.j("Ruk gayi — jo bana tha wo safe hai.");
        F82 f82 = this.j;
        if (f82 != null) {
            f82.g(null);
        }
        this.j = null;
        synchronized (C7539tJ.a) {
            try {
                if (C7539tJ.b.equals("running")) {
                    C7539tJ.b = "cancelled";
                }
                C7539tJ.e = "";
                C7539tJ.f = "";
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a5 -> B:10:0x00a8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j, CS cs) {
        C8031vH c8031vH;
        DH dh;
        int i;
        DH dh2;
        long j2;
        if (cs instanceof C8031vH) {
            c8031vH = (C8031vH) cs;
            int i2 = c8031vH.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8031vH.V = i2 - Integer.MIN_VALUE;
                dh = this;
                Object obj = c8031vH.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8031vH.V;
                if (i != 0) {
                    LX2.c(obj);
                    long m = BU2.m(j / 1000, 1L, 900L);
                    C3031bI.a.h(ZH.U, AbstractC1815Rl1.f(m, "Rate limit — ", "s ruk kar phir koshish karungi (free tier)."));
                    File file = W5.a;
                    W5.c("  CODE: rate-limited, waiting " + m + "s then retrying the turn");
                    dh2 = dh;
                    j2 = m;
                    if (j2 > 0) {
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = c8031vH.S;
                j2 = c8031vH.R;
                dh2 = c8031vH.Q;
                LX2.c(obj);
                j2 -= j3;
                if (j2 > 0 || !AbstractC5815mP0.d(dh2.a)) {
                    return C0589Fq2.a;
                }
                C7539tJ c7539tJ = C7539tJ.a;
                C7539tJ.e = AbstractC1815Rl1.f(j2, "Rate limit — ", "s baad phir");
                j3 = j2 > 10 ? 5L : 1L;
                c8031vH.Q = dh2;
                c8031vH.R = j2;
                c8031vH.S = j3;
                c8031vH.V = 1;
                if (AbstractC4040fJ2.d(1000 * j3, c8031vH) == enumC7579tT) {
                    return enumC7579tT;
                }
                j2 -= j3;
                if (j2 > 0) {
                }
                return C0589Fq2.a;
            }
        }
        dh = this;
        c8031vH = new C8031vH(dh, cs);
        Object obj2 = c8031vH.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8031vH.V;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x010a, code lost:
    
        if (r8.length() <= 0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(FI fi, C6790qJ c6790qJ, CI ci, CS cs) {
        C8281wH c8281wH;
        int i;
        ListIterator listIterator;
        Integer num;
        Object obj;
        String str;
        String str2;
        String obj2;
        String obj3;
        if (cs instanceof C8281wH) {
            c8281wH = (C8281wH) cs;
            int i2 = c8281wH.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8281wH.U = i2 - Integer.MIN_VALUE;
                Object obj4 = c8281wH.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8281wH.U;
                if (i != 0) {
                    LX2.c(obj4);
                    C7539tJ c7539tJ = C7539tJ.a;
                    C7539tJ.g = true;
                    C7539tJ.e = "Ban gaya — dekh rahi hoon kaisa laga";
                    C3031bI.a.j("Build finished — dekh rahi hoon asli page.");
                    C8043vK c8043vK = (C8043vK) this.k.getValue();
                    FI i3 = this.c.i(fi.a);
                    if (i3 != null) {
                        fi = i3;
                    }
                    c8281wH.Q = c6790qJ;
                    c8281wH.R = ci;
                    c8281wH.U = 1;
                    obj4 = c8043vK.b(fi, "Ye page BAN CHUKA hai aur user ko dene wali hoon. Batao ye dene layak hai ya\nnahi.\n\nSirf ASLI kharabi dekho - wo cheezein jo koi bhi dekh kar kahega \"ye toota\nhua hai\":\n- koi cheez doosri ke UPAR chadhi hui (menu heading par, text image par)\n- screen se BAHAR nikla content, ya side me scroll karna pad raha ho\n- khaali/safed page, ya aadha rendered section\n- text jo padha na ja sake (background me kho gaya, ya bahut chhota)\n- ek hi page par do-do accent colour ya do-do tarah ke card\n- button/link jo dikh hi nahi rahe ya ek doosre se chipke hain\n- links jo bina jagah ke ek line me sat gaye hain\n\nChhoti pasand-napasand (thoda zyada spacing hota, ye shade behtar lagta) ko\nkharabi NA maano - wo theek hai.\n\nSABSE AAKHRI line me se ek exactly aise likho:\nVERDICT: THEEK\nVERDICT: TOOTA - <kya toota hai, ek line me, jagah ke saath>", c8281wH);
                    if (obj4 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ci = c8281wH.R;
                    c6790qJ = c8281wH.Q;
                    LX2.c(obj4);
                }
                String str3 = (String) obj4;
                c6790qJ.b("action", "final look: ".concat(AbstractC1564Pa2.p0(300, str3)));
                List S = AbstractC1564Pa2.S(str3);
                listIterator = S.listIterator(S.size());
                while (true) {
                    num = null;
                    if (listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (AbstractC1564Pa2.x((String) obj, "VERDICT:", true)) {
                        break;
                    }
                }
                str = (String) obj;
                if (str != null && (obj2 = AbstractC1564Pa2.s0(str).toString()) != null) {
                    obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(obj2.substring(AbstractC1564Pa2.K(obj2, ':', AbstractC1564Pa2.I(0, obj2, "VERDICT:", true), false, 4) + 1)).toString(), '-', 8212, ' ')).toString();
                    if (obj3.length() != 0 && !AbstractC2396Xa2.u(obj3, "THEEK", true)) {
                        str2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.X("toota", AbstractC1564Pa2.X("TOOTA", obj3)), '-', 8212, ':', ' ')).toString();
                    }
                }
                str2 = null;
                if (str2 != null) {
                    C3031bI.a.i("Dekh liya — kuch toota hua nahi dikha.");
                    return null;
                }
                C3031bI.a.f("Page par dikkat: ".concat(AbstractC1564Pa2.p0(70, str2)));
                C6909qm2 c6909qm2 = C6909qm2.a;
                String c = C6909qm2.c("codeAgentFinalFix", new C1727Qp1("broken", str2));
                if (c == null) {
                    return null;
                }
                List list = CI.e;
                H30 h30 = H30.N;
                ci.getClass();
                String obj5 = AbstractC1564Pa2.s0(c).toString();
                if (obj5.length() == 0) {
                    return ci;
                }
                List list2 = ci.b;
                if (list2.size() >= 20) {
                    return ci;
                }
                Iterator it = list2.iterator();
                if (it.hasNext()) {
                    num = Integer.valueOf(((C4446gw1) it.next()).a);
                    while (it.hasNext()) {
                        Integer valueOf = Integer.valueOf(((C4446gw1) it.next()).a);
                        if (num.compareTo(valueOf) < 0) {
                            num = valueOf;
                        }
                    }
                }
                return CI.b(ci, SK.e0(new C4446gw1((num != null ? num.intValue() : 0) + 1, obj5, h30, 5), list2));
            }
        }
        c8281wH = new C8281wH(this, cs);
        Object obj42 = c8281wH.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8281wH.U;
        if (i != 0) {
        }
        String str32 = (String) obj42;
        c6790qJ.b("action", "final look: ".concat(AbstractC1564Pa2.p0(300, str32)));
        List S2 = AbstractC1564Pa2.S(str32);
        listIterator = S2.listIterator(S2.size());
        while (true) {
            num = null;
            if (listIterator.hasPrevious()) {
            }
        }
        str = (String) obj;
        if (str != null) {
            obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(obj2.substring(AbstractC1564Pa2.K(obj2, ':', AbstractC1564Pa2.I(0, obj2, "VERDICT:", true), false, 4) + 1)).toString(), '-', 8212, ' ')).toString();
            if (obj3.length() != 0) {
                str2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.X("toota", AbstractC1564Pa2.X("TOOTA", obj3)), '-', 8212, ':', ' ')).toString();
            }
        }
        str2 = null;
        if (str2 != null) {
        }
    }

    public final boolean h() {
        F82 f82 = this.j;
        return f82 != null && f82.c();
    }

    public final void i(FI fi, C6790qJ c6790qJ, CI ci, String str, Set set, int i, InterfaceC7781uH interfaceC7781uH) {
        String str2;
        FI i2 = this.c.i(fi.a);
        FI fi2 = i2 == null ? fi : i2;
        List h = JK.h(this.c, fi.a);
        String e = BI.e(h);
        if (e == null) {
            e = fi2.e;
        }
        String str3 = e;
        File b = this.c.b(fi2);
        boolean z = interfaceC7781uH instanceof C7031rH;
        if (z) {
            C7539tJ c7539tJ = C7539tJ.a;
            C7031rH c7031rH = (C7031rH) interfaceC7781uH;
            String str4 = c7031rH.a;
            synchronized (c7539tJ) {
                C7539tJ.r = str4;
                C7539tJ.e = "";
                C7539tJ.f = "";
                C7539tJ.b = "asked";
            }
            String str5 = c7031rH.a;
            synchronized (c6790qJ.b) {
                c6790qJ.h(C6540pJ.a(c6790qJ.d(), null, null, null, null, 0, AbstractC1564Pa2.s0(str5).toString(), null, null, 223));
            }
            c6790qJ.f("user se poochha tha: " + c7031rH.a);
            if (ci != null) {
                c6790qJ.e(ci);
            }
            c6790qJ.b("action", "asked: " + c7031rH.a);
        } else if (interfaceC7781uH instanceof C7281sH) {
            C7281sH c7281sH = (C7281sH) interfaceC7781uH;
            l(fi2, str, c7281sH.a, true, set.size(), i, str3, h);
            C7539tJ c7539tJ2 = C7539tJ.a;
            String str6 = c7281sH.a;
            if (b != null) {
                b.getAbsolutePath();
            }
            synchronized (c7539tJ2) {
                C7539tJ.s = str6;
                C7539tJ.e = "";
                C7539tJ.f = "";
                C7539tJ.b = "done";
            }
            C3031bI.a.j("✓ ".concat(AbstractC1564Pa2.p0(80, c7281sH.a)));
            String str7 = c7281sH.a;
            synchronized (c6790qJ.b) {
                C6540pJ d = c6790qJ.d();
                c6790qJ.h(C6540pJ.a(d, null, SK.e0(new C6290oJ(System.currentTimeMillis(), "done", AbstractC1564Pa2.p0(600, str7)), d.b), "", null, 0, "", null, null, 153));
            }
        } else if (interfaceC7781uH instanceof C7531tH) {
            C7531tH c7531tH = (C7531tH) interfaceC7781uH;
            l(fi2, str, c7531tH.a, false, set.size(), i, str3, h);
            C7539tJ.a.c(c7531tH.a);
            C3031bI.a.f(AbstractC1564Pa2.p0(90, c7531tH.a));
            if (ci != null) {
                c6790qJ.e(ci);
            }
            String str8 = c7531tH.a;
            synchronized (c6790qJ.b) {
                C6540pJ d2 = c6790qJ.d();
                c6790qJ.h(C6540pJ.a(d2, null, SK.e0(new C6290oJ(System.currentTimeMillis(), "fail", AbstractC1564Pa2.p0(600, str8)), d2.b), d2.c, null, 0, d2.f, d2.g, null, 153));
            }
        }
        if (!z) {
            String str9 = interfaceC7781uH instanceof C7281sH ? ((C7281sH) interfaceC7781uH).a : interfaceC7781uH instanceof C7531tH ? ((C7531tH) interfaceC7781uH).a : "";
            C6536pI c6536pI = this.h;
            if (c6536pI != null) {
                String str10 = fi.b;
                String l = AbstractC2628Zg2.l(AbstractC1564Pa2.p0(120, str), " -> ", AbstractC1564Pa2.p0(140, str9), set.isEmpty() ^ true ? AbstractC1815Rl1.g(" [", SK.R(set, ", ", null, null, null, 62), "]") : "");
                synchronized (c6536pI) {
                    String obj = AbstractC1564Pa2.s0(l).toString();
                    if (!AbstractC2396Xa2.p(obj)) {
                        C6286oI b2 = c6536pI.b();
                        c6536pI.e(C6286oI.b(b2, null, SK.e0(new C6036nI(System.currentTimeMillis(), AbstractC1564Pa2.p0(240, obj), str10), b2.b), 1));
                    }
                }
            }
        }
        if (interfaceC7781uH instanceof C7281sH) {
            str2 = "DONE";
        } else if (interfaceC7781uH instanceof C7531tH) {
            str2 = "FAILED";
        } else {
            if (!z) {
                throw new RuntimeException();
            }
            str2 = "ASKED";
        }
        File file = W5.a;
        W5.c("  CODE: landed as " + str2 + " after " + i + " turns");
    }

    public final void l(FI fi, String str, String str2, boolean z, int i, int i2, String str3, List list) {
        JK jk = this.c;
        long currentTimeMillis = System.currentTimeMillis();
        jk.r(FI.a(fi, null, AbstractC2710a03.f(list), str3, currentTimeMillis, null, null, null, null, SK.e0(new EI(System.currentTimeMillis(), str, str2, z, i, i2, this.l), fi.l), null, 6055));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103 A[LOOP:0: B:51:0x00fd->B:53:0x0103, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x015f -> B:13:0x0162). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0174 -> B:18:0x0175). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x00b7 -> B:42:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C7543tK c7543tK, CS cs) {
        C8531xH c8531xH;
        int i;
        StringBuilder sb;
        C7543tK c7543tK2;
        Iterator it;
        YQ1 yq1;
        DH dh;
        Object rk1;
        Iterator it2;
        StringBuilder sb2;
        DH dh2;
        Object rk12;
        if (cs instanceof C8531xH) {
            c8531xH = (C8531xH) cs;
            int i2 = c8531xH.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8531xH.Y = i2 - Integer.MIN_VALUE;
                Object obj = c8531xH.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8531xH.Y;
                if (i != 0) {
                    LX2.c(obj);
                    YQ1 yq12 = this.d;
                    if (yq12 == null) {
                        return "\n[SYSTEM] Internet search available nahi hai.\n";
                    }
                    sb = new StringBuilder();
                    c7543tK2 = c7543tK;
                    it = SK.l0(c7543tK2.j, 1).iterator();
                    yq1 = yq12;
                    dh = this;
                    if (it.hasNext()) {
                    }
                } else if (i == 1) {
                    String str = c8531xH.V;
                    Iterator it3 = c8531xH.U;
                    StringBuilder sb3 = (StringBuilder) c8531xH.T;
                    yq1 = (YQ1) c8531xH.S;
                    C7543tK c7543tK3 = (C7543tK) c8531xH.R;
                    dh = c8531xH.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (List) obj;
                    Iterator it4 = it3;
                    String str2 = str;
                    sb = sb3;
                    it = it4;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    Iterable<VQ1> iterable = (List) rk1;
                    if (iterable == null) {
                        iterable = H30.N;
                    }
                    sb.append("\nSEARCH '" + str2 + "':\n");
                    for (VQ1 vq1 : iterable) {
                        sb.append("- ");
                        sb.append(vq1.a());
                        sb.append('\n');
                    }
                    c7543tK2 = c7543tK3;
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        C3031bI.a.k("search: " + str3);
                        try {
                        } catch (Throwable th2) {
                            Iterator it5 = it;
                            sb3 = sb;
                            str = str3;
                            c7543tK3 = c7543tK2;
                            it3 = it5;
                            rk1 = new RK1(th2);
                        }
                        c8531xH.Q = dh;
                        c8531xH.R = c7543tK2;
                        c8531xH.S = yq1;
                        c8531xH.T = sb;
                        c8531xH.U = it;
                        c8531xH.V = str3;
                        c8531xH.Y = 1;
                        obj = yq1.a(str3, 4, c8531xH);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        Iterator it6 = it;
                        sb3 = sb;
                        str = str3;
                        c7543tK3 = c7543tK2;
                        it3 = it6;
                        rk1 = (List) obj;
                        Iterator it42 = it3;
                        String str22 = str;
                        sb = sb3;
                        it = it42;
                        if (rk1 instanceof RK1) {
                        }
                        Iterable<VQ1> iterable2 = (List) rk1;
                        if (iterable2 == null) {
                        }
                        sb.append("\nSEARCH '" + str22 + "':\n");
                        while (r0.hasNext()) {
                        }
                        c7543tK2 = c7543tK3;
                        if (it.hasNext()) {
                            it2 = SK.l0(c7543tK2.l, 2).iterator();
                            sb2 = sb;
                            dh2 = dh;
                            if (!it2.hasNext()) {
                            }
                        }
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str4 = (String) c8531xH.T;
                    it2 = (Iterator) c8531xH.S;
                    sb2 = (StringBuilder) c8531xH.R;
                    dh2 = c8531xH.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th3) {
                        rk12 = new RK1(th3);
                    }
                    rk12 = (String) obj;
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str5 = (String) rk12;
                    AbstractC1815Rl1.k("\nPAGE ", str4, ":\n", sb2);
                    sb2.append(str5 != null ? AbstractC1564Pa2.p0(4000, str5) : "(khul nahi paaya)");
                    sb2.append('\n');
                    if (!it2.hasNext()) {
                        str4 = (String) it2.next();
                        C3031bI.a.k("read " + str4);
                        InterfaceC0959Jf0 interfaceC0959Jf0 = dh2.e;
                        if (interfaceC0959Jf0 != null) {
                            c8531xH.Q = dh2;
                            c8531xH.R = sb2;
                            c8531xH.S = it2;
                            c8531xH.T = str4;
                            c8531xH.U = null;
                            c8531xH.V = null;
                            c8531xH.Y = 2;
                            obj = interfaceC0959Jf0.j(str4, c8531xH);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            rk12 = (String) obj;
                            if (rk12 instanceof RK1) {
                            }
                            String str52 = (String) rk12;
                            AbstractC1815Rl1.k("\nPAGE ", str4, ":\n", sb2);
                            sb2.append(str52 != null ? AbstractC1564Pa2.p0(4000, str52) : "(khul nahi paaya)");
                            sb2.append('\n');
                            if (!it2.hasNext()) {
                                return sb2.toString();
                            }
                        } else {
                            str52 = null;
                            AbstractC1815Rl1.k("\nPAGE ", str4, ":\n", sb2);
                            sb2.append(str52 != null ? AbstractC1564Pa2.p0(4000, str52) : "(khul nahi paaya)");
                            sb2.append('\n');
                            if (!it2.hasNext()) {
                            }
                        }
                    }
                }
            }
        }
        c8531xH = new C8531xH(this, cs);
        Object obj2 = c8531xH.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8531xH.Y;
        if (i != 0) {
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:432:0x152a -> B:12:0x154a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x064a -> B:21:0x054c). Please report as a decompilation issue!!! */
    public final java.lang.Object n(defpackage.FI r66, java.lang.String r67, boolean r68, defpackage.CS r69) {
        /*
            Method dump skipped, instructions count: 6170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.DH.n(FI, java.lang.String, boolean, CS):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(11:5|6|7|(1:(2:10|11)(2:24|25))(2:26|(1:28)(3:29|30|(1:32)))|12|13|(1:15)|16|(1:18)(1:22)|19|20))|35|6|7|(0)(0)|12|13|(0)|16|(0)(0)|19|20) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0029, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        r8 = new defpackage.RK1(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, CS cs) {
        C9031zH c9031zH;
        int i;
        Object rk1;
        if (cs instanceof C9031zH) {
            c9031zH = (C9031zH) cs;
            int i2 = c9031zH.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9031zH.T = i2 - Integer.MIN_VALUE;
                Object obj = c9031zH.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9031zH.T;
                if (i != 0) {
                    LX2.c(obj);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = this.f;
                    if (interfaceC0959Jf0 == null) {
                        return "\n[SYSTEM] Termux is phone par use nahi ho sakta.\n";
                    }
                    C3031bI.a.k("run: ".concat(AbstractC1564Pa2.p0(60, str)));
                    c9031zH.Q = str;
                    c9031zH.T = 1;
                    obj = interfaceC0959Jf0.j(str, c9031zH);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c9031zH.Q;
                    LX2.c(obj);
                }
                rk1 = (String) obj;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                String str2 = (String) rk1;
                return AT0.i("\n[SHELL] ", str, "\n", str2 == null ? AbstractC1564Pa2.p0(3000, str2) : "(koi output nahi)", "\n");
            }
        }
        c9031zH = new C9031zH(this, cs);
        Object obj2 = c9031zH.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9031zH.T;
        if (i != 0) {
        }
        rk1 = (String) obj2;
        if (rk1 instanceof RK1) {
        }
        String str22 = (String) rk1;
        return AT0.i("\n[SHELL] ", str, "\n", str22 == null ? AbstractC1564Pa2.p0(3000, str22) : "(koi output nahi)", "\n");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00f2 -> B:11:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(C6510pB1 c6510pB1, InterfaceC1974Sz0 interfaceC1974Sz0, CS cs) {
        CH ch;
        DH dh;
        int i;
        C7562tO2 c7562tO2;
        CH ch2;
        DH dh2;
        int i2;
        C6510pB1 c6510pB12;
        InterfaceC1974Sz0 interfaceC1974Sz02;
        DH dh3;
        C6510pB1 c6510pB13;
        InterfaceC1974Sz0 interfaceC1974Sz03;
        C7562tO2 c7562tO22;
        int i3;
        String str;
        if (cs instanceof CH) {
            ch = (CH) cs;
            int i4 = ch.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ch.X = i4 - Integer.MIN_VALUE;
                dh = this;
                Object obj = ch.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ch.X;
                if (i != 0) {
                    LX2.c(obj);
                    c7562tO2 = new C7562tO2(23);
                    ch2 = ch;
                    dh2 = dh;
                    i2 = 0;
                    c6510pB12 = c6510pB1;
                    interfaceC1974Sz02 = interfaceC1974Sz0;
                    if (AbstractC5815mP0.d(dh2.a)) {
                    }
                } else if (i == 1) {
                    i3 = ch.U;
                    c7562tO22 = ch.T;
                    interfaceC1974Sz03 = ch.S;
                    c6510pB13 = ch.R;
                    dh3 = ch.Q;
                    LX2.c(obj);
                    C5865mb2 c5865mb2 = (C5865mb2) obj;
                    dh3.l = c5865mb2.d();
                    C3031bI.a.g();
                    str = c5865mb2.a;
                    if (!(str != null || AbstractC2396Xa2.p(str))) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = ch.U;
                    c7562tO22 = ch.T;
                    interfaceC1974Sz03 = ch.S;
                    c6510pB13 = ch.R;
                    dh3 = ch.Q;
                    LX2.c(obj);
                    ch2 = ch;
                    i2 = i5;
                    c7562tO2 = c7562tO22;
                    interfaceC1974Sz02 = interfaceC1974Sz03;
                    c6510pB12 = c6510pB13;
                    dh2 = dh3;
                    if (AbstractC5815mP0.d(dh2.a)) {
                        C9114zb2 c9114zb2 = dh2.b;
                        String str2 = (String) c6510pB12.O;
                        String str3 = (String) c6510pB12.P;
                        ch2.Q = dh2;
                        ch2.R = c6510pB12;
                        ch2.S = interfaceC1974Sz02;
                        ch2.T = c7562tO2;
                        ch2.U = i2;
                        ch2.X = 1;
                        c9114zb2.getClass();
                        DH dh4 = dh2;
                        int i6 = i2;
                        Object h = KX2.h(AbstractC7349sY.b, new C6615pb2(str2, str3, c9114zb2, interfaceC1974Sz02, c7562tO2, null), ch2);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6510pB13 = c6510pB12;
                        interfaceC1974Sz03 = interfaceC1974Sz02;
                        c7562tO22 = c7562tO2;
                        obj = h;
                        ch = ch2;
                        dh3 = dh4;
                        i3 = i6;
                        C5865mb2 c5865mb22 = (C5865mb2) obj;
                        dh3.l = c5865mb22.d();
                        C3031bI.a.g();
                        str = c5865mb22.a;
                        if (!(str != null || AbstractC2396Xa2.p(str))) {
                            return c5865mb22;
                        }
                        Long l = c5865mb22.f;
                        if (l == null || i3 >= 6 || !AbstractC5815mP0.d(dh3.a)) {
                            File file = W5.a;
                            W5.c("  CODE stream: gave up — ".concat(c5865mb22.d()));
                            return c5865mb22;
                        }
                        i5 = i3 + 1;
                        long longValue = l.longValue();
                        ch.Q = dh3;
                        ch.R = c6510pB13;
                        ch.S = interfaceC1974Sz03;
                        ch.T = c7562tO22;
                        ch.U = i5;
                        ch.X = 2;
                        if (dh3.e(longValue, ch) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ch2 = ch;
                        i2 = i5;
                        c7562tO2 = c7562tO22;
                        interfaceC1974Sz02 = interfaceC1974Sz03;
                        c6510pB12 = c6510pB13;
                        dh2 = dh3;
                        if (AbstractC5815mP0.d(dh2.a)) {
                            return null;
                        }
                    }
                }
            }
        }
        dh = this;
        ch = new CH(dh, cs);
        Object obj2 = ch.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ch.X;
        if (i != 0) {
        }
    }

    public final String q(FI fi, List list) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (BI.c((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String l = this.c.l(fi.a, str);
            if (l != null) {
                Set set = AbstractC8039vJ.a;
                ArrayList arrayList2 = new ArrayList();
                String str2 = "";
                if (l.length() == 0) {
                    arrayList2.add(new C7789uJ("empty", "file 0 characters ki hai - kuch likha hi nahi gaya", true));
                } else {
                    if (BI.b(str)) {
                        AbstractC8039vJ.a(l, "script", arrayList2);
                        AbstractC8039vJ.a(l, "style", arrayList2);
                        if (AbstractC1564Pa2.x(l, "<html", true) && !AbstractC1564Pa2.x(l, "</html>", true)) {
                            arrayList2.add(new C7789uJ("no-close-html", "</html> kahin nahi hai - file adhuri kati hui lagti hai", true));
                        }
                        if (AbstractC1564Pa2.x(l, "<body", true) && !AbstractC1564Pa2.x(l, "</body>", true)) {
                            arrayList2.add(new C7789uJ("no-close-body", "</body> kahin nahi hai - file adhuri kati hui lagti hai", true));
                        }
                    }
                    if (AbstractC8039vJ.b.contains(BI.a(str)) || BI.b(str)) {
                        int i = 0;
                        for (int i2 = 0; i2 < l.length(); i2++) {
                            if (l.charAt(i2) == '{') {
                                i++;
                            }
                        }
                        int i3 = 0;
                        for (int i4 = 0; i4 < l.length(); i4++) {
                            if (l.charAt(i4) == '}') {
                                i3++;
                            }
                        }
                        if (i != i3) {
                            arrayList2.add(new C7789uJ("brace-mismatch", i + " bar '{' khula aur " + i3 + " bar '}' band hua" + (i > i3 ? " - lagta hai file beech me kat gayi" : ""), false));
                        }
                    }
                    String obj2 = AbstractC1564Pa2.u0(l).toString();
                    C7789uJ c7789uJ = null;
                    if (obj2.length() != 0) {
                        if (!AbstractC8039vJ.a.contains(Character.valueOf(AbstractC1564Pa2.N(obj2)))) {
                            String j0 = AbstractC1564Pa2.j0(obj2, '\n', obj2);
                            int i5 = 0;
                            for (int i6 = 0; i6 < j0.length(); i6++) {
                                if (j0.charAt(i6) == '\"') {
                                    i5++;
                                }
                            }
                            int i7 = 0;
                            for (int i8 = 0; i8 < j0.length(); i8++) {
                                if (j0.charAt(i8) == '\'') {
                                    i7++;
                                }
                            }
                            c7789uJ = (i5 + i7) % 2 == 1 ? new C7789uJ("open-quote", "aakhri line pe quote khula reh gaya: ".concat(AbstractC1564Pa2.q0(60, j0)), true) : new C7789uJ("abrupt-end", "file adhuri lag rahi hai - aakhri line: ".concat(AbstractC1564Pa2.q0(60, j0)), false);
                        }
                    }
                    if (c7789uJ != null) {
                        arrayList2.add(c7789uJ);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    StringBuilder g = AbstractC8232w42.g("FILE CHECK (", str, "):\n");
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        C7789uJ c7789uJ2 = (C7789uJ) it2.next();
                        g.append("- [");
                        g.append(c7789uJ2.a);
                        g.append("] ");
                        g.append(c7789uJ2.b);
                        if (!c7789uJ2.c) {
                            g.append("  (pakka nahi - khud dekh lo)");
                        }
                        g.append('\n');
                    }
                    str2 = g.toString();
                }
                if (!AbstractC2396Xa2.p(str2)) {
                    sb.append(str);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append('\n');
                }
            }
        }
        return AbstractC4244g8.l(sb);
    }

    public final String r(String str) {
        Object rk1;
        try {
            rk1 = this.c.s(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        Map map = (Map) rk1;
        if (map == null || map.isEmpty()) {
            return "";
        }
        Iterator it = map.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((String) it.next()).length();
        }
        if (i > 24000) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            sb.append("--- ");
            sb.append(str2);
            sb.append(" (");
            sb.append(str3.length());
            sb.append(" chars) ---\n```");
            sb.append(BI.d(str2));
            sb.append('\n');
            sb.append(str3);
            sb.append("\n```\n\n");
        }
        return sb.toString();
    }
}
