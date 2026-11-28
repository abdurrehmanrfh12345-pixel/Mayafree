package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: r7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6991r7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8741y7 S;
    public final /* synthetic */ C8237w6 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6991r7(C8237w6 c8237w6, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = c8741y7;
        this.T = c8237w6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6991r7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6991r7(this.T, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C8237w6 c8237w6 = this.T;
        C8741y7 c8741y7 = this.S;
        try {
            try {
                try {
                    if (i == 0) {
                        LX2.c(obj);
                        this.R = 1;
                        c8741y7.getClass();
                        Object c = AbstractC5815mP0.c(new C5742m7(c8237w6, c8741y7, null), this);
                        if (c != enumC7579tT) {
                            c = c0589Fq2;
                        }
                        if (c == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                } catch (Throwable th) {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    interfaceC0543Ff0.l("AGENTIC turn crashed: " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(160, message) : null));
                }
                C8741y7.r(c8741y7, c8237w6);
                return c0589Fq2;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th2) {
            C8741y7.r(c8741y7, c8237w6);
            throw th2;
        }
    }
}
