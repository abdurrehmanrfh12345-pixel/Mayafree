package defpackage;

/* renamed from: s70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7242s70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0259Cm0 R;
    public final /* synthetic */ J92 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7242s70(InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = interfaceC0259Cm0;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7242s70 c7242s70 = (C7242s70) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7242s70.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7242s70(this.R, (InterfaceC1367Nd1) this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int i = AbstractC8992z70.b;
        if (((C8707xz) this.S.getValue()).f == EnumC2343Wn1.N) {
            ((C7447sw1) this.R).a(0);
        }
        return C0589Fq2.a;
    }
}
