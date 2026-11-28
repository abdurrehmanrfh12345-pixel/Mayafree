package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class A31 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2723a32 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A31(C2723a32 c2723a32, int i) {
        super(0);
        this.O = i;
        this.P = c2723a32;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C2723a32.N(this.P);
                return C0589Fq2.a;
            case 1:
                return this.P.T(false);
            default:
                List b = this.P.b.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : b) {
                    if (((C8970z12) obj).c()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C8970z12 c8970z12 = (C8970z12) it.next();
                    arrayList2.add(new C1727Qp1(c8970z12.a, c8970z12.h));
                }
                return arrayList2;
        }
    }
}
