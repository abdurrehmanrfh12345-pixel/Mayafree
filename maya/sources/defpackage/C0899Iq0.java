package defpackage;

import java.util.Map;

/* renamed from: Iq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0899Iq0 {
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;
    public Object g;

    public /* synthetic */ C0899Iq0() {
    }

    public Object a(Object obj) {
        synchronized (((C5435kt0) this.g)) {
            Object obj2 = ((C0454Ej) this.f).a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            return null;
        }
    }

    public int b(float f) {
        int i = this.b;
        int i2 = this.c;
        return f <= 1.0f ? AbstractC3567dQ2.b(f, i, i2) : AbstractC3567dQ2.b(f - 1.0f, i2, -1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(Object obj, Object obj2) {
        synchronized (((C5435kt0) this.g)) {
            this.c++;
            Object put = ((C0454Ej) this.f).a.put(obj, obj2);
            if (put != null) {
                this.c--;
            }
        }
        int i = this.b;
        while (true) {
            synchronized (((C5435kt0) this.g)) {
                try {
                    if (this.c < 0 || (((C0454Ej) this.f).a.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c <= i || ((C0454Ej) this.f).a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) SK.L(((C0454Ej) this.f).a.entrySet());
                    if (entry != null) {
                        Object key = entry.getKey();
                        entry.getValue();
                        ((C0454Ej) this.f).a.remove(key);
                        this.c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((C5435kt0) this.g)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C0899Iq0(int i) {
        this.b = i;
        if (i > 0) {
            this.f = new C0454Ej(1);
            this.g = new C5435kt0(2);
        } else {
            VX2.c("maxSize <= 0");
            throw null;
        }
    }
}
