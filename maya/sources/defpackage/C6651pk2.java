package defpackage;

/* renamed from: pk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6651pk2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public int S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C7121rd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6651pk2(InterfaceC1367Nd1 interfaceC1367Nd1, long j, C7121rd1 c7121rd1, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = j;
        this.V = c7121rd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6651pk2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6651pk2(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        SB1 sb1;
        SB1 sb12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C7121rd1 c7121rd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
        if (i == 0) {
            LX2.c(obj);
            SB1 sb13 = (SB1) interfaceC1367Nd12.getValue();
            if (sb13 != null) {
                RB1 rb1 = new RB1(sb13);
                if (c7121rd1 != null) {
                    this.R = interfaceC1367Nd12;
                    this.S = 1;
                    if (c7121rd1.a(rb1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            sb1 = new SB1(this.U);
            if (c7121rd1 != null) {
                this.R = sb1;
                this.S = 2;
                if (c7121rd1.a(sb1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                sb12 = sb1;
                sb1 = sb12;
            }
            interfaceC1367Nd12.setValue(sb1);
            return C0589Fq2.a;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb12 = (SB1) this.R;
            LX2.c(obj);
            sb1 = sb12;
            interfaceC1367Nd12.setValue(sb1);
            return C0589Fq2.a;
        }
        interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
        LX2.c(obj);
        interfaceC1367Nd1.setValue(null);
        sb1 = new SB1(this.U);
        if (c7121rd1 != null) {
        }
        interfaceC1367Nd12.setValue(sb1);
        return C0589Fq2.a;
    }
}
