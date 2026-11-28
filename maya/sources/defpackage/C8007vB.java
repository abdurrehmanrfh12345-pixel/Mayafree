package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: vB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8007vB extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public LY1 R;
    public int S;
    public final /* synthetic */ LY1 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ C2918aq1 W;
    public final /* synthetic */ C2918aq1 X;
    public final /* synthetic */ InterfaceC0259Cm0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8007vB(LY1 ly1, InterfaceC0543Ff0 interfaceC0543Ff0, C1569Pc c1569Pc, C2918aq1 c2918aq1, C2918aq1 c2918aq12, InterfaceC0259Cm0 interfaceC0259Cm0, CS cs) {
        super(2, cs);
        this.T = ly1;
        this.U = interfaceC0543Ff0;
        this.V = c1569Pc;
        this.W = c2918aq1;
        this.X = c2918aq12;
        this.Y = interfaceC0259Cm0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8007vB) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8007vB(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, SG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LY1 ly1;
        LY1 ly12;
        ArrayList arrayList;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C2918aq1 c2918aq1;
        SG1 sg1;
        Set set;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C2918aq1 c2918aq12;
        C2918aq1 c2918aq13;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        C2918aq1 c2918aq14;
        Iterator it;
        SG1 sg12;
        Set set2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0543Ff0 interfaceC0543Ff04 = this.U;
        C2918aq1 c2918aq15 = this.X;
        try {
            if (i == 0) {
                LX2.c(obj);
                ly1 = this.T;
                if (ly1 == null) {
                    return c0589Fq2;
                }
                C2918aq1 c2918aq16 = this.W;
                long h = c2918aq16.h();
                long j = ly1.a;
                if (j == h || ly1.d.size() < 2) {
                    return c0589Fq2;
                }
                c2918aq16.i(j);
                c2918aq15.i(j);
                interfaceC0543Ff04.l(Boolean.TRUE);
                Float f = new Float(0.0f);
                this.R = ly1;
                this.S = 1;
                if (this.V.e(this, f) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        LX2.c(obj);
                        interfaceC0543Ff0 = interfaceC0543Ff04;
                        c2918aq13 = c2918aq15;
                        c2918aq13.i(-1L);
                        interfaceC0543Ff0.l(Boolean.FALSE);
                        return c0589Fq2;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC0543Ff02 = interfaceC0543Ff04;
                        c2918aq12 = c2918aq15;
                        c2918aq12.i(-1L);
                        interfaceC0543Ff02.l(Boolean.FALSE);
                        throw th;
                    }
                }
                ly1 = this.R;
                LX2.c(obj);
            }
            C7757uB c7757uB = new C7757uB(this.V, ly12, SK.k0(arrayList, new IT(20)), sg1, set, this.Y, null);
            this.R = null;
            this.S = 2;
            if (AbstractC5815mP0.c(c7757uB, this) == enumC7579tT) {
                return enumC7579tT;
            }
            c2918aq13 = c2918aq1;
            c2918aq13.i(-1L);
            interfaceC0543Ff0.l(Boolean.FALSE);
            return c0589Fq2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0543Ff02 = interfaceC0543Ff0;
            c2918aq12 = c2918aq1;
            c2918aq12.i(-1L);
            interfaceC0543Ff02.l(Boolean.FALSE);
            throw th;
        }
        ly12 = ly1;
        List list = ly12.g;
        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Integer(((Number) it2.next()).intValue() / 16));
        }
        Set t0 = SK.t0(arrayList2);
        ?? obj2 = new Object();
        obj2.N = -1;
        int i2 = ly12.c.c;
        arrayList = new ArrayList();
        arrayList.add(new YT(0L, EnumC3097bY1.a0, ((BU2.l(i2, 0, 1000) / 1000.0f) * 0.65f) + 0.35f));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = TK.m(EnumC3097bY1.b0, EnumC3097bY1.c0).iterator();
        SG1 sg13 = obj2;
        while (it3.hasNext()) {
            EnumC3097bY1 enumC3097bY1 = (EnumC3097bY1) it3.next();
            Iterator it4 = SK.k0(ly12.j, new IT(19)).iterator();
            long j2 = Long.MIN_VALUE;
            YT yt = null;
            SG1 sg14 = sg13;
            while (it4.hasNext()) {
                C0518Ez c0518Ez = (C0518Ez) it4.next();
                Iterator it5 = it4;
                EnumC3097bY1 enumC3097bY12 = c0518Ez.b == 3 ? EnumC3097bY1.c0 : EnumC3097bY1.b0;
                if (enumC3097bY12 == enumC3097bY1) {
                    it = it3;
                    long j3 = c0518Ez.a;
                    interfaceC0543Ff03 = interfaceC0543Ff04;
                    c2918aq14 = c2918aq15;
                    long j4 = c0518Ez.c;
                    sg12 = sg14;
                    set2 = t0;
                    float k = BU2.k((float) Math.sqrt(BU2.f(j4, 0L) / 9000.0d), 0.12f, 1.0f) * (enumC3097bY12 == EnumC3097bY1.c0 ? 0.8f : 1.0f);
                    if (yt == null || j3 - j2 >= 40) {
                        if (yt != null) {
                            arrayList3.add(yt);
                        }
                        yt = new YT(j3, enumC3097bY12, k);
                        t0 = set2;
                        j2 = j3;
                    } else if (k > yt.c) {
                        t0 = set2;
                        yt = new YT(yt.a, enumC3097bY12, k);
                    }
                    it4 = it5;
                    it3 = it;
                    interfaceC0543Ff04 = interfaceC0543Ff03;
                    c2918aq15 = c2918aq14;
                    sg14 = sg12;
                } else {
                    interfaceC0543Ff03 = interfaceC0543Ff04;
                    c2918aq14 = c2918aq15;
                    it = it3;
                    sg12 = sg14;
                    set2 = t0;
                }
                t0 = set2;
                it4 = it5;
                it3 = it;
                interfaceC0543Ff04 = interfaceC0543Ff03;
                c2918aq15 = c2918aq14;
                sg14 = sg12;
            }
            InterfaceC0543Ff0 interfaceC0543Ff05 = interfaceC0543Ff04;
            C2918aq1 c2918aq17 = c2918aq15;
            Iterator it6 = it3;
            SG1 sg15 = sg14;
            Set set3 = t0;
            if (yt != null) {
                arrayList3.add(yt);
            }
            t0 = set3;
            it3 = it6;
            interfaceC0543Ff04 = interfaceC0543Ff05;
            c2918aq15 = c2918aq17;
            sg13 = sg15;
        }
        interfaceC0543Ff0 = interfaceC0543Ff04;
        c2918aq1 = c2918aq15;
        sg1 = sg13;
        set = t0;
        YK.w(SK.l0(SK.k0(arrayList3, new IT(21)), 40), arrayList);
        List list2 = ly12.f;
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            int intValue = ((Number) list2.get(i3)).intValue();
            if (((Integer) SK.N(i3, ly12.g)) != null) {
                arrayList.add(new YT(r8.intValue(), intValue != 18 ? intValue != 19 ? EnumC3097bY1.d0 : EnumC3097bY1.f0 : EnumC3097bY1.e0));
            }
        }
    }
}
