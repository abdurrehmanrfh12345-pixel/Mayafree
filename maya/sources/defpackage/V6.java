package defpackage;

import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class V6 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V6(int i, Collection collection) {
        super(1);
        this.O = 6;
        this.P = i;
        this.Q = collection;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC0543Ff0 interfaceC0543Ff0 = ((C8741y7) this.Q).r;
                StringBuilder g = AbstractC8232w42.g("AGENTIC narration dropped why=", (String) obj, " round=");
                g.append(this.P);
                interfaceC0543Ff0.l(g.toString());
                return C0589Fq2.a;
            case 1:
                Boolean j = NQ2.j((C1882Sc0) obj, this.P);
                ((UG1) this.Q).N = j;
                return Boolean.valueOf(j != null ? j.booleanValue() : false);
            case 2:
                TE1 te1 = (TE1) obj;
                ((C2142Up0) this.Q).X = te1;
                if (((C2142Up0) this.Q).W.get() != this.P || ((C2142Up0) this.Q).Y) {
                    te1.d();
                }
                return C0589Fq2.a;
            case 3:
                C6025nF0 c6025nF0 = (C6025nF0) obj;
                MV mv = ((QE0) this.Q).a;
                V42 c = AbstractC4965j03.c();
                AbstractC4965j03.f(c, AbstractC4965j03.d(c), c != null ? c.f() : null);
                for (int i = 0; i < mv.a; i++) {
                    int i2 = this.P + i;
                    c6025nF0.getClass();
                    long j2 = AbstractC6775qF0.a;
                    C6525pF0 c6525pF0 = c6025nF0.b;
                    C0556Fi1 c0556Fi1 = c6525pF0.c;
                    if (c0556Fi1 != null) {
                        c6025nF0.a.add(new DB1(c0556Fi1, i2, j2, c6525pF0.b));
                    }
                }
                return C0589Fq2.a;
            case 4:
                C6025nF0 c6025nF02 = (C6025nF0) obj;
                MV mv2 = ((JF0) this.Q).a;
                V42 c2 = AbstractC4965j03.c();
                AbstractC4965j03.f(c2, AbstractC4965j03.d(c2), c2 != null ? c2.f() : null);
                for (int i3 = 0; i3 < mv2.a; i3++) {
                    int i4 = this.P + i3;
                    c6025nF02.getClass();
                    long j3 = AbstractC6775qF0.a;
                    C6525pF0 c6525pF02 = c6025nF02.b;
                    C0556Fi1 c0556Fi12 = c6525pF02.c;
                    if (c0556Fi12 != null) {
                        c6025nF02.a.add(new DB1(c0556Fi12, i4, j3, c6525pF02.b));
                    }
                }
                return C0589Fq2.a;
            case 5:
                int intValue = ((Number) obj).intValue();
                int i5 = intValue + 1;
                int j4 = ((C8060vO0) this.Q).j(this.P, intValue);
                return AT0.d(i5, "goti ", ": ", j4 == -1 ? "ghar ke bahar yard me" : j4 == 56 ? "ghar pahunch gayi" : j4 >= 51 ? AbstractC5894mj.i("ghar wali line me, ghar se ", 56 - j4, " khaane door") : AbstractC5894mj.i("board pe, ghar se ", 56 - j4, " khaane door"));
            default:
                return Boolean.valueOf(((List) obj).addAll(this.P, (Collection) this.Q));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V6(Object obj, int i, int i2) {
        super(1);
        this.O = i2;
        this.Q = obj;
        this.P = i;
    }
}
