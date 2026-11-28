package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class F8 implements I61 {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;

    public F8() {
        float f = M8.c;
        float f2 = M8.d;
        this.a = f;
        this.b = f2;
    }

    public static final void c(ArrayList arrayList, SG1 sg1, K61 k61, float f, ArrayList arrayList2, ArrayList arrayList3, SG1 sg12, ArrayList arrayList4, SG1 sg13, SG1 sg14) {
        if (!arrayList.isEmpty()) {
            sg1.N = k61.T(f) + sg1.N;
        }
        arrayList.add(0, SK.q0(arrayList2));
        arrayList3.add(Integer.valueOf(sg12.N));
        arrayList4.add(Integer.valueOf(sg1.N));
        sg1.N += sg12.N;
        sg13.N = Math.max(sg13.N, sg14.N);
        arrayList2.clear();
        sg14.N = 0;
        sg12.N = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3 A[SYNTHETIC] */
    @Override // defpackage.I61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J61 f(K61 k61, List list, long j) {
        int i;
        int i2;
        SG1 sg1;
        SG1 sg12;
        ArrayList arrayList;
        Object obj;
        ArrayList arrayList2;
        AbstractC8693xv1 abstractC8693xv1;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Object obj2 = new Object();
        Object obj3 = new Object();
        ArrayList arrayList6 = new ArrayList();
        Object obj4 = new Object();
        Object obj5 = new Object();
        int size = list.size();
        int i3 = 0;
        SG1 sg13 = obj5;
        SG1 sg14 = obj4;
        while (true) {
            int i4 = i3;
            if (i4 >= size) {
                break;
            }
            AbstractC8693xv1 b = ((F61) list.get(i4)).b(j);
            boolean isEmpty = arrayList6.isEmpty();
            SG1 sg15 = obj2;
            float f = this.a;
            if (!isEmpty) {
                if (k61.T(f) + sg14.N + b.N > JQ.i(j)) {
                    ArrayList arrayList7 = arrayList3;
                    arrayList2 = arrayList3;
                    abstractC8693xv1 = b;
                    i = i4;
                    i2 = size;
                    sg1 = sg13;
                    sg12 = sg14;
                    arrayList = arrayList6;
                    obj = obj3;
                    c(arrayList7, obj3, k61, this.b, arrayList6, arrayList4, sg13, arrayList5, sg15, sg12);
                    SG1 sg16 = sg12;
                    if (!(!arrayList.isEmpty())) {
                        sg16.N = k61.T(f) + sg16.N;
                    }
                    ArrayList arrayList8 = arrayList;
                    arrayList8.add(abstractC8693xv1);
                    sg16.N += abstractC8693xv1.N;
                    SG1 sg17 = sg1;
                    sg17.N = Math.max(sg17.N, abstractC8693xv1.O);
                    i3 = i + 1;
                    arrayList6 = arrayList8;
                    sg14 = sg16;
                    arrayList3 = arrayList2;
                    obj2 = sg15;
                    size = i2;
                    obj3 = obj;
                    sg13 = sg17;
                }
            }
            i = i4;
            i2 = size;
            sg1 = sg13;
            sg12 = sg14;
            arrayList = arrayList6;
            obj = obj3;
            arrayList2 = arrayList3;
            abstractC8693xv1 = b;
            SG1 sg162 = sg12;
            if (!(!arrayList.isEmpty())) {
            }
            ArrayList arrayList82 = arrayList;
            arrayList82.add(abstractC8693xv1);
            sg162.N += abstractC8693xv1.N;
            SG1 sg172 = sg1;
            sg172.N = Math.max(sg172.N, abstractC8693xv1.O);
            i3 = i + 1;
            arrayList6 = arrayList82;
            sg14 = sg162;
            arrayList3 = arrayList2;
            obj2 = sg15;
            size = i2;
            obj3 = obj;
            sg13 = sg172;
        }
        ArrayList arrayList9 = arrayList6;
        SG1 sg18 = obj3;
        ArrayList arrayList10 = arrayList3;
        SG1 sg19 = obj2;
        SG1 sg110 = sg14;
        if (!arrayList9.isEmpty()) {
            c(arrayList10, sg18, k61, this.b, arrayList9, arrayList4, sg13, arrayList5, sg19, sg110);
        }
        int max = Math.max(sg19.N, JQ.k(j));
        return k61.o(max, Math.max(sg18.N, JQ.j(j)), I30.N, new E8(arrayList10, k61, this.a, max, arrayList5));
    }
}
