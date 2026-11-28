package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class QE extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QE(int i, int i2, ArrayList arrayList) {
        super(2);
        this.O = i2;
        this.P = arrayList;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                GZ2.k((ArrayList) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                GZ2.k((ArrayList) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
