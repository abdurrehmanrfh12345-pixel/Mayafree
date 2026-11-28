package defpackage;

/* renamed from: h72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4494h72 extends AbstractC5016jD0 implements InterfaceC1374Nf0 {
    public final /* synthetic */ InterfaceC7329sT O;
    public final /* synthetic */ C3354ca0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C6986r52 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4494h72(AS as, C3354ca0 c3354ca0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6986r52 c6986r52) {
        super(7);
        this.O = as;
        this.P = c3354ca0;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = c6986r52;
    }

    @Override // defpackage.InterfaceC1374Nf0
    public final Object d(String str, String str2, Integer num, Boolean bool, Boolean bool2, Object obj, Object obj2) {
        int intValue = num.intValue();
        boolean booleanValue = bool.booleanValue();
        boolean booleanValue2 = bool2.booleanValue();
        boolean booleanValue3 = ((Boolean) obj).booleanValue();
        boolean booleanValue4 = ((Boolean) obj2).booleanValue();
        C6986r52 c6986r52 = this.S;
        C3354ca0 c3354ca0 = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
        InterfaceC7329sT interfaceC7329sT = this.O;
        KX2.d(interfaceC7329sT, null, 0, new C4243g72(c3354ca0, str, str2, intValue, booleanValue, booleanValue2, booleanValue3, booleanValue4, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC7329sT, c6986r52, null), 3);
        return C0589Fq2.a;
    }
}
