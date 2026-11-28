package defpackage;

import java.io.IOException;

/* renamed from: bF1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3021bF1 extends AbstractC5385kg2 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ C3271cF1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3021bF1(C3271cF1 c3271cF1, String str) {
        super(str, true);
        this.f = c3271cF1;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        switch (this.e) {
            case 0:
                C3271cF1 c3271cF1 = this.f;
                try {
                } catch (IOException e) {
                    c3271cF1.d(e, null);
                }
                return c3271cF1.k() ? 0L : -1L;
            default:
                this.f.a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3021bF1(C3271cF1 c3271cF1) {
        super(AbstractC6454oy.g(new StringBuilder(), c3271cF1.l, " writer"), true);
        this.f = c3271cF1;
    }
}
