package defpackage;

import java.util.Collections;
import java.util.List;

/* renamed from: rP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7065rP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C8315wP1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7065rP1(C8315wP1 c8315wP1, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = c8315wP1;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7065rP1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7065rP1 c7065rP1 = new C7065rP1(this.S, this.T, this.U, this.V, cs);
        c7065rP1.R = obj;
        return c7065rP1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C8315wP1 c8315wP1 = this.S;
        String str = this.T;
        String str2 = this.U;
        String str3 = this.V;
        try {
            C7886uh0 c7886uh0 = new C7886uh0(IW1.g.d(c8315wP1.a).g(), null, 0, false, false, 62);
            List singletonList = Collections.singletonList(str3);
            boolean z = c7886uh0.c;
            rk1 = c7886uh0.b(c7886uh0.a(str, str2, singletonList, z), AbstractC6329oS2.a(str, singletonList.size(), str2), z ? c7886uh0.a(str, str2, singletonList, false) : null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
