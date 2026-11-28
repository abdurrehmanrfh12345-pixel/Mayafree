package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: xk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8649xk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8895yj1 R;
    public List S;
    public C0248Cj1 T;
    public String U;
    public Iterator V;
    public int W;
    public int X;
    public int Y;
    public final /* synthetic */ C0460Ek1 Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ int b0 = 20;
    public final /* synthetic */ InterfaceC0439Ef0 c0;
    public final /* synthetic */ long d0;
    public final /* synthetic */ InterfaceC0439Ef0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8649xk1(C0460Ek1 c0460Ek1, ArrayList arrayList, XX1 xx1, long j, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.Z = c0460Ek1;
        this.a0 = arrayList;
        this.c0 = xx1;
        this.d0 = j;
        this.e0 = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8649xk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8649xk1(this.Z, (ArrayList) this.a0, (XX1) this.c0, this.d0, this.e0, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01f3  */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x01ea -> B:6:0x01ed). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8895yj1 c8895yj1;
        int size;
        Object h;
        ArrayList arrayList;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        C8895yj1 c8895yj12;
        C2747a92 c2747a92;
        C8895yj1 c8895yj13;
        C0248Cj1 c0248Cj1;
        Iterator it;
        String str;
        int i;
        int i2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.Y;
        InterfaceC0439Ef0 interfaceC0439Ef02 = this.c0;
        int i4 = this.b0;
        C0460Ek1 c0460Ek1 = this.Z;
        if (i3 == 0) {
            LX2.c(obj);
            InterfaceC0040Aj1 c = c0460Ek1.a.c();
            c8895yj1 = c instanceof C8895yj1 ? (C8895yj1) c : null;
            if (c8895yj1 == null) {
                return new C6650pk1(0, 0, 0, "no voice pack");
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = this.a0.iterator();
            while (it2.hasNext()) {
                InterfaceC4000f92 c2 = AbstractC4251g92.c((W82) it2.next(), new C7149rk1(c0460Ek1, 2));
                C3749e92 c3749e92 = c2 instanceof C3749e92 ? (C3749e92) c2 : null;
                if (c3749e92 != null) {
                    linkedHashSet.addAll(AbstractC4251g92.i(c3749e92.a));
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : linkedHashSet) {
                if (c0460Ek1.e.j((String) obj2, c8895yj1.a) == null) {
                    arrayList4.add(obj2);
                }
            }
            size = linkedHashSet.size() - arrayList4.size();
            if (arrayList4.isEmpty()) {
                return new C6650pk1(0, size, 0, "all made");
            }
            if (i4 <= 0 || !((Boolean) interfaceC0439Ef02.a()).booleanValue()) {
                return new C6650pk1(0, size, arrayList4.size(), "not now");
            }
            String j = c0460Ek1.j();
            if (j != null) {
                return new C6650pk1(0, size, arrayList4.size(), j);
            }
            this.R = c8895yj1;
            this.S = arrayList4;
            this.W = size;
            this.Y = 1;
            C8583xU c8583xU = c0460Ek1.a;
            c8583xU.getClass();
            h = KX2.h(AbstractC7349sY.b, new C1327Mt1(c8583xU, 1500L, null), this);
            arrayList = arrayList4;
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.X;
                i = this.W;
                it = this.V;
                str = this.U;
                c0248Cj1 = this.T;
                ?? r11 = this.S;
                c8895yj13 = this.R;
                LX2.c(obj);
                Object e = obj;
                interfaceC0439Ef0 = interfaceC0439Ef02;
                ArrayList arrayList5 = r11;
                AbstractC4247g82 abstractC4247g82 = (AbstractC4247g82) e;
                if (abstractC4247g82 instanceof C3495d82) {
                    C3996f82 c3996f82 = abstractC4247g82 instanceof C3996f82 ? (C3996f82) abstractC4247g82 : null;
                    if (c3996f82 == null || (str2 = c3996f82.a) == null) {
                        str2 = "late";
                    }
                    str = str2;
                    arrayList3 = arrayList5;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c0460Ek1.j;
                    StringBuilder p = AbstractC5894mj.p(i2, arrayList3.size(), "TTS hunter-ondevice premade ", " of ", " sentences (");
                    p.append(i);
                    p.append(" already made, ");
                    p.append(str);
                    p.append(")");
                    interfaceC0543Ff0.l(p.toString());
                    return new C6650pk1(i2, i, arrayList3.size() - i2, str);
                }
                i2++;
                arrayList2 = arrayList5;
                arrayList3 = arrayList2;
                if (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
                        C8399wk1 c8399wk1 = new C8399wk1(this.Z, str3, c0248Cj1, c8895yj13, this.e0, null);
                        this.R = c8895yj13;
                        this.S = arrayList2;
                        this.T = c0248Cj1;
                        this.U = str;
                        this.V = it;
                        this.W = i;
                        this.X = i2;
                        this.Y = 2;
                        e = AbstractC6067nP2.e(30000L, c8399wk1, this);
                        arrayList5 = arrayList2;
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        AbstractC4247g82 abstractC4247g822 = (AbstractC4247g82) e;
                        if (abstractC4247g822 instanceof C3495d82) {
                        }
                    } else {
                        str = "not quiet";
                        arrayList3 = arrayList2;
                    }
                }
                InterfaceC0543Ff0 interfaceC0543Ff02 = c0460Ek1.j;
                StringBuilder p2 = AbstractC5894mj.p(i2, arrayList3.size(), "TTS hunter-ondevice premade ", " of ", " sentences (");
                p2.append(i);
                p2.append(" already made, ");
                p2.append(str);
                p2.append(")");
                interfaceC0543Ff02.l(p2.toString());
                return new C6650pk1(i2, i, arrayList3.size() - i2, str);
            }
            size = this.W;
            ?? r3 = this.S;
            c8895yj1 = this.R;
            LX2.c(obj);
            arrayList = r3;
            h = obj;
        }
        InterfaceC0352Dj1 interfaceC0352Dj1 = (InterfaceC0352Dj1) h;
        if (!(interfaceC0352Dj1 instanceof C0248Cj1)) {
            if (interfaceC0352Dj1 instanceof C0144Bj1) {
                return new C6650pk1(0, size, arrayList.size(), ((C0144Bj1) interfaceC0352Dj1).a);
            }
            throw new RuntimeException();
        }
        C0248Cj1 c0248Cj12 = (C0248Cj1) interfaceC0352Dj1;
        Z82 z82 = c0248Cj12.b;
        if (z82 != null) {
            double d = z82.a;
            if (d > 0.0d) {
                interfaceC0439Ef0 = interfaceC0439Ef02;
                double max = Math.max(2.0d * d, 0.45d);
                c8895yj12 = c8895yj1;
                long j2 = z82.b;
                c2747a92 = new C2747a92(max, BU2.m((long) (j2 > 0 ? j2 * 1.5d : ((d * 2200.0d) / 0.3d) * 1.5d), 2200L, 20000L));
                if (!((Boolean) c0460Ek1.h.a()).booleanValue()) {
                    long j3 = c2747a92.b;
                    if (j3 > this.d0) {
                        return new C6650pk1(0, size, arrayList.size(), AbstractC1815Rl1.f(j3, "load too dear (", "ms)"));
                    }
                }
                c8895yj13 = c8895yj12;
                c0248Cj1 = c0248Cj12;
                it = SK.l0(arrayList, i4).iterator();
                str = "ok";
                i = size;
                i2 = 0;
                arrayList2 = arrayList;
                arrayList3 = arrayList2;
                if (it.hasNext()) {
                }
                InterfaceC0543Ff0 interfaceC0543Ff022 = c0460Ek1.j;
                StringBuilder p22 = AbstractC5894mj.p(i2, arrayList3.size(), "TTS hunter-ondevice premade ", " of ", " sentences (");
                p22.append(i);
                p22.append(" already made, ");
                p22.append(str);
                p22.append(")");
                interfaceC0543Ff022.l(p22.toString());
                return new C6650pk1(i2, i, arrayList3.size() - i2, str);
            }
        }
        interfaceC0439Ef0 = interfaceC0439Ef02;
        c8895yj12 = c8895yj1;
        c2747a92 = AbstractC7316sP2.a;
        if (!((Boolean) c0460Ek1.h.a()).booleanValue()) {
        }
        c8895yj13 = c8895yj12;
        c0248Cj1 = c0248Cj12;
        it = SK.l0(arrayList, i4).iterator();
        str = "ok";
        i = size;
        i2 = 0;
        arrayList2 = arrayList;
        arrayList3 = arrayList2;
        if (it.hasNext()) {
        }
        InterfaceC0543Ff0 interfaceC0543Ff0222 = c0460Ek1.j;
        StringBuilder p222 = AbstractC5894mj.p(i2, arrayList3.size(), "TTS hunter-ondevice premade ", " of ", " sentences (");
        p222.append(i);
        p222.append(" already made, ");
        p222.append(str);
        p222.append(")");
        interfaceC0543Ff0222.l(p222.toString());
        return new C6650pk1(i2, i, arrayList3.size() - i2, str);
    }
}
