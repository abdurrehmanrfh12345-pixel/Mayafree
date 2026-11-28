package defpackage;

import androidx.compose.material3.a;

/* renamed from: Rl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1816Rl2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2024Tl2 S;
    public final /* synthetic */ float T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1816Rl2(C2024Tl2 c2024Tl2, float f, CS cs) {
        super(2, cs);
        this.S = c2024Tl2;
        this.T = f;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1816Rl2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1816Rl2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C2024Tl2 c2024Tl2 = this.S;
            C1569Pc c1569Pc = c2024Tl2.d0;
            if (c1569Pc != null) {
                Float f = new Float(this.T);
                InterfaceC6370od interfaceC6370od = c2024Tl2.c0 ? a.f : a.g;
                this.R = 1;
                obj = C1569Pc.c(c1569Pc, f, interfaceC6370od, null, this, 12);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        return C0589Fq2.a;
    }
}
