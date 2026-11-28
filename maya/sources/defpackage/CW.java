package defpackage;

/* loaded from: classes.dex */
public final class CW implements InterfaceC4296gL {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ CW(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC4296gL
    public final long a() {
        switch (this.a) {
            case 0:
                EW ew = (EW) this.b;
                long a = ew.f0.a();
                if (a != 16) {
                    return a;
                }
                C7799uL1 c7799uL1 = (C7799uL1) AbstractC8216w03.b(ew, AbstractC9049zL1.b);
                if (c7799uL1 != null) {
                    long j = c7799uL1.a;
                    if (j != 16) {
                        return j;
                    }
                }
                return ((ZK) AbstractC8216w03.b(ew, AbstractC6072nR.a)).a;
            default:
                return ((DL1) this.b).c;
        }
    }
}
