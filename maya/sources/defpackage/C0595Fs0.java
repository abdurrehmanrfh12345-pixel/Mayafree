package defpackage;

/* renamed from: Fs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0595Fs0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0595Fs0(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, int i, int i2) {
        super(2);
        this.T = c1854Rv0;
        this.R = str;
        this.U = interfaceC0216Cb1;
        this.Q = j;
        this.P = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.P | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.U;
                long j = this.Q;
                AbstractC0699Gs0.a((C1854Rv0) this.T, this.R, interfaceC0216Cb1, j, (TO) obj, h, this.S);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                String str = this.R;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.U;
                AbstractC2127Ul1.d((C4686ht2) this.T, this.P, this.Q, str, interfaceC0439Ef0, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0595Fs0(C4686ht2 c4686ht2, int i, long j, String str, InterfaceC0439Ef0 interfaceC0439Ef0, int i2) {
        super(2);
        this.T = c4686ht2;
        this.P = i;
        this.Q = j;
        this.R = str;
        this.U = interfaceC0439Ef0;
        this.S = i2;
    }
}
