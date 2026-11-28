package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class PH extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PH(List list, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = list;
        this.Q = interfaceC0216Cb1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                TZ2.a(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                TZ2.a(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
