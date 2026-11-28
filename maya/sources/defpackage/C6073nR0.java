package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6073nR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6323oR0 S;
    public final /* synthetic */ C6823qR0 T;
    public final /* synthetic */ ML U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6073nR0(C6323oR0 c6323oR0, C6823qR0 c6823qR0, NL nl, CS cs) {
        super(2, cs);
        this.S = c6323oR0;
        this.T = c6823qR0;
        this.U = nl;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6073nR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6073nR0(this.S, this.T, (NL) this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8072vR0 h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        try {
            if (i == 0) {
                LX2.c(obj);
                C6323oR0 c6323oR0 = this.S;
                C6823qR0 c6823qR0 = this.T;
                this.R = 1;
                obj = C6323oR0.a(c6323oR0, c6823qR0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            h = (C8072vR0) obj;
        } catch (CancellationException e) {
            ((C5004jA0) this.U).g(null);
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            String concat = "Kaam beech me ruk gaya: ".concat(message);
            String str = this.S.l;
            if (str != null) {
                this.S.e.d(str, "failed", concat);
            }
            this.S.l = null;
            C6323oR0 c6323oR02 = this.S;
            C6823qR0 c6823qR02 = this.T;
            c6323oR02.getClass();
            h = C6323oR0.h(c6823qR02, concat);
        }
        C6323oR0 c6323oR03 = this.S;
        ML ml = this.U;
        AtomicReference atomicReference = c6323oR03.n;
        EnumC2817aR0 enumC2817aR0 = EnumC2817aR0.N;
        EnumC2817aR0 enumC2817aR02 = EnumC2817aR0.O;
        while (true) {
            if (atomicReference.compareAndSet(enumC2817aR0, enumC2817aR02)) {
                break;
            }
            if (atomicReference.get() != enumC2817aR0) {
                z = false;
                break;
            }
        }
        C8072vR0 c8072vR0 = new C8072vR0(h.a, h.b, h.c, h.d, h.e, h.f, z);
        ((NL) ml).h0(c8072vR0);
        c6323oR03.j.l(c8072vR0);
        return C0589Fq2.a;
    }
}
