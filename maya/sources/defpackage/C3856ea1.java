package defpackage;

/* renamed from: ea1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3856ea1 extends AbstractC0112Bb1 implements ZO, OD0 {
    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        float f = 0;
        float e = BU2.e(((LZ) AbstractC8216w03.b(this, AbstractC1346My0.a)).N, f);
        AbstractC8693xv1 b = f61.b(j);
        boolean z = this.Z && (Float.isNaN(e) ^ true) && Float.compare(e, f) > 0;
        int T = true ^ Float.isNaN(e) ? k61.T(e) : 0;
        int max = z ? Math.max(b.N, T) : b.N;
        int max2 = z ? Math.max(b.O, T) : b.O;
        return k61.o(max, max2, I30.N, new C0303Cx0(max, max2, b));
    }
}
