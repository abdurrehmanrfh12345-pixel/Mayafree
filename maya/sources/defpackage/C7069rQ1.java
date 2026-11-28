package defpackage;

/* renamed from: rQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7069rQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7819uQ1 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7069rQ1(C7819uQ1 c7819uQ1, long j, CS cs) {
        super(2, cs);
        this.S = c7819uQ1;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7069rQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7069rQ1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            FQ1 fq1 = this.S.p0;
            EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.O;
            C6820qQ1 c6820qQ1 = new C6820qQ1(this.T, null);
            this.R = 1;
            if (fq1.e(enumC2407Xd1, c6820qQ1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
