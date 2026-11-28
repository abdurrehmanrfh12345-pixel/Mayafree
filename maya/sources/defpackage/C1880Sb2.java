package defpackage;

/* renamed from: Sb2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1880Sb2 extends C8601xY1 implements K92 {
    @Override // defpackage.K92
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            valueOf = Integer.valueOf(((Number) this.U[((int) ((this.V + ((int) ((q() + this.X) - this.V))) - 1)) & (r0.length - 1)]).intValue());
        }
        return valueOf;
    }

    public final void x(int i) {
        synchronized (this) {
            o(Integer.valueOf(((Number) this.U[((int) ((this.V + ((int) ((q() + this.X) - this.V))) - 1)) & (r0.length - 1)]).intValue() + i));
        }
    }
}
