package defpackage;

import java.util.List;

/* renamed from: fz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4207fz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4207fz1(CS cs, C2663Zp1 c2663Zp1, String str, String str2, List list) {
        super(2, cs);
        this.R = list;
        this.S = str;
        this.T = str2;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4207fz1 c4207fz1 = (C4207fz1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4207fz1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        String str = this.T;
        return new C4207fz1(cs, this.U, this.S, str, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = this.R;
        NL1 nl1 = (NL1) SK.T(list);
        C2663Zp1 c2663Zp1 = this.U;
        if (c2663Zp1.h() >= 0 && list.size() > c2663Zp1.h() && nl1 != null && !VS2.p(nl1, this.S, this.T)) {
            C7882ug0.b(C7882ug0.a, EnumC3097bY1.l0, 0.0f, 6);
        }
        c2663Zp1.i(list.size());
        return C0589Fq2.a;
    }
}
