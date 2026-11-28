package defpackage;

import java.util.ArrayList;

/* renamed from: Ec0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427Ec0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7121rd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0427Ec0(C7121rd1 c7121rd1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c7121rd1;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0427Ec0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0427Ec0(this.S, this.T, cs);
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
            return C0589Fq2.a;
        }
        LX2.c(obj);
        ArrayList arrayList = new ArrayList();
        C8601xY1 c8601xY1 = this.S.a;
        C0323Dc0 c0323Dc0 = new C0323Dc0(arrayList, this.T, 0);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c0323Dc0, this);
        return enumC7579tT;
    }
}
