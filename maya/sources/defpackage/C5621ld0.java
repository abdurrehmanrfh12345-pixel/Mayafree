package defpackage;

import java.util.List;
import java.util.Locale;

/* renamed from: ld0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5621ld0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5621ld0(String str, int i, String str2) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = str2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = true;
        String str = this.P;
        String str2 = this.Q;
        switch (this.O) {
            case 0:
                C4369gd0 c4369gd0 = (C4369gd0) obj;
                if (str.length() <= 0 || !AbstractC2396Xa2.o(c4369gd0.b, str)) {
                    if (!AbstractC2396Xa2.u(c4369gd0.c.toLowerCase(Locale.ROOT), str2, false)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.p("room.quick", intValue, new C1727Qp1("room", str), new C1727Qp1("key", str2));
            case 2:
                int intValue2 = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                return C2954az1.p("room.react", intValue2, new C1727Qp1("room", str), new C1727Qp1("emoji", str2));
            case 3:
                int intValue3 = ((Number) obj).intValue();
                List list3 = C2954az1.a;
                List list4 = LC.a;
                return C2954az1.p("room.text", intValue3, new C1727Qp1("room", str), new C1727Qp1("text", AbstractC1564Pa2.s0(str2).toString()));
            case 4:
                int intValue4 = ((Number) obj).intValue();
                List list5 = C2954az1.a;
                return C2954az1.p("dm.send", intValue4, new C1727Qp1("to", str), new C1727Qp1("text", str2));
            case 5:
                int intValue5 = ((Number) obj).intValue();
                List list6 = C2954az1.a;
                return C2954az1.p(str, intValue5, new C1727Qp1("room", str2));
            default:
                C3894ek c3894ek = (C3894ek) obj;
                int C = AbstractC8195vw.C(c3894ek.a);
                if (C == 0) {
                    str = "Them";
                } else if (C != 1) {
                    if (C != 2) {
                        throw new RuntimeException();
                    }
                    str = str2;
                }
                return AbstractC3830eU.j(str, ": ", AbstractC1564Pa2.p0(240, AbstractC1564Pa2.s0(c3894ek.b).toString().replace('\n', ' ')));
        }
    }
}
