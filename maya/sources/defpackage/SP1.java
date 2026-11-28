package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.Arrays;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class SP1 {
    public final C3419cq1 a = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);

    public final void a(View view, C8331wT1 c8331wT1, InterfaceC5580lT interfaceC5580lT, Consumer<ScrollCaptureTarget> consumer) {
        C2199Vd1 c2199Vd1 = new C2199Vd1(new TP1[16]);
        AbstractC7602tY2.c(c8331wT1.a(), 0, new RP1(c2199Vd1));
        Arrays.sort(c2199Vd1.N, 0, c2199Vd1.P, AbstractC6467p03.a(C8307wN1.n0, C8307wN1.o0));
        TP1 tp1 = (TP1) (c2199Vd1.l() ? null : c2199Vd1.N[c2199Vd1.P - 1]);
        if (tp1 == null) {
            return;
        }
        AS a = AbstractC5815mP0.a(interfaceC5580lT);
        C7581tT1 c7581tT1 = tp1.a;
        C0099Ay0 c0099Ay0 = tp1.c;
        HO ho = new HO(c7581tT1, c0099Ay0, a, this);
        AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) tp1.d;
        WF1 N = IY2.d(abstractC8883yg1).N(abstractC8883yg1, true);
        long a2 = MX2.a(c0099Ay0.a, c0099Ay0.b);
        ScrollCaptureTarget d = QP1.d(view, VU2.e(NX2.f(N)), new Point((int) (a2 >> 32), (int) (a2 & 4294967295L)), ho);
        d.setScrollBounds(VU2.e(c0099Ay0));
        consumer.accept(d);
    }
}
