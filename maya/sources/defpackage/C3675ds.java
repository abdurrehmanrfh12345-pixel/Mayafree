package defpackage;

import android.graphics.Rect;
import android.view.View;

/* renamed from: ds, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3675ds implements InterfaceC2149Ur {
    public final /* synthetic */ InterfaceC8341wW N;

    public C3675ds(InterfaceC8341wW interfaceC8341wW) {
        this.N = interfaceC8341wW;
    }

    @Override // defpackage.InterfaceC2149Ur
    public final Object d0(AbstractC8883yg1 abstractC8883yg1, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        View c = AbstractC5042jJ2.c(this.N);
        long W = abstractC8883yg1.W(0L);
        WF1 wf1 = (WF1) interfaceC0439Ef0.a();
        WF1 l = wf1 != null ? wf1.l(W) : null;
        if (l != null) {
            c.requestRectangleOnScreen(new Rect((int) l.a, (int) l.b, (int) l.c, (int) l.d), false);
        }
        return C0589Fq2.a;
    }
}
