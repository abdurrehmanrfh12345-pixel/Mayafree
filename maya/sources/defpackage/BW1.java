package defpackage;

/* loaded from: classes.dex */
public final class BW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ EnumC0392Dt1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BW1(EnumC0392Dt1 enumC0392Dt1, String str, CS cs) {
        super(2, cs);
        this.S = enumC0392Dt1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        BW1 bw1 = (BW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        bw1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        BW1 bw1 = new BW1(this.S, this.T, cs);
        bw1.R = obj;
        return bw1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        int ordinal = this.S.ordinal();
        String str = this.T;
        if (ordinal == 0) {
            c0224Cd1.e(IW1.j, str);
        } else if (ordinal == 1) {
            c0224Cd1.e(IW1.Y, str);
        } else if (ordinal == 2) {
            c0224Cd1.e(IW1.Z, str);
        } else if (ordinal == 3) {
            c0224Cd1.e(IW1.a0, str);
        }
        return C0589Fq2.a;
    }
}
