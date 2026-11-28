package defpackage;

/* renamed from: jc0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5116jc0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ DY1 S;
    public final /* synthetic */ InterfaceC1047Kb0 T;
    public final /* synthetic */ InterfaceC1160Ld1 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5116jc0(DY1 dy1, InterfaceC1047Kb0 interfaceC1047Kb0, InterfaceC1160Ld1 interfaceC1160Ld1, Object obj, CS cs) {
        super(2, cs);
        this.S = dy1;
        this.T = interfaceC1047Kb0;
        this.U = interfaceC1160Ld1;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5116jc0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5116jc0(this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v3, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2 = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1047Kb0 interfaceC1047Kb0 = this.T;
        InterfaceC1160Ld1 interfaceC1160Ld1 = this.U;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                    this.R = 3;
                    if (interfaceC1047Kb0.a(interfaceC1160Ld1, this) == obj2) {
                        return obj2;
                    }
                    return C0589Fq2.a;
                }
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            LX2.c(obj);
            return C0589Fq2.a;
        }
        LX2.c(obj);
        C5435kt0 c5435kt0 = CY1.a;
        DY1 dy1 = this.S;
        if (dy1 == c5435kt0) {
            this.R = 1;
            if (interfaceC1047Kb0.a(interfaceC1160Ld1, this) == obj2) {
                return obj2;
            }
        } else if (dy1 == CY1.b) {
            C1880Sb2 g = ((AbstractC8462x0) interfaceC1160Ld1).g();
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            this.R = 2;
            if (AbstractC7070rQ2.j(g, abstractC8122vd2, this) == obj2) {
                return obj2;
            }
            this.R = 3;
            if (interfaceC1047Kb0.a(interfaceC1160Ld1, this) == obj2) {
            }
        } else {
            InterfaceC1047Kb0 h = AbstractC7070rQ2.h(dy1.a(((AbstractC8462x0) interfaceC1160Ld1).g()));
            C4867ic0 c4867ic0 = new C4867ic0(interfaceC1047Kb0, interfaceC1160Ld1, this.V, null);
            this.R = 4;
            if (AbstractC7070rQ2.d(h, c4867ic0, this) == obj2) {
                return obj2;
            }
        }
        return C0589Fq2.a;
    }
}
