package defpackage;

/* loaded from: classes.dex */
public final class QN1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QN1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QN1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new QN1(this.S, (InterfaceC1367Nd1) this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0034 -> B:5:0x0037). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1367Nd1.setValue(0);
            if (AbstractC5853mY2.d((InterfaceC1367Nd1) this.T)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
            if (AbstractC5853mY2.d((InterfaceC1367Nd1) this.T)) {
                this.R = 1;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
                if (AbstractC5853mY2.d((InterfaceC1367Nd1) this.T)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
