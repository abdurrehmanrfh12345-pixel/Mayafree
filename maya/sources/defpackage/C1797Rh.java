package defpackage;

import java.util.Map;

/* renamed from: Rh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1797Rh implements J61 {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final Map d;
    public final InterfaceC0543Ff0 e = null;
    public final /* synthetic */ InterfaceC0543Ff0 f;
    public final /* synthetic */ K61 g;

    public /* synthetic */ C1797Rh(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0, K61 k61, int i3) {
        this.a = i3;
        this.f = interfaceC0543Ff0;
        this.g = k61;
        this.b = i;
        this.c = i2;
        this.d = map;
    }

    @Override // defpackage.J61
    public final int a() {
        switch (this.a) {
            case 0:
                return this.c;
            default:
                return this.c;
        }
    }

    @Override // defpackage.J61
    public final int b() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.J61
    public final Map c() {
        switch (this.a) {
            case 0:
                return this.d;
            default:
                return this.d;
        }
    }

    @Override // defpackage.J61
    public final void d() {
        switch (this.a) {
            case 0:
                this.f.l(((C1901Sh) this.g).N.V);
                return;
            default:
                this.f.l(((AbstractC8052vM0) this.g).V);
                return;
        }
    }

    @Override // defpackage.J61
    public final InterfaceC0543Ff0 e() {
        switch (this.a) {
            case 0:
                return this.e;
            default:
                return this.e;
        }
    }
}
