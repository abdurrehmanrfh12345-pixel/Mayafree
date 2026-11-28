package defpackage;

import java.io.File;
import java.util.List;

/* renamed from: uf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7878uf0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0204By1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7878uf0(C0204By1 c0204By1, int i) {
        super(0);
        this.O = i;
        this.P = c0204By1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0204By1 c0204By1 = this.P;
        switch (this.O) {
            case 0:
                c0204By1.t("retry");
                return c0589Fq2;
            case 1:
                c0204By1.t("retry");
                return c0589Fq2;
            case 2:
                c0204By1.t("retry");
                return c0589Fq2;
            case 3:
                c0204By1.t("retry");
                return c0589Fq2;
            case 4:
                c0204By1.t("retry");
                return c0589Fq2;
            case 5:
                C3271cF1 c3271cF1 = c0204By1.E;
                if (c3271cF1 != null && c0204By1.F) {
                    try {
                        int incrementAndGet = c0204By1.S.incrementAndGet();
                        List list = C2954az1.a;
                        c3271cF1.j(C2954az1.o(incrementAndGet));
                    } catch (Throwable unused) {
                    }
                }
                return c0589Fq2;
            case 6:
                return C4536hI0.w.r(c0204By1.a);
            case 7:
                C3271cF1 c3271cF12 = c0204By1.E;
                if (c3271cF12 != null && c0204By1.F) {
                    try {
                        int incrementAndGet2 = c0204By1.S.incrementAndGet();
                        List list2 = C2954az1.a;
                        c3271cF12.j(C2954az1.o(incrementAndGet2));
                    } catch (Throwable unused2) {
                    }
                }
                return c0589Fq2;
            case 8:
                return new C0728Gz1(new File(c0204By1.a.getFilesDir(), "play.json"));
            default:
                c0204By1.t("retry");
                return c0589Fq2;
        }
    }
}
