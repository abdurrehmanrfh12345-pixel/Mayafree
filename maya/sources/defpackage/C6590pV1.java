package defpackage;

import android.content.Context;

/* renamed from: pV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6590pV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ IW1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6590pV1(IW1 iw1, CS cs) {
        super(2, cs);
        this.T = iw1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6590pV1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6590pV1 c6590pV1 = new C6590pV1(this.T, cs);
        c6590pV1.S = obj;
        return c6590pV1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        IW1 iw1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 iw12 = this.T;
                C0868Ii1 c0868Ii1 = AbstractC6814qP.a;
                Context context = iw12.a;
                this.S = iw12;
                this.R = 1;
                Object h = KX2.h(AbstractC7349sY.b, new C6564pP(context, null), this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                iw1 = iw12;
                obj = h;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iw1 = (IW1) this.S;
                LX2.c(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                UU1 uu1 = IW1.g;
                iw1.A();
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
