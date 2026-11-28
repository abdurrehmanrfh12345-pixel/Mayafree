package defpackage;

import java.io.File;
import java.util.ArrayList;

/* renamed from: jq1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5173jq1 implements Comparable {
    public static final String O = File.separator;
    public final C2677Zt N;

    public C5173jq1(C2677Zt c2677Zt) {
        this.N = c2677Zt;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int a = AbstractC3206c.a(this);
        C2677Zt c2677Zt = this.N;
        if (a == -1) {
            a = 0;
        } else if (a < c2677Zt.d() && c2677Zt.i(a) == 92) {
            a++;
        }
        int d = c2677Zt.d();
        int i = a;
        while (a < d) {
            if (c2677Zt.i(a) == 47 || c2677Zt.i(a) == 92) {
                arrayList.add(c2677Zt.m(i, a));
                i = a + 1;
            }
            a++;
        }
        if (i < c2677Zt.d()) {
            arrayList.add(c2677Zt.m(i, c2677Zt.d()));
        }
        return arrayList;
    }

    public final String b() {
        C2677Zt c2677Zt = AbstractC3206c.a;
        C2677Zt c2677Zt2 = AbstractC3206c.a;
        C2677Zt c2677Zt3 = this.N;
        c2677Zt3.getClass();
        int j = c2677Zt3.j(-1234567890, c2677Zt2.N);
        if (j == -1) {
            C2677Zt c2677Zt4 = AbstractC3206c.b;
            c2677Zt3.getClass();
            j = c2677Zt3.j(-1234567890, c2677Zt4.N);
        }
        if (j != -1) {
            c2677Zt3 = C2677Zt.n(c2677Zt3, j + 1, 0, 2);
        } else if (g() != null && c2677Zt3.d() == 2) {
            c2677Zt3 = C2677Zt.Q;
        }
        return c2677Zt3.p();
    }

    public final C5173jq1 c() {
        C2677Zt c2677Zt = AbstractC3206c.d;
        C2677Zt c2677Zt2 = this.N;
        if (TX2.b(c2677Zt2, c2677Zt)) {
            return null;
        }
        C2677Zt c2677Zt3 = AbstractC3206c.a;
        if (TX2.b(c2677Zt2, c2677Zt3)) {
            return null;
        }
        C2677Zt c2677Zt4 = AbstractC3206c.b;
        if (TX2.b(c2677Zt2, c2677Zt4)) {
            return null;
        }
        C2677Zt c2677Zt5 = AbstractC3206c.e;
        int d = c2677Zt2.d();
        byte[] bArr = c2677Zt5.N;
        if (c2677Zt2.k(d - bArr.length, c2677Zt5, bArr.length) && (c2677Zt2.d() == 2 || c2677Zt2.k(c2677Zt2.d() - 3, c2677Zt3, 1) || c2677Zt2.k(c2677Zt2.d() - 3, c2677Zt4, 1))) {
            return null;
        }
        c2677Zt2.getClass();
        int j = c2677Zt2.j(-1234567890, c2677Zt3.N);
        if (j == -1) {
            c2677Zt2.getClass();
            j = c2677Zt2.j(-1234567890, c2677Zt4.N);
        }
        if (j == 2 && g() != null) {
            if (c2677Zt2.d() == 3) {
                return null;
            }
            return new C5173jq1(C2677Zt.n(c2677Zt2, 0, 3, 1));
        }
        if (j == 1 && c2677Zt2.k(0, c2677Zt4, c2677Zt4.d())) {
            return null;
        }
        if (j != -1 || g() == null) {
            return j == -1 ? new C5173jq1(c2677Zt) : j == 0 ? new C5173jq1(C2677Zt.n(c2677Zt2, 0, 1, 1)) : new C5173jq1(C2677Zt.n(c2677Zt2, 0, j, 1));
        }
        if (c2677Zt2.d() == 2) {
            return null;
        }
        return new C5173jq1(C2677Zt.n(c2677Zt2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.N.compareTo(((C5173jq1) obj).N);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [Ss, java.lang.Object] */
    public final C5173jq1 d(C5173jq1 c5173jq1) {
        int a = AbstractC3206c.a(this);
        C2677Zt c2677Zt = this.N;
        C5173jq1 c5173jq12 = a == -1 ? null : new C5173jq1(c2677Zt.m(0, a));
        c5173jq1.getClass();
        int a2 = AbstractC3206c.a(c5173jq1);
        C2677Zt c2677Zt2 = c5173jq1.N;
        if (!TX2.b(c5173jq12, a2 != -1 ? new C5173jq1(c2677Zt2.m(0, a2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + c5173jq1).toString());
        }
        ArrayList a3 = a();
        ArrayList a4 = c5173jq1.a();
        int min = Math.min(a3.size(), a4.size());
        int i = 0;
        while (i < min && TX2.b(a3.get(i), a4.get(i))) {
            i++;
        }
        if (i == min && c2677Zt.d() == c2677Zt2.d()) {
            return C3180bt0.l(".", false);
        }
        if (a4.subList(i, a4.size()).indexOf(AbstractC3206c.e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + c5173jq1).toString());
        }
        ?? obj = new Object();
        C2677Zt c = AbstractC3206c.c(c5173jq1);
        if (c == null && (c = AbstractC3206c.c(this)) == null) {
            c = AbstractC3206c.f(O);
        }
        int size = a4.size();
        for (int i2 = i; i2 < size; i2++) {
            obj.W(AbstractC3206c.e);
            obj.W(c);
        }
        int size2 = a3.size();
        while (i < size2) {
            obj.W((C2677Zt) a3.get(i));
            obj.W(c);
            i++;
        }
        return AbstractC3206c.d(obj, false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Ss, java.lang.Object] */
    public final C5173jq1 e(String str) {
        ?? obj = new Object();
        obj.v0(str);
        return AbstractC3206c.b(this, AbstractC3206c.d(obj, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5173jq1) && TX2.b(((C5173jq1) obj).N, this.N);
    }

    public final File f() {
        return new File(this.N.p());
    }

    public final Character g() {
        C2677Zt c2677Zt = AbstractC3206c.a;
        C2677Zt c2677Zt2 = this.N;
        if (C2677Zt.g(c2677Zt2, c2677Zt) != -1 || c2677Zt2.d() < 2 || c2677Zt2.i(1) != 58) {
            return null;
        }
        char i = (char) c2677Zt2.i(0);
        if (('a' > i || i >= '{') && ('A' > i || i >= '[')) {
            return null;
        }
        return Character.valueOf(i);
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    public final String toString() {
        return this.N.p();
    }
}
