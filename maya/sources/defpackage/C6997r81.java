package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: r81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6997r81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4686ht2 R;
    public List S;
    public List T;
    public ArrayList U;
    public G81 V;
    public Iterator W;
    public long X;
    public long Y;
    public boolean Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ G81 d0;
    public final /* synthetic */ byte[] e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ String g0;
    public final /* synthetic */ InterfaceC1063Kf0 h0;
    public final /* synthetic */ String i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6997r81(String str, G81 g81, byte[] bArr, String str2, String str3, InterfaceC1063Kf0 interfaceC1063Kf0, String str4, CS cs) {
        super(2, cs);
        this.c0 = str;
        this.d0 = g81;
        this.e0 = bArr;
        this.f0 = str2;
        this.g0 = str3;
        this.h0 = interfaceC1063Kf0;
        this.i0 = str4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6997r81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6997r81 c6997r81 = new C6997r81(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, cs);
        c6997r81.b0 = obj;
        return c6997r81;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x08f7  */
    /* JADX WARN: Type inference failed for: r5v94, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v23, types: [H30] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0615 -> B:91:0x061e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        List list;
        Object obj2;
        Long l;
        EnumC7579tT enumC7579tT;
        List list2;
        String str;
        Iterable iterable;
        char c;
        boolean z;
        List list3;
        Object obj3;
        boolean z2;
        long j;
        List list4;
        C4686ht2 c4686ht2;
        boolean j2;
        C4686ht2 c4686ht22;
        ArrayList arrayList;
        long j3;
        G81 g81;
        ArrayList arrayList2;
        boolean z3;
        long j4;
        List list5;
        String str2;
        Iterator it;
        C4686ht2 c4686ht23;
        Object obj4;
        int i;
        Object rk1;
        String str3;
        ArrayList arrayList3;
        long j5;
        C4686ht2 c4686ht24;
        String str4;
        boolean z4;
        Object e;
        String str5;
        long j6;
        C4686ht2 c4686ht25;
        ArrayList arrayList4;
        List list6;
        String str6;
        ?? r8;
        boolean z5;
        long j7;
        ArrayList arrayList5;
        C4686ht2 c4686ht26;
        String str7;
        long j8;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i2 = this.a0;
        if (i2 == 0) {
            LX2.c(obj);
            String obj5 = AbstractC1564Pa2.s0(this.c0).toString();
            if (obj5.length() < 40) {
                return new C5748m81("no readable text");
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i3 = ((Boolean) this.d0.j.a()).booleanValue() ? 200 : 2;
            G81 g812 = this.d0;
            synchronized (g812.e) {
                list = g812.h().b;
            }
            String str8 = this.f0;
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (AbstractC2396Xa2.o(((C4686ht2) obj2).b, str8)) {
                    break;
                }
            }
            C4686ht2 c4686ht27 = (C4686ht2) obj2;
            if (c4686ht27 == null && list.size() >= i3) {
                return new C5748m81(AbstractC5894mj.i("document limit reached (", i3, ")"));
            }
            Iterator it3 = list.iterator();
            if (it3.hasNext()) {
                l = new Long(((C4686ht2) it3.next()).a);
                while (it3.hasNext()) {
                    Long l2 = new Long(((C4686ht2) it3.next()).a);
                    if (l.compareTo(l2) < 0) {
                        l = l2;
                    }
                }
            } else {
                l = null;
            }
            long max = Math.max(currentTimeMillis, (l != null ? l.longValue() : 0L) + 1);
            String str9 = "";
            if (this.e0 != null) {
                this.d0.c.mkdirs();
                String p0 = AbstractC1564Pa2.p0(5, AbstractC1564Pa2.j0(this.f0, '.', "bin"));
                StringBuilder sb = new StringBuilder();
                int length = p0.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char charAt = p0.charAt(i4);
                    if (Character.isLetterOrDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.length() == 0) {
                    sb2 = "bin";
                }
                File file = new File(this.d0.c, max + "." + sb2);
                byte[] bArr = this.e0;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.flush();
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (Throwable unused) {
                        }
                        PZ2.s(fileOutputStream, null);
                        rk1 = Boolean.TRUE;
                    } finally {
                    }
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj6 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj6;
                }
                if (!((Boolean) rk1).booleanValue()) {
                    return new C5748m81("could not save the file");
                }
                str9 = file.getName();
            }
            C6534pH1 c6534pH1 = NY.a;
            String g = AbstractC1815Rl1.g("[", AbstractC1564Pa2.p0(80, this.f0), "] ");
            String obj7 = AbstractC1564Pa2.s0(Pattern.compile("\\n{3,}").matcher(AbstractC1815Rl1.l("[ \\t]+", AbstractC2396Xa2.s(NY.b(obj5), "\r", "", false), " ")).replaceAll("\n\n")).toString();
            if (obj7.length() == 0) {
                iterable = H30.N;
                str = str9;
                list2 = list;
                enumC7579tT = enumC7579tT2;
            } else {
                ArrayList arrayList6 = new ArrayList();
                StringBuilder sb3 = new StringBuilder();
                ArrayList arrayList7 = new ArrayList();
                enumC7579tT = enumC7579tT2;
                list2 = list;
                Iterator it4 = new C6534pH1("\\n\\s*\\n").h(0, obj7).iterator();
                while (it4.hasNext()) {
                    String obj8 = AbstractC1564Pa2.s0((String) it4.next()).toString();
                    if (obj8.length() != 0) {
                        Iterator it5 = it4;
                        if (obj8.length() <= 600) {
                            arrayList7.add(obj8);
                        } else {
                            Iterator it6 = new C6534pH1("(?<=[.!?।])\\s+|\\n").h(0, obj8).iterator();
                            while (it6.hasNext()) {
                                String obj9 = AbstractC1564Pa2.s0((String) it6.next()).toString();
                                if (obj9.length() != 0) {
                                    Iterator it7 = it6;
                                    if (obj9.length() <= 600) {
                                        arrayList7.add(obj9);
                                        it6 = it7;
                                    } else {
                                        for (int i5 = 600; obj9.length() > i5; i5 = 600) {
                                            String str10 = str9;
                                            int P = AbstractC1564Pa2.P(obj9, ' ', i5, 4);
                                            Integer valueOf = Integer.valueOf(P);
                                            if (P <= 200) {
                                                valueOf = null;
                                            }
                                            int intValue = valueOf != null ? valueOf.intValue() : 600;
                                            arrayList7.add(AbstractC1564Pa2.s0(obj9.substring(0, intValue)).toString());
                                            obj9 = AbstractC1564Pa2.s0(obj9.substring(intValue)).toString();
                                            str9 = str10;
                                        }
                                        String str11 = str9;
                                        if (obj9.length() > 0) {
                                            arrayList7.add(obj9);
                                        }
                                        it6 = it7;
                                        str9 = str11;
                                    }
                                }
                            }
                        }
                        it4 = it5;
                    }
                }
                str = str9;
                Iterator it8 = arrayList7.iterator();
                while (it8.hasNext()) {
                    String str12 = (String) it8.next();
                    if (sb3.length() > 0 && str12.length() + sb3.length() + 1 > 600) {
                        NY.a(g, sb3, arrayList6);
                    }
                    if (sb3.length() > 0) {
                        c = 0;
                        sb3.append(AbstractC2396Xa2.u(str12, "\n", false) ? "" : " ");
                    } else {
                        c = 0;
                    }
                    char[] cArr = new char[1];
                    cArr[c] = '\n';
                    sb3.append(AbstractC1564Pa2.t0(str12, cArr));
                    if (sb3.length() >= 500) {
                        NY.a(g, sb3, arrayList6);
                    }
                }
                NY.a(g, sb3, arrayList6);
                if (arrayList6.size() >= 2) {
                    String X = AbstractC1564Pa2.X(g, (String) SK.S(arrayList6));
                    String X2 = AbstractC1564Pa2.X(g, (String) AbstractC6454oy.d(arrayList6, 2));
                    if (X.length() < 200 && X.length() + X2.length() + 1 <= 600) {
                        arrayList6.set(arrayList6.size() - 2, AbstractC2628Zg2.l(g, X2, " ", X));
                        arrayList6.remove(arrayList6.size() - 1);
                    }
                }
                iterable = arrayList6;
            }
            ArrayList arrayList8 = new ArrayList(UK.t(iterable, 10));
            int i6 = 0;
            for (Object obj10 : iterable) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    TK.s();
                    throw null;
                }
                C6534pH1 c6534pH12 = NY.a;
                arrayList8.add(new C4435gt2(i6, -((1000 * max) + i6 + 1), max, (String) obj10));
                i6 = i7;
            }
            C6534pH1 c6534pH13 = AbstractC3514dD1.a;
            String str13 = this.f0;
            String str14 = this.g0;
            C6534pH1 c6534pH14 = AbstractC3514dD1.l;
            if (!c6534pH14.a(str13) && !c6534pH14.a(str14)) {
                List<String> d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(obj5, "\r", "", false), new char[]{'\n'}, 0, 6);
                ArrayList arrayList9 = new ArrayList();
                for (String str15 : d0) {
                    C6534pH1 c6534pH15 = AbstractC3514dD1.a;
                    EnumC3263cD1 f = AbstractC3514dD1.f(AbstractC1564Pa2.s0(str15).toString());
                    if (f != null) {
                        arrayList9.add(f);
                    }
                }
                Set t0 = SK.t0(arrayList9);
                Set h = AbstractC7835uU1.h(EnumC3263cD1.P, EnumC3263cD1.Q, EnumC3263cD1.R);
                Set set = t0;
                if ((set instanceof Collection) && set.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it9 = set.iterator();
                    i = 0;
                    while (it9.hasNext()) {
                        if (h.contains((EnumC3263cD1) it9.next()) && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i < 2) {
                    z = false;
                    if (z) {
                        list3 = H30.N;
                    } else {
                        C6534pH1 c6534pH16 = AbstractC3514dD1.a;
                        list3 = AbstractC3514dD1.d(obj5, currentTimeMillis, ZoneId.systemDefault());
                    }
                    ArrayList arrayList10 = new ArrayList();
                    G81 g813 = this.d0;
                    obj3 = g813.e;
                    String str16 = this.f0;
                    String str17 = this.i0;
                    String str18 = this.g0;
                    synchronized (obj3) {
                        z2 = z;
                        try {
                            C5186jt2 h2 = g813.h();
                            if (c4686ht27 != null) {
                                j = max;
                                h2 = G81.a(g813, h2, c4686ht27.a);
                            } else {
                                j = max;
                            }
                            UC1 uc1 = h2.a;
                            Iterator it10 = list3.iterator();
                            while (it10.hasNext()) {
                                List list7 = list3;
                                C3013bD1 c3013bD1 = (C3013bD1) it10.next();
                                List list8 = ZC1.a;
                                Iterator it11 = it10;
                                C4686ht2 c4686ht28 = c4686ht27;
                                PT2 d = ZC1.d(uc1, c3013bD1.a, c3013bD1.b, "document", str16, currentTimeMillis, false);
                                if (d instanceof YC1) {
                                    uc1 = ((YC1) d).b;
                                    if (((YC1) d).c) {
                                        arrayList10.add(c3013bD1.a);
                                    }
                                }
                                it10 = it11;
                                list3 = list7;
                                c4686ht27 = c4686ht28;
                            }
                            list4 = list3;
                            c4686ht2 = c4686ht27;
                            j2 = g813.j(C5186jt2.a(h2, uc1, SK.e0(new C4686ht2(j, str16, str17, str, currentTimeMillis, obj5.length(), AbstractC1564Pa2.p0(60, str18), arrayList10.size()), h2.b), SK.d0(arrayList8, h2.c), null, null, 56));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (!j2) {
                        if (str.length() > 0) {
                            new File(this.d0.c, str).delete();
                        }
                        return new C5748m81("could not save the memory file");
                    }
                    if (c4686ht2 != null) {
                        Iterator it12 = list2.iterator();
                        while (true) {
                            if (!it12.hasNext()) {
                                c4686ht22 = c4686ht2;
                                obj4 = null;
                                break;
                            }
                            obj4 = it12.next();
                            c4686ht22 = c4686ht2;
                            if (((C4686ht2) obj4).a == c4686ht22.a) {
                                break;
                            }
                            c4686ht2 = c4686ht22;
                        }
                        C4686ht2 c4686ht29 = (C4686ht2) obj4;
                        if (c4686ht29 != null) {
                            G81 g814 = this.d0;
                            if (c4686ht29.d.length() > 0) {
                                new File(g814.c, c4686ht29.d).delete();
                            }
                        }
                    } else {
                        c4686ht22 = c4686ht2;
                    }
                    G81 g815 = this.d0;
                    Iterator it13 = arrayList8.iterator();
                    arrayList = arrayList8;
                    j3 = currentTimeMillis;
                    g81 = g815;
                    arrayList2 = arrayList10;
                    z3 = z2;
                    j4 = j;
                    list5 = list4;
                    str2 = obj5;
                    C4686ht2 c4686ht210 = c4686ht22;
                    it = it13;
                    c4686ht23 = c4686ht210;
                    if (it.hasNext()) {
                    }
                }
            }
            z = true;
            if (z) {
            }
            ArrayList arrayList102 = new ArrayList();
            G81 g8132 = this.d0;
            obj3 = g8132.e;
            String str162 = this.f0;
            String str172 = this.i0;
            String str182 = this.g0;
            synchronized (obj3) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3 = this.Z;
                j6 = this.X;
                ArrayList arrayList11 = this.U;
                list6 = this.T;
                ?? r5 = this.S;
                c4686ht25 = this.R;
                str5 = (String) this.b0;
                LX2.c(obj);
                arrayList2 = arrayList11;
                e = obj;
                arrayList4 = r5;
                str6 = (String) e;
                boolean z6 = str6 == null;
                C6534pH1 c6534pH17 = AbstractC3514dD1.a;
                if (str6 != null || AbstractC2396Xa2.p(str6)) {
                    r8 = H30.N;
                } else {
                    r8 = new ArrayList();
                    Iterator it14 = AbstractC1564Pa2.S(str6).iterator();
                    while (it14.hasNext()) {
                        C3577dT0 b = C6534pH1.b(AbstractC3514dD1.t, (String) it14.next());
                        if (b != null) {
                            String lowerCase = ((String) ((C3076bT0) b.a()).get(1)).toLowerCase(Locale.ROOT);
                            String obj11 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) b.a()).get(2)).toString(), '\"', '\'')).toString();
                            if (ZC1.b.contains(lowerCase) && !ZC1.c.contains(lowerCase) && obj11.length() != 0 && !obj11.equalsIgnoreCase("none") && !obj11.equalsIgnoreCase("unknown") && !obj11.equals("-")) {
                                if (!r8.isEmpty()) {
                                    Iterator it15 = r8.iterator();
                                    while (it15.hasNext()) {
                                        if (TX2.b(((C3013bD1) it15.next()).a, lowerCase)) {
                                            break;
                                        }
                                    }
                                }
                                r8.add(new C3013bD1(lowerCase, AbstractC1564Pa2.p0(600, obj11)));
                            }
                        }
                    }
                }
                if (!r8.isEmpty()) {
                    z5 = z3;
                    j7 = j6;
                    arrayList5 = arrayList4;
                    c4686ht26 = c4686ht25;
                    str7 = str5;
                } else {
                    G81 g816 = this.d0;
                    Object obj12 = g816.e;
                    String str19 = this.f0;
                    synchronized (obj12) {
                        try {
                            C5186jt2 h3 = g816.h();
                            UC1 uc12 = h3.a;
                            ArrayList arrayList12 = arrayList4;
                            for (C3013bD1 c3013bD12 : r8) {
                                boolean z7 = z3;
                                ArrayList arrayList13 = arrayList12;
                                C4686ht2 c4686ht211 = c4686ht25;
                                if (((VC1) uc12.a.get(c3013bD12.a)) != null && TX2.b(((VC1) uc12.a.get(c3013bD12.a)).d, str19)) {
                                    arrayList12 = arrayList13;
                                    z3 = z7;
                                    c4686ht25 = c4686ht211;
                                }
                                List list9 = ZC1.a;
                                PT2 d2 = ZC1.d(uc12, c3013bD12.a, c3013bD12.b, "document", str19, System.currentTimeMillis(), false);
                                if ((d2 instanceof YC1) && ((YC1) d2).c) {
                                    uc12 = ((YC1) d2).b;
                                    arrayList2.add(c3013bD12.a);
                                }
                                arrayList12 = arrayList13;
                                z3 = z7;
                                c4686ht25 = c4686ht211;
                            }
                            z5 = z3;
                            arrayList5 = arrayList12;
                            c4686ht26 = c4686ht25;
                            List<C4686ht2> list10 = h3.b;
                            ArrayList arrayList14 = new ArrayList(UK.t(list10, 10));
                            for (C4686ht2 c4686ht212 : list10) {
                                String str20 = str5;
                                if (c4686ht212.a == j6) {
                                    j8 = j6;
                                    c4686ht212 = C4686ht2.a(c4686ht212, null, arrayList2.size(), 127);
                                } else {
                                    j8 = j6;
                                }
                                arrayList14.add(c4686ht212);
                                str5 = str20;
                                j6 = j8;
                            }
                            j7 = j6;
                            str7 = str5;
                            if (!g816.j(C5186jt2.a(h3, uc12, arrayList14, null, null, null, 60))) {
                                ArrayList arrayList15 = new ArrayList(UK.t(list6, 10));
                                Iterator it16 = list6.iterator();
                                while (it16.hasNext()) {
                                    arrayList15.add(((C3013bD1) it16.next()).a);
                                }
                                arrayList2.retainAll(SK.t0(arrayList15));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                z4 = z6;
                str4 = str7;
                arrayList3 = arrayList5;
                z3 = z5;
                c4686ht24 = c4686ht26;
                j5 = j7;
                if (c4686ht24 != null) {
                    this.d0.k();
                }
                File file2 = W5.a;
                int length2 = str4.length();
                int size = arrayList3.size();
                int size2 = arrayList2.size();
                StringBuilder p = AbstractC5894mj.p(length2, size, "[memory] doc kept chars=", " pieces=", " fields=");
                p.append(size2);
                p.append(" model=");
                p.append(z4);
                p.append(" owner=");
                p.append(z3);
                W5.c(p.toString());
                return new C5498l81(new C6248o81(j5, this.f0, arrayList3.size(), SK.E(arrayList2), z4));
            }
            z3 = this.Z;
            long j9 = this.Y;
            long j10 = this.X;
            Iterator it17 = this.W;
            G81 g817 = this.V;
            ArrayList arrayList16 = this.U;
            List list11 = this.T;
            ?? r82 = this.S;
            C4686ht2 c4686ht213 = this.R;
            String str21 = (String) this.b0;
            LX2.c(obj);
            long j11 = j10;
            list5 = list11;
            str2 = str21;
            j4 = j9;
            EnumC7579tT enumC7579tT3 = enumC7579tT2;
            it = it17;
            c4686ht23 = c4686ht213;
            arrayList2 = arrayList16;
            g81 = g817;
            arrayList = r82;
            enumC7579tT = enumC7579tT3;
            j3 = j11;
            if (it.hasNext()) {
                C4435gt2 c4435gt2 = (C4435gt2) it.next();
                C7680ts0 c7680ts0 = g81.k;
                long j12 = c4435gt2.a;
                String str22 = c4435gt2.d;
                T71 t71 = T71.DOC;
                this.b0 = str2;
                this.R = c4686ht23;
                this.S = arrayList;
                this.T = list5;
                this.U = arrayList2;
                this.V = g81;
                this.W = it;
                this.X = j3;
                this.Y = j4;
                this.Z = z3;
                this.a0 = 1;
                String str23 = str2;
                long j13 = j4;
                C4686ht2 c4686ht214 = c4686ht23;
                ArrayList arrayList17 = arrayList;
                G81 g818 = g81;
                j11 = j3;
                Iterator it18 = it;
                Object p2 = c7680ts0.p(j12, str22, t71, j3, this);
                enumC7579tT3 = enumC7579tT;
                if (p2 == enumC7579tT3) {
                    return enumC7579tT3;
                }
                c4686ht23 = c4686ht214;
                arrayList = arrayList17;
                it = it18;
                g81 = g818;
                str2 = str23;
                j4 = j13;
                enumC7579tT = enumC7579tT3;
                j3 = j11;
                if (it.hasNext()) {
                    String str24 = str2;
                    long j14 = j4;
                    EnumC7579tT enumC7579tT4 = enumC7579tT;
                    C4686ht2 c4686ht215 = c4686ht23;
                    ArrayList arrayList18 = arrayList;
                    if (this.h0 != null && z3 && ((Boolean) this.d0.j.a()).booleanValue()) {
                        C6909qm2 c6909qm2 = C6909qm2.a;
                        C6534pH1 c6534pH18 = AbstractC3514dD1.a;
                        List list12 = ZC1.a;
                        ArrayList arrayList19 = new ArrayList(UK.t(list12, 10));
                        Iterator it19 = list12.iterator();
                        while (it19.hasNext()) {
                            arrayList19.add((String) ((C1727Qp1) it19.next()).N);
                        }
                        ArrayList arrayList20 = new ArrayList();
                        Iterator it20 = arrayList19.iterator();
                        while (it20.hasNext()) {
                            Object next = it20.next();
                            if (!ZC1.c.contains((String) next)) {
                                arrayList20.add(next);
                            }
                        }
                        str3 = C6909qm2.c("memoryDocFields", new C1727Qp1("keys", SK.R(arrayList20, ", ", null, null, null, 62)));
                    } else {
                        str3 = null;
                    }
                    InterfaceC1063Kf0 interfaceC1063Kf0 = this.h0;
                    if (interfaceC1063Kf0 == null || str3 == null) {
                        arrayList3 = arrayList18;
                        j5 = j14;
                        c4686ht24 = c4686ht215;
                        str4 = str24;
                        z4 = false;
                        if (c4686ht24 != null) {
                        }
                        File file22 = W5.a;
                        int length22 = str4.length();
                        int size3 = arrayList3.size();
                        int size22 = arrayList2.size();
                        StringBuilder p3 = AbstractC5894mj.p(length22, size3, "[memory] doc kept chars=", " pieces=", " fields=");
                        p3.append(size22);
                        p3.append(" model=");
                        p3.append(z4);
                        p3.append(" owner=");
                        p3.append(z3);
                        W5.c(p3.toString());
                        return new C5498l81(new C6248o81(j5, this.f0, arrayList3.size(), SK.E(arrayList2), z4));
                    }
                    C6748q81 c6748q81 = new C6748q81(interfaceC1063Kf0, str3, this.f0, str24, null);
                    this.b0 = str24;
                    this.R = c4686ht215;
                    this.S = arrayList18;
                    this.T = list5;
                    this.U = arrayList2;
                    this.V = null;
                    this.W = null;
                    this.X = j14;
                    this.Z = z3;
                    this.a0 = 2;
                    e = AbstractC6067nP2.e(25000L, c6748q81, this);
                    if (e == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                    str5 = str24;
                    j6 = j14;
                    c4686ht25 = c4686ht215;
                    arrayList4 = arrayList18;
                    list6 = list5;
                    str6 = (String) e;
                    if (str6 == null) {
                    }
                    C6534pH1 c6534pH172 = AbstractC3514dD1.a;
                    if (str6 != null) {
                    }
                    r8 = H30.N;
                    if (!r8.isEmpty()) {
                    }
                    z4 = z6;
                    str4 = str7;
                    arrayList3 = arrayList5;
                    z3 = z5;
                    c4686ht24 = c4686ht26;
                    j5 = j7;
                    if (c4686ht24 != null) {
                    }
                    File file222 = W5.a;
                    int length222 = str4.length();
                    int size32 = arrayList3.size();
                    int size222 = arrayList2.size();
                    StringBuilder p32 = AbstractC5894mj.p(length222, size32, "[memory] doc kept chars=", " pieces=", " fields=");
                    p32.append(size222);
                    p32.append(" model=");
                    p32.append(z4);
                    p32.append(" owner=");
                    p32.append(z3);
                    W5.c(p32.toString());
                    return new C5498l81(new C6248o81(j5, this.f0, arrayList3.size(), SK.E(arrayList2), z4));
                }
            }
        }
    }
}
