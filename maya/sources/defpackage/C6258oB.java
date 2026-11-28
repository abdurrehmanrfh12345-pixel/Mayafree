package defpackage;

import java.util.List;

/* renamed from: oB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6258oB extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6258oB(List list, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = list;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.Q.setValue((EnumC2999bA) ((C1727Qp1) this.P.get(((Number) obj).intValue())).N);
                return C0589Fq2.a;
            case 1:
                List list = this.P;
                ((C9024zF0) obj).p(list.size(), new C1457Oa(10, list), new C1457Oa(11, list), new C5802mM(new D80(list, this.Q, 0), true, -632812321));
                return C0589Fq2.a;
            case 2:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                List list2 = this.P;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    FE0 fe0 = (FE0) list2.get(i);
                    if (fe0.o == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first".toString());
                    }
                    List list3 = fe0.g;
                    int size2 = list3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list3.get(i2);
                        boolean z = fe0.c;
                        if (z) {
                            int i3 = abstractC8693xv1.O;
                        } else {
                            int i4 = abstractC8693xv1.N;
                        }
                        long j = fe0.q;
                        fe0.j.a(i2, fe0.b);
                        if (fe0.e) {
                            j = MX2.a(z ? (int) (j >> 32) : (fe0.o - ((int) (j >> 32))) - (z ? abstractC8693xv1.O : abstractC8693xv1.N), z ? (fe0.o - ((int) (j & 4294967295L))) - (z ? abstractC8693xv1.O : abstractC8693xv1.N) : (int) (j & 4294967295L));
                        }
                        long c = C8454wy0.c(j, fe0.h);
                        if (z) {
                            AbstractC8443wv1.j(abstractC8443wv1, abstractC8693xv1, c);
                        } else {
                            AbstractC8443wv1.h(abstractC8443wv1, abstractC8693xv1, c);
                        }
                    }
                }
                this.Q.getValue();
                return C0589Fq2.a;
            default:
                this.Q.setValue(((PM0) this.P.get(((Number) obj).intValue())).O);
                return C0589Fq2.a;
        }
    }
}
