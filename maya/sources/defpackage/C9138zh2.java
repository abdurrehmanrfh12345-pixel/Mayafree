package defpackage;

import android.content.Context;

/* renamed from: zh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9138zh2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C3134bh2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9138zh2(Context context, C3134bh2 c3134bh2, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = c3134bh2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.P;
        C3134bh2 c3134bh2 = this.Q;
        switch (this.O) {
            case 0:
                C6139nh2 c6139nh2 = C6139nh2.a;
                C6139nh2.r(c3134bh2.a, context, false);
                return c0589Fq2;
            default:
                C6139nh2 c6139nh22 = C6139nh2.a;
                C6139nh2.r(c3134bh2.a, context, true);
                return c0589Fq2;
        }
    }
}
