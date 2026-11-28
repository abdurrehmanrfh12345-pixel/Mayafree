package defpackage;

/* renamed from: lq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5675lq2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ EnumC5425kq2 S;
    public final /* synthetic */ AbstractActivityC3798eM T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5675lq2(AbstractActivityC3798eM abstractActivityC3798eM, CS cs, EnumC5425kq2 enumC5425kq2) {
        super(2, cs);
        this.S = enumC5425kq2;
        this.T = abstractActivityC3798eM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C5675lq2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5675lq2(this.T, cs, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            throw new RuntimeException();
        }
        LX2.c(obj);
        Object obj2 = new Object();
        M92 m92 = C6425oq2.d;
        C6000n9 c6000n9 = new C6000n9(this.S, obj2, this.T, 5);
        this.R = 1;
        m92.a(c6000n9, this);
        return enumC7579tT;
    }
}
