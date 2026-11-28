package defpackage;

import com.getmaya.android.ui.facelock.FaceLockActivity;

/* loaded from: classes.dex */
public final class X70 extends AbstractC2219Vi1 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X70(Object obj, int i) {
        super(false);
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.AbstractC2219Vi1
    public final void a() {
        switch (this.d) {
            case 0:
                FaceLockActivity.l((FaceLockActivity) this.e);
                return;
            case 1:
                ((C4526hF2) this.e).s();
                throw null;
            case 2:
                ((C5129jf1) this.e).k();
                return;
            default:
                ((InterfaceC0543Ff0) this.e).l(this);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X70(FaceLockActivity faceLockActivity) {
        super(true);
        this.d = 0;
        this.e = faceLockActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X70(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        super(z);
        this.d = 3;
        this.e = interfaceC0543Ff0;
    }
}
