package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.FaceLockActivity;
import java.util.Set;

/* loaded from: classes.dex */
public final class Z70 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ FaceLockActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z70(FaceLockActivity faceLockActivity, int i) {
        super(2);
        this.O = i;
        this.P = faceLockActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        FaceLockActivity faceLockActivity = this.P;
        int i = 0;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    int i2 = FaceLockActivity.k0;
                    to.Z(1501300658, faceLockActivity.m());
                    String g = p13.g(R.string.settings_safety_lock_this_app, to);
                    String str = (String) faceLockActivity.i0.getValue();
                    if (AbstractC2396Xa2.p(str)) {
                        str = g;
                    }
                    Set set = AbstractC7746u80.a;
                    AbstractC6996r80.a(str, "app:".concat(faceLockActivity.m()), new Y70(faceLockActivity, i), new Y70(faceLockActivity, 1), null, null, null, null, to, 0, 240);
                    to.r(false);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2734a61.a(AbstractC1416Np2.o(-813958818, to2, new Z70(faceLockActivity, i)), to2, 6);
                }
                return c0589Fq2;
        }
    }
}
