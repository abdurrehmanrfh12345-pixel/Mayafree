package defpackage;

import androidx.compose.material3.internal.a;

/* renamed from: hb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4613hb1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IY1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4613hb1(IY1 iy1, CS cs) {
        super(2, cs);
        this.S = iy1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4613hb1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4613hb1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            JY1 jy1 = JY1.O;
            C6027nF2 c6027nF2 = this.S.c;
            Object b = a.b(c6027nF2, jy1, ((C2559Yp1) c6027nF2.k).h(), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
