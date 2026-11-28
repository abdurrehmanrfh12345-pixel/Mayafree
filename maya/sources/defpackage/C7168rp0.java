package defpackage;

import java.io.IOException;

/* renamed from: rp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7168rp0 extends AbstractC5385kg2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ C0063Ap0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7168rp0(String str, C0063Ap0 c0063Ap0, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = c0063Ap0;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        switch (this.e) {
            case 0:
                int i = this.g;
                int i2 = this.h;
                C0063Ap0 c0063Ap0 = this.f;
                c0063Ap0.getClass();
                try {
                    c0063Ap0.l0.w(i, i2, true);
                    return -1L;
                } catch (IOException e) {
                    c0063Ap0.c(2, 2, e);
                    return -1L;
                }
            default:
                C0063Ap0 c0063Ap02 = this.f;
                try {
                    c0063Ap02.l0.y(this.g, this.h);
                    return -1L;
                } catch (IOException e2) {
                    c0063Ap02.c(2, 2, e2);
                    return -1L;
                }
        }
    }
}
