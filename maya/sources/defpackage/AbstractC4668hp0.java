package defpackage;

import java.io.IOException;

/* renamed from: hp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC4668hp0 implements InterfaceC6994r72 {
    public final C8374we0 N;
    public boolean O;
    public final /* synthetic */ C2872af P;

    public AbstractC4668hp0(C2872af c2872af) {
        this.P = c2872af;
        this.N = new C8374we0(((InterfaceC5434kt) c2872af.d).f());
    }

    @Override // defpackage.InterfaceC6994r72
    public long X(C1945Ss c1945Ss, long j) {
        C2872af c2872af = this.P;
        try {
            return ((InterfaceC5434kt) c2872af.d).X(c1945Ss, j);
        } catch (IOException e) {
            ((WE1) c2872af.c).k();
            c();
            throw e;
        }
    }

    public final void c() {
        C2872af c2872af = this.P;
        int i = c2872af.a;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + c2872af.a);
        }
        C8374we0 c8374we0 = this.N;
        C3655dm2 c3655dm2 = c8374we0.e;
        c8374we0.e = C3655dm2.d;
        c3655dm2.a();
        c3655dm2.b();
        c2872af.a = 6;
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.N;
    }
}
