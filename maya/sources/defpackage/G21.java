package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class G21 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G21(MayaForegroundService mayaForegroundService, int i) {
        super(0);
        this.O = i;
        this.P = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return this.P.P1;
            case 1:
                return C9061zO1.e.w(this.P.getApplicationContext());
            case 2:
                MayaForegroundService mayaForegroundService = this.P;
                return new C4506hA2(mayaForegroundService.getApplicationContext(), mayaForegroundService.N, new C3362cc0(mayaForegroundService, null, 4));
            default:
                return new C9014zC2(this.P.getApplicationContext());
        }
    }
}
