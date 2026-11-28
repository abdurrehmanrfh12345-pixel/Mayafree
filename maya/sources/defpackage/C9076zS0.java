package defpackage;

/* renamed from: zS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9076zS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public int T;
    public final /* synthetic */ C3299cM1 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9076zS0(C3299cM1 c3299cM1, C8584xU0 c8584xU0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.U = c3299cM1;
        this.V = c8584xU0;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9076zS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9076zS0(this.U, (C8584xU0) this.V, this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004e -> B:12:0x004f). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        int i2 = 2;
        if (i == 0) {
            LX2.c(obj);
            if (this.U != null) {
                j = 750;
                if (i2 > 0) {
                }
            } else {
                this.T = 2;
                if (AbstractC4040fJ2.d(6000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else if (i == 1) {
            int i3 = this.S;
            long j2 = this.R;
            LX2.c(obj);
            j = j2;
            i2 = i3 - 1;
            if (i2 > 0) {
                Integer num = new Integer(i2);
                C4061fP c4061fP = TS0.a;
                this.W.setValue(num);
                C7882ug0.b(C7882ug0.a, EnumC3097bY1.m0, 0.0f, 6);
                this.R = j;
                this.S = i2;
                this.T = 1;
                if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                i3 = i2;
                i2 = i3 - 1;
                if (i2 > 0) {
                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.n0, 0.0f, 6);
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.V.a();
        return C0589Fq2.a;
    }
}
