package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: s12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7220s12 extends AbstractC5463l0 implements InterfaceC6197nw0 {
    public static final C7220s12 O = new C7220s12(new Object[0]);
    public final Object[] N;

    public C7220s12(Object[] objArr) {
        this.N = objArr;
        int length = objArr.length;
    }

    @Override // defpackage.J
    public final int d() {
        return this.N.length;
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 e(int i, Object obj) {
        Object[] objArr = this.N;
        DZ2.b(i, objArr.length);
        if (i == objArr.length) {
            return f(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC6140ni.l(objArr, objArr2, 0, i, 6);
            AbstractC6140ni.i(objArr, objArr2, i + 1, i, objArr.length);
            objArr2[i] = obj;
            return new C7220s12(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC6140ni.i(objArr, copyOf, i + 1, i, objArr.length - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C6936qt1(copyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 f(Object obj) {
        Object[] objArr = this.N;
        if (objArr.length < 32) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
            copyOf[objArr.length] = obj;
            return new C7220s12(copyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new C6936qt1(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        DZ2.a(i, d());
        return this.N[i];
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 h(Collection collection) {
        Object[] objArr = this.N;
        if (collection.size() + objArr.length > 32) {
            C7185rt1 i = i();
            i.addAll(collection);
            return i.f();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new C7220s12(copyOf);
    }

    @Override // defpackage.AbstractC5463l0
    public final C7185rt1 i() {
        return new C7185rt1(this, null, this.N, 0);
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC6140ni.x(this.N, obj);
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 j(C5212k0 c5212k0) {
        Object[] objArr = this.N;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) c5212k0.l(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArr2[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        if (length == 0) {
            return O;
        }
        PT2.a(length, objArr2.length);
        return new C7220s12(Arrays.copyOfRange(objArr2, 0, length));
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 k(int i) {
        Object[] objArr = this.N;
        DZ2.a(i, objArr.length);
        if (objArr.length == 1) {
            return O;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        AbstractC6140ni.i(objArr, copyOf, i, i + 1, objArr.length);
        return new C7220s12(copyOf);
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 l(int i, Object obj) {
        DZ2.a(i, d());
        Object[] objArr = this.N;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[i] = obj;
        return new C7220s12(copyOf);
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.N;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i2 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i2 < 0) {
                    return -1;
                }
                length2 = i2;
            }
        }
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final ListIterator listIterator(int i) {
        DZ2.b(i, d());
        return new C2257Vs(this.N, i, d());
    }
}
