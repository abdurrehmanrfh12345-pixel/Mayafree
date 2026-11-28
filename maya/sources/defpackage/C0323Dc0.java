package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Dc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0323Dc0 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ List O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    public /* synthetic */ C0323Dc0(ArrayList arrayList, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        this.N = i;
        this.O = arrayList;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        switch (this.N) {
            case 0:
                InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) obj;
                boolean z = interfaceC1139Ky0 instanceof C0115Bc0;
                List list = this.O;
                if (z) {
                    list.add(interfaceC1139Ky0);
                } else if (interfaceC1139Ky0 instanceof C0219Cc0) {
                    list.remove(((C0219Cc0) interfaceC1139Ky0).a);
                }
                this.P.setValue(Boolean.valueOf(!list.isEmpty()));
                return C0589Fq2.a;
            default:
                InterfaceC1139Ky0 interfaceC1139Ky02 = (InterfaceC1139Ky0) obj;
                boolean z2 = interfaceC1139Ky02 instanceof SB1;
                List list2 = this.O;
                if (z2) {
                    list2.add(interfaceC1139Ky02);
                } else if (interfaceC1139Ky02 instanceof TB1) {
                    list2.remove(((TB1) interfaceC1139Ky02).a);
                } else if (interfaceC1139Ky02 instanceof RB1) {
                    list2.remove(((RB1) interfaceC1139Ky02).a);
                }
                this.P.setValue(Boolean.valueOf(!list2.isEmpty()));
                return C0589Fq2.a;
        }
    }
}
