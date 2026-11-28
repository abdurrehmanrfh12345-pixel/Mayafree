package defpackage;

import java.util.List;

/* renamed from: Hn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784Hn1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ List S;
    public final /* synthetic */ EnumC0576Fn1 T;
    public final /* synthetic */ JF0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0784Hn1(List list, EnumC0576Fn1 enumC0576Fn1, JF0 jf0, CS cs) {
        super(2, cs);
        this.S = list;
        this.T = enumC0576Fn1;
        this.U = jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0784Hn1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0784Hn1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int indexOf = this.S.indexOf(this.T);
            if (indexOf > 1) {
                this.R = 1;
                C4275gF2 c4275gF2 = JF0.x;
                if (this.U.j(indexOf - 1, 0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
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
