package defpackage;

/* renamed from: cy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3451cy1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3451cy1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3451cy1 c3451cy1 = (C3451cy1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3451cy1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3451cy1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        int i = c0204By1.O - 1;
        if (i < 0) {
            i = 0;
        }
        c0204By1.O = i;
        if (i == 0) {
            c0204By1.o("screen gone");
        }
        return C0589Fq2.a;
    }
}
