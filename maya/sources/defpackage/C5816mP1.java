package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: mP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5816mP1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC1367Nd1 O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5816mP1(InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, float f, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.O = interfaceC1367Nd1;
        this.P = context;
        this.Q = interfaceC1367Nd12;
        this.R = f;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        C9113zb1 c9113zb1 = C9113zb1.b;
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, a);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
            AbstractC4244g8.n(i, to, i, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
        C1854Rv0 e = AbstractC9086zU2.e();
        String g = p13.g(R.string.settings_safety_screenlock_swipe_title, to);
        String g2 = p13.g(R.string.settings_safety_screenlock_swipe_subtitle, to);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.O;
        Context context = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        AbstractC5106jZ2.k(e, g, null, g2, 0L, null, false, "screenlock.swipe", AbstractC1416Np2.o(230158476, to, new C7461t(interfaceC1367Nd1, context, interfaceC1367Nd12)), to, 113246208, 116);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
        AbstractC5106jZ2.k(AbstractC7835uU1.c(), p13.g(R.string.settings_safety_screenlock_dots_title, to), null, p13.g(R.string.settings_safety_screenlock_dots_subtitle, to), 0L, null, false, "screenlock.dots", AbstractC1416Np2.o(1666968323, to, new C5566lP1(this.R, this.S, context, this.T, this.U, interfaceC1367Nd12, this.V)), to, 113246208, 116);
        to.r(true);
        return C0589Fq2.a;
    }
}
