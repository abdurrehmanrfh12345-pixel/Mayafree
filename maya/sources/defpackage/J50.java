package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class J50 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ I50 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J50(I50 i50, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = i50;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                this.Q.setValue(bool);
                this.P.d(booleanValue);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                if (mayaForegroundService != null) {
                    mayaForegroundService.b3();
                }
                return C0589Fq2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                this.Q.setValue(bool2);
                AbstractC4244g8.p(this.P.a, "_speak_asleep", booleanValue2);
                return C0589Fq2.a;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                this.Q.setValue(bool3);
                AbstractC4244g8.p(this.P.a, "_speak_when_silent", booleanValue3);
                return C0589Fq2.a;
        }
    }
}
