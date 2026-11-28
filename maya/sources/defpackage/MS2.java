package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class MS2 {
    public static C1854Rv0 a;

    public static final void a(C2091Uc1 c2091Uc1, InterfaceC2489Xy interfaceC2489Xy, AbstractC1321Ms abstractC1321Ms, float f, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i) {
        ArrayList arrayList = c2091Uc1.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i2);
            c1935Sp1.a.g(interfaceC2489Xy, abstractC1321Ms, f, c4601hY1, c2224Vj2, abstractC3213c10, i);
            interfaceC2489Xy.f(0.0f, c1935Sp1.a.b());
        }
    }
}
