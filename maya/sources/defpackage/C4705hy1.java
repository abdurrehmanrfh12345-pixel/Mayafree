package defpackage;

/* renamed from: hy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4705hy1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4705hy1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4705hy1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4705hy1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RL1 g;
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        C3299cM1 c3299cM1 = (C3299cM1) c0204By1.h.getValue();
        String str = null;
        if (c3299cM1 == null || !TX2.b(c3299cM1.a, this.S)) {
            c3299cM1 = null;
        }
        M92 m92 = c0204By1.d;
        C5756mA1 c5756mA1 = ((C0308Cy1) m92.getValue()).a;
        String str2 = c5756mA1 != null ? c5756mA1.a : null;
        if (str2 == null) {
            str2 = "";
        }
        if (c3299cM1 != null && (g = c3299cM1.g(str2)) != null) {
            str = g.a;
        }
        String str3 = str != null ? str : "";
        return new C7420sp2(c3299cM1, Boolean.valueOf(((C0308Cy1) m92.getValue()).d(str3)), Boolean.valueOf(((C0308Cy1) m92.getValue()).c(str3)));
    }
}
