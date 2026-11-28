package defpackage;

/* renamed from: o32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6229o32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public final /* synthetic */ C1569Pc T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6229o32(C1569Pc c1569Pc, CS cs) {
        super(2, cs);
        this.T = c1569Pc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6229o32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6229o32(this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:12:0x004d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        if (i2 == 0) {
            LX2.c(obj);
            i = 0;
            if (i >= 7) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            i = this.R;
            LX2.c(obj);
            i++;
            if (i >= 7) {
                Float f = new Float(0.0f);
                C0793Hp2 q = AbstractC4833iT2.q(60, 0, null, 6);
                this.S = 2;
                if (C1569Pc.c(this.T, f, q, null, this, 12) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            Float f2 = new Float(i % 2 == 0 ? 1.0f : -1.0f);
            C0793Hp2 q2 = AbstractC4833iT2.q(45, 0, null, 6);
            this.R = i;
            this.S = 1;
            if (C1569Pc.c(this.T, f2, q2, null, this, 12) == enumC7579tT) {
                return enumC7579tT;
            }
            i++;
            if (i >= 7) {
            }
        }
    }
}
