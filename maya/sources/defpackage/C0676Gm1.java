package defpackage;

import java.util.ArrayList;

/* renamed from: Gm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0676Gm1 extends AbstractC2651Zm1 {
    public static final C0676Gm1 e;
    public static final C0676Gm1 g;
    public final /* synthetic */ int c;
    public static final C0676Gm1 d = new C0676Gm1(1, 2, 0);
    public static final C0676Gm1 f = new C0676Gm1(1, 2, 2);

    static {
        int i = 1;
        e = new C0676Gm1(i, i, 1);
        int i2 = 1;
        g = new C0676Gm1(i2, i2, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0676Gm1(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        int i;
        int i2;
        switch (this.c) {
            case 0:
                Object a = ((InterfaceC0439Ef0) nk.d(0)).a();
                C3245c9 c3245c9 = (C3245c9) nk.d(1);
                int c = nk.c(0);
                c3245c9.getClass();
                c6721q12.Q(c6721q12.c(c3245c9), a);
                interfaceC1693Qh.c(c, a);
                interfaceC1693Qh.b(a);
                return;
            case 1:
                C3245c9 c3245c92 = (C3245c9) nk.d(0);
                int c2 = nk.c(0);
                interfaceC1693Qh.h();
                c3245c92.getClass();
                interfaceC1693Qh.a(c2, c6721q12.y(c6721q12.c(c3245c92)));
                return;
            case 2:
                Object d2 = nk.d(0);
                C3245c9 c3245c93 = (C3245c9) nk.d(1);
                int c3 = nk.c(0);
                if (d2 instanceof JI1) {
                    ((ArrayList) xo.c).add(((JI1) d2).a);
                }
                int c4 = c6721q12.c(c3245c93);
                int g2 = c6721q12.g(c6721q12.I(c4, c3));
                Object[] objArr = c6721q12.c;
                Object obj = objArr[g2];
                objArr[g2] = d2;
                if (!(obj instanceof JI1)) {
                    if (obj instanceof C5276kF1) {
                        ((C5276kF1) obj).c();
                        return;
                    }
                    return;
                }
                int o = c6721q12.o() - c6721q12.I(c4, c3);
                JI1 ji1 = (JI1) obj;
                C3245c9 c3245c94 = ji1.b;
                if (c3245c94 == null || !c3245c94.a()) {
                    i = -1;
                    i2 = -1;
                } else {
                    i = c6721q12.c(c3245c94);
                    i2 = c6721q12.o() - c6721q12.f(c6721q12.p(c6721q12.q(i) + i), c6721q12.b);
                }
                xo.j(ji1.a, o, i, i2);
                return;
            default:
                Object d3 = nk.d(0);
                int c5 = nk.c(0);
                if (d3 instanceof JI1) {
                    ((ArrayList) xo.c).add(((JI1) d3).a);
                }
                int g3 = c6721q12.g(c6721q12.I(c6721q12.t, c5));
                Object[] objArr2 = c6721q12.c;
                Object obj2 = objArr2[g3];
                objArr2[g3] = d3;
                if (obj2 instanceof JI1) {
                    xo.j(((JI1) obj2).a, c6721q12.o() - c6721q12.I(c6721q12.t, c5), -1, -1);
                    return;
                } else {
                    if (obj2 instanceof C5276kF1) {
                        ((C5276kF1) obj2).c();
                        return;
                    }
                    return;
                }
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String b(int i) {
        switch (this.c) {
            case 0:
                return AbstractC3813eP2.a(i, 0) ? "insertIndex" : super.b(i);
            case 1:
                return AbstractC3813eP2.a(i, 0) ? "insertIndex" : super.b(i);
            case 2:
                return AbstractC3813eP2.a(i, 0) ? "groupSlotIndex" : super.b(i);
            default:
                return AbstractC3813eP2.a(i, 0) ? "groupSlotIndex" : super.b(i);
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        switch (this.c) {
            case 0:
                return AbstractC4315gP2.f(i, 0) ? "factory" : AbstractC4315gP2.f(i, 1) ? "groupAnchor" : super.c(i);
            case 1:
                return AbstractC4315gP2.f(i, 0) ? "groupAnchor" : super.c(i);
            case 2:
                return AbstractC4315gP2.f(i, 0) ? "value" : AbstractC4315gP2.f(i, 1) ? "anchor" : super.c(i);
            default:
                return AbstractC4315gP2.f(i, 0) ? "value" : super.c(i);
        }
    }
}
