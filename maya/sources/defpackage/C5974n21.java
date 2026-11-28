package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: n21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5974n21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public AtomicReference R;
    public int S;
    public final /* synthetic */ AtomicReference T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ LL0 V;
    public final /* synthetic */ LA2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5974n21(AtomicReference atomicReference, MayaForegroundService mayaForegroundService, LL0 ll0, LA2 la2, CS cs) {
        super(2, cs);
        this.T = atomicReference;
        this.U = mayaForegroundService;
        this.V = ll0;
        this.W = la2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5974n21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5974n21(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        AtomicReference atomicReference;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            AtomicReference atomicReference2 = this.T;
            this.R = atomicReference2;
            this.S = 1;
            Object k = MayaForegroundService.k(this.U, this.V, this.W, this);
            if (k == enumC7579tT) {
                return enumC7579tT;
            }
            atomicReference = atomicReference2;
            obj = k;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicReference = this.R;
            LX2.c(obj);
        }
        atomicReference.set(obj);
        return C0589Fq2.a;
    }
}
