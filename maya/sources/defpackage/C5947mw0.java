package defpackage;

import java.util.List;

/* renamed from: mw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5947mw0 extends AbstractC3708e0 implements InterfaceC6197nw0 {
    public final InterfaceC6197nw0 N;
    public final int O;
    public final int P;

    /* JADX WARN: Multi-variable type inference failed */
    public C5947mw0(InterfaceC6197nw0 interfaceC6197nw0, int i, int i2) {
        this.N = interfaceC6197nw0;
        this.O = i;
        DZ2.c(i, i2, ((J) interfaceC6197nw0).d());
        this.P = i2 - i;
    }

    @Override // defpackage.J
    public final int d() {
        return this.P;
    }

    @Override // java.util.List
    public final Object get(int i) {
        DZ2.a(i, this.P);
        return this.N.get(this.O + i);
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final List subList(int i, int i2) {
        DZ2.c(i, i2, this.P);
        int i3 = this.O;
        return new C5947mw0(this.N, i + i3, i3 + i2);
    }
}
