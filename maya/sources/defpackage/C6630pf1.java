package defpackage;

/* renamed from: pf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6630pf1 {
    public final C6130nf1 a;
    public boolean b;
    public int c;
    public String d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Type inference failed for: r0v0, types: [nf1, java.lang.Object] */
    public C6630pf1() {
        ?? obj = new Object();
        obj.a = -1;
        obj.e = -1;
        obj.f = -1;
        obj.g = -1;
        obj.h = -1;
        this.a = obj;
        this.c = -1;
    }

    public final void a(String str) {
        if (!(!AbstractC2396Xa2.p(str))) {
            throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
        }
        this.d = str;
        this.e = false;
    }
}
