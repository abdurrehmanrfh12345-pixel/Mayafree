package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: qB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6760qB1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0959Jf0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6760qB1(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6760qB1) r((CS) obj2, (C0224Cd1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6760qB1 c6760qB1 = new C6760qB1(this.T, cs);
        c6760qB1.S = obj;
        return c6760qB1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0224Cd1 c0224Cd1 = (C0224Cd1) this.S;
            this.R = 1;
            obj = this.T.j(c0224Cd1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C0224Cd1 c0224Cd12 = (C0224Cd1) obj;
        ((AtomicBoolean) c0224Cd12.b.O).set(true);
        return c0224Cd12;
    }
}
