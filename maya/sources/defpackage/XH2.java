package defpackage;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class XH2 extends AbstractBinderC5535lH2 {
    public final /* synthetic */ int b;
    public final /* synthetic */ C5885mg2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XH2(C5885mg2 c5885mg2, int i) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
        this.b = i;
        this.c = c5885mg2;
    }

    @Override // defpackage.AbstractBinderC5535lH2, defpackage.IH2
    public void d(Status status, C0944Jb1 c0944Jb1) {
        switch (this.b) {
            case 0:
                CJ2.c(status, c0944Jb1, this.c);
                return;
            default:
                super.d(status, c0944Jb1);
                return;
        }
    }

    @Override // defpackage.AbstractBinderC5535lH2, defpackage.IH2
    public void e(Status status, C1152Lb1 c1152Lb1) {
        switch (this.b) {
            case 1:
                CJ2.c(status, c1152Lb1, this.c);
                return;
            default:
                super.e(status, c1152Lb1);
                return;
        }
    }
}
