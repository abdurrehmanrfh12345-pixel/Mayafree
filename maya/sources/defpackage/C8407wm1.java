package defpackage;

import java.util.List;

/* renamed from: wm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8407wm1 extends AbstractC2651Zm1 {
    public static final C8407wm1 c = new AbstractC2651Zm1(0, 2, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        int i = ((C0203By0) nk.d(0)).a;
        List list = (List) nk.d(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            interfaceC1693Qh.a(i3, obj);
            interfaceC1693Qh.c(i3, obj);
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "effectiveNodeIndex" : AbstractC4315gP2.f(i, 1) ? "nodes" : super.c(i);
    }
}
