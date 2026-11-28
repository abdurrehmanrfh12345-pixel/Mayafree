package defpackage;

import java.util.List;

/* renamed from: u41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7731u41 implements InterfaceC7666to2 {
    public final /* synthetic */ InterfaceC7666to2 a;
    public final /* synthetic */ InterfaceC7666to2 b;
    public final /* synthetic */ C8741y7 c;

    public C7731u41(InterfaceC7666to2 interfaceC7666to2, C8741y7 c8741y7) {
        this.b = interfaceC7666to2;
        this.c = c8741y7;
        this.a = interfaceC7666to2;
    }

    @Override // defpackage.InterfaceC7666to2
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.InterfaceC7666to2
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.InterfaceC7666to2
    public final void c(int i, String str) {
        this.a.c(i, str);
    }

    @Override // defpackage.InterfaceC7666to2
    public final void d(String str) {
        C8741y7 c8741y7 = this.c;
        if (!c8741y7.t0) {
            long longValue = ((Number) c8741y7.x.a()).longValue();
            if (c8741y7.K == 0 || longValue - c8741y7.L > 1500) {
                c8741y7.K = longValue;
            }
            c8741y7.L = longValue;
            C0070Ar c0070Ar = c8741y7.a;
            c0070Ar.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - c0070Ar.r >= 1000) {
                c0070Ar.r = currentTimeMillis;
                List list = O7.q;
                LR2.g(60000L, c0070Ar.f, c0070Ar.a);
            }
            c8741y7.T0();
        }
        this.b.d(str);
    }

    @Override // defpackage.InterfaceC7666to2
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.InterfaceC7666to2
    public final C7916uo2 f() {
        return this.a.f();
    }

    @Override // defpackage.InterfaceC7666to2
    public final void g(long j) {
        this.a.g(j);
    }

    @Override // defpackage.InterfaceC7666to2
    public final void h(String str) {
        this.a.h(str);
    }

    @Override // defpackage.InterfaceC7666to2
    public final void i(String str) {
        this.a.i(str);
    }

    @Override // defpackage.InterfaceC7666to2
    public final void j(int i, String str) {
        this.a.j(i, str);
    }
}
