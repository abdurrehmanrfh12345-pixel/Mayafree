package defpackage;

import java.io.File;

/* renamed from: Go1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0684Go1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0996Jo1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0684Go1(C0996Jo1 c0996Jo1, int i) {
        super(0);
        this.O = i;
        this.P = c0996Jo1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0996Jo1 c0996Jo1 = this.P;
        switch (this.O) {
            case 0:
                RG rg = c0996Jo1.f;
                rg.j = false;
                rg.k = false;
                rg.o = true;
                return c0589Fq2;
            default:
                File file = W5.a;
                W5.c("AVATAR overlay videoFailed -> orb char=" + c0996Jo1.b.a);
                c0996Jo1.b();
                return c0589Fq2;
        }
    }
}
