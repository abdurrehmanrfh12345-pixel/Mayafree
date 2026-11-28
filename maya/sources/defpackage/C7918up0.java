package defpackage;

import java.io.IOException;

/* renamed from: up0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7918up0 extends AbstractC5385kg2 {
    public final /* synthetic */ C0063Ap0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ C1945Ss g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7918up0(String str, C0063Ap0 c0063Ap0, int i, C1945Ss c1945Ss, int i2, boolean z) {
        super(str, true);
        this.e = c0063Ap0;
        this.f = i;
        this.g = c1945Ss;
        this.h = i2;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        try {
            C7562tO2 c7562tO2 = this.e.Y;
            C1945Ss c1945Ss = this.g;
            int i = this.h;
            c7562tO2.getClass();
            c1945Ss.r(i);
            this.e.l0.y(this.f, 9);
            synchronized (this.e) {
                this.e.n0.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
