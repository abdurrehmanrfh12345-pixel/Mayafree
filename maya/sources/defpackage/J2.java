package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class J2 implements InterfaceC8286wI0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ J2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
        this.R = obj4;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        switch (this.N) {
            case 0:
                EnumC5787mI0 enumC5787mI02 = EnumC5787mI0.ON_START;
                C3297cM c3297cM = (C3297cM) this.O;
                LinkedHashMap linkedHashMap = c3297cM.e;
                String str = (String) this.P;
                if (enumC5787mI02 != enumC5787mI0) {
                    if (EnumC5787mI0.ON_STOP == enumC5787mI0) {
                        linkedHashMap.remove(str);
                        return;
                    } else {
                        if (EnumC5787mI0.ON_DESTROY == enumC5787mI0) {
                            c3297cM.d(str);
                            return;
                        }
                        return;
                    }
                }
                N2 n2 = (N2) this.Q;
                H2 h2 = (H2) this.R;
                linkedHashMap.put(str, new K2(h2, n2));
                LinkedHashMap linkedHashMap2 = c3297cM.f;
                if (linkedHashMap2.containsKey(str)) {
                    Object obj = linkedHashMap2.get(str);
                    linkedHashMap2.remove(str);
                    n2.f(obj);
                }
                Bundle bundle = c3297cM.g;
                G2 g2 = (G2) LX2.b(str, bundle);
                if (g2 != null) {
                    bundle.remove(str);
                    n2.f(h2.h(g2.O, g2.N));
                    return;
                }
                return;
            default:
                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                    KX2.d((InterfaceC7329sT) this.O, null, 0, new QW1(null, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.R, (Context) this.P), 3);
                    return;
                }
                return;
        }
    }
}
