package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: vL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8049vL1 extends ViewGroup {
    public final int N;
    public final ArrayList O;
    public final ArrayList P;
    public final C7700tx0 Q;
    public int R;

    public C8049vL1(Context context) {
        super(context);
        this.N = 5;
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.P = arrayList2;
        this.Q = new C7700tx0(14);
        setClipChildren(false);
        View view = new View(context);
        addView(view);
        arrayList.add(view);
        arrayList2.add(view);
        this.R = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C8549xL1 a(InterfaceC8299wL1 interfaceC8299wL1) {
        View view;
        C7700tx0 c7700tx0 = this.Q;
        C8549xL1 c8549xL1 = (C8549xL1) ((LinkedHashMap) c7700tx0.O).get(interfaceC8299wL1);
        if (c8549xL1 != null) {
            return c8549xL1;
        }
        ArrayList arrayList = this.P;
        C8549xL1 c8549xL12 = (C8549xL1) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) c7700tx0.O;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c7700tx0.P;
        C8549xL1 c8549xL13 = c8549xL12;
        if (c8549xL12 == null) {
            int i = this.R;
            ArrayList arrayList2 = this.O;
            if (i > TK.l(arrayList2)) {
                View view2 = new View(getContext());
                addView(view2);
                arrayList2.add(view2);
                view = view2;
            } else {
                C8549xL1 c8549xL14 = (C8549xL1) arrayList2.get(this.R);
                InterfaceC8299wL1 interfaceC8299wL12 = (InterfaceC8299wL1) linkedHashMap2.get(c8549xL14);
                view = c8549xL14;
                if (interfaceC8299wL12 != null) {
                    interfaceC8299wL12.p0();
                    C8549xL1 c8549xL15 = (C8549xL1) linkedHashMap.get(interfaceC8299wL12);
                    if (c8549xL15 != null) {
                    }
                    linkedHashMap.remove(interfaceC8299wL12);
                    c8549xL14.c();
                    view = c8549xL14;
                }
            }
            int i2 = this.R;
            if (i2 < this.N - 1) {
                this.R = i2 + 1;
                c8549xL13 = view;
            } else {
                this.R = 0;
                c8549xL13 = view;
            }
        }
        linkedHashMap.put(interfaceC8299wL1, c8549xL13);
        linkedHashMap2.put(c8549xL13, interfaceC8299wL1);
        return c8549xL13;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
