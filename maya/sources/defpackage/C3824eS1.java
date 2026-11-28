package defpackage;

import androidx.compose.ui.input.pointer.SuspendPointerInputElement;

/* renamed from: eS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3824eS1 implements II1 {
    public final long N;
    public final CS1 O;
    public final long P;
    public C7700tx0 Q;
    public C2507Yc1 R;
    public final InterfaceC0216Cb1 S;

    public C3824eS1(long j, CS1 cs1, long j2) {
        C7700tx0 c7700tx0 = C7700tx0.Q;
        this.N = j;
        this.O = cs1;
        this.P = j2;
        this.Q = c7700tx0;
        C3574dS1 c3574dS1 = new C3574dS1(this, 0);
        C4075fS1 c4075fS1 = new C4075fS1(c3574dS1, cs1, j);
        EB1 eb1 = new EB1(c3574dS1, cs1, j);
        C5077jS1 c5077jS1 = new C5077jS1(eb1, c4075fS1, null);
        HA1 ha1 = AbstractC8372wd2.a;
        this.S = AbstractC4331gT2.e(new SuspendPointerInputElement(eb1, c4075fS1, null, c5077jS1, 4), NP2.a);
    }

    @Override // defpackage.II1
    public final void b() {
        C3574dS1 c3574dS1 = new C3574dS1(this, 1);
        C3574dS1 c3574dS12 = new C3574dS1(this, 2);
        long j = this.N;
        C2507Yc1 c2507Yc1 = new C2507Yc1(j, c3574dS1, c3574dS12);
        DS1 ds1 = (DS1) this.O;
        ds1.getClass();
        if (j == 0) {
            throw new IllegalArgumentException(AT0.e(j, "The selectable contains an invalid id: ").toString());
        }
        C7871ud1 c7871ud1 = ds1.c;
        if (!(!c7871ud1.b(j))) {
            throw new IllegalArgumentException(("Another selectable with the id: " + c2507Yc1 + ".selectableId has already subscribed.").toString());
        }
        int c = c7871ud1.c(j);
        c7871ud1.b[c] = j;
        c7871ud1.c[c] = c2507Yc1;
        ds1.b.add(c2507Yc1);
        ds1.a = false;
        this.R = c2507Yc1;
    }

    @Override // defpackage.II1
    public final void c() {
        C2507Yc1 c2507Yc1 = this.R;
        if (c2507Yc1 != null) {
            ((DS1) this.O).d(c2507Yc1);
            this.R = null;
        }
    }

    @Override // defpackage.II1
    public final void d() {
        C2507Yc1 c2507Yc1 = this.R;
        if (c2507Yc1 != null) {
            ((DS1) this.O).d(c2507Yc1);
            this.R = null;
        }
    }
}
