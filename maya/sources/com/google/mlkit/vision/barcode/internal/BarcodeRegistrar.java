package com.google.mlkit.vision.barcode.internal;

import defpackage.AbstractC3587dV2;
import defpackage.AbstractC6051nL2;
import defpackage.C0732Ha1;
import defpackage.C4801iL2;
import defpackage.C5435kt0;
import defpackage.C7812uO2;
import defpackage.C8861yb;
import defpackage.InterfaceC4802iM;
import defpackage.RL2;
import defpackage.SW;
import defpackage.VL;
import defpackage.WQ2;
import defpackage.X50;
import java.util.List;

/* loaded from: classes2.dex */
public class BarcodeRegistrar implements InterfaceC4802iM {
    @Override // defpackage.InterfaceC4802iM
    public final List a() {
        C8861yb a = VL.a(WQ2.class);
        a.a(new SW(1, 0, C0732Ha1.class));
        a.Q = new C5435kt0(19);
        VL b = a.b();
        C8861yb a2 = VL.a(C7812uO2.class);
        a2.a(new SW(1, 0, WQ2.class));
        a2.a(new SW(1, 0, X50.class));
        a2.a(new SW(1, 0, C0732Ha1.class));
        a2.Q = new Object();
        VL b2 = a2.b();
        C4801iL2 c4801iL2 = AbstractC6051nL2.O;
        Object[] objArr = {b, b2};
        AbstractC3587dV2.f(objArr, 2);
        return new RL2(objArr, 2);
    }
}
