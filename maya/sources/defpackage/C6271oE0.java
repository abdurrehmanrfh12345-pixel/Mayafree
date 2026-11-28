package defpackage;

/* renamed from: oE0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6271oE0 implements UD1 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile UD1 b;

    public C6271oE0(UD1 ud1) {
        this.b = ud1;
    }

    @Override // defpackage.UD1
    public final Object get() {
        Object obj = this.a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == obj2) {
                        obj = this.b.get();
                        this.a = obj;
                        this.b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
