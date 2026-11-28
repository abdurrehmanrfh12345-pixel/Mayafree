package defpackage;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;

/* renamed from: iu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4936iu implements InterfaceC4687hu {
    public final int[] a;
    public final float[] b;

    public C4936iu(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = ((Integer) arrayList.get(i)).intValue();
            this.b[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    @Override // defpackage.InterfaceC4687hu
    public void a(View view, float[] fArr) {
        C4329gT0.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z = parent instanceof View;
        float[] fArr2 = this.b;
        if (z) {
            b((View) parent, fArr);
            C4329gT0.d(fArr2);
            C4329gT0.h(-view.getScrollX(), -view.getScrollY(), 0.0f, fArr2);
            AbstractC9107za.g(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            C4329gT0.d(fArr2);
            C4329gT0.h(left, top, 0.0f, fArr2);
            AbstractC9107za.g(fArr, fArr2);
        } else {
            int[] iArr = this.a;
            view.getLocationInWindow(iArr);
            C4329gT0.d(fArr2);
            C4329gT0.h(-view.getScrollX(), -view.getScrollY(), 0.0f, fArr2);
            AbstractC9107za.g(fArr, fArr2);
            float f = iArr[0];
            float f2 = iArr[1];
            C4329gT0.d(fArr2);
            C4329gT0.h(f, f2, 0.0f, fArr2);
            AbstractC9107za.g(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        JS2.f(matrix, fArr2);
        AbstractC9107za.g(fArr, fArr2);
    }

    public C4936iu(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{0.0f, 1.0f};
    }

    public C4936iu(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C4936iu(float[] fArr) {
        this.b = fArr;
        this.a = new int[2];
    }
}
