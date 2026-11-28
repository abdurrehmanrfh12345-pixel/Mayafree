package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* loaded from: classes.dex */
public final class BA2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ WatchmanActivity P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BA2(WatchmanActivity watchmanActivity, String str, int i) {
        super(2);
        this.O = i;
        this.P = watchmanActivity;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    WatchmanActivity watchmanActivity = this.P;
                    InterfaceC1367Nd1 b = AbstractC6217o03.b(watchmanActivity.h0, to);
                    int i = ((C8006vA2) b.getValue()).a;
                    int i2 = ((C8006vA2) b.getValue()).b;
                    String str = ((C8006vA2) b.getValue()).c;
                    int i3 = ((C8006vA2) b.getValue()).d;
                    Integer num = ((C8006vA2) b.getValue()).e;
                    boolean z = AbstractC3587dV2.e(watchmanActivity).b != 4;
                    WatchmanActivity.m(this.P, i, i2, str, i3, num, this.Q, z, new AA2(watchmanActivity, 0), new AA2(watchmanActivity, 1), to, 1073741824);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2734a61.a(AbstractC1416Np2.o(1185565016, to2, new BA2(this.P, this.Q, 0)), to2, 6);
                }
                return C0589Fq2.a;
        }
    }
}
