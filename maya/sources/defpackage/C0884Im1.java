package defpackage;

/* renamed from: Im1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0884Im1 extends AbstractC2651Zm1 {
    public static final C0884Im1 c = new AbstractC2651Zm1(0, 3, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        C6221o12 c6221o12 = (C6221o12) nk.d(1);
        C3245c9 c3245c9 = (C3245c9) nk.d(0);
        C7612tb0 c7612tb0 = (C7612tb0) nk.d(2);
        C6721q12 h = c6221o12.h();
        try {
            if (!c7612tb0.d.f()) {
                ZE2.c("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c7612tb0.c.e(interfaceC1693Qh, h, xo);
            h.e(true);
            c6721q12.d();
            c3245c9.getClass();
            c6721q12.v(c6221o12, c6221o12.d(c3245c9));
            c6721q12.j();
        } catch (Throwable th) {
            h.e(false);
            throw th;
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "anchor" : AbstractC4315gP2.f(i, 1) ? "from" : AbstractC4315gP2.f(i, 2) ? "fixups" : super.c(i);
    }
}
