package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: l11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5470l11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5470l11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5470l11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5470l11(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C3699dy c3699dy = this.S.S;
            if (c3699dy == null || c3699dy.l != null) {
                return c0589Fq2;
            }
            this.R = 1;
            RV rv = AbstractC7349sY.a;
            Object h = KX2.h(AbstractC5315kP0.a, new C2693Zx(c3699dy, null), this);
            if (h != enumC7579tT) {
                h = c0589Fq2;
            }
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        M92 m92 = MayaForegroundService.e6;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        if (this.S.Y) {
            MayaForegroundService mayaForegroundService = this.S;
            if (mayaForegroundService.O == null && !mayaForegroundService.d0) {
                this.S.Y = false;
                if (this.S.c0) {
                    this.S.S1("after the assistant pick", false, false);
                } else {
                    this.S.X2("scanner closed");
                }
            }
        }
        return c0589Fq2;
    }
}
