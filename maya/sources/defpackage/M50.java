package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class M50 {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public M50(TE1 te1, O50 o50, N50 n50) {
        C3841eW2 c3841eW2 = C3841eW2.R;
        this.d = te1;
        this.e = c3841eW2;
        this.f = o50;
        this.g = n50;
        this.h = n50.h();
    }

    public IOException a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            d(iOException);
        }
        C3841eW2 c3841eW2 = (C3841eW2) this.e;
        if (z2) {
            if (iOException != null) {
                c3841eW2.getClass();
            } else {
                c3841eW2.getClass();
            }
        }
        if (z) {
            if (iOException != null) {
                c3841eW2.getClass();
            } else {
                c3841eW2.getClass();
            }
        }
        return ((TE1) this.d).i(this, z2, z, iOException);
    }

    public YE1 b(JK1 jk1) {
        N50 n50 = (N50) this.g;
        try {
            String d = jk1.S.d("Content-Type");
            if (d == null) {
                d = null;
            }
            long f = n50.f(jk1);
            return new YE1(d, f, new PE1(new L50(this, n50.b(jk1), f)), 0);
        } catch (IOException e) {
            ((C3841eW2) this.e).getClass();
            d(e);
            throw e;
        }
    }

    public IK1 c(boolean z) {
        try {
            IK1 g = ((N50) this.g).g(z);
            if (g != null) {
                g.m = this;
            }
            return g;
        } catch (IOException e) {
            ((C3841eW2) this.e).getClass();
            d(e);
            throw e;
        }
    }

    public void d(IOException iOException) {
        this.c = true;
        ((O50) this.f).b(iOException);
        WE1 h = ((N50) this.g).h();
        TE1 te1 = (TE1) this.d;
        synchronized (h) {
            try {
                if (!(iOException instanceof C0941Ja2)) {
                    if (!(h.g != null) || (iOException instanceof C8563xP)) {
                        h.j = true;
                        if (h.m == 0) {
                            WE1.d(te1.N, h.b, iOException);
                            h.l++;
                        }
                    }
                } else if (((C0941Ja2) iOException).N == 8) {
                    int i = h.n + 1;
                    h.n = i;
                    if (i > 1) {
                        h.j = true;
                        h.l++;
                    }
                } else if (((C0941Ja2) iOException).N != 9 || !te1.c0) {
                    h.j = true;
                    h.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                Long l = (Long) this.d;
                if (l != null) {
                    arrayList.add("byteCount=" + l);
                }
                Long l2 = (Long) this.e;
                if (l2 != null) {
                    arrayList.add("createdAt=" + l2);
                }
                Long l3 = (Long) this.f;
                if (l3 != null) {
                    arrayList.add("lastModifiedAt=" + l3);
                }
                Long l4 = (Long) this.g;
                if (l4 != null) {
                    arrayList.add("lastAccessedAt=" + l4);
                }
                Map map = (Map) this.h;
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return SK.R(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public M50(boolean z, boolean z2, Long l, Long l2, Long l3, Long l4) {
        I30 i30 = I30.N;
        this.b = z;
        this.c = z2;
        this.d = l;
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = CP0.m(i30);
    }
}
