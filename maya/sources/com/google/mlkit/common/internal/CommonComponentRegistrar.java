package com.google.mlkit.common.internal;

import defpackage.AbstractC8288wI2;
import defpackage.C0732Ha1;
import defpackage.C0940Ja1;
import defpackage.C1310Mp0;
import defpackage.C2366Wt0;
import defpackage.C3160bo0;
import defpackage.C3180bt0;
import defpackage.C6039nI2;
import defpackage.C7363sb1;
import defpackage.C7562tO2;
import defpackage.C8861yb;
import defpackage.C9101zY1;
import defpackage.IG;
import defpackage.InterfaceC4802iM;
import defpackage.NI2;
import defpackage.NU2;
import defpackage.RI1;
import defpackage.SI1;
import defpackage.SW;
import defpackage.UG;
import defpackage.VL;
import defpackage.X50;
import java.util.List;

/* loaded from: classes2.dex */
public class CommonComponentRegistrar implements InterfaceC4802iM {
    @Override // defpackage.InterfaceC4802iM
    public final List a() {
        VL vl = C9101zY1.b;
        C8861yb a = VL.a(C7363sb1.class);
        a.a(new SW(1, 0, C0732Ha1.class));
        a.Q = new C1310Mp0(19);
        VL b = a.b();
        C8861yb a2 = VL.a(C0940Ja1.class);
        a2.Q = new Object();
        VL b2 = a2.b();
        C8861yb a3 = VL.a(SI1.class);
        a3.a(new SW(2, 0, RI1.class));
        a3.Q = new C3180bt0(19);
        VL b3 = a3.b();
        C8861yb a4 = VL.a(X50.class);
        a4.a(new SW(1, 1, C0940Ja1.class));
        a4.Q = new C2366Wt0(19);
        VL b4 = a4.b();
        C8861yb a5 = VL.a(IG.class);
        a5.Q = new C3160bo0(20);
        VL b5 = a5.b();
        C8861yb a6 = VL.a(UG.class);
        a6.a(new SW(1, 0, IG.class));
        a6.Q = new C3180bt0(20);
        VL b6 = a6.b();
        C8861yb a7 = VL.a(C7562tO2.class);
        a7.a(new SW(1, 0, C0732Ha1.class));
        a7.Q = new C3160bo0(21);
        VL b7 = a7.b();
        C8861yb a8 = VL.a(RI1.class);
        a8.N = 1;
        a8.a(new SW(1, 1, C7562tO2.class));
        a8.Q = new C1310Mp0(21);
        VL b8 = a8.b();
        C6039nI2 c6039nI2 = AbstractC8288wI2.O;
        Object[] objArr = {vl, b, b2, b3, b4, b5, b6, b7, b8};
        NU2.e(objArr, 9);
        return new NI2(objArr, 9);
    }
}
