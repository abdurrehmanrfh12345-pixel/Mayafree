package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: lr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5676lr extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5676lr(AbstractC8693xv1 abstractC8693xv1, F61 f61, K61 k61, int i, int i2, C6176nr c6176nr) {
        super(1);
        this.R = abstractC8693xv1;
        this.S = f61;
        this.T = k61;
        this.P = i;
        this.Q = i2;
        this.U = c6176nr;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        PM0 pm0;
        C0589Fq2 c0589Fq2;
        Object obj2;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Object obj3 = this.U;
        Object obj4 = this.T;
        Object obj5 = this.S;
        Object obj6 = this.R;
        switch (this.O) {
            case 0:
                AbstractC5426kr.b((AbstractC8443wv1) obj, (AbstractC8693xv1) obj6, (F61) obj5, ((K61) obj4).getLayoutDirection(), this.P, this.Q, ((C6176nr) obj3).a);
                return c0589Fq22;
            default:
                long j = ((C7891ui1) obj).a;
                List list = (List) obj6;
                if (list.isEmpty() || (i = this.P) < 0) {
                    return c0589Fq22;
                }
                float f = ((int) (((C0329Dd2) obj5).j0 >> 32)) / 15.0f;
                float f2 = C7891ui1.f(j) / f;
                float e = C7891ui1.e(j) / f;
                int i2 = 0;
                while (true) {
                    float f3 = f2;
                    f2 = e;
                    if (i2 >= (4 - this.Q) % 4) {
                        C8060vO0 c8060vO0 = (C8060vO0) obj4;
                        PM0 c = c8060vO0.c(i);
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int intValue = ((Number) next).intValue();
                                C5040jJ0 c5040jJ0 = RM0.a;
                                C1727Qp1 a = RM0.a(c, c8060vO0.j(i, intValue), intValue);
                                PM0 pm02 = c;
                                float hypot = (float) Math.hypot(((Number) a.N).floatValue() - f3, ((Number) a.O).floatValue() - f2);
                                while (true) {
                                    Object next2 = it.next();
                                    int intValue2 = ((Number) next2).intValue();
                                    C5040jJ0 c5040jJ02 = RM0.a;
                                    pm0 = pm02;
                                    C1727Qp1 a2 = RM0.a(pm0, c8060vO0.j(i, intValue2), intValue2);
                                    c0589Fq2 = c0589Fq22;
                                    float hypot2 = (float) Math.hypot(((Number) a2.N).floatValue() - f3, ((Number) a2.O).floatValue() - f2);
                                    if (Float.compare(hypot, hypot2) > 0) {
                                        hypot = hypot2;
                                        next = next2;
                                    }
                                    if (it.hasNext()) {
                                        pm02 = pm0;
                                        c0589Fq22 = c0589Fq2;
                                    }
                                }
                            } else {
                                c0589Fq2 = c0589Fq22;
                                pm0 = c;
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                            c0589Fq2 = c0589Fq22;
                            pm0 = c;
                        }
                        Integer num = (Integer) obj2;
                        if (num == null) {
                            return c0589Fq2;
                        }
                        int intValue3 = num.intValue();
                        C5040jJ0 c5040jJ03 = RM0.a;
                        C1727Qp1 a3 = RM0.a(pm0, c8060vO0.j(i, intValue3), intValue3);
                        float floatValue = ((Number) a3.N).floatValue();
                        float floatValue2 = ((Number) a3.O).floatValue();
                        if (list.size() != 1 && ((float) Math.hypot(floatValue - f3, floatValue2 - f2)) >= 1.6f) {
                            return c0589Fq2;
                        }
                        ((InterfaceC0543Ff0) obj3).l(num);
                        return c0589Fq2;
                    }
                    e = 15.0f - f3;
                    i2++;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5676lr(List list, int i, C0329Dd2 c0329Dd2, int i2, C8060vO0 c8060vO0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.R = list;
        this.P = i;
        this.S = c0329Dd2;
        this.Q = i2;
        this.T = c8060vO0;
        this.U = interfaceC0543Ff0;
    }
}
