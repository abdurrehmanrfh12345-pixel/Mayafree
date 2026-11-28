package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Nx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1447Nx1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1447Nx1(int i, String str, int i2) {
        super(1);
        this.O = i2;
        this.Q = i;
        this.P = str;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        String str2 = this.P;
        int i = this.Q;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.n(intValue, str2, i);
            case 1:
                int intValue2 = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                if (str2.equals("carrom")) {
                    Set set = AbstractC5003jA.a;
                    str = new JSONObject().put("physics", 1).toString();
                } else {
                    str = "{}";
                }
                return C2954az1.p("room.open", intValue2, new C1727Qp1("game", str2), new C1727Qp1("options", C2954az1.j(str)), new C1727Qp1("size", Integer.valueOf(i)));
            case 2:
                int intValue3 = ((Number) obj).intValue();
                List list3 = C2954az1.a;
                return C2954az1.n(intValue3, str2, i);
            case 3:
                int intValue4 = ((Number) obj).intValue();
                List list4 = C2954az1.a;
                return C2954az1.p("room.roll", intValue4, new C1727Qp1("room", str2), new C1727Qp1("seq", Integer.valueOf(i)));
            case 4:
                C8970z12 c8970z12 = (C8970z12) obj;
                List<C8720y12> list5 = c8970z12.m;
                ArrayList arrayList = new ArrayList(UK.t(list5, 10));
                for (C8720y12 c8720y12 : list5) {
                    if (c8720y12.b == i) {
                        c8720y12 = C8720y12.a(c8720y12, null, str2, false, 95);
                    }
                    arrayList.add(c8720y12);
                }
                return C8970z12.a(c8970z12, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
            default:
                C8970z12 c8970z122 = (C8970z12) obj;
                List<C8720y12> list6 = c8970z122.m;
                ArrayList arrayList2 = new ArrayList(UK.t(list6, 10));
                for (C8720y12 c8720y122 : list6) {
                    if (c8720y122.b == i) {
                        c8720y122 = C8720y12.a(c8720y122, AbstractC1564Pa2.s0(str2).toString(), null, false, 119);
                    }
                    arrayList2.add(c8720y122);
                }
                return C8970z12.a(c8970z122, null, null, null, null, null, null, false, 0, false, null, arrayList2, null, 0L, 28671);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1447Nx1(String str, int i, int i2) {
        super(1);
        this.O = i2;
        this.P = str;
        this.Q = i;
    }
}
