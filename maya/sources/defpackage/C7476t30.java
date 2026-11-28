package defpackage;

/* renamed from: t30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7476t30 implements InterfaceC7226s30 {
    public final int N;
    public int O = -1;
    public int P = -1;

    public C7476t30(int i) {
        this.N = i;
    }

    @Override // defpackage.InterfaceC7226s30
    public final Object b() {
        return this;
    }

    @Override // defpackage.InterfaceC7226s30
    public final boolean d(CharSequence charSequence, int i, int i2, C2144Up2 c2144Up2) {
        int i3 = this.N;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.O = i;
        this.P = i2;
        return false;
    }
}
