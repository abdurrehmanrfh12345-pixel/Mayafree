package defpackage;

/* renamed from: sP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7315sP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8315wP1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7315sP1(C8315wP1 c8315wP1, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = c8315wP1;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7315sP1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7315sP1(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7065rP1 c7065rP1 = new C7065rP1(this.S, this.T, this.U, this.V, null);
            this.R = 1;
            obj = AbstractC6067nP2.e(25000L, c7065rP1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
