package defpackage;

/* renamed from: xm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8657xm1 extends AbstractC2651Zm1 {
    public static final C8657xm1 c = new AbstractC2651Zm1(0, 4, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        AbstractC0324Dc1 abstractC0324Dc1 = (AbstractC0324Dc1) nk.d(2);
        VO vo = (VO) nk.d(1);
        vo.j(abstractC0324Dc1);
        ZE2.d("Could not resolve state for movable content");
        throw null;
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "resolvedState" : AbstractC4315gP2.f(i, 1) ? "resolvedCompositionContext" : AbstractC4315gP2.f(i, 2) ? "from" : AbstractC4315gP2.f(i, 3) ? "to" : super.c(i);
    }
}
