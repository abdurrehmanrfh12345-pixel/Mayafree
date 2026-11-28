package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8619xd implements Appendable {
    public final StringBuilder N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;

    public C8619xd() {
        this.N = new StringBuilder(16);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
    }

    public final void a(C7494t72 c7494t72, int i, int i2) {
        this.O.add(new C8369wd(c7494t72, i, i2, 8));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C9119zd) {
            b((C9119zd) charSequence);
        } else {
            this.N.append(charSequence);
        }
        return this;
    }

    public final void b(C9119zd c9119zd) {
        StringBuilder sb = this.N;
        int length = sb.length();
        sb.append(c9119zd.N);
        List list = c9119zd.O;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C8869yd c8869yd = (C8869yd) list.get(i);
                a((C7494t72) c8869yd.a, c8869yd.b + length, c8869yd.c + length);
            }
        }
        List list2 = c9119zd.P;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C8869yd c8869yd2 = (C8869yd) list2.get(i2);
                this.P.add(new C8369wd((C2351Wp1) c8869yd2.a, c8869yd2.b + length, c8869yd2.c + length, 8));
            }
        }
        List list3 = c9119zd.Q;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                C8869yd c8869yd3 = (C8869yd) list3.get(i3);
                this.Q.add(new C8369wd(c8869yd3.a, c8869yd3.b + length, c8869yd3.c + length, c8869yd3.d));
            }
        }
    }

    public final void c(String str) {
        this.N.append(str);
    }

    public final void d() {
        ArrayList arrayList = this.R;
        if (!(!arrayList.isEmpty())) {
            throw new IllegalStateException("Nothing to pop.".toString());
        }
        ((C8369wd) arrayList.remove(arrayList.size() - 1)).c = this.N.length();
    }

    public final void e(C7494t72 c7494t72) {
        C8369wd c8369wd = new C8369wd(c7494t72, this.N.length(), 0, 12);
        ArrayList arrayList = this.R;
        arrayList.add(c8369wd);
        this.O.add(c8369wd);
        arrayList.size();
    }

    public final C9119zd f() {
        StringBuilder sb = this.N;
        String sb2 = sb.toString();
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((C8369wd) arrayList.get(i)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.P;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList4.add(((C8369wd) arrayList3.get(i2)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.Q;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i3 = 0; i3 < size3; i3++) {
            arrayList6.add(((C8369wd) arrayList5.get(i3)).a(sb.length()));
        }
        return new C9119zd(sb2, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        ?? r8;
        ?? r1;
        List list;
        boolean z = charSequence instanceof C9119zd;
        StringBuilder sb = this.N;
        if (z) {
            C9119zd c9119zd = (C9119zd) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c9119zd.N, i, i2);
            List b = AbstractC0014Ad.b(c9119zd, i, i2);
            if (b != null) {
                int size = b.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C8869yd c8869yd = (C8869yd) b.get(i3);
                    a((C7494t72) c8869yd.a, c8869yd.b + length, c8869yd.c + length);
                }
            }
            String str = c9119zd.N;
            if (i == i2 || (r8 = c9119zd.P) == 0) {
                r8 = 0;
            } else if (i != 0 || i2 < str.length()) {
                ArrayList arrayList = new ArrayList(r8.size());
                int size2 = r8.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj = r8.get(i4);
                    C8869yd c8869yd2 = (C8869yd) obj;
                    if (AbstractC0014Ad.c(i, i2, c8869yd2.b, c8869yd2.c)) {
                        arrayList.add(obj);
                    }
                }
                r8 = new ArrayList(arrayList.size());
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    C8869yd c8869yd3 = (C8869yd) arrayList.get(i5);
                    r8.add(new C8869yd(c8869yd3.a, BU2.l(c8869yd3.b, i, i2) - i, BU2.l(c8869yd3.c, i, i2) - i));
                }
            }
            if (r8 != 0) {
                int size4 = r8.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    C8869yd c8869yd4 = (C8869yd) r8.get(i6);
                    this.P.add(new C8369wd((C2351Wp1) c8869yd4.a, c8869yd4.b + length, c8869yd4.c + length, 8));
                }
            }
            if (i == i2 || (r1 = c9119zd.Q) == 0) {
                list = null;
            } else {
                if (i != 0 || i2 < str.length()) {
                    ArrayList arrayList2 = new ArrayList(r1.size());
                    int size5 = r1.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        Object obj2 = r1.get(i7);
                        C8869yd c8869yd5 = (C8869yd) obj2;
                        if (AbstractC0014Ad.c(i, i2, c8869yd5.b, c8869yd5.c)) {
                            arrayList2.add(obj2);
                        }
                    }
                    r1 = new ArrayList(arrayList2.size());
                    int size6 = arrayList2.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        C8869yd c8869yd6 = (C8869yd) arrayList2.get(i8);
                        r1.add(new C8869yd(c8869yd6.a, BU2.l(c8869yd6.b, i, i2) - i, BU2.l(c8869yd6.c, i, i2) - i, c8869yd6.d));
                    }
                }
                list = r1;
            }
            if (list != null) {
                int size7 = list.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    C8869yd c8869yd7 = (C8869yd) list.get(i9);
                    this.Q.add(new C8369wd(c8869yd7.a, c8869yd7.b + length, c8869yd7.c + length, c8869yd7.d));
                }
            }
        } else {
            sb.append(charSequence, i, i2);
        }
        return this;
    }

    public C8619xd(C9119zd c9119zd) {
        this();
        b(c9119zd);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.N.append(c);
        return this;
    }
}
