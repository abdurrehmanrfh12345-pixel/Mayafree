package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: fK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4043fK1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4796iK1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4043fK1(C4796iK1 c4796iK1, String str, boolean z, CS cs) {
        super(2, cs);
        this.S = c4796iK1;
        this.T = str;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4043fK1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4043fK1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4796iK1 c4796iK1 = this.S;
                String str = this.T;
                boolean z = this.U;
                this.R = 1;
                if (C4796iK1.a(c4796iK1, str, z, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String str2 = this.S.i;
            if (str2 != null) {
                this.S.d.d(str2, "failed", "Research beech me ruk gayi: " + e2.getMessage());
            }
            this.S.g.i(Boolean.FALSE, this.T, "Research beech me ruk gayi: " + e2.getMessage());
        }
        return C0589Fq2.a;
    }
}
