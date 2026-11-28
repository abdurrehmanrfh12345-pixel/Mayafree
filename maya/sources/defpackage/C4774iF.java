package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: iF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4774iF extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4774iF(int i, int i2, C6655pl2 c6655pl2) {
        super(3);
        this.P = i;
        this.Q = i2;
        this.R = c6655pl2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String valueOf = String.valueOf(this.P);
                    C6655pl2 c6655pl2 = AbstractC0547Fg0.N;
                    long j = C0651Gg0.j;
                    AbstractC2020Tk2.b(valueOf, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to, 0, 1575936, 57338);
                    GZ2.k((ArrayList) ((List) this.R), to, 8);
                    int i = this.Q;
                    if (i > 0) {
                        AbstractC2020Tk2.b(p13.h(R.string.toolsui_chess_material, new Object[]{String.valueOf(i)}, to), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.M, to, 0, 1575936, 57338);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                ((Number) obj3).intValue();
                to2.b0(408240218);
                int i2 = this.P;
                int i3 = this.Q;
                TT2.f(i2, i3);
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (i2 == 1 && i3 == Integer.MAX_VALUE) {
                    to2.r(false);
                    return c9113zb1;
                }
                PW pw = (PW) to2.l(AbstractC3560dP.f);
                InterfaceC0119Bd0 interfaceC0119Bd0 = (InterfaceC0119Bd0) to2.l(AbstractC3560dP.i);
                HD0 hd0 = (HD0) to2.l(AbstractC3560dP.l);
                C6655pl2 c6655pl22 = (C6655pl2) this.R;
                boolean g = to2.g(c6655pl22) | to2.g(hd0);
                Object Q = to2.Q();
                C0767Hj0 c0767Hj0 = OO.a;
                if (g || Q == c0767Hj0) {
                    Q = SO2.i(c6655pl22, hd0);
                    to2.l0(Q);
                }
                C6655pl2 c6655pl23 = (C6655pl2) Q;
                boolean g2 = to2.g(interfaceC0119Bd0) | to2.g(c6655pl23);
                Object Q2 = to2.Q();
                if (g2 || Q2 == c0767Hj0) {
                    C7494t72 c7494t72 = c6655pl23.a;
                    AbstractC0223Cd0 abstractC0223Cd0 = c7494t72.f;
                    C3370ce0 c3370ce0 = c7494t72.c;
                    if (c3370ce0 == null) {
                        c3370ce0 = C3370ce0.R;
                    }
                    C2510Yd0 c2510Yd0 = c7494t72.d;
                    int i4 = c2510Yd0 != null ? c2510Yd0.a : 0;
                    C2614Zd0 c2614Zd0 = c7494t72.e;
                    Q2 = ((C0327Dd0) interfaceC0119Bd0).b(abstractC0223Cd0, c3370ce0, i4, c2614Zd0 != null ? c2614Zd0.a : 1);
                    to2.l0(Q2);
                }
                J92 j92 = (J92) Q2;
                boolean g3 = to2.g(j92.getValue()) | to2.g(pw) | to2.g(interfaceC0119Bd0) | to2.g(c6655pl22) | to2.g(hd0);
                Object Q3 = to2.Q();
                if (g3 || Q3 == c0767Hj0) {
                    Q3 = Integer.valueOf((int) (AbstractC3897ek2.a(c6655pl23, pw, interfaceC0119Bd0, AbstractC3897ek2.a, 1) & 4294967295L));
                    to2.l0(Q3);
                }
                int intValue = ((Number) Q3).intValue();
                boolean g4 = to2.g(j92.getValue()) | to2.g(pw) | to2.g(interfaceC0119Bd0) | to2.g(c6655pl22) | to2.g(hd0);
                Object Q4 = to2.Q();
                if (g4 || Q4 == c0767Hj0) {
                    StringBuilder sb = new StringBuilder();
                    String str = AbstractC3897ek2.a;
                    sb.append(str);
                    sb.append('\n');
                    sb.append(str);
                    Q4 = Integer.valueOf((int) (AbstractC3897ek2.a(c6655pl23, pw, interfaceC0119Bd0, sb.toString(), 2) & 4294967295L));
                    to2.l0(Q4);
                }
                int intValue2 = ((Number) Q4).intValue() - intValue;
                Integer valueOf2 = i2 == 1 ? null : Integer.valueOf(((i2 - 1) * intValue2) + intValue);
                Integer valueOf3 = i3 != Integer.MAX_VALUE ? Integer.valueOf(((i3 - 1) * intValue2) + intValue) : null;
                InterfaceC0216Cb1 g5 = d.g(c9113zb1, valueOf2 != null ? pw.y0(valueOf2.intValue()) : Float.NaN, valueOf3 != null ? pw.y0(valueOf3.intValue()) : Float.NaN);
                to2.r(false);
                return g5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4774iF(int i, int i2, ArrayList arrayList) {
        super(3);
        this.P = i;
        this.R = arrayList;
        this.Q = i2;
    }
}
