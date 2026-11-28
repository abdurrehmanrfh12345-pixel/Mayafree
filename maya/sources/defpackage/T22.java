package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class T22 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T22(int i, boolean z) {
        super(1);
        this.O = i;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C8970z12 c8970z12 = (C8970z12) obj;
        List<C8720y12> list = c8970z12.m;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (C8720y12 c8720y12 : list) {
            if (c8720y12.b == this.O) {
                c8720y12 = C8720y12.a(c8720y12, null, null, this.P, 63);
            }
            arrayList.add(c8720y12);
        }
        return C8970z12.a(c8970z12, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
    }
}
