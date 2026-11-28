package defpackage;

import androidx.work.CoroutineWorker;

/* renamed from: wT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8329wT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ CoroutineWorker S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8329wT(CoroutineWorker coroutineWorker, CS cs) {
        super(2, cs);
        this.S = coroutineWorker;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8329wT) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8329wT(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        CoroutineWorker coroutineWorker = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                obj = coroutineWorker.f(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            coroutineWorker.S.j((CJ0) obj);
        } catch (Throwable th) {
            coroutineWorker.S.k(th);
        }
        return C0589Fq2.a;
    }
}
