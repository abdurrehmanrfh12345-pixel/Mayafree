package defpackage;

import android.os.SystemClock;

/* renamed from: g80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4245g80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ QL0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4245g80(QL0 ql0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = ql0;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4245g80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4245g80(this.S, this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        QL0 ql0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
            int i2 = AbstractC6996r80.b;
            if (((MB1) interfaceC1367Nd1.getValue()) != MB1.O) {
                return C0589Fq2.a;
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(500L, this) == enumC7579tT) {
            }
            ql0 = this.S;
            synchronized (ql0.a) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            ql0 = this.S;
            synchronized (ql0.a) {
                ql0.b.b(SystemClock.elapsedRealtime());
                ql0.a();
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            ql0 = this.S;
            synchronized (ql0.a) {
            }
        }
    }
}
