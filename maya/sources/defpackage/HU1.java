package defpackage;

/* loaded from: classes.dex */
public final class HU1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ EnumC2685Zv R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HU1(String str, InterfaceC0216Cb1 interfaceC0216Cb1, EnumC2685Zv enumC2685Zv, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = enumC2685Zv;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.Q;
                EnumC2685Zv enumC2685Zv = this.R;
                AbstractC5106jZ2.a(this.P, interfaceC0216Cb1, enumC2685Zv, (TO) obj, h, this.T);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb12 = this.Q;
                EnumC2685Zv enumC2685Zv2 = this.R;
                AbstractC5106jZ2.a(this.P, interfaceC0216Cb12, enumC2685Zv2, (TO) obj, h2, this.T);
                return C0589Fq2.a;
        }
    }
}
