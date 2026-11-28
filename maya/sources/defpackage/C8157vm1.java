package defpackage;

/* renamed from: vm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8157vm1 extends AbstractC2651Zm1 {
    public static final C8157vm1 c = new AbstractC2651Zm1(0, 2, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        C0203By0 c0203By0 = (C0203By0) nk.d(1);
        int i = c0203By0 != null ? c0203By0.a : 0;
        C4511hC c4511hC = (C4511hC) nk.d(0);
        if (i > 0) {
            interfaceC1693Qh = new C8141vi1(interfaceC1693Qh, i);
        }
        c4511hC.c(interfaceC1693Qh, c6721q12, xo);
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "changes" : AbstractC4315gP2.f(i, 1) ? "effectiveNodeIndex" : super.c(i);
    }
}
