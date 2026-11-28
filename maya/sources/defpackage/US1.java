package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class US1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C4832iT1 Q;
    public final /* synthetic */ InterfaceC0259Cm0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ US1(Context context, C4832iT1 c4832iT1, InterfaceC0259Cm0 interfaceC0259Cm0, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = c4832iT1;
        this.R = interfaceC0259Cm0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                U9 u9 = new U9(1, this.R, InterfaceC0259Cm0.class, "performHapticFeedback", "performHapticFeedback-CdsT49E(I)V", 0, 12);
                XS1.h(this.P, this.Q, u9);
                return C0589Fq2.a;
            default:
                U9 u92 = new U9(1, this.R, InterfaceC0259Cm0.class, "performHapticFeedback", "performHapticFeedback-CdsT49E(I)V", 0, 13);
                XS1.h(this.P, this.Q, u92);
                return C0589Fq2.a;
        }
    }
}
