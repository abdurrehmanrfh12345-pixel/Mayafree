package defpackage;

import java.util.Collections;

/* renamed from: jD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5018jD2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5269kD2 S;
    public final /* synthetic */ AbstractC2707a00 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5018jD2(C5269kD2 c5269kD2, AbstractC2707a00 abstractC2707a00, CS cs) {
        super(2, cs);
        this.S = c5269kD2;
        this.T = abstractC2707a00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5018jD2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5018jD2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3208c00 c3208c00 = C5269kD2.n;
            this.S.getClass();
            C3208c00 c3208c002 = C5269kD2.n;
            WZ wz = (WZ) this.T;
            this.R = 1;
            c3208c002.getClass();
            obj = c3208c002.a((NL) wz.a, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return Collections.singletonList(obj);
    }
}
