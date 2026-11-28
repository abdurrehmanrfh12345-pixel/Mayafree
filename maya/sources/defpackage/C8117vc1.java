package defpackage;

/* renamed from: vc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8117vc1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4868ic1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8117vc1(C4868ic1 c4868ic1, CS cs) {
        super(2, cs);
        this.S = c4868ic1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8117vc1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8117vc1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4181ft c4181ft = this.S.b;
            this.R = 1;
            obj = c4181ft.r(this);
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
