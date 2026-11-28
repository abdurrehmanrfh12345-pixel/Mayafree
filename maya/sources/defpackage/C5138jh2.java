package defpackage;

/* renamed from: jh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5138jh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5138jh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C6139nh2 c6139nh2 = C6139nh2.a;
                this.R = 1;
                if (C6139nh2.c(this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            if (C6139nh2.m()) {
                C6139nh2.i();
            }
            return C0589Fq2.a;
        } finally {
            C6139nh2.q.set(false);
            C6139nh2 c6139nh22 = C6139nh2.a;
            if (C6139nh2.m()) {
                C6139nh2.i();
            }
        }
    }
}
