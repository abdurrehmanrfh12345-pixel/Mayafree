package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* renamed from: Tv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2064Tv2 extends CP2 {
    public final N2 O;

    public C2064Tv2(InterfaceC8199vx interfaceC8199vx, N2 n2) {
        super(interfaceC8199vx);
        this.O = n2;
    }

    @Override // defpackage.CP2, defpackage.InterfaceC8199vx
    public final InterfaceFutureC8790yJ0 m(int i, int i2, ArrayList arrayList) {
        InterfaceFutureC8790yJ0 c5196jw0;
        AbstractC9082zT2.d("Only support one capture config.", arrayList.size() == 1);
        Integer num = (Integer) ((C5458kz) arrayList.get(0)).b.d(C5458kz.j, 100);
        Objects.requireNonNull(num);
        int intValue = num.intValue();
        Integer num2 = (Integer) ((C5458kz) arrayList.get(0)).b.d(C5458kz.i, 0);
        Objects.requireNonNull(num2);
        int intValue2 = num2.intValue();
        C0556Fi1 c0556Fi1 = ((C1045Ka2) this.O.O).o;
        if (c0556Fi1 != null) {
            C3087bW c3087bW = (C3087bW) c0556Fi1.O;
            c3087bW.getClass();
            c5196jw0 = OJ2.g(AbstractC4853iY2.b(new YV(c3087bW, intValue, intValue2)));
        } else {
            c5196jw0 = new C5196jw0(new Exception("Failed to take picture: pipeline is not ready."), 1);
        }
        return OJ2.b(Collections.singletonList(c5196jw0));
    }
}
