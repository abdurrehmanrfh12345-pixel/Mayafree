package defpackage;

import com.getmaya.android.R;

/* renamed from: r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6967r1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ TG P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6967r1(TG tg, String str, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = tg;
        this.Q = str;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                ((L9) this.P).b(new C9119zd(6, this.Q, null));
                this.R.setValue(Integer.valueOf(R.string.a11y_result_copied));
                return C0589Fq2.a;
            default:
                ((L9) this.P).b(new C9119zd(6, this.Q, null));
                this.R.setValue(Boolean.TRUE);
                return C0589Fq2.a;
        }
    }
}
