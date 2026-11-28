package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class GY1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GY1(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2) {
        super(0);
        this.R = c9014zC2;
        this.S = mayaAccessibilityService;
        this.T = str;
        this.P = z;
        this.Q = z2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return new IY1(this.P, (PW) this.R, (JY1) this.S, (InterfaceC0543Ff0) this.T, this.Q);
            default:
                QB2 E = ((C9014zC2) this.R).E((MayaAccessibilityService) this.S, (String) this.T, this.P, this.Q);
                if (E != QB2.N) {
                    return E;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GY1(boolean z, PW pw, JY1 jy1, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2) {
        super(0);
        this.P = z;
        this.R = pw;
        this.S = jy1;
        this.T = interfaceC0543Ff0;
        this.Q = z2;
    }
}
