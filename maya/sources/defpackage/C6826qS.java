package defpackage;

/* renamed from: qS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6826qS implements InterfaceC2754aB1 {
    public final long a;

    public C6826qS(long j) {
        this.a = j;
    }

    @Override // defpackage.InterfaceC2754aB1
    public final long a(C0099Ay0 c0099Ay0, long j, HD0 hd0, long j2) {
        int i = c0099Ay0.a;
        long j3 = this.a;
        return MX2.a(W03.a(i + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), hd0 == HD0.N), W03.a(c0099Ay0.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true));
    }
}
