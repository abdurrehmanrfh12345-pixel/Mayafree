package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public final class LU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LU0(long j, InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10) {
        super(4);
        this.P = j;
        this.Q = interfaceC7329sT;
        this.R = str;
        this.S = c5129jf1;
        this.T = c5218k10;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.O) {
            case 0:
                ((Number) obj4).intValue();
                FU2.h(this.P, new GU0((InterfaceC7329sT) this.Q, (String) this.R, (C5129jf1) this.S, (C5218k10) this.T, 26), (TO) obj3, 0);
                return C0589Fq2.a;
            case 1:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to.F()) {
                    to.V();
                } else {
                    QO0 qo0 = (QO0) ((List) this.R).get(intValue);
                    to.b0(-1091209235);
                    Context context = (Context) this.S;
                    FU2.j(qo0, this.P, new VZ1(23, context, qo0), new C6614pb1((AS) ((InterfaceC7329sT) this.Q), (C6986r52) this.T, qo0, context, 21), to, 8);
                    to.r(false);
                }
                return C0589Fq2.a;
            default:
                Object obj5 = (TE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (to2.g(obj5) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= to2.e(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    O71 o71 = (O71) ((List) this.Q).get(intValue3);
                    to2.b0(-1090180996);
                    String format = ((SimpleDateFormat) this.R).format(new Date(o71.d));
                    to2.b0(-35161833);
                    boolean g = to2.g(o71);
                    Object Q = to2.Q();
                    Object obj6 = OO.a;
                    if (g || Q == obj6) {
                        Q = new C3777eG2(o71, (InterfaceC1367Nd1) this.S, 0);
                        to2.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    to2.r(false);
                    to2.b0(-35160296);
                    boolean g2 = to2.g(o71);
                    Object Q2 = to2.Q();
                    if (g2 || Q2 == obj6) {
                        Q2 = new C3777eG2(o71, (InterfaceC1367Nd1) this.T, 1);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    FU2.k(o71, this.P, format, interfaceC0439Ef0, (InterfaceC0439Ef0) Q2, to2, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LU0(List list, long j, Context context, AS as, C6986r52 c6986r52) {
        super(4);
        this.R = list;
        this.P = j;
        this.S = context;
        this.Q = as;
        this.T = c6986r52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LU0(List list, long j, SimpleDateFormat simpleDateFormat, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(4);
        this.Q = list;
        this.P = j;
        this.R = simpleDateFormat;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
    }
}
