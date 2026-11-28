package defpackage;

/* renamed from: yY1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8851yY1 extends AbstractC8712y0 {
    public long a;
    public C1865Ry b;

    @Override // defpackage.AbstractC8712y0
    public final boolean a(AbstractC8462x0 abstractC8462x0) {
        C8601xY1 c8601xY1 = (C8601xY1) abstractC8462x0;
        if (this.a >= 0) {
            return false;
        }
        long j = c8601xY1.V;
        if (j < c8601xY1.W) {
            c8601xY1.W = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.AbstractC8712y0
    public final CS[] b(AbstractC8462x0 abstractC8462x0) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((C8601xY1) abstractC8462x0).w(j);
    }
}
