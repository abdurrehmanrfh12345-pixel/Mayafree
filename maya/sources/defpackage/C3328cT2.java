package defpackage;

/* renamed from: cT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3328cT2 extends AbstractC8804yM2 implements NN2 {
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3328cT2(int i, IM2 im2) {
        super(im2);
        this.P = i;
    }

    @Override // defpackage.AbstractC8804yM2
    public /* bridge */ /* synthetic */ IM2 d() {
        switch (this.P) {
            case 0:
                return h();
            default:
                return super.d();
        }
    }

    @Override // defpackage.AbstractC8804yM2
    public /* bridge */ /* synthetic */ AbstractC4299gL2 e() {
        switch (this.P) {
            case 0:
                return h();
            default:
                return super.e();
        }
    }

    @Override // defpackage.AbstractC8804yM2
    public void g() {
        switch (this.P) {
            case 0:
                super.g();
                IM2 im2 = this.O;
                if (((BM2) im2).zzb != C6305oM2.d) {
                    BM2 bm2 = (BM2) im2;
                    bm2.zzb = bm2.zzb.clone();
                    return;
                }
                return;
            default:
                super.g();
                return;
        }
    }

    public BM2 h() {
        if (!((BM2) this.O).k()) {
            return (BM2) this.O;
        }
        ((BM2) this.O).zzb.d();
        return (BM2) super.d();
    }
}
