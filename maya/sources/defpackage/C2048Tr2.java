package defpackage;

import java.io.File;

/* renamed from: Tr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2048Tr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2360Wr2 S;
    public final /* synthetic */ C0801Hr2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2048Tr2(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, CS cs) {
        super(2, cs);
        this.S = c2360Wr2;
        this.T = c0801Hr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2048Tr2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2048Tr2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C2360Wr2 c2360Wr2 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            c2360Wr2.getClass();
            obj = KX2.h(AbstractC7349sY.b, new C2256Vr2(c2360Wr2, this.T, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        File file = (File) obj;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (file != null && (c2360Wr2.e.getValue() instanceof FZ)) {
            HZ hz = new HZ(file);
            M92 m92 = c2360Wr2.e;
            m92.getClass();
            m92.j(null, hz);
        }
        return c0589Fq2;
    }
}
