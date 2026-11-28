package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class NN1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C6264oC1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN1(Context context, C6264oC1 c6264oC1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c6264oC1;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NN1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NN1(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C3699dy c3699dy;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            String str = (String) this.U.getValue();
            this.R = 1;
            obj = c3160bo0.w(this, context, str);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            C3160bo0 c3160bo02 = MayaForegroundService.p5;
            YB1 surfaceProvider = this.T.getSurfaceProvider();
            MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
            if (mayaForegroundService != null && (c3699dy = mayaForegroundService.S) != null) {
                c3699dy.o = surfaceProvider;
                ZB1 zb1 = c3699dy.i;
                if (zb1 != null) {
                    zb1.E(surfaceProvider);
                }
            }
        } else {
            this.V.setValue(AbstractC8320wQ2.h(context, R.string.shell_scan_camera_busy, new Object[0]));
        }
        return C0589Fq2.a;
    }
}
