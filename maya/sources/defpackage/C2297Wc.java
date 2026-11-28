package defpackage;

import java.util.List;

/* renamed from: Wc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2297Wc implements I61 {
    public final C3115bd a;

    public C2297Wc(C3115bd c3115bd) {
        this.a = c3115bd;
    }

    @Override // defpackage.I61
    public final int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((F61) list.get(0)).e(i));
            int l = TK.l(list);
            int i2 = 1;
            if (1 <= l) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((F61) list.get(i2)).e(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == l) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((F61) list.get(0)).d0(i));
            int l = TK.l(list);
            int i2 = 1;
            if (1 <= l) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((F61) list.get(i2)).d0(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == l) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        AbstractC8693xv1 abstractC8693xv1;
        AbstractC8693xv1 abstractC8693xv12;
        int i;
        int size = list.size();
        AbstractC8693xv1[] abstractC8693xv1Arr = new AbstractC8693xv1[size];
        int size2 = list.size();
        long j2 = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            abstractC8693xv1 = null;
            if (i3 >= size2) {
                break;
            }
            F61 f61 = (F61) list.get(i3);
            Object i4 = f61.i();
            C2505Yc c2505Yc = i4 instanceof C2505Yc ? (C2505Yc) i4 : null;
            if (c2505Yc != null && ((Boolean) c2505Yc.b.getValue()).booleanValue()) {
                AbstractC8693xv1 b = f61.b(j);
                long a = OX2.a(b.N, b.O);
                abstractC8693xv1Arr[i3] = b;
                j2 = a;
            }
            i3++;
        }
        int size3 = list.size();
        for (int i5 = 0; i5 < size3; i5++) {
            F61 f612 = (F61) list.get(i5);
            if (abstractC8693xv1Arr[i5] == null) {
                abstractC8693xv1Arr[i5] = f612.b(j);
            }
        }
        if (k61.u()) {
            i = (int) (j2 >> 32);
        } else {
            if (size == 0) {
                abstractC8693xv12 = null;
            } else {
                abstractC8693xv12 = abstractC8693xv1Arr[0];
                int i6 = size - 1;
                if (i6 != 0) {
                    int i7 = abstractC8693xv12 != null ? abstractC8693xv12.N : 0;
                    C8954yy0 it = new C8704xy0(1, i6, 1).iterator();
                    while (it.P) {
                        AbstractC8693xv1 abstractC8693xv13 = abstractC8693xv1Arr[it.a()];
                        int i8 = abstractC8693xv13 != null ? abstractC8693xv13.N : 0;
                        if (i7 < i8) {
                            abstractC8693xv12 = abstractC8693xv13;
                            i7 = i8;
                        }
                    }
                }
            }
            i = abstractC8693xv12 != null ? abstractC8693xv12.N : 0;
        }
        if (k61.u()) {
            i2 = (int) (4294967295L & j2);
        } else {
            if (size != 0) {
                abstractC8693xv1 = abstractC8693xv1Arr[0];
                int i9 = size - 1;
                if (i9 != 0) {
                    int i10 = abstractC8693xv1 != null ? abstractC8693xv1.O : 0;
                    C8954yy0 it2 = new C8704xy0(1, i9, 1).iterator();
                    while (it2.P) {
                        AbstractC8693xv1 abstractC8693xv14 = abstractC8693xv1Arr[it2.a()];
                        int i11 = abstractC8693xv14 != null ? abstractC8693xv14.O : 0;
                        if (i10 < i11) {
                            abstractC8693xv1 = abstractC8693xv14;
                            i10 = i11;
                        }
                    }
                }
            }
            if (abstractC8693xv1 != null) {
                i2 = abstractC8693xv1.O;
            }
        }
        if (!k61.u()) {
            this.a.c.setValue(new C0411Dy0(OX2.a(i, i2)));
        }
        return k61.o(i, i2, I30.N, new C2193Vc(abstractC8693xv1Arr, this, i, i2));
    }

    @Override // defpackage.I61
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((F61) list.get(0)).i0(i));
            int l = TK.l(list);
            int i2 = 1;
            if (1 <= l) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((F61) list.get(i2)).i0(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == l) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.I61
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((F61) list.get(0)).X(i));
            int l = TK.l(list);
            int i2 = 1;
            if (1 <= l) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((F61) list.get(i2)).X(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == l) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }
}
