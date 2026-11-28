package defpackage;

/* renamed from: Km1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1092Km1 extends AbstractC2651Zm1 {
    public static final C1092Km1 c = new AbstractC2651Zm1(3, 0, 2);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        interfaceC1693Qh.e(nk.c(0), nk.c(1), nk.c(2));
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String b(int i) {
        return AbstractC3813eP2.a(i, 0) ? "from" : AbstractC3813eP2.a(i, 1) ? "to" : AbstractC3813eP2.a(i, 2) ? "count" : super.b(i);
    }
}
