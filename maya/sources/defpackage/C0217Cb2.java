package defpackage;

/* renamed from: Cb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0217Cb2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EnumC5114jb2 P;
    public final /* synthetic */ IW1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0217Cb2(EnumC5114jb2 enumC5114jb2, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = enumC5114jb2;
        this.Q = iw1;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                EnumC5114jb2 enumC5114jb2 = this.P;
                interfaceC1367Nd1.setValue(enumC5114jb2);
                this.Q.m().edit().putString("subagent_spread", enumC5114jb2.N).apply();
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                EnumC5114jb2 enumC5114jb22 = this.P;
                interfaceC1367Nd12.setValue(enumC5114jb22);
                this.Q.m().edit().putString("subagent_spread", enumC5114jb22.N).apply();
                return C0589Fq2.a;
        }
    }
}
