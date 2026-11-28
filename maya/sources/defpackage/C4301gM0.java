package defpackage;

/* renamed from: gM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4301gM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0329Dd2 S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4301gM0(C0329Dd2 c0329Dd2, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4301gM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4301gM0(this.S, this.T, cs);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, TG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i = 0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i2 == 0) {
            LX2.c(obj);
            this.R = 1;
            InterfaceC2640Zj2 interfaceC2640Zj2 = this.T;
            C4803iM0 c4803iM0 = new C4803iM0(interfaceC2640Zj2, 0);
            C5052jM0 c5052jM0 = new C5052jM0(interfaceC2640Zj2, 0);
            C5052jM0 c5052jM02 = new C5052jM0(interfaceC2640Zj2, 1);
            K k = new K(interfaceC2640Zj2, 19);
            float f = AbstractC8463x00.a;
            Object b = AbstractC4574hR2.b(this.S, new C7213s00(C3309cP.g0, new Object(), null, new C6963r00(i, c4803iM0), k, c5052jM02, new C7741u7(c5052jM0, 1), null), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
