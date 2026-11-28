package defpackage;

/* loaded from: classes.dex */
public final class BZ implements TD1 {
    public static final Object P = new Object();
    public volatile TD1 N;
    public volatile Object O;

    /* JADX WARN: Type inference failed for: r0v1, types: [TD1, BZ, java.lang.Object] */
    public static TD1 a(TD1 td1) {
        if (td1 instanceof BZ) {
            return td1;
        }
        ?? obj = new Object();
        obj.O = P;
        obj.N = td1;
        return obj;
    }

    @Override // defpackage.TD1
    public final Object get() {
        Object obj = this.O;
        Object obj2 = P;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.O;
                    if (obj == obj2) {
                        obj = this.N.get();
                        Object obj3 = this.O;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.O = obj;
                        this.N = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
