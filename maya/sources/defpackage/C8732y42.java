package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: y42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8732y42 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ A42 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Set Q;
    public final /* synthetic */ Set R;
    public final /* synthetic */ List S;
    public final /* synthetic */ Integer T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8732y42(A42 a42, int i, Set set, Set set2, ArrayList arrayList, Integer num) {
        super(3);
        this.O = a42;
        this.P = i;
        this.Q = set;
        this.R = set2;
        this.S = arrayList;
        this.T = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Set set;
        String h;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            List list = O32.a;
            int i2 = this.P;
            AbstractC5833mT2.n(((ZK) list.get(i2)).a, null, to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, 4));
            if (i2 >= 0) {
                List list2 = this.S;
                if (i2 <= TK.l(list2)) {
                    obj4 = list2.get(i2);
                    String str = (String) obj4;
                    Integer num = this.T;
                    C6655pl2 c6655pl2 = (num != null && i2 == num.intValue()) ? AbstractC0547Fg0.N : AbstractC0547Fg0.M;
                    Integer valueOf = Integer.valueOf(i2);
                    set = this.Q;
                    AbstractC2020Tk2.b(str, null, set.contains(valueOf) ? C0651Gg0.k : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl2, to, 0, 3120, 55290);
                    to.r(true);
                    int intValue = ((Number) this.O.b.get(i2)).intValue();
                    if (set.contains(Integer.valueOf(i2))) {
                        h = AT0.m(to, -812366533, R.string.toolsui_plobby_seat_left, to, false);
                    } else if (intValue == 0) {
                        h = AT0.m(to, -812363813, R.string.toolsui_snakes_off_board, to, false);
                    } else {
                        to.b0(-812361177);
                        h = p13.h(R.string.toolsui_snakes_square, new Object[]{String.valueOf(intValue)}, to);
                        to.r(false);
                    }
                    AbstractC2020Tk2.b(h, null, (!this.R.contains(Integer.valueOf(i2)) || set.contains(Integer.valueOf(i2))) ? C0651Gg0.z : C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to, 0, 1575936, 57338);
                }
            }
            obj4 = "";
            String str2 = (String) obj4;
            Integer num2 = this.T;
            if (num2 != null) {
                C6655pl2 c6655pl22 = (num2 != null && i2 == num2.intValue()) ? AbstractC0547Fg0.N : AbstractC0547Fg0.M;
                Integer valueOf2 = Integer.valueOf(i2);
                set = this.Q;
                AbstractC2020Tk2.b(str2, null, set.contains(valueOf2) ? C0651Gg0.k : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl22, to, 0, 3120, 55290);
                to.r(true);
                int intValue2 = ((Number) this.O.b.get(i2)).intValue();
                if (set.contains(Integer.valueOf(i2))) {
                }
                AbstractC2020Tk2.b(h, null, (!this.R.contains(Integer.valueOf(i2)) || set.contains(Integer.valueOf(i2))) ? C0651Gg0.z : C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to, 0, 1575936, 57338);
            }
            C6655pl2 c6655pl222 = (num2 != null && i2 == num2.intValue()) ? AbstractC0547Fg0.N : AbstractC0547Fg0.M;
            Integer valueOf22 = Integer.valueOf(i2);
            set = this.Q;
            AbstractC2020Tk2.b(str2, null, set.contains(valueOf22) ? C0651Gg0.k : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl222, to, 0, 3120, 55290);
            to.r(true);
            int intValue22 = ((Number) this.O.b.get(i2)).intValue();
            if (set.contains(Integer.valueOf(i2))) {
            }
            AbstractC2020Tk2.b(h, null, (!this.R.contains(Integer.valueOf(i2)) || set.contains(Integer.valueOf(i2))) ? C0651Gg0.z : C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to, 0, 1575936, 57338);
        }
        return C0589Fq2.a;
    }
}
