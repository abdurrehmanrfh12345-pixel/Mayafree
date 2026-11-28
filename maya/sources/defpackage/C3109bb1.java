package defpackage;

/* renamed from: bb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3109bb1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IY1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3109bb1(IY1 iy1, CS cs) {
        super(2, cs);
        this.S = iy1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3109bb1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3109bb1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            IY1 iy1 = this.S;
            C8064vP0 f = iy1.c.f();
            JY1 jy1 = JY1.P;
            if (!f.a.containsKey(jy1)) {
                jy1 = JY1.O;
            }
            Object a = IY1.a(iy1, jy1, this);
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
