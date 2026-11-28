package defpackage;

import java.io.IOException;

/* renamed from: zp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9168zp0 extends AbstractC5385kg2 {
    public final /* synthetic */ C0063Ap0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9168zp0(String str, C0063Ap0 c0063Ap0, int i, long j) {
        super(str, true);
        this.e = c0063Ap0;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        C0063Ap0 c0063Ap0 = this.e;
        try {
            c0063Ap0.l0.z(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            c0063Ap0.d(e);
            return -1L;
        }
    }
}
