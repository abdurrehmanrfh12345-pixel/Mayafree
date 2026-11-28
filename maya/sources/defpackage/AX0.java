package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class AX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AX0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            IW1 d = IW1.g.d(this.S.getApplicationContext());
            this.R = 1;
            obj = AbstractC7070rQ2.i(d.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        MayaForegroundService mayaForegroundService = this.S;
        v41.getClass();
        mayaForegroundService.c0 = true;
        boolean z = v41.y;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z && this.S.i2()) {
            this.S.v1(R.string.system_status_standby_short);
            return c0589Fq2;
        }
        this.S.X2("boot standby off");
        return c0589Fq2;
    }
}
