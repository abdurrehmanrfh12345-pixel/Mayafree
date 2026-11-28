package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Gl2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0673Gl2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C0673Gl2.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public AbstractRunnableC7484t50[] a;

    public final void a(AbstractRunnableC7484t50 abstractRunnableC7484t50) {
        abstractRunnableC7484t50.e((C7734u50) this);
        AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (abstractRunnableC7484t50Arr == null) {
            abstractRunnableC7484t50Arr = new AbstractRunnableC7484t50[4];
            this.a = abstractRunnableC7484t50Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC7484t50Arr.length) {
            abstractRunnableC7484t50Arr = (AbstractRunnableC7484t50[]) Arrays.copyOf(abstractRunnableC7484t50Arr, atomicIntegerFieldUpdater.get(this) * 2);
            this.a = abstractRunnableC7484t50Arr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        abstractRunnableC7484t50Arr[i] = abstractRunnableC7484t50;
        abstractRunnableC7484t50.O = i;
        while (i > 0) {
            Object[] objArr = this.a;
            int i2 = (i - 1) / 2;
            if (objArr[i2].compareTo(objArr[i]) <= 0) {
                return;
            }
            c(i, i2);
            i = i2;
        }
    }

    public final AbstractRunnableC7484t50 b(int i) {
        Object[] objArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            c(i, atomicIntegerFieldUpdater.get(this));
            int i2 = (i - 1) / 2;
            if (i <= 0 || objArr[i].compareTo(objArr[i2]) >= 0) {
                while (true) {
                    int i3 = i * 2;
                    int i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                    }
                    Object[] objArr2 = this.a;
                    int i5 = i3 + 2;
                    if (i5 >= atomicIntegerFieldUpdater.get(this) || objArr2[i5].compareTo(objArr2[i4]) >= 0) {
                        i5 = i4;
                    }
                    if (objArr2[i].compareTo(objArr2[i5]) <= 0) {
                        break;
                    }
                    c(i, i5);
                    i = i5;
                }
            } else {
                c(i, i2);
                while (i2 > 0) {
                    Object[] objArr3 = this.a;
                    int i6 = (i2 - 1) / 2;
                    if (objArr3[i6].compareTo(objArr3[i2]) <= 0) {
                        break;
                    }
                    c(i2, i6);
                    i2 = i6;
                }
            }
        }
        AbstractRunnableC7484t50 abstractRunnableC7484t50 = objArr[atomicIntegerFieldUpdater.get(this)];
        abstractRunnableC7484t50.e(null);
        abstractRunnableC7484t50.O = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC7484t50;
    }

    public final void c(int i, int i2) {
        AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr = this.a;
        AbstractRunnableC7484t50 abstractRunnableC7484t50 = abstractRunnableC7484t50Arr[i2];
        AbstractRunnableC7484t50 abstractRunnableC7484t502 = abstractRunnableC7484t50Arr[i];
        abstractRunnableC7484t50Arr[i] = abstractRunnableC7484t50;
        abstractRunnableC7484t50Arr[i2] = abstractRunnableC7484t502;
        abstractRunnableC7484t50.O = i;
        abstractRunnableC7484t502.O = i2;
    }
}
