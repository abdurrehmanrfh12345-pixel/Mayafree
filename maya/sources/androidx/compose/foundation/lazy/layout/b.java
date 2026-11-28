package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.AbstractC5016jD0;
import defpackage.AbstractC6775qF0;
import defpackage.AbstractC6793qJ2;
import defpackage.BP2;
import defpackage.C0589Fq2;
import defpackage.C0767Hj0;
import defpackage.C1049Kb2;
import defpackage.C3771eF0;
import defpackage.C5480l4;
import defpackage.C6510pB1;
import defpackage.C6525pF0;
import defpackage.C8179vs;
import defpackage.FB1;
import defpackage.GB1;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1063Kf0;
import defpackage.InterfaceC1367Nd1;
import defpackage.InterfaceC3053bN1;
import defpackage.J92;
import defpackage.K8;
import defpackage.OO;
import defpackage.RunnableC2397Xb;
import defpackage.TO;

/* loaded from: classes.dex */
public final class b extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C6525pF0 O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ J92 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C6525pF0 c6525pF0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = c6525pF0;
        this.P = interfaceC0216Cb1;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0216Cb1 k;
        FB1 fb1;
        InterfaceC3053bN1 interfaceC3053bN1 = (InterfaceC3053bN1) obj;
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new C3771eF0(interfaceC3053bN1, new C8179vs((InterfaceC1367Nd1) this.R, 3));
            to.l0(Q);
        }
        C3771eF0 c3771eF0 = (C3771eF0) Q;
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new C1049Kb2(new C6510pB1(c3771eF0));
            to.l0(Q2);
        }
        C1049Kb2 c1049Kb2 = (C1049Kb2) Q2;
        C6525pF0 c6525pF0 = this.O;
        if (c6525pF0 != null) {
            to.b0(205264983);
            to.b0(6622915);
            FB1 fb12 = GB1.a;
            if (fb12 != null) {
                to.b0(1213893039);
                to.r(false);
                fb1 = fb12;
            } else {
                to.b0(1213931944);
                View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
                boolean g = to.g(view);
                Object Q3 = to.Q();
                if (g || Q3 == c0767Hj0) {
                    Q3 = new RunnableC2397Xb(view);
                    to.l0(Q3);
                }
                to.r(false);
                fb1 = (RunnableC2397Xb) Q3;
            }
            to.r(false);
            Object[] objArr = {c6525pF0, c3771eF0, c1049Kb2, fb1};
            boolean g2 = to.g(c6525pF0) | to.i(c3771eF0) | to.i(c1049Kb2) | to.i(fb1);
            Object Q4 = to.Q();
            if (g2 || Q4 == c0767Hj0) {
                C5480l4 c5480l4 = new C5480l4(c6525pF0, c3771eF0, c1049Kb2, fb1, 15);
                to.l0(c5480l4);
                Q4 = c5480l4;
            }
            AbstractC6793qJ2.d(objArr, (InterfaceC0543Ff0) Q4, to);
            to.r(false);
        } else {
            to.b0(205858881);
            to.r(false);
        }
        int i = AbstractC6775qF0.b;
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.P;
        if (c6525pF0 != null && (k = interfaceC0216Cb1.k(new TraversablePrefetchStateModifierElement(c6525pF0))) != null) {
            interfaceC0216Cb1 = k;
        }
        boolean g3 = to.g(c3771eF0);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.Q;
        boolean g4 = g3 | to.g(interfaceC0959Jf0);
        Object Q5 = to.Q();
        if (g4 || Q5 == c0767Hj0) {
            Q5 = new K8(15, c3771eF0, interfaceC0959Jf0);
            to.l0(Q5);
        }
        BP2.d(c1049Kb2, interfaceC0216Cb1, (InterfaceC0959Jf0) Q5, to, 8);
        return C0589Fq2.a;
    }
}
