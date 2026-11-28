package defpackage;

import android.content.Context;

/* renamed from: kP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5316kP1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5316kP1(Context context, float f, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = f;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                float floatValue = ((Number) this.R.getValue()).floatValue();
                float k = BU2.k(((Number) this.S.getValue()).floatValue(), 0.2f, 1.0f);
                float h = BU2.h(k / Math.max(this.Q, 0.1f), 1.0f) / 2.0f;
                float k2 = BU2.k(floatValue, h, 1.0f - h);
                float f = k / 2.0f;
                c0900Iq1.u(this.P, new C0692Gq1(0.5f - f, k2 - h, f + 0.5f, k2 + h));
                this.T.setValue(null);
                return C0589Fq2.a;
            default:
                C0900Iq1 c0900Iq12 = C0900Iq1.a;
                float floatValue2 = ((Number) this.R.getValue()).floatValue();
                float k3 = BU2.k(((Number) this.S.getValue()).floatValue(), 0.2f, 1.0f);
                float h2 = BU2.h(k3 / Math.max(this.Q, 0.1f), 1.0f) / 2.0f;
                float k4 = BU2.k(floatValue2, h2, 1.0f - h2);
                float f2 = k3 / 2.0f;
                c0900Iq12.u(this.P, new C0692Gq1(0.5f - f2, k4 - h2, f2 + 0.5f, k4 + h2));
                this.T.setValue(null);
                return C0589Fq2.a;
        }
    }
}
