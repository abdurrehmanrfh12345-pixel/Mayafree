package defpackage;

import com.getmaya.android.ui.facelock.FaceLockActivity;
import java.util.Set;

/* loaded from: classes.dex */
public final class Y70 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ FaceLockActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y70(FaceLockActivity faceLockActivity, int i) {
        super(0);
        this.O = i;
        this.P = faceLockActivity;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                FaceLockActivity faceLockActivity = this.P;
                faceLockActivity.j0 = true;
                C8246w80 c8246w80 = C8246w80.a;
                Set set = AbstractC7746u80.a;
                String concat = "app:".concat(faceLockActivity.m());
                synchronized (c8246w80) {
                    C8246w80.e(Long.MAX_VALUE, concat);
                }
                faceLockActivity.finish();
                return C0589Fq2.a;
            default:
                FaceLockActivity.l(this.P);
                return C0589Fq2.a;
        }
    }
}
