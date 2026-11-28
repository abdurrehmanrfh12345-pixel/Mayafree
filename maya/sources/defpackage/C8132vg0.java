package defpackage;

/* renamed from: vg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8132vg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ EnumC3097bY1 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8132vg0(Object obj, Object obj2, EnumC3097bY1 enumC3097bY1, long j, CS cs) {
        super(2, cs);
        this.S = obj;
        this.T = obj2;
        this.U = enumC3097bY1;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8132vg0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8132vg0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        EnumC3097bY1 enumC3097bY1 = this.U;
        if (i == 0) {
            LX2.c(obj);
            Object obj2 = this.S;
            if (obj2 != null && !obj2.equals(this.T) && enumC3097bY1 != null) {
                long j = this.V;
                if (j > 0) {
                    this.R = 1;
                    if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        C7882ug0.b(C7882ug0.a, enumC3097bY1, 0.0f, 6);
        return c0589Fq2;
    }
}
