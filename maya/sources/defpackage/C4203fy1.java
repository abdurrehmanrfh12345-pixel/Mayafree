package defpackage;

/* renamed from: fy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4203fy1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4203fy1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4203fy1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4203fy1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        C3299cM1 c3299cM1 = (C3299cM1) this.R.h.getValue();
        if (c3299cM1 != null) {
            if (!TX2.b(c3299cM1.a, this.S)) {
                c3299cM1 = null;
            }
            if (c3299cM1 != null) {
                i = c3299cM1.f;
                return new Integer(i + 1);
            }
        }
        i = -2;
        return new Integer(i + 1);
    }
}
