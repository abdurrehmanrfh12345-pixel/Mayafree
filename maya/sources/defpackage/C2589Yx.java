package defpackage;

/* renamed from: Yx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2589Yx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2589Yx(C3699dy c3699dy, CS cs) {
        super(2, cs);
        this.S = c3699dy;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2589Yx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2589Yx(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3699dy c3699dy = this.S;
        if (i == 0) {
            LX2.c(obj);
            HF1 hf1 = c3699dy.b;
            if (hf1 == null) {
                return new C1134Kx("Abhi koi recording chal nahi rahi.", null, false);
            }
            c3699dy.b = null;
            hf1.close();
            this.R = 1;
            if (AbstractC4040fJ2.d(600L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EC1 ec1 = c3699dy.d;
        if (ec1 != null) {
            ec1.e();
        }
        C1237Lx c1237Lx = c3699dy.c;
        if (c1237Lx != null) {
            c1237Lx.c();
        }
        c3699dy.d = null;
        c3699dy.c = null;
        return c3699dy.f ? new C1134Kx("Video save karte waqt kuch gadbad ho gayi.", null, false) : new C1134Kx("Recording stop — video gallery (Movies/Maya) me save kar diya 🎥", c3699dy.e, true);
    }
}
