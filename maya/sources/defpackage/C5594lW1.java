package defpackage;

/* renamed from: lW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5594lW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5594lW1(int i, int i2, int i3, int i4, String str, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = i2;
        this.U = i3;
        this.V = i4;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5594lW1 c5594lW1 = (C5594lW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5594lW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5594lW1 c5594lW1 = new C5594lW1(this.S, this.T, this.U, this.V, this.W, cs);
        c5594lW1.R = obj;
        return c5594lW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        int i = this.S;
        if (i > 0) {
            c0224Cd1.e(IW1.b0, new Integer(i));
        }
        int i2 = this.T;
        if (i2 > 0) {
            c0224Cd1.e(IW1.c0, new Integer(i2));
        } else {
            c0224Cd1.d(IW1.c0);
        }
        int i3 = this.U;
        if (i3 > 0) {
            c0224Cd1.e(IW1.d0, new Integer(i3));
        } else {
            c0224Cd1.d(IW1.d0);
        }
        int i4 = this.V;
        if (i4 > 0) {
            c0224Cd1.e(IW1.e0, new Integer(i4));
        } else {
            c0224Cd1.d(IW1.e0);
        }
        String str = this.W;
        if (!AbstractC2396Xa2.p(str)) {
            c0224Cd1.e(IW1.f0, str);
        }
        return C0589Fq2.a;
    }
}
