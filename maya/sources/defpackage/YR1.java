package defpackage;

/* loaded from: classes.dex */
public final class YR1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ SR1 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC6578pS1 R;
    public final /* synthetic */ InterfaceC6021nE0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YR1(SR1 sr1, int i, int i2, InterfaceC6578pS1 interfaceC6578pS1, InterfaceC6021nE0 interfaceC6021nE0) {
        super(0);
        this.O = sr1;
        this.P = i;
        this.Q = i2;
        this.R = interfaceC6578pS1;
        this.S = interfaceC6021nE0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        int intValue = ((Number) this.S.getValue()).intValue();
        InterfaceC6578pS1 interfaceC6578pS1 = this.R;
        boolean a = interfaceC6578pS1.a();
        boolean z = interfaceC6578pS1.k() == 1;
        SR1 sr1 = this.O;
        C2332Wk2 c2332Wk2 = sr1.f;
        int i = this.P;
        long l = c2332Wk2.l(i);
        int i2 = C4904il2.c;
        int i3 = (int) (l >> 32);
        C2332Wk2 c2332Wk22 = sr1.f;
        int f = c2332Wk22.f(i3);
        C2091Uc1 c2091Uc1 = c2332Wk22.b;
        if (f != intValue) {
            int i4 = c2091Uc1.f;
            i3 = intValue >= i4 ? c2332Wk22.i(i4 - 1) : c2332Wk22.i(intValue);
        }
        int i5 = (int) (l & 4294967295L);
        if (c2332Wk22.f(i5) != intValue) {
            int i6 = c2091Uc1.f;
            i5 = intValue >= i6 ? c2332Wk22.e(i6 - 1, false) : c2332Wk22.e(intValue, false);
        }
        int i7 = this.Q;
        if (i3 == i7) {
            return sr1.a(i5);
        }
        if (i5 == i7) {
            return sr1.a(i3);
        }
        if (!(a ^ z) ? i >= i3 : i > i5) {
            i3 = i5;
        }
        return sr1.a(i3);
    }
}
