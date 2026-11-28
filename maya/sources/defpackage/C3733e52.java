package defpackage;

/* renamed from: e52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3733e52 extends V92 {
    public long c;

    public C3733e52(long j) {
        this.c = j;
    }

    @Override // defpackage.V92
    public final void a(V92 v92) {
        this.c = ((C3733e52) v92).c;
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new C3733e52(this.c);
    }
}
