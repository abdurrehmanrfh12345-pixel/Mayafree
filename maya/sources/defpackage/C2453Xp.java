package defpackage;

/* renamed from: Xp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2453Xp extends AbstractC0112Bb1 implements OD0 {
    public InterfaceC0543Ff0 a0;

    public C2453Xp(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a0 = interfaceC0543Ff0;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(j);
        return k61.o(b.N, b.O, I30.N, new C1(15, b, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.a0 + ')';
    }
}
