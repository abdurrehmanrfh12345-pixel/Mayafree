package defpackage;

/* renamed from: c52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3232c52 extends V92 {
    public float c;

    public C3232c52(float f) {
        this.c = f;
    }

    @Override // defpackage.V92
    public final void a(V92 v92) {
        this.c = ((C3232c52) v92).c;
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new C3232c52(this.c);
    }
}
