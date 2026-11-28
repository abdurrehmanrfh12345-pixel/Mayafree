package com.google.mlkit.vision.common.internal;

import defpackage.AbstractC1675Qc1;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC8098vX2;
import defpackage.C1779Rc1;
import defpackage.C3963f03;
import defpackage.C5595lW2;
import defpackage.C8356wZ2;
import defpackage.C8861yb;
import defpackage.InterfaceC4802iM;
import defpackage.SW;
import defpackage.VL;
import java.util.List;

/* loaded from: classes2.dex */
public class VisionCommonRegistrar implements InterfaceC4802iM {
    @Override // defpackage.InterfaceC4802iM
    public final List a() {
        C8861yb a = VL.a(C1779Rc1.class);
        a.a(new SW(2, 0, AbstractC1675Qc1.class));
        a.Q = C8356wZ2.f0;
        Object[] objArr = {a.b()};
        for (int i = 0; i < 1; i++) {
            C5595lW2 c5595lW2 = AbstractC8098vX2.O;
            if (objArr[i] == null) {
                throw new NullPointerException(AbstractC4244g8.j("at index ", i));
            }
        }
        C5595lW2 c5595lW22 = AbstractC8098vX2.O;
        return new C3963f03(objArr, 1);
    }
}
