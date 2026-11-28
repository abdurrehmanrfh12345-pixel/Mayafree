package defpackage;

/* loaded from: classes.dex */
public final class Z02 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3967f12 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z02(C3967f12 c3967f12, int i) {
        super(1);
        this.O = i;
        this.P = c3967f12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        switch (this.O) {
            case 0:
                this.P.W.i((int) (((C0411Dy0) obj).a >> 32));
                return C0589Fq2.a;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C3967f12 c3967f12 = this.P;
                ZG zg = c3967f12.P;
                float k = BU2.k(floatValue, zg.a, zg.b);
                boolean z = true;
                int i2 = c3967f12.N;
                if (i2 > 0 && (i = i2 + 1) >= 0) {
                    float f = k;
                    float f2 = f;
                    int i3 = 0;
                    while (true) {
                        float k2 = G03.k(zg.a, zg.b, i3 / i);
                        float f3 = k2 - k;
                        if (Math.abs(f3) <= f) {
                            f = Math.abs(f3);
                            f2 = k2;
                        }
                        if (i3 != i) {
                            i3++;
                        } else {
                            k = f2;
                        }
                    }
                }
                C2559Yp1 c2559Yp1 = c3967f12.Q;
                if (k == c2559Yp1.h()) {
                    z = false;
                } else {
                    if (k != c2559Yp1.h()) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = c3967f12.R;
                        if (interfaceC0543Ff0 != null) {
                            interfaceC0543Ff0.l(Float.valueOf(k));
                        } else {
                            c3967f12.d(k);
                        }
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = c3967f12.O;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                }
                return Boolean.valueOf(z);
            default:
                long j = ((C7891ui1) obj).a;
                C3967f12 c3967f122 = this.P;
                c3967f122.b(0.0f);
                c3967f122.Y.a();
                return C0589Fq2.a;
        }
    }
}
