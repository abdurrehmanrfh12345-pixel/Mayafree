package defpackage;

import java.util.LinkedHashMap;

/* renamed from: uB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7759uB1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0959Jf0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7759uB1(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7759uB1) r((CS) obj2, (C0224Cd1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7759uB1 c7759uB1 = new C7759uB1(this.T, cs);
        c7759uB1.S = obj;
        return c7759uB1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0224Cd1 c0224Cd1 = (C0224Cd1) this.S;
            LX2.c(obj);
            return c0224Cd1;
        }
        LX2.c(obj);
        C0224Cd1 c0224Cd12 = new C0224Cd1(new LinkedHashMap(((C0224Cd1) this.S).a()), false);
        this.S = c0224Cd12;
        this.R = 1;
        return this.T.j(c0224Cd12, this) == enumC7579tT ? enumC7579tT : c0224Cd12;
    }
}
