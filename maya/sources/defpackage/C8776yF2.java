package defpackage;

/* renamed from: yF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8776yF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ AF2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8776yF2(AF2 af2, CS cs) {
        super(2, cs);
        this.S = af2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8776yF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8776yF2(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C4105fa c4105fa = this.S.N;
            this.R = 1;
            Object a = c4105fa.d0.a(this);
            if (a != enumC7579tT) {
                a = c0589Fq2;
            }
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
