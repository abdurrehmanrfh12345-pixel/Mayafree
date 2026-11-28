package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class UT {
    public int a;
    public boolean b;
    public Object c;

    public UT() {
        this.c = new Object[4];
        this.a = 0;
    }

    public String a() {
        String R = SK.R((List) this.c, "\n", null, null, null, 62);
        List list = (List) this.c;
        int size = list.size();
        int i = this.a;
        return AbstractC5894mj.j(R, i > size ? AbstractC5894mj.i("\n(", i - list.size(), " aur elements nahi dikhaye — poori list ke liye read_screen_elements.)") : "");
    }

    public void b(Object obj) {
        obj.getClass();
        d(this.a + 1);
        Object[] objArr = (Object[]) this.c;
        int i = this.a;
        this.a = i + 1;
        objArr[i] = obj;
    }

    public void c(Collection collection) {
        if (collection instanceof Collection) {
            Collection collection2 = collection;
            d(collection2.size() + this.a);
            if (collection2 instanceof AbstractC3046bL2) {
                this.a = ((AbstractC3046bL2) collection2).d((Object[]) this.c, this.a);
                return;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public void d(int i) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        if (length >= i) {
            if (this.b) {
                this.c = (Object[]) objArr.clone();
                this.b = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int highestOneBit = Integer.highestOneBit(i - 1);
            i2 = highestOneBit + highestOneBit;
        }
        if (i2 < 0) {
            i2 = Reader.READ_DONE;
        }
        this.c = Arrays.copyOf(objArr, i2);
        this.b = false;
    }

    public RL2 e() {
        this.b = true;
        Object[] objArr = (Object[]) this.c;
        int i = this.a;
        C4801iL2 c4801iL2 = AbstractC6051nL2.O;
        return i == 0 ? RL2.R : new RL2(objArr, i);
    }

    public UT(C0332De1 c0332De1, HE1 he1, int i, boolean z, int i2) {
        c0332De1 = (i2 & 1) != 0 ? null : c0332De1;
        i = (i2 & 4) != 0 ? 1 : i;
        z = (i2 & 8) != 0 ? false : z;
        this.c = c0332De1;
        this.a = i;
        this.b = z;
    }
}
