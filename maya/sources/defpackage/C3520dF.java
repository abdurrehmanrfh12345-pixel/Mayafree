package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: dF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3520dF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3520dF(int i, int i2, ArrayList arrayList, List list) {
        super(2);
        this.O = i2;
        this.P = list;
        this.Q = arrayList;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                GZ2.e(this.P, (ArrayList) this.Q, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.R | 1);
                GZ2.e(this.P, (ArrayList) this.Q, to, h2);
                return C0589Fq2.a;
        }
    }
}
