package defpackage;

/* renamed from: vY1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8101vY1 implements BY {
    public final C8601xY1 N;
    public final long O;
    public final Object P;
    public final CS Q;

    public C8101vY1(C8601xY1 c8601xY1, long j, Object obj, C1865Ry c1865Ry) {
        this.N = c8601xY1;
        this.O = j;
        this.P = obj;
        this.Q = c1865Ry;
    }

    @Override // defpackage.BY
    public final void a() {
        C8601xY1 c8601xY1 = this.N;
        synchronized (c8601xY1) {
            if (this.O < c8601xY1.q()) {
                return;
            }
            Object[] objArr = c8601xY1.U;
            long j = this.O;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC4315gP2.e(objArr, j, AbstractC4315gP2.a);
            c8601xY1.i();
        }
    }
}
