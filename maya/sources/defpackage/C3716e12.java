package defpackage;

/* renamed from: e12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3716e12 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3967f12 S;
    public final /* synthetic */ EnumC2407Xd1 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3716e12(C3967f12 c3967f12, O00 o00, CS cs) {
        super(2, cs);
        EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.O;
        this.S = c3967f12;
        this.T = enumC2407Xd1;
        this.U = o00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3716e12) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3716e12(this.S, (O00) this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3967f12 c3967f12 = this.S;
        if (i == 0) {
            LX2.c(obj);
            c3967f12.X.setValue(Boolean.TRUE);
            this.R = 1;
            C3371ce1 c3371ce1 = c3967f12.c0;
            c3371ce1.getClass();
            if (AbstractC5815mP0.c(new C3121be1(this.T, c3371ce1, this.U, c3967f12.b0, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        c3967f12.X.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
