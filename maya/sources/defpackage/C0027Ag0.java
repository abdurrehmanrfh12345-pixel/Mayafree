package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: Ag0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0027Ag0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ C2663Zp1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0027Ag0(CS cs, C2663Zp1 c2663Zp1, String str, String str2, List list) {
        super(2, cs);
        this.R = list;
        this.S = c2663Zp1;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0027Ag0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0027Ag0(cs, this.S, this.T, this.U, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = this.R;
        int size = list.size();
        C2663Zp1 c2663Zp1 = this.S;
        int h = c2663Zp1.h();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (size < h) {
            c2663Zp1.i(list.size());
            return c0589Fq2;
        }
        List F = SK.F(list, c2663Zp1.h());
        c2663Zp1.i(list.size());
        if (!F.isEmpty()) {
            Iterator it = F.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!VS2.p((NL1) it.next(), this.T, this.U)) {
                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.l0, 0.0f, 6);
                    break;
                }
            }
        }
        return c0589Fq2;
    }
}
