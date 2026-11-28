package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: cd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3365cd implements I61 {
    public final C5119jd a;
    public boolean b;

    public C3365cd(C5119jd c5119jd) {
        this.a = c5119jd;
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
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((F61) list.get(i)).b(j));
        }
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int i2 = ((AbstractC8693xv1) obj).N;
            int l = TK.l(arrayList);
            if (1 <= l) {
                int i3 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i3);
                    int i4 = ((AbstractC8693xv1) obj3).N;
                    if (i2 < i4) {
                        obj = obj3;
                        i2 = i4;
                    }
                    if (i3 == l) {
                        break;
                    }
                    i3++;
                }
            }
        }
        AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) obj;
        int i5 = abstractC8693xv1 != null ? abstractC8693xv1.N : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i6 = ((AbstractC8693xv1) obj2).O;
            int l2 = TK.l(arrayList);
            if (1 <= l2) {
                int i7 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i7);
                    int i8 = ((AbstractC8693xv1) obj4).O;
                    if (i6 < i8) {
                        obj2 = obj4;
                        i6 = i8;
                    }
                    if (i7 == l2) {
                        break;
                    }
                    i7++;
                }
            }
        }
        AbstractC8693xv1 abstractC8693xv12 = (AbstractC8693xv1) obj2;
        int i9 = abstractC8693xv12 != null ? abstractC8693xv12.O : 0;
        boolean u = k61.u();
        C5119jd c5119jd = this.a;
        if (u) {
            this.b = true;
            c5119jd.a.setValue(new C0411Dy0(OX2.a(i5, i9)));
        } else if (!this.b) {
            c5119jd.a.setValue(new C0411Dy0(OX2.a(i5, i9)));
        }
        return k61.o(i5, i9, I30.N, new C1457Oa(2, arrayList));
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
