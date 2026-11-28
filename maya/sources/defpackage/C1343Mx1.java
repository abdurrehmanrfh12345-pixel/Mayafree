package defpackage;

/* renamed from: Mx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1343Mx1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0204By1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ AbstractC4100fY2 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1343Mx1(C0204By1 c0204By1, String str, AbstractC4100fY2 abstractC4100fY2, int i, int i2) {
        super(0);
        this.O = i2;
        this.P = c0204By1;
        this.Q = str;
        this.R = abstractC4100fY2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0204By1 c0204By1 = this.P;
        AbstractC4100fY2 abstractC4100fY2 = this.R;
        String str = this.Q;
        int i = this.S;
        switch (this.O) {
            case 0:
                return c0204By1.w(new C6827qS0(str, abstractC4100fY2, Integer.valueOf(i)));
            default:
                C6827qS0 c6827qS0 = new C6827qS0(str, abstractC4100fY2, Integer.valueOf(i));
                C0555Fi0 c0555Fi0 = C0204By1.Y;
                return c0204By1.w(c6827qS0);
        }
    }
}
