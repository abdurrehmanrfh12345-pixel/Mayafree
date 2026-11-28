package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: lQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5568lQ extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ WP Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5568lQ(ArrayList arrayList, WP wp, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = arrayList;
        this.Q = wp;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    List list = this.P;
                    int i = 0;
                    for (Object obj4 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            TK.s();
                            throw null;
                        }
                        YP yp = (YP) obj4;
                        G03.e(this.Q.l(yp), i != TK.l(list), new C5318kQ(yp, this.R, 0), to, 8);
                        i = i2;
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    List list2 = this.P;
                    int i3 = 0;
                    for (Object obj5 : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            TK.s();
                            throw null;
                        }
                        YP yp2 = (YP) obj5;
                        G03.e(this.Q.l(yp2), i3 != TK.l(list2), new C5318kQ(yp2, this.R, 1), to2, 8);
                        i3 = i4;
                    }
                }
                return C0589Fq2.a;
        }
    }
}
