package defpackage;

import java.util.ArrayList;

/* renamed from: Pm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1611Pm1 extends AbstractC2651Zm1 {
    public static final C1611Pm1 c;

    /* JADX WARN: Type inference failed for: r0v0, types: [Pm1, Zm1] */
    static {
        int i = 1;
        c = new AbstractC2651Zm1(0, i, i);
    }

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        ((ArrayList) xo.e).add((InterfaceC0439Ef0) nk.d(0));
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "effect" : super.c(i);
    }
}
