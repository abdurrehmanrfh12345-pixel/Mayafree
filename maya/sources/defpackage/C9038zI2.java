package defpackage;

/* renamed from: zI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9038zI2 {
    public final Object a;
    public final Object b;
    public final Object c;

    public C9038zI2(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.a;
        return new IllegalArgumentException(AbstractC5894mj.k(String.valueOf(obj), "=", String.valueOf(this.c), AbstractC8195vw.o("Multiple entries with same key: ", String.valueOf(obj), "=", String.valueOf(this.b), " and ")));
    }
}
