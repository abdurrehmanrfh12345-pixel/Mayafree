package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: h12, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4469h12 extends QK1 implements InterfaceC0959Jf0 {
    public Object P;
    public Iterator Q;
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Iterator W;
    public final /* synthetic */ boolean X = false;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4469h12(int i, int i2, Iterator it, boolean z, CS cs) {
        super(cs);
        this.U = i;
        this.V = i2;
        this.W = it;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4469h12) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4469h12 c4469h12 = new C4469h12(this.U, this.V, this.W, this.Y, cs);
        c4469h12.T = obj;
        return c4469h12;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        C4800iL1 c4800iL1;
        WT1 wt1;
        Iterator it;
        ArrayList arrayList;
        WT1 wt12;
        int i2;
        Iterator it2;
        C4800iL1 c4800iL12;
        WT1 wt13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.S;
        boolean z = this.Y;
        boolean z2 = this.X;
        int i4 = this.V;
        int i5 = this.U;
        if (i3 == 0) {
            LX2.c(obj);
            WT1 wt14 = (WT1) this.T;
            int i6 = i5 <= 1024 ? i5 : 1024;
            i = i4 - i5;
            Iterator it3 = this.W;
            if (i < 0) {
                c4800iL1 = new C4800iL1(new Object[i6], 0);
                wt1 = wt14;
                it = it3;
                while (it.hasNext()) {
                }
                if (z) {
                }
                return C0589Fq2.a;
            }
            arrayList = new ArrayList(i6);
            wt12 = wt14;
            i2 = 0;
            it2 = it3;
            while (it2.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
                this.T = null;
                this.P = null;
                this.Q = null;
                this.S = 2;
                wt12.b(this, arrayList);
                return enumC7579tT;
            }
            return C0589Fq2.a;
        }
        if (i3 == 1) {
            i2 = this.R;
            it2 = this.Q;
            arrayList = (ArrayList) this.P;
            wt12 = (WT1) this.T;
            LX2.c(obj);
            if (z2) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(i5);
            }
            i = i2;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (i2 > 0) {
                    i2--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i5) {
                        this.T = wt12;
                        this.P = arrayList;
                        this.Q = it2;
                        this.R = i;
                        this.S = 1;
                        wt12.b(this, arrayList);
                        return enumC7579tT;
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (z || arrayList.size() == i5)) {
                this.T = null;
                this.P = null;
                this.Q = null;
                this.S = 2;
                wt12.b(this, arrayList);
                return enumC7579tT;
            }
            return C0589Fq2.a;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                it = this.Q;
                c4800iL1 = (C4800iL1) this.P;
                wt1 = (WT1) this.T;
                LX2.c(obj);
                c4800iL1.e(i4);
                while (it.hasNext()) {
                    Object next2 = it.next();
                    int d = c4800iL1.d();
                    int i7 = c4800iL1.O;
                    if (d == i7) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i8 = c4800iL1.P;
                    int i9 = c4800iL1.Q;
                    Object[] objArr = c4800iL1.N;
                    objArr[(i8 + i9) % i7] = next2;
                    c4800iL1.Q = i9 + 1;
                    if (c4800iL1.d() == i7) {
                        if (c4800iL1.Q >= i5) {
                            Object arrayList2 = z2 ? c4800iL1 : new ArrayList(c4800iL1);
                            this.T = wt1;
                            this.P = c4800iL1;
                            this.Q = it;
                            this.S = 3;
                            wt1.b(this, arrayList2);
                            return enumC7579tT;
                        }
                        int i10 = i7 + (i7 >> 1) + 1;
                        if (i10 > i5) {
                            i10 = i5;
                        }
                        c4800iL1 = new C4800iL1(c4800iL1.P == 0 ? Arrays.copyOf(objArr, i10) : c4800iL1.toArray(new Object[i10]), c4800iL1.Q);
                    }
                }
                if (z) {
                    c4800iL12 = c4800iL1;
                    wt13 = wt1;
                    if (c4800iL12.Q <= i4) {
                    }
                }
                return C0589Fq2.a;
            }
            if (i3 == 4) {
                c4800iL12 = (C4800iL1) this.P;
                wt13 = (WT1) this.T;
                LX2.c(obj);
                c4800iL12.e(i4);
                if (c4800iL12.Q <= i4) {
                    Object arrayList3 = z2 ? c4800iL12 : new ArrayList(c4800iL12);
                    this.T = wt13;
                    this.P = c4800iL12;
                    this.Q = null;
                    this.S = 4;
                    wt13.b(this, arrayList3);
                    return enumC7579tT;
                }
                if (true ^ c4800iL12.isEmpty()) {
                    this.T = null;
                    this.P = null;
                    this.Q = null;
                    this.S = 5;
                    wt13.b(this, c4800iL12);
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            if (i3 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        LX2.c(obj);
        return C0589Fq2.a;
    }
}
