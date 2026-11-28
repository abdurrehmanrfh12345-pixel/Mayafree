package defpackage;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class KU extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4838iV P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KU(C4838iV c4838iV, int i) {
        super(0);
        this.O = i;
        this.P = c4838iV;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return ((C1595Pi1) this.P.V.getValue()).c;
            default:
                C1283Mi1 c1283Mi1 = (C1283Mi1) this.P.N;
                String p = ((C5173jq1) c1283Mi1.d.getValue()).N.p();
                synchronized (C1283Mi1.f) {
                    LinkedHashSet linkedHashSet = C1283Mi1.e;
                    if (!(!linkedHashSet.contains(p))) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + p + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(p);
                }
                return new C1595Pi1((MA0) c1283Mi1.a, (C5173jq1) c1283Mi1.d.getValue(), (C4103fZ1) c1283Mi1.b.j((C5173jq1) c1283Mi1.d.getValue(), c1283Mi1.a), new C1180Li1(c1283Mi1, 1));
        }
    }
}
