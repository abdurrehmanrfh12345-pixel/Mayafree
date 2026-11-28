package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class MS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((MS0) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, MS0] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.S = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RC1 rc1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            rc1 = (RC1) this.S;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc1 = (RC1) this.S;
            LX2.c(obj);
        }
        do {
            rc1.setValue(new Long(SystemClock.elapsedRealtime()));
            this.S = rc1;
            this.R = 1;
        } while (AbstractC4040fJ2.d(500L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
