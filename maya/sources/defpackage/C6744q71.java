package defpackage;

import android.os.Debug;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: q71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6744q71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ AtomicLong T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6744q71(AtomicLong atomicLong, CS cs) {
        super(2, cs);
        this.T = atomicLong;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6744q71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6744q71 c6744q71 = new C6744q71(this.T, cs);
        c6744q71.S = obj;
        return c6744q71;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        while (AbstractC5815mP0.d(interfaceC7329sT)) {
            long pss = Debug.getPss();
            AtomicLong atomicLong = this.T;
            if (pss > atomicLong.get()) {
                atomicLong.set(pss);
            }
            this.S = interfaceC7329sT;
            this.R = 1;
            if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
