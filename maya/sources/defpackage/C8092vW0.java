package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: vW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8092vW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public MayaForegroundService R;
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8092vW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8092vW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8092vW0(this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            MayaForegroundService mayaForegroundService2 = this.T;
            IW1 d = IW1.g.d(mayaForegroundService2.getApplicationContext());
            this.R = mayaForegroundService2;
            this.S = 1;
            Object i2 = AbstractC7070rQ2.i(d.f, this);
            if (i2 == enumC7579tT) {
                return enumC7579tT;
            }
            mayaForegroundService = mayaForegroundService2;
            obj = i2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaForegroundService = this.R;
            LX2.c(obj);
        }
        ((V41) obj).getClass();
        mayaForegroundService.c0 = true;
        if (this.T.c0) {
            MayaForegroundService mayaForegroundService3 = this.T;
            if (mayaForegroundService3.O == null && !mayaForegroundService3.d0) {
                this.T.v1(R.string.system_status_standby_short);
            }
        } else if (this.T.d0) {
            MayaForegroundService mayaForegroundService4 = this.T;
            F82 f82 = mayaForegroundService4.j0;
            if (f82 != null) {
                f82.g(null);
            }
            mayaForegroundService4.j0 = null;
            F82 f822 = this.T.k0;
            if (f822 != null) {
                f822.g(null);
            }
            F82 f823 = this.T.h0;
            if (f823 != null) {
                f823.g(null);
            }
            C0105Az2 c0105Az2 = this.T.f0;
            if (c0105Az2 != null) {
                c0105Az2.d();
            }
            MayaForegroundService mayaForegroundService5 = this.T;
            mayaForegroundService5.f0 = null;
            mayaForegroundService5.d0 = false;
            M92 m92 = MayaForegroundService.t6;
            Boolean bool = Boolean.FALSE;
            m92.getClass();
            m92.j(null, bool);
            M92 m922 = MayaForegroundService.D5;
            EnumC5732m41 enumC5732m41 = EnumC5732m41.N;
            m922.getClass();
            m922.j(null, enumC5732m41);
            MayaForegroundService mayaForegroundService6 = this.T;
            if (mayaForegroundService6.O == null) {
                mayaForegroundService6.X2("wake pref off");
            }
        }
        return C0589Fq2.a;
    }
}
