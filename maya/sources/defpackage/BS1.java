package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public final class BS1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ PW P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BS1(PW pw, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = pw;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                long j = ((OZ) obj).a;
                float b = OZ.b(j);
                PW pw = this.P;
                this.Q.setValue(new C0411Dy0(OX2.a(pw.T(b), pw.T(OZ.a(j)))));
                return C0589Fq2.a;
            case 1:
                C7741u7 c7741u7 = new C7741u7((InterfaceC0439Ef0) obj, 12);
                BS1 bs1 = new BS1(this.P, this.Q, 0);
                if (AbstractC2809aP0.a()) {
                    return AbstractC2809aP0.b(c7741u7, bs1, Build.VERSION.SDK_INT == 28 ? C8947yw1.a : C0092Aw1.a);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            case 2:
                long j2 = ((OZ) obj).a;
                float b2 = OZ.b(j2);
                PW pw2 = this.P;
                this.Q.setValue(new C0411Dy0(OX2.a(pw2.T(b2), pw2.T(OZ.a(j2)))));
                return C0589Fq2.a;
            default:
                C7741u7 c7741u72 = new C7741u7((InterfaceC0439Ef0) obj, 15);
                BS1 bs12 = new BS1(this.P, this.Q, 2);
                if (AbstractC2809aP0.a()) {
                    return AbstractC2809aP0.b(c7741u72, bs12, Build.VERSION.SDK_INT == 28 ? C8947yw1.a : C0092Aw1.a);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
