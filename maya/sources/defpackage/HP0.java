package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class HP0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HP0(ArrayList arrayList, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = arrayList;
        this.Q = z;
        this.R = interfaceC0216Cb1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7966v03.d((ArrayList) this.P, this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
            default:
                AbstractC7966v03.d((ArrayList) this.P, this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
        }
    }
}
