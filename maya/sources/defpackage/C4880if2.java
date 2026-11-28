package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: if2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4880if2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1063Kf0 P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4880if2(InterfaceC1063Kf0 interfaceC1063Kf0, ArrayList arrayList, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC1063Kf0;
        this.Q = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    this.P.i(this.Q, to, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    this.P.i(this.Q, to2, 0);
                }
                return C0589Fq2.a;
        }
    }
}
