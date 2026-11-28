package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class AQ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BQ T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AQ(BQ bq, CS cs) {
        super(2, cs);
        this.T = bq;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AQ) r((CS) obj2, (TC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        AQ aq = new AQ(this.T, cs);
        aq.S = obj;
        return aq;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            TC1 tc1 = (TC1) this.S;
            BQ bq = this.T;
            C9067zQ c9067zQ = new C9067zQ(bq, tc1);
            EQ eq = bq.a;
            synchronized (eq.c) {
                try {
                    if (eq.d.add(c9067zQ)) {
                        if (eq.d.size() == 1) {
                            eq.e = eq.a();
                            C7363sb1 m = C7363sb1.m();
                            int i2 = FQ.a;
                            Objects.toString(eq.e);
                            m.getClass();
                            eq.c();
                        }
                        c9067zQ.a(eq.e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D1 d1 = new D1(23, this.T, c9067zQ);
            this.R = 1;
            if (NT2.a(tc1, d1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
