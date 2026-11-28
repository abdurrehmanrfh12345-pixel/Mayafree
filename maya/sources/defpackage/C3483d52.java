package defpackage;

/* renamed from: d52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3483d52 extends V92 {
    public int c;

    public C3483d52(int i) {
        this.c = i;
    }

    @Override // defpackage.V92
    public final void a(V92 v92) {
        this.c = ((C3483d52) v92).c;
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new C3483d52(this.c);
    }
}
